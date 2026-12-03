# Changelog

Changes introduced by this revival port. The original project's own history lives in the original repository ([RoyCurtis/Ankkuri](https://github.com/RoyCurtis/Ankkuri)) and in this fork's git history.

## [0.0.2-lakuna.2] — 2026-12-03

Unofficial port of [RoyCurtis/Ankkuri](https://github.com/RoyCurtis/Ankkuri) to Paper 1.21.1 / Java 21. License: MIT (unchanged from the original).

### Port changes
- Paper API 1.21.1 / Java 21 port; legacy material names modernised; getWoodType -> getBoatType with the new wood types covered.
- Chest boats are covered as well as regular boats.
- 0.0.2-lakuna.2: ice detection unified through isIcyBlock() so BLUE_ICE and FROSTED_ICE behave consistently; the chest-boat auto-break behaviour is documented in config.yml and the README.

### Verification
- Built successfully and verified running on a Paper 1.21.1 test server (survival2).
