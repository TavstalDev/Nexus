# Changelog

All notable changes to this project are documented in this file.

## [1.1.1] - 2026-12-23

### Added
- Startup update check against the GitHub Releases API, logging a warning when a newer version of the plugin is available.
- `VersionUtils` for parsing and comparing version strings.

## [1.1.0] - 2026-12-23

### Added
- Service-based architecture for the proxy plugin: `CommandService`, `ConfigService`, `FileService`, `StaffService`, `CustomChatService`, `PlayerReportService`, `NexusLogger`, and LuckPerms/fallback prefix services.
- Adventure-based text parsing, serialization, and rich message utilities (`AdventureUtils`, `MessageUtils`, `LoggerUtils`).
- Asynchronous handling of custom chat events with toggled chat channel resolution from configuration.
- Paper plugin lifecycle logging; Paper companion module now targets Java 8 and the Spigot API.
- Dependabot configuration and revised GitHub Actions workflows.
- Javadoc for public APIs and expanded README permissions documentation.

### Changed
- Restructured proxy settings and messages into grouped configuration classes.
- Maintenance state is now stored in `maintenance.yml` instead of `maintenance.json`.
- Updated proxy configuration defaults and removed the `lobbyServers` setting.
- bStats is now provided via a Maven dependency instead of a bundled `Metrics` class.
- Migrated commands and event listeners to the new service APIs.
- Moved modules to the `com.github.TavstalDev.nexus` package namespace.
- Configured shared Gradle settings for subprojects and updated the Gradle wrapper to 9.8.2.

### Removed
- `/hub` (`/lobby`) command, `FavIconManager`, and `LobbyServerManager`.
- Bundled Guava dependency and proxy plugin channel registration.

### Fixed
- Proxy ping player count now uses the proxy's player count when no spoofer target servers are configured.

## [1.0.3] - 2025-12-03

### Fixed
- Corrected player count retrieval in proxy ping responses.

## [1.0.2] - 2025-10-28

### Added
- LuckPerms prefix and suffix integration for chat formatting, with a fallback when LuckPerms is not available.
- Vanish status handling support.
- Plugin usage metrics.

### Changed
- Updated command and player report messages.

## [1.0.1] - 2025-10-23

### Added
- Configurable report bypass permission (`nexus.report.bypass`) to prevent specific players from being reported.

### Changed
- Improved player report handling and report storage.

### Fixed
- Corrected the plugin release artifact path in the GitHub Actions workflow.

## [1.0.0] - 2025-10-21

### Added
- Initial release of Nexus for Velocity.
- Cross-server custom chat channels with permission support.
- Online staff list across the network.
- Player lookup and send commands (`/findplayer`, `/sendplayer`).
- Maintenance mode with whitelist management.
- Global alert announcements.
- Helpop and player report system.
- Custom server list MOTD and ping handling.
- Hub/lobby command support.
- Configuration and message files for plugin customization.

[1.1.1]: https://github.com/TavstalDev/nexus/releases/tag/v1.1.1
[1.1.0]: https://github.com/TavstalDev/nexus/releases/tag/v1.1.0
[1.0.3]: https://github.com/TavstalDev/nexus/releases/tag/v1.0.3
[1.0.2]: https://github.com/TavstalDev/nexus/releases/tag/v1.0.2
[1.0.1]: https://github.com/TavstalDev/nexus/releases/tag/v1.0.1
[1.0.0]: https://github.com/TavstalDev/nexus/releases/tag/v1.0.0
