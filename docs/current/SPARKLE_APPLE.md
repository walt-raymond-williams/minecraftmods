# Sparkle Apple

Sparkle Apple is the first learning mod in this repository. It adds one friendly food item for local single-player testing.

## What it does

- Registers `sparkleapple:sparkle_apple` and lists it in the Food & Drinks creative tab.
- Uses a child-friendly apple-and-sparkles texture and the visible name **Sparkle Apple**.
- Is crafted from one apple surrounded by four glow berries.
- Restores 4 hunger points and gives Regeneration I for 5 seconds. It is always edible so the effect can be demonstrated easily.

## Build and try it

1. Run `.\gradlew.bat build` in the repository root.
2. Run `.\gradlew.bat runClient` to open the Fabric development client.
3. Create or open a local test world, open the Food & Drinks creative tab, and take a Sparkle Apple. Alternatively, craft it with the recipe above.
4. Eat it and confirm that Regeneration I appears briefly.
5. After a successful build, find the distributable JAR in `build\libs`. Do not commit that JAR.

## Current task

GitHub issue #1 tracks the starter build.

## Verification result — 2026-12-08

- `./gradlew.bat build` completed successfully.
- The Fabric development client launched with `sparkleapple 1.0.0` loaded.
- Manual local-world test: Sparkle Apple appeared in-game, was eaten, and gave Regeneration I as intended.
