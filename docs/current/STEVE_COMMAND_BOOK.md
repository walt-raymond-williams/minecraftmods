# Steve Command Book

Find the book in the Creative inventory under Tools & Utilities, or search for **Steve Command Book**. Hold it and use it to open the buttons. The selected activity and combat setting are dimmed.

- **Follow** brings Steve back to the player who spawned him. A new world starts in Follow and Aggressive.
- **Stay** stops Steve from walking, chasing, or working. In Aggressive, he can still defend himself against a hostile mob within sword reach.
- **Mining** tells Steve to periodically swing a pickaxe at nearby exposed stone, granite, diorite, andesite, or any vanilla ore. This includes deepslate ores, Nether gold and quartz ore, and ancient debris.
- **Digging** uses a shovel on exposed dirt, grass blocks, podzol, mycelium, sand, red sand, gravel, clay, mud, snow blocks, soul sand, or soul soil.
- **Passive** drops the current combat target. **Aggressive** lets Steve fight hostile mobs. He can chase them while following, or defend himself within sword reach in the other activities. He finishes each block before defending himself.

The book sets the activity and combat for every Steve in the save. New and returning Steves pick up the saved settings. Mining and digging work in both Passive and Aggressive. They break real blocks, including blocks you place of the listed types. Steve works within three blocks of eye reach, avoids breaking blocks under living entities, leaves normal item drops, and respects the mob griefing game rule.

## Local test

1. Run `.\gradlew.bat build` and `.\gradlew.bat runClient`. Use a local Creative test world.
2. Take the book and spawn two Steves. Walk away and check that both follow. Select **Stay**, walk away again, then select **Follow** to call them back.
3. Put exposed ore and sand or gravel within two blocks of Steve on a test patch. Select **Mining** and check the pickaxe and ore drops, then select **Digging** and check the shovel and block drops. Try both activities in **Passive** and **Aggressive**. Switch to **Stay** or **Follow** to stop the work.
4. Spawn a hostile mob in the test area. Check that Steve ignores it in Passive. In Aggressive, check that he still mines or digs and can defend himself between blocks if the mob comes within sword reach.
5. Save and reopen the world. Check that the book shows the saved activity and combat settings.
