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
