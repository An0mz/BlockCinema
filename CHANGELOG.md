# Changelog

All notable changes to Block Cinema. The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and versions follow [Semantic Versioning](https://semver.org/).

## [0.3.0] - 2026-12-04

### Added

- **Flat TV**: a thin panel that hangs on a wall, lies on a floor or sticks to a ceiling. Flat TVs side by side join
  into big screens like TVs do, but don't join with the other kinds. Crafted from black stained glass panes,
  redstone and iron ingots (makes 2).
- **Mute all TVs**: a button in the TV menu, a key (unbound at first, see Controls) and the `muteAll` player
  setting.
- A **CC** button in the TV menu turns YouTube captions on or off.

### Changed

- A TV you mute stays muted when it plays again, also after rejoining or restarting the game.
- Clients and servers must both update, because of the new block.

### Fixed

- YouTube captions turned off no longer show up when YouTube loads them late.

## [0.2.0] - 2026-11-12

### Added

- **Twitch past videos and clips**: paste a `twitch.tv/videos/...` or clip link. Past videos seek, resume and stay
  in step; clips play in Twitch's clip player, which is heard at its own volume or not at all and can't be paused.
- **Favorites and history**: the star in the TV menu lists your favorites and the last videos you played, to play
  or queue them again. YouTube videos show their name there.
- **Screen glow**: TVs give off light while something is on (`screenGlow` in the server settings).
- **Directional sound**, as a player setting (`directionalSound`, off by default): video links and Jellyfin are
  heard from the side the TV is on.
- **Your own video files**: videos in the `blockcinema-videos` folder of the game folder play from Video link >
  My video files. Only the file's name is shared: players who have a file of that name watch along in step, others
  see who is playing what. Server owners can turn it off with `enableLocalFiles`.
- **Keep playing out of sight**, as a player setting (`keepPlayingOutOfSight`, off by default): TVs keep playing
  when you look away or walk far from them, as long as their area is loaded. YouTube TVs still pause out of sight.
- Links to AVI, WMV, FLV and MPEG files are refused with a message saying what plays instead, and a video in a
  format that can't be played says so on the TV.

### Changed

- The volume you set on a TV is remembered: TVs start at it the next time they play, also after restarting the game
  (`startVolume` follows it). Muting isn't remembered.
- Clients and servers must both update: TVs have a new "lit" state and Twitch links a new form.
- Screens made of many TVs spread their layout checks over several ticks instead of all running on the same one.

### Fixed

- The Jellyfin login, watch positions and agreements are saved through a temporary file, so a crash while saving can't
  leave them damaged.
- Failing to tell Jellyfin that a video started or stopped is now logged instead of being ignored.
- A YouTube or Twitch link pasted into Video link no longer fails with "Can't play this video": it plays in that
  service's own player.

## [0.1.1] - 2026-11-01

### Fixed

- Live YouTube streams and live `.m3u8` links no longer jump back to the start of the stream. They now play what is
  on now, for everyone, and show the Live badge instead of a time bar that didn't work.
- Videos no longer drift out of step on a lagging server: the shared time now runs in real time, not on server ticks.
- A video slow to load (long ones especially) no longer jumps again and again while it is still loading.
- Very long Jellyfin videos and `.m3u8` links no longer fill up the browser's memory, and recover from passing network
  and decoder errors.
- Pausing shows the same picture for everyone, and after a pause, a jump or looking away, TVs get back in step sooner.

### Changed

- Small differences between players are now played away by playing slightly faster or slower for a few seconds,
  without a jump. Clients and servers must both update: this version adds a network message.

## [0.1.0] - 2026-10-23

First release, for Minecraft 1.21.1 with NeoForge.

### Added

- **TV** block. TVs facing the same way in a filled rectangle (up to 16×9) join into one screen; the picture is
  16:9, or 9:16 on screens taller than wide.
- TVs on walls, floors and ceilings, with a button to turn the picture a quarter turn.
- **Diagonal TV**: a thin screen across the block at 45°, joining into screens in `\` and `/` lines.
- **TV Remote**: link it to a TV, then open the TV's menu from up to 48 blocks away.
- **YouTube** videos, playlists and Shorts, in YouTube's official embedded player (privacy-enhanced mode),
  after a one-time agreement to YouTube's terms. Channel links with an ID play the channel's Shorts or videos.
- **Twitch** channels, in Twitch's official embedded player.
- **Jellyfin**: log in to your own server with Quick Connect, browse your libraries, pick audio and subtitles,
  and resume where you left off. Other players on the same server watch along with their own login.
- **Video links**: `https://` video files and `.m3u8` streams.
- Multiplayer sync: everyone near a TV sees the same moment; pausing, jumping and turning off are shared.
- **Queue**: line up videos to play one after another; previous and next buttons.
- **Fullscreen** with a control bar, and a vertical 9:16 view for Shorts.
- **Watch in the world**: lock your view onto a TV with the HUD hidden.
- **Redstone**: a signal pauses a screen for everyone.
- Messages on the TV when a video can't play, and why.
- Sound that fades with distance; each TV has its own volume for each player.
- Sharp 1080p picture on big screens and fullscreen.
- Player settings: turn videos off, only play the TV you look at, most TVs at once, picture quality, starting
  volume, YouTube captions, and which services the TV menu shows.
- Server settings: which services are allowed, which sites video links may come from, and who can control TVs.
- Update check: the mods list says when a new version is out.
- Block Cinema creative tab, English and French.
