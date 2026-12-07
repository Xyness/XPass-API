<p align="center">
  <img src="https://celestis.dev/banners/xpass.png" alt="XPass">
</p>

<p align="center">
  <b>A season pass, set up from your browser: missions, tiers and two reward tracks,<br>with progress that adds up across a network and nothing lost when a season ends.</b>
</p>

<p align="center">
  <a href="https://celestis.dev/plugins/xpass"><img src="https://img.shields.io/badge/version-1.0-d9a441?style=flat-square&labelColor=24292f" alt="Version 1.0"></a>
  <a href="https://jitpack.io/#Xyness/XPass-API"><img src="https://img.shields.io/badge/API-1.0.0-57606a?style=flat-square&labelColor=24292f" alt="API 1.0.0"></a>
  <img src="https://img.shields.io/badge/Paper-1.21.1%2B-57606a?style=flat-square&labelColor=24292f" alt="Paper 1.21.1+">
  <img src="https://img.shields.io/badge/Folia-supported-57606a?style=flat-square&labelColor=24292f" alt="Folia supported">
  <img src="https://img.shields.io/badge/Java-21%2B-57606a?style=flat-square&labelColor=24292f" alt="Java 21+">
  <a href="https://github.com/Xyness/XCore"><img src="https://img.shields.io/badge/requires-XCore%202.3-4fb3a0?style=flat-square&labelColor=24292f" alt="Requires XCore 2.3"></a>
</p>

<p align="center">
  <a href="https://celestis.dev/plugins/xpass"><b>XPass on celestis.dev</b></a>&nbsp;&nbsp;&middot;&nbsp;
  <a href="https://celestis.dev/plugins/xpass/wiki/getting-started">Documentation</a>&nbsp;&nbsp;&middot;&nbsp;
  <a href="#add-it-to-your-build">The API</a>&nbsp;&nbsp;&middot;&nbsp;
  <a href="https://discord.com/invite/6sRTGprM95">Discord</a>
</p>

<br>

A season pass gives players a reason to come back every day: a few daily missions, harder weekly ones, long goals for the whole season, and something to claim at every tier. What goes wrong is always the same. A placed block broken again, or a mob farm, finishes a mission in a minute. Nobody can finish the season, or everybody finishes it in a week. A premium pass bought on day twenty pays nothing for the tiers already behind. Rewards nobody claimed vanish with the season. Progress is overwritten when a player moves to another server.

XPass is built around those. Placed blocks, spawner mobs, players away from the keyboard and fishing on autopilot do not count. Before a season starts, a balance check tells you on which day a casual, a regular and a dedicated player reach the last tier. The premium pass pays back every tier already reached. What nobody claimed is handed over when the season ends. On a network, what players earn on every server adds up.

This repository holds the plugin's changelog and its public API. The plugin itself is on [celestis.dev](https://celestis.dev/plugins/xpass).

<br>

## What it does

| | |
|---|---|
| **Seasons** | One file per season in `plugins/XPass/seasons/`, edited by hand or from the dashboard: start, end, tiers, XP per tier, the premium price. A scheduled season starts on its own, and between two seasons the menu counts down to the next |
| **Missions** | Daily, weekly and season missions, drawn the same on every server. 22 kinds: break, place, kill, kill players, fish, craft, smelt, brew, enchant, eat, breed, tame, shear, harvest, trade, travel (walking, swimming, boat, riding, elytra), play time, experience, levels, damage, advancements, and custom ones any plugin or command moves on |
| **Rewards** | A free track and a premium track on every tier: items (captured from your hand, with their name, enchantments and data from any plugin), money in any XCore currency or Vault's, experience levels, console commands |
| **Premium** | Given by permission, by a console command from your web store, bought in game when the season has a price, or by a ticket players can trade. Bought late, it pays every tier already reached |
| **Fair play** | Blocks placed by players, falling sand, mobs from spawners, the same victim killed again and again or killed from the same address, players away from the keyboard, fishing without moving the camera: none of it counts |
| **Balance** | `/xpass check` and its dashboard page: on which day each kind of player finishes the season, with and without premium, and how much money the season puts into your economy |
| **Dashboard** | Seasons, rewards in a grid with the real item icons, missions, every player and their progress, the balance check, the history of what happened to each pass, and every version of each season with a button to bring one back. All in XCore's dashboard |
| **Players** | Menus in the family's style, Bedrock forms through Floodgate, placeholders for scoreboards and holograms, a leaderboard, announcements in game and on Discord |

It ships with a season of 50 tiers and 75 missions, in English and French, balanced so that a regular player finishes it on day 28 of 30.

