# Steve Command Book

Find the book in the Creative inventory under Tools & Utilities, or search for **Steve Command Book**. Hold it and use it to open the buttons. The selected activity and combat setting are dimmed.

- **Follow** brings Steve back to the player who spawned him. A new world starts in Follow and Aggressive.
- **Stay** stops Steve from walking, chasing, or working. In Aggressive, he can still defend himself against a hostile mob within sword reach.
- **Mining** tells Steve to periodically swing a pickaxe at nearby exposed stone, granite, diorite, andesite, or any vanilla ore. This includes deepslate ores, Nether gold and quartz ore, and ancient debris.
- **Digging** does the same with a shovel for dirt, grass blocks, or coarse dirt.
- **Passive** drops the current combat target. **Aggressive** lets Steve fight hostile mobs and return to his current activity afterward.

The book sets the activity and combat for every Steve in the save. New and returning Steves pick up the saved settings. Mining and digging break real blocks, including blocks you place of the listed types. Steve works within three blocks of eye reach, avoids breaking blocks under living entities, leaves normal item drops, and respects the mob griefing game rule.

## Local test

1. Run `.\gradlew.bat build` and `.\gradlew.bat runClient`. Use a local Creative test world.
2. Take the book and spawn two Steves. Walk away and check that both follow. Select **Stay**, walk away again, then select **Follow** to call them back.
3. Put an exposed ore block and dirt within two blocks of Steve on a test patch. Select **Passive** and then **Mining**. Check that Steve uses his pickaxe, mines the ore, and leaves dirt alone. Try a regular ore, a deepslate ore, and a Nether ore. Select **Digging** and look for the shovel and dirt drops. Switch to **Stay** or **Follow** to stop the work.
4. Spawn a hostile mob in the test area. Check that Steve ignores it in Passive and fights it in Aggressive. In a work mode, watch him return to work when the fight ends.
5. Save and reopen the world. Check that the book shows the saved activity and combat settings.
