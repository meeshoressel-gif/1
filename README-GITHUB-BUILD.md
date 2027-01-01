# Build FakeFPS automatically on GitHub

This project includes a GitHub Actions workflow at `.github/workflows/build.yml`.
It builds the mod with Java 25 and uploads the resulting JAR as a downloadable workflow artifact.

## One-time setup

1. Sign in to https://github.com/ (create a free account if needed).
2. Create a new repository. Name it `FakeFPS`. For the simplest setup, choose **Public** or **Private**; either works.
3. Open the new repository and choose **Add file → Upload files**.
4. Extract this ZIP on your computer. Upload the *contents* of the `FakeFPS` folder, including the hidden `.github` folder and its `workflows/build.yml` file. If `.github` is not visible, enable hidden files in your file manager.
5. Commit the upload to the `main` branch.

## Download the JAR

1. In the repository, open the **Actions** tab.
2. Select **Build FakeFPS** and open the newest successful run (green check mark).
3. At the bottom, under **Artifacts**, click **FakeFPS-JAR**. GitHub downloads a ZIP containing the mod JAR.
4. Extract that downloaded ZIP. Copy the `fakefps-1.0.0.jar` file into your Minecraft `mods` folder.

The workflow also runs automatically whenever you push changes to `main` or `master`. You can run it manually with **Actions → Build FakeFPS → Run workflow**.

If the run fails, open it and copy the error from the failed step so the source can be fixed. A successful workflow means Gradle compiled the project; it does not replace an in-game compatibility test.
