# Nexus

![Workflow](https://img.shields.io/github/actions/workflow/status/TavstalDev/nexus/release.yml?branch=stable&label=build&style=plastic-square)
![CodeFactor](https://www.codefactor.io/repository/github/TavstalDev/nexus/badge)
![Release](https://img.shields.io/github/v/release/TavstalDev/nexus?style=plastic-square)
![Downloads](https://img.shields.io/github/downloads/TavstalDev/nexus/total?style=plastic-square)
![Issues](https://img.shields.io/github/issues/TavstalDev/nexus?style=plastic-square)
![Code Size](https://img.shields.io/github/languages/code-size/TavstalDev/nexus)
![License](https://img.shields.io/github/license/TavstalDev/nexus)

## Description
Nexus is a Velocity plugin for managing a Minecraft server network. This repository also includes a small Paper companion module.

## Features
- Cross-server, permission-based custom chat channels
- Online staff list across the network
- Find players and send them to another server
- Maintenance mode with whitelist support
- Global alerts
- Helpop and player report system
- Custom server list MOTD / ping handling

## Commands
- `/nexus` - Show plugin information
- `/alert <message>` - Send a global announcement
- `/findplayer <player>` - Find which server a player is on (aliases: `whereis`, `where`)
- `/sendplayer <player> <server>` - Send a player to another server (alias: `moveplayer`)
- `/maintenance <add|remove|list|on|off|kickall>` - Manage maintenance mode (alias: `maintain`)
- `/stafflist` - List online staff (aliases: `sl`, `onlinestaff`, `onlinestaffs`)
- `/report <player> <reason>` - Report a player
- `/reportlist [page]` - View reports (aliases: `rl`, `reports`)
- `/helpop <message>` - Send a help request to staff
- Custom chat commands are created from `config.yml`

## Permissions
Some permissions are configurable in `config.yml`. Static permissions:
- `nexus.staff` - Marks a player as staff (used by staff tracking)
- `nexus.command.findplayer` - Use `/findplayer`
- `nexus.command.sendplayer` - Use `/sendplayer`
- `nexus.command.maintenance` - Use `/maintenance`
- `nexus.command.reportlist` - Use `/reportlist`
- `nexus.command.stafflist` - Use `/stafflist`

## Build
Requirements:
- Java 25 toolchain (Gradle toolchain is configured in the project)

Build:
```bash
./gradlew build
```

Outputs:
- `proxy/build/libs/` - Velocity plugin jar
- `papermc/build/libs/` - Paper companion jar

## Configuration
Runtime configuration files are created in the proxy plugin data folder:
- `config.yml` - Main settings
- `messages.yml` - Messages
- `maintenance.json` - Maintenance state
- `reports.json` - Stored reports

## Contributing
1. Fork the repository.
2. Create a branch for your change.
3. Commit with clear messages.
4. Open a pull request.

## License
This project is licensed under the **GNU General Public License v3.0**. See [LICENSE](LICENSE).

## Contact
Use the [GitHub issue tracker](https://github.com/TavstalDev/Nexus/issues) for bugs and feature requests.
