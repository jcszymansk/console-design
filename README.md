# console-design

The Console UI design system for Jetpack Compose: theme, colours, type, shapes, dimensions and
components, shared by FreeNetRadio, msgsched and ntrecv.

Apps use it as a git submodule pulled into their Gradle build with `includeBuild`, and depend on
the `design` module. `DESIGN.md` holds the rules screens must follow, and `design-reference/`
the reference renders to compare screens against, in dark and light.

## Licence

The code is under the Zero-Clause BSD licence (`LICENSE`), which asks for no attribution.

The bundled fonts are not: Archivo and JetBrains Mono are under the SIL Open Font License 1.1
(`fonts/OFL-Archivo.txt`, `fonts/OFL-JetBrainsMono.txt`). An app that ships them must list both
on its licences screen.
