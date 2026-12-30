# FXChat

Mod de servidor da família FX (Minecraft 1.21.1, NeoForge 21.1.x, Java 21): canais de chat, mensagens privadas e times.

## Requisitos
- Se o FXCore estiver instalado, precisa ser a **3.2.0 ou superior**. Ele não é obrigatório, mas é quem aplica mute e congelamento.

## Comandos
| Comando | Quem usa | O que faz |
|---|---|---|
| `/l`, `/g`, `/s` e canais criados | conforme o canal | Fala no canal ou, sem mensagem, passa a usar o canal |
| `/msg`, `/tell`, `/w`, `/r` | jogadores | Mensagem privada e resposta |
| `/tc <mensagem>` | jogadores | Chat do time |
| `/fxteam` (`/fxteams`) `create`, `invite`, `accept`, `leave`, `remove`, `delete`, `transfer`, `info` | jogadores | Times |
| `/fxteam change color`, `change tag`, `tagcolor` | dono do time | Aparência do time |
| `/fxteam adm list`, `info`, `delete` | staff (nível 2) | Administração de times |
| `/fxchat spy` | staff | Liga ou desliga o modo espião |
| `/fxchat reload` | staff | Recarrega canais e opções |
| `/fxchat slow`, `channel create`, `channel remove` | staff | Gerencia canais |

## Arquivos
- `config/fxcore/channels/`: canais (mesmos do FXCore)
- `config/fxcore/data/teams.json`: times (mesmo do FXCore)
- `config/fxcore/fxteam.json`: limite de membros e validade do convite

A pasta `config/fxchat/` da versão 1.x não é mais lida. A pasta `antigosrc/` e os `.jar` no repositório são da versão antiga e não entram na compilação.

## Compilar
`./gradlew build` (o `.jar` fica em `build/libs/`).

Veja também [CHANGELOG.md](CHANGELOG.md) e [PROGRESSO.md](PROGRESSO.md).
