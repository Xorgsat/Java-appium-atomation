"""Analyze screenshots for similarity (detect stuck screens). Run from repo root: python scripts/analyze_screenshots.py"""
import cv2
import glob
import os
from pathlib import Path

PROJECT_ROOT = Path(__file__).resolve().parent.parent
SCREENSHOTS_DIR = PROJECT_ROOT / "screenshots"


def analyze_screenshots():
    screenshots_dir = str(SCREENSHOTS_DIR)
    files = glob.glob(os.path.join(screenshots_dir, "*.png"))

    if not files:
        print("No screenshots found in", screenshots_dir)
        return

    ref_file = next((f for f in files if "setup" in f or "onboarding" in f), files[0])
    print(f"Reference Image: {os.path.basename(ref_file)}")

    try:
        ref_img = cv2.imread(ref_file)
        if ref_img is None:
            print(f"Error reading reference image: {ref_file}")
            return
        ref_hist = cv2.calcHist([ref_img], [0, 1, 2], None, [8, 8, 8], [0, 256, 0, 256, 0, 256])
        cv2.normalize(ref_hist, ref_hist)
    except Exception as e:
        print(f"Failed to process reference image: {e}")
        return

    print(f"{'Filename':<40} | {'Similarity (Correlation)':<25} | {'Status'}")
    print("-" * 80)

    for file in files:
        if file == ref_file:
            continue
        try:
            img = cv2.imread(file)
            if img is None:
                continue
            hist = cv2.calcHist([img], [0, 1, 2], None, [8, 8, 8], [0, 256, 0, 256, 0, 256])
            cv2.normalize(hist, hist)
            correlation = cv2.compareHist(ref_hist, hist, cv2.HISTCMP_CORREL)
            status = "[!] LIKELY STUCK" if correlation > 0.95 else "[OK] DISTINCT SCREEN"
            print(f"{os.path.basename(file):<40} | {correlation:.4f}                    | {status}")
        except Exception as e:
            print(f"Error processing {os.path.basename(file)}: {e}")


if __name__ == "__main__":
    analyze_screenshots()
