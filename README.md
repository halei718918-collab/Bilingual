# Bilingual (双语言模组)

Minecraft 1.21.1 Fabric 模组，在游戏内同时显示两种语言的物品名称，方便中英双语学习与对照。

## 功能

- **物品双语显示** — 在快捷栏选中物品、鼠标悬停提示框、Boss 血条等处，同时显示主语言和副语言的物品名称
- **语言自由选择** — 可通过命令设置任意副语言（如 `en_us`、`zh_cn`、`ja_jp` 等），支持所有模组及原版翻译文件
- **开/关切换** — 一条命令即可启用或禁用双语显示
- **自动回退** — 若所选副语言缺少翻译文件，自动回退到兼容语言

## 命令

```
/bilingual toggle              # 开关双语显示
/bilingual language <语言代码>   # 设置副语言（如 en_us、zh_cn）
/bilingual language              # 查看当前副语言
```

## 配置

配置文件位于 `config/bilingual.json`：

```json
{
  "secondaryLanguage": "zh_cn",
  "enabled": true
}
```

## 环境要求

- Minecraft 1.21.1
- Fabric Loader >= 0.19.3
- Fabric API
- Fabric Language Kotlin
- Java >= 21

---

# Bilingual (Dual Language Mod)

A Minecraft 1.21.1 Fabric mod that displays item names in two languages simultaneously within the game, facilitating bilingual learning and comparison.

## Features

- **Bilingual Item Display** — Simultaneously display both primary and secondary language names in hotbar selection, item tooltips, and boss health bars
- **Flexible Language Selection** — Set any secondary language via commands (e.g., `en_us`, `zh_cn`, `ja_jp`), supporting all mod and vanilla translation files
- **Toggle On/Off** — Enable or disable bilingual display with a single command
- **Automatic Fallback** — If the selected secondary language lacks translation files, automatically falls back to a compatible language
- **Language Selector GUI** — Press V key to open a vanilla-like language selection interface with visual borders for primary (blue) and secondary (yellow) languages

## Commands

```
/bilingual toggle              # Toggle bilingual display
/bilingual language <language code>   # Set secondary language (e.g., en_us, zh_cn)
/bilingual language              # View current secondary language
```

## Language Selector

Press **V** key to open the language selection interface:
- **Ctrl + Click** → Select primary language (vanilla behavior)
- **Shift + Click** → Set secondary language
- **Plain Click** → No action (just plays click sound)

## Configuration

Configuration file located at `config/bilingual.json`:

```json
{
  "secondaryLanguage": "zh_cn",
  "enabled": true
}
```

## Requirements

- Minecraft 1.21.1
- Fabric Loader >= 0.19.3
- Fabric API
- Fabric Language Kotlin
- Java >= 21
