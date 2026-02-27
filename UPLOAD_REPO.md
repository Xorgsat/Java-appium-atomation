# How to upload this repository

This folder is already a Git repository. Follow these steps to put your code on a remote (e.g. GitHub, GitLab, Bitbucket).

## 1. Create a new empty repository online

- **GitHub:** [github.com/new](https://github.com/new) — create a repo **without** initializing with README, .gitignore, or license.
- **GitLab / Bitbucket:** Create a new project and choose “Create empty repository” (or equivalent).

Do **not** add a README or other files in the UI so the remote stays empty.

## 2. Clean and prepare the local repo (one time)

In PowerShell, from this folder:

```powershell
cd "c:\Satyam\app-test - Copy"

# Unstage any partial / broken state
git reset

# Stage everything (respects .gitignore)
git add .

# Check what will be committed
git status
```

## 3. Make the first commit

```powershell
git commit -m "Initial commit: app-test project"
```

## 4. Add the remote and push

Replace `YOUR_USERNAME` and `YOUR_REPO_NAME` with your actual username and repository name.

**GitHub (HTTPS):**
```powershell
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO_NAME.git
git branch -M main
git push -u origin main
```

**GitHub (SSH):**
```powershell
git remote add origin git@github.com:YOUR_USERNAME/YOUR_REPO_NAME.git
git branch -M main
git push -u origin main
```

**GitLab:**
```powershell
git remote add origin https://gitlab.com/YOUR_USERNAME/YOUR_REPO_NAME.git
git branch -M main
git push -u origin main
```

After this, your project will be uploaded to the remote. Use `git add`, `git commit`, and `git push` for future updates.
