# Radio Demon Powers — Minecraft Forge Mod

Radio Demon Powers is a Minecraft Java Edition Forge mod that adds a single magic weapon, the Radio Microphone Staff, an item with a hand-drawn red and green demonic microphone texture that carries nine demonic abilities. You cycle through the ability list by sneaking and right-clicking, and the currently selected ability is shown on the action bar and in the item tooltip; a plain right-click casts the selected ability. The staff has a built-in cooldown after every cast, and the abilities include projectile attacks, area pulses, teleportation, temporary summoned minions, and self-buffs, all with their own particle effects. The mod requires no other mods and works on both single-player worlds and Forge servers.

## Install

1. Install Minecraft Forge for Minecraft 1.21.11 (the mod is built against Forge 61.2.5 or newer).
2. Find the compiled mod file, `demonicstaff-1.0.0.jar`.
3. Place the `.jar` file into your Minecraft `mods` folder:
   - Windows: `%appdata%\.minecraft\mods`
   - Linux: `~/.minecraft/mods`
   - macOS: `~/Library/Application Support/minecraft/mods`
4. Launch Minecraft with the Forge profile selected.
5. On a server, place the same `.jar` in the server's `mods` folder and restart the server; the mod must be installed on both client and server.

## Use

1. Give yourself the staff with `/give @s demonicstaff:radio_microphone_staff` or find it in your creative inventory.
2. Hold the staff and sneak + right-click to cycle to the next ability. The selected ability name appears on the action bar, and the item tooltip always shows the current ability.
3. Release sneak and right-click to cast the selected ability. Each cast triggers a short 1-second cooldown on the staff.
4. The nine abilities, as implemented:
   - **Green Fireball** — shoots a small fireball projectile toward where you are looking.
   - **Shadow Teleport** — teleports you roughly 12 blocks forward in your look direction with a burst of portal particles.
   - **Radio Static** — a 5-block area pulse that damages nearby living entities with squid ink particles.
   - **Soul Chains** — an 8-block area pulse that damages nearby living entities with soul particle effects.
   - **Shadow Minions** — summons three temporary zombie minions next to you with soul fire particles.
   - **Tentacle Surge** — a 6-block area pulse that damages nearby entities with a crit particle burst.
   - **Shadow Barrier** — grants Resistance III and Glowing for 8 seconds with dragon breath particles.
   - **Demon Transformation** — grants Strength III, Speed II, and Fire Resistance for 15 seconds with flame particles.
   - **Soul Deal** — costs you a small amount of magic damage, then heals you and grants Luck II for 20 seconds with witch particles.
5. Cycle back through the list by continuing to sneak + right-click until you return to the first ability.

The mod is MIT licensed. It does not alter world generation or vanilla behavior beyond the added item, so it can be safely added to or removed from existing worlds (remove the staff item from inventories before removing the mod).

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/ddb849d6-ac7e-4829-bff6-eb6554f184cf?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=ddb849d6-ac7e-4829-bff6-eb6554f184cf
