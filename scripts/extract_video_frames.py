"""
Extract frames from an MP4 video as PNG screenshots for analysis.
Usage: python extract_video_frames.py <video_path> [output_dir] [fps]
  fps: frame interval (1 = 1 frame per second, 0.5 = 1 frame every 2 sec). Default 0.5
"""
import sys
import os

def main():
    video_path = sys.argv[1] if len(sys.argv) > 1 else None
    if not video_path or not os.path.isfile(video_path):
        print("Usage: extract_video_frames.py <video_path> [output_dir] [fps]")
        sys.exit(1)
    out_dir = sys.argv[2] if len(sys.argv) > 2 else os.path.join(os.path.dirname(video_path), "video_frames")
    fps_interval = float(sys.argv[3]) if len(sys.argv) > 3 else 0.5  # one frame every 2 seconds

    try:
        import cv2
    except ImportError:
        print("Installing opencv-python...")
        import subprocess
        subprocess.check_call([sys.executable, "-m", "pip", "install", "opencv-python-headless", "-q"])
        import cv2

    os.makedirs(out_dir, exist_ok=True)
    cap = cv2.VideoCapture(video_path)
    if not cap.isOpened():
        print("Could not open video:", video_path)
        sys.exit(1)
    video_fps = cap.get(cv2.CAP_PROP_FPS) or 30
    total_frames = int(cap.get(cv2.CAP_PROP_FRAME_COUNT))
    duration_sec = total_frames / video_fps
    frame_interval = max(1, int(video_fps / (1.0 / fps_interval)))  # e.g. 1 frame every 2 sec
    count = 0
    saved = 0
    while True:
        ret, frame = cap.read()
        if not ret:
            break
        if count % frame_interval == 0:
            path = os.path.join(out_dir, f"frame_{saved:04d}.png")
            cv2.imwrite(path, frame)
            saved += 1
        count += 1
    cap.release()
    print(f"Saved {saved} frames to {out_dir} (video ~{duration_sec:.1f}s, 1 frame every {1/fps_interval:.1f}s)")
    return out_dir

if __name__ == "__main__":
    main()
