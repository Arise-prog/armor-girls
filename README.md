# Armor Girls (stage 1: build skeleton)

Target: Minecraft 1.21.11, Fabric, Java 21. Client-side only.

## Build with GitHub Actions (from Termux)

    cd armor-girls              # your cloned empty repo, with these files copied in
    git add -A
    git commit -m "Stage 1 skeleton"
    git push

Then open the repo on github.com -> Actions tab -> latest run. When it is green,
open it and download the "armor-girls-jar" artifact (a zip containing the .jar).

## Install

Unzip the artifact, copy `armor-girls-0.1.0.jar` into `.minecraft/mods` on your
laptop, together with Fabric API for 1.21.11. Launch with the Fabric profile.
In `latest.log` you should see: "Armor Girls loaded (stage 1: build check only)."

## If the build fails

- "Could not find ... loom": change `loom_version` in gradle.properties.
- "Could not find fabric-api": change `fabric_api_version` (check modrinth.com/mod/fabric-api).
- Gradle version error: change `gradle-version` in .github/workflows/build.yml.
- Paste the first red error line from the Actions log back to me.
