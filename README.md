# TNT Countdown for Fabric 1.20.1

Unofficial backport of [TNTCountdown by chromatic](https://modrinth.com/mod/tntcountdown), with contributions from awruff. See [upstream revision](https://codeberg.org/chromatic/TNTCountdown/commit/35776744412603e9b81c518548ade3565eda0c27), LICENSE and NOTICE. GPL-3.0-only.

Install Fabric API and this mod on the client, using Java 17 and Fabric Loader 0.16.0 or newer. The native screen replaces OneConfig. Ichor and Feather remain flagged as conflicts.

The timer appears above primed TNT within 64 blocks when the HUD is visible. The number is based on game ticks, so lag can affect real-time accuracy. Under Controls, assign a key to Configure TNT Countdown. Press it in a world to edit units, precision, label and RGB colors. Keep %VALUE% in the label. Click Save to write config/countdown-1201.json. The gradient covers the last 80 ticks.

Build with Java 21 and Gradle 8.14.3 targeting Java 17. Run gradle -b check.gradle clean runClient to test formatting, configuration and mixin loading before a window opens. Run gradle clean build separately to build the release. Actual graphics, occlusion and key input have not been tested in game.

This unofficial port was developed with AI assistance.
