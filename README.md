# Modern Ragnarok Kuroutils Fix

Small NeoForge patch for a startup crash encountered with **Apotheosis Modern Ragnarok Zero** on Minecraft 1.21.1.

The issue was observed in a large modpack containing **Modern Ragnarok Zero** and **Create**, among many other mods. Create was part of the environment where the crash happened, but this patch does not assume that Create is the direct cause.

## Context

Modern Ragnarok Zero embeds **Kuro Utils**.

In some heavily modded setups, Kuro Utils can crash during startup while baking RPC serializers. The crash report points to a missing registry default value:

```text
java.lang.NullPointerException: Cannot invoke "net.minecraft.core.Holder$Reference.value()" because "this.defaultValue" is null
at cn.chloeprime.commons_impl.rpc.serialization.RpcSerializers.bakeSerializersForRegistries
```

This patch was made to handle that specific crash pattern.

## What This Patch Does

The patch safely skips the defaultless registry case that would otherwise crash the game during Kuro Utils RPC serializer baking.

It does not add blocks, items, commands, configs, or gameplay features.

## Requirements

- Minecraft 1.21.1
- NeoForge
- Java 21
- Apotheosis Modern Ragnarok Zero

Kuro Utils is not listed as a separate requirement because it is embedded in Apotheosis Modern Ragnarok Zero.

## Installation

1. Download the latest jar.
2. Place it in your `mods` folder.
3. Start the game normally.

## Notes

This is a narrow compatibility patch for one crash pattern.

If your crash report does not mention `RpcSerializers.bakeSerializersForRegistries` or `defaultValue is null`, this patch may not help.

## License

This project is licensed under the GNU General Public License v3.0 only.

See the `LICENSE` file for details.
