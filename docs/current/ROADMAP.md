# Roadmap

This roadmap holds durable plans and issue candidates. Create a GitHub issue only when an item is specific enough to execute.

## Foundation

### Choose the first Minecraft mod development platform

- Status: Approved
- Priority: High
- Issue: #1 — Build the Sparkle Apple Fabric starter mod
- Owner: Parent and child
- Goal: Choose a supported Minecraft version, beginner-friendly loader, and build tools for the Sparkle Apple starter mod.
- Expected output: A documented platform decision and a small, runnable starter project plan.
- Dependencies: None; parent approval granted 2026-12-08.
- Decision: Minecraft: Java Edition 26.3, Fabric, JDK 25, and the project-provided Gradle wrapper.

### Build Sparkle Apple

- Status: Done
- Priority: High
- Issue: #1 — Build the Sparkle Apple Fabric starter mod
- Owner: Parent and child
- Goal: Make a friendly custom food item called Sparkle Apple that can be crafted and eaten in a local development world.
- First version: Add one item with a custom name and texture, one simple crafting recipe, and one short, cheerful effect when eaten.
- Expected output: A runnable local mod, a repeatable test checklist, and a built JAR file.
- Dependencies: Approved Minecraft: Java Edition 26.3, Fabric, JDK 25, and Gradle setup.
- Out of scope: Online features, publishing, extra items, complex custom mechanics, and release distribution.
- Verification: Launch the development client, obtain or craft Sparkle Apple, eat it, confirm its name/texture/effect, and build the project successfully.

### Rewrite the Minecraft Mods README

- Status: Done
- Issue: [#4 — Rewrite the Minecraft Mods README](https://github.com/walt-raymond-williams/minecraftmods/issues/4)
- Goal: Explain what families can play, where the code lives, and how to build, run, and follow the project from GitHub.

## Future Ideas

Use this section for small mod ideas and planned work. Create a GitHub issue when an idea is specific enough to build.

### Build a Steve companion mod

- Status: Done
- Issue: [#2 — Add a Steve companion spawn egg](https://github.com/walt-raymond-williams/minecraftmods/issues/2)
- Owner: Parent and child
- Goal: Add a Steve Spawn Egg that spawns a generic Steve holding a diamond sword and wearing no armor.
- First version: Steve follows the player who used the egg, attacks nearby hostile mobs with his sword, and resumes following after combat.
- Dependencies: The existing Fabric development setup from Sparkle Apple.
- Verification: Build the mod and check spawning, equipment, following, and combat in a local creative world.

### Add the Steve Command Book

- Status: Awaiting manual playtest
- Issue: [#3 — Add shared Steve command book and work modes](https://github.com/walt-raymond-williams/minecraftmods/issues/3)
- Goal: Command every Steve in a local world from one book. Choose Follow, Stay, Mining, or Digging independently of Passive or Aggressive combat.
- Dependencies: Steve companion spawn egg (#2).