<br>

## Nothing lost

- Progress is saved as what was earned, added to what the database holds, never as a total that overwrites it: a player who earns XP on two servers in the same minute keeps both.
- A reward is claimed once. The claim is a row the database refuses twice, whichever server asks.
- The premium pass counts from the first day: every tier already reached pays its premium rewards.
- When a season ends, every reward reached and not claimed is handed over, to offline players at their next login. A handover cut short by a restart carries on where it stopped.
- A save that fails is tried again. Nothing earned is dropped.

<br>

## Add it to your build

The API lets another plugin read where players stand in the season and feed the pass: a vote that counts as a mission, a quest plugin that gives pass XP, a store that hands out the premium pass.

```gradle
repositories {
    maven { url 'https://jitpack.io' }
}

dependencies {
    compileOnly 'com.github.Xyness:XPass-API:1.0.0'
}
```

<details>
<summary>Maven</summary>

<br>

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependencies>
    <dependency>
        <groupId>com.github.Xyness</groupId>
        <artifactId>XPass-API</artifactId>
        <version>1.0.0</version>
        <scope>provided</scope>
    </dependency>
</dependencies>
```

</details>

> [!IMPORTANT]
> `compileOnly` only, never shaded. The classes come from XPass at runtime. Shading them gives you a different class with the same name, and a listener registered on it never fires.

XPass is a Paper plugin, so your plugin declares it to see those classes. In a `paper-plugin.yml`, under `dependencies.server`, with `join-classpath: true`:

```yaml
dependencies:
  server:
    XPass:
      load: BEFORE
      required: false
      join-classpath: true
```

In a `plugin.yml`, `depend: [XPass]` does the same. An XCore addon needs no declaration.

<br>

## Read where a player stands

```java
if (XPassProvider.isRegistered()) {
    XPassAPI pass = XPassProvider.get();
    pass.progress(player.getUniqueId()).thenAccept(progress -> progress.ifPresent(p ->
        player.sendMessage("Tier " + p.tier() + ", " + p.xp() + " XP" + (p.premium() ? ", premium" : ""))));
}
```

| Method | Returns |
|---|---|
| `currentSeason()` | The season running now: id, name, start, end, number of tiers. Empty between two seasons |
| `progress(uuid)` | Where a player stands in it: XP, tier, premium. From memory for a player online on this server, from the database otherwise |
| `progress(player, name, amount)` | Moves on the custom missions the player has running that count `name` |
| `giveXp(uuid, xp, reason)` | Pass XP outside of any mission, logged with the reason |
| `setPremium(uuid, premium)` | Gives or takes back the premium pass of the season running |

The futures complete off the server threads.

<br>

## Custom missions

A mission of type `custom` names what it counts in its `targets`:

```yaml
missions:
  daily:
    pool:
      vote:
        type: custom
        targets: [vote]
        amount: 1
        xp: 150
```

Then your plugin moves it on, from any thread:

```java
XPassProvider.get().progress(player, "vote", 1);
```

A command does the same, for plugins that only run commands: `/xpass progress <player> vote`. Nothing moves for a player away from the keyboard, in a world the mission leaves out, or between two seasons.

<br>

## Listen to the pass

```java
@EventHandler
public void onTier(PassTierUpEvent event) {
    discord.send(event.getPlayerName() + " reached tier " + event.getTier());
}
```

| Event | When |
|---|---|
| `PassMissionCompleteEvent` | A player finished a mission: its id and the XP it gave |
| `PassTierUpEvent` | A player reached a new tier: the one before and the new one |
| `PassPremiumEvent` | A player was given or lost the premium pass, and how: permission, command, purchase, ticket, dashboard or API |

They are fired asynchronously, off the server threads. The player may have left by then, so they carry their UUID and name.

<br>

## Requirements

- Java 21+
- Paper 1.21.1+ or Folia
- XPass 1.0 and XCore 2.3 installed at runtime

## License

The API is free to use in any plugin, commercial ones included.

<p align="center">
  <sub>XPass is part of the XCore family, with <a href="https://celestis.dev/plugins/xbans">XBans</a>, <a href="https://celestis.dev/plugins/xlogin">XLogin</a>, <a href="https://celestis.dev/plugins/xauctionhouse">XAuctionHouse</a>, <a href="https://celestis.dev/plugins/xantilag">XAntiLag</a> and <a href="https://celestis.dev/plugins/xshop">XShop</a>, all built on <a href="https://github.com/Xyness/XCore">XCore</a>. Made by <a href="https://github.com/Xyness">Xyness</a>.</sub>
</p>
