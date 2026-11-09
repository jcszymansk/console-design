# Console UI handoff (FreeNetRadio, msgsched, ntrecv)

## What's here
| Path | For | What |
|---|---|---|
| `design/*.kt` | code | Compose theme: colour tokens (dark + light, blue accent), type, shapes/dimens, shared components, preview examples |
| `DESIGN.md` | agents | The rules. Point each repo's `CLAUDE.md` / `AGENTS.md` at it |
| `design-reference/png/` | agents | One image per screen and theme, e.g. `ntrecv-message-detail-light.png` (720×1600, 2× of a 360 dp phone) |
| `design-reference/console-*.html` | agents | Same screens as plain HTML/CSS, for exact sizes (1 CSS px = 1 dp) |
| `design-reference/render.mjs` | you/agents | Regenerates the HTML and PNGs from `Console.dc.html` (the canvas source) |

## Set-up per repo
1. **Code.** Copy `design/` into the app, or better, into one shared Gradle module used by all three apps. Rename the package `com.example.design` and make the module namespace match, because `Type.kt` uses `R.font.*`.
2. **Dependencies.** Use the Compose BOM with `material3` 1.3 or newer (for `ripple()`), `material-icons-extended`, and `ui-tooling-preview`.
3. **Fonts.** Bundle them in `res/font/`. Don't use downloadable fonts, which need Play Services. Both are SIL Open Font License, so add the OFL text to the app's licences screen.
   - `archivo_regular.ttf`, `archivo_medium.ttf`, `archivo_semibold.ttf`: from Google Fonts › Archivo › Download, `static/` folder (the normal-width files)
   - `jetbrainsmono_regular.ttf`, `jetbrainsmono_medium.ttf`: from Google Fonts › JetBrains Mono, `static/`
4. **Rules.** Copy `DESIGN.md` and `design-reference/` into the repo, and add to `CLAUDE.md` / `AGENTS.md`:
   ```
   UI work: follow DESIGN.md. Use the design/ package (ConsoleTheme, Console.colors, Console.type, components);
   compare every changed screen in dark AND light with design-reference/png before calling it done.
   ```
5. **Screenshot tests.** Add Roborazzi or Paparazzi early, so the agent can render screens on the JVM and compare them with the references itself. The `@Preview`s in `Examples.kt` are ready-made first targets.

## Suggested order
1. Shared module and fonts, then wire `ConsoleTheme` into msgsched (the smallest app) and restyle it. Check the result yourself before continuing, because it sets the pattern for the other two.
2. ntrecv.
3. FreeNetRadio: migrate to Compose screen by screen with the new look from the start, rather than porting the old look first. Replacing the drawer with tabs and the dialogs with screens is part of this.

## Notes
- **Stand-in font in the PNGs.** Archivo wasn't available where these were rendered, so they use Work Sans for interface text. JetBrains Mono is real. Sizes, spacing and colours are exact. To regenerate with the real fonts on a machine with internet and Playwright: `cd design-reference && node render.mjs`
- **Unbuilt Kotlin.** The Kotlin hasn't been compiled. It targets current Compose and Material 3 APIs, but expect the first build to need small fixes.
