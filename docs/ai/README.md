# Compixel AI Assets

本目录统一管理 `Compixel` 项目的大模型提示词模板，配合仓库内 `.trae/skills` 使用。

## 文件说明

- `project-system-prompt.md`：项目总提示词，适合日常默认协作
- `compixel-core-prompt.md`：面向 `compixelCore` 的核心实现提示词
- `shared-ui-prompt.md`：面向 `shared` 模块的 Compose UI 与宿主桥接提示词
- `render-skia-prompt.md`：面向 `Skia/Skiko` 渲染后端设计与高性能 2D 渲染实现的提示词
- `code-review-prompt.md`：面向 review、验收和回归检查的提示词

## 使用建议

- 需求不明确、跨多个模块时，先使用项目总提示词
- 只改核心能力时，优先使用 `compixel-core-prompt.md`
- 只改 Compose UI、HUD、宿主桥接时，优先使用 `shared-ui-prompt.md`
- 只改渲染后端、图集、绘制命令消费或 `Skia/Skiko` 集成时，优先使用 `render-skia-prompt.md`
- 用户要求 review 时，优先使用 `code-review-prompt.md`

## 统一规则

- 默认使用中文输出，除非用户明确要求英文
- 实现一个功能后，优先补单元测试验证结果
- 如果怀疑 API 已变化、已废弃或版本行为不确定，先联网查询最新文档
- 讨论性能时，优先区分核心循环、状态管理、渲染提交和宿主 UI 开销
