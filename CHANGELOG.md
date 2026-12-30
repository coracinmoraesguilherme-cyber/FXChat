# Registro de modificações

## 2.0.0 (2026-12-29)
- Chat e times movidos do FXCore para este mod; substituem o código da 1.0.0.
- Canais e times continuam nos mesmos arquivos em `config/fxcore/`.
- `/fxs spy` passou a ser `/fxchat spy` (quem usava precisa ativar de novo).
- Novo `/fxchat reload`.
- Limite de membros e validade do convite agora ficam em `config/fxcore/fxteam.json` (importados do `core.json` na primeira execução).
- Mensagens personalizáveis da 1.0.0 (`config/fxchat/`) não existem mais; os textos são os do FXCore.
- Marcado como incompatível com FXCore anterior à 3.2.0.
- Projeto movido para a raiz do repositório; `gradlew` executável; NeoForge 21.1.249.
