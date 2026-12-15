# Release Process

Release automation runs only when a `v*` tag is pushed. Pushes and pull
requests on `devel` and `main` do not start Actions.

Tests and benchmarks are **not** run by the release workflow: run the ordinary
`./gradlew build` locally on the final release commit before tagging it.
Benchmarks remain a separate, manual task.

## Steps

1. Set `mod_version` in `gradle.properties` and add matching release notes in
   [`CHANGELOG.md`](../CHANGELOG.md).
2. Keep the **version compatibility table** in
   [`README.md`](../README.md) in sync: add (or update) the row for the new
   version with its Minecraft, Fabric Loader and Fabric API requirements, and
   update the badge versions and the "current project version" line. The table
   must always match what `gradle.properties` pins, because a mod JAR is only
   valid for the Minecraft version it was compiled against.
3. Run `./gradlew build` locally to compile the mod and pass the server
   GameTests, then commit the version, changelog and README changes together.
4. For a **stable** release, integrate that commit into `main` and verify it
   locally. For a **release candidate**, use a commit on `devel`.
5. Create and push the matching tag, for example `v0.3.0` or `v0.3.0-rc.1`.
   These are examples — the current version remains defined in
   `gradle.properties`.

## Workflow behavior

The [release workflow](../.github/workflows/release.yml) checks the exact
tagged commit, branch ancestry, version and changelog before installing
Java 25. It runs `bash ./gradlew --no-daemon jar sourcesJar`, verifies the
resulting packages and publishes a GitHub Release with the mod JAR, sources
JAR and `SHA256SUMS.txt`.

Published files include the mod version, Minecraft version and loader, for
example `pointportals-0.3.0-mc26.4-fabric.jar` and
`pointportals-0.3.0-mc26.4-fabric-sources.jar`. These names are staged in
`build/release`; original Gradle outputs in `build/libs` are unchanged. The
tag remains plain SemVer with a `v` prefix (for example `v0.3.0`). Only the
runtime JAR requires expanded version metadata; the sources JAR includes the
original resource template. RCs are prereleases; older stable versions do not
replace a newer stable release as Latest.

One Ubuntu job uses SHA-pinned actions and the built-in `GITHUB_TOKEN` with
`contents: write`; no personal token or additional secrets are required.
Gradle's basic cache is enabled, but GitHub cache scope restricts reuse of
tag-created caches to that same tag, so a new version can still need fresh
dependency downloads. No intermediate Actions artifacts or benchmark worlds
are uploaded. Packaging does not attest that local tests were run.

## Failure handling

- Existing releases, including drafts, are **never overwritten**.
- If uploading fails, inspect the draft and complete it manually or remove the
  incomplete draft before rerunning the workflow; do not move the version tag.
- Failed runs can be rerun from Actions once the cause has been addressed.
- The workflow must be included in the tagged commit.
- Repository Actions permissions must allow the workflow's write token.
- Local validation: `python -B scripts/test_release.py`.