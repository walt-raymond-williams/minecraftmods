# Minecraft Mods

A parent-and-child project for learning to make Minecraft mods together. We build small features, try them in a local Minecraft world, and use what we learn to plan the next change.

## What you can play

The mod is called **Sparkle Apple**. GitHub opens on `main`, which currently holds the project overview. Choose a development branch to get the build files and mod code.

| Branch | What to try |
| --- | --- |
| [`codex/sparkle-apple`](https://github.com/walt-raymond-williams/minecraftmods/tree/codex/sparkle-apple) | The playtested [Sparkle Apple](https://github.com/walt-raymond-williams/minecraftmods/blob/codex/sparkle-apple/docs/current/SPARKLE_APPLE.md) gives five seconds of Regeneration I. Find it under **Food & Drinks** in Creative or craft it with one apple and four glow berries. |
| [`codex/steve-companion`](https://github.com/walt-raymond-williams/minecraftmods/tree/codex/steve-companion) | Includes Sparkle Apple and the playtested **Steve Spawn Egg**. Find it under **Spawn Eggs** in Creative. Steve follows the player who spawned him and fights nearby hostile mobs. |
| [`codex/steve-command-book`](https://github.com/walt-raymond-williams/minecraftmods/tree/codex/steve-command-book) | Adds the [Steve Command Book](https://github.com/walt-raymond-williams/minecraftmods/blob/codex/steve-command-book/docs/current/STEVE_COMMAND_BOOK.md) under **Tools & Utilities** in Creative. The book gives every Steve in the world a shared activity and a separate combat setting. The build passed and the ore-mining fix is awaiting a [family retest](https://github.com/walt-raymond-williams/minecraftmods/issues/3). |

## Build and play locally on Windows

The project uses Minecraft Java Edition 26.3, Fabric, and JDK 25. Have JDK 25 available in PowerShell. The included Gradle wrapper handles Gradle and downloads the project's dependencies.

For a fresh checkout with the playtested apple and Steve companion, run these commands in PowerShell.

```powershell
git clone --branch codex/steve-companion https://github.com/walt-raymond-williams/minecraftmods.git
cd minecraftmods
.\gradlew.bat build
.\gradlew.bat runClient
```

If you already cloned the repo, switch to the branch you want and run the two Gradle commands from the repository root. After the client opens, create a local Creative world and look for the items above. Use a test world for the Command Book's Mining and Digging modes, which break blocks. The build writes the mod JAR to `build/libs/`.

## Find your way around

- **Code and assets.** On the development branches, `src/main/java` holds the mod behavior, `src/main/resources` holds recipes, names, models, and textures, and `src/client/java` holds client-side code such as rendering Steve.
- **Plans and progress.** The [project profile](docs/current/PROJECT_PROFILE.md) explains the goals and approved setup. The [roadmap](https://github.com/walt-raymond-williams/minecraftmods/blob/codex/steve-command-book/docs/current/ROADMAP.md) holds plans and ideas, and the [task board](https://github.com/walt-raymond-williams/minecraftmods/blob/codex/steve-command-book/docs/current/TASKS.md) shows what is active and what has been finished.
- **How we work.** [GitHub Issues](https://github.com/walt-raymond-williams/minecraftmods/issues) track individual tasks and test results. The [issue workflow](docs/current/GITHUB_ISSUE_WORKFLOW.md) and [agent guide](AGENTS.md) explain how work is picked up, verified, and handed to the family for in-game testing.
