
# SetLens

**Review your lifts. Refine your technique.**

SetLens is a native Android application designed to help lifters analyze their training videos, identify technical weaknesses, and improve their lifting technique.

The goal is to turn ordinary workout recordings into a practical tool for structured technique analysis, allowing users to review specific moments, add timestamped observations, and track their progress over time.

## Project Status

**In active development · Pre-MVP**

SetLens is being developed with a product-oriented approach, prioritizing a focused, usable first release before expanding its capabilities.

## Current UI Preview

<p align="center">
  <img src="Project/screenshots/002-Home-Layout-record-mode.png" alt="SetLens Home screen in recording mode" width="320">
</p>

<p align="center"><em>Home screen showing recording mode.</em></p>

### Recording

The Recording destination presents Idle, Countdown, and Recording appearances from supplied UI data. Tapping the timer chip expands a compact inline panel above the fixed capture controls. Only the switch toggles the countdown; its label and surrounding row are not clickable. The slim slider and −/+ buttons select 1–60 seconds. Switching off shows **Sin cuenta atrás**, disables the duration controls, and retains the last selection for re-enabling. The countdown-settings gear remains independent.

These are presentation controls, not a functional recording flow. There is no running countdown, elapsed-time ticker, camera capture, file creation, or persisted preference. Session behavior belongs to STL-9.

<table>
  <tr><th>Idle</th><th>Countdown (supplied state)</th></tr>
  <tr>
    <td align="center"><img src="Project/screenshots/003-Recording-Idle.png" alt="Recording Idle appearance with a supplied five-second selection" width="320"></td>
    <td align="center"><img src="Project/screenshots/003-Recording-Countdown.png" alt="Supplied countdown numeral 3 with Cancel and Record now controls" width="320"></td>
  </tr>
  <tr><th>Recording (supplied state)</th><th>Countdown selector</th></tr>
  <tr>
    <td align="center"><img src="Project/screenshots/003-Recording-Active.png" alt="Supplied Recording appearance with static elapsed time 00:12 and Stop control" width="320"></td>
    <td align="center"><img src="Project/screenshots/003-Recording-Selector.png" alt="Expanded inline countdown panel with switch, one-second adjustment buttons, and wide slider" width="320"></td>
  </tr>
</table>

Captured on an Android 16 emulator through the Home → Recording destination. Idle and selector images show actual interaction with the local sample selection (adjusted to 5 seconds). Countdown 3 and elapsed 00:12 use temporary supplied-state fixtures, removed afterward. The normal entry stays Idle with a 3-second sample selection; the images do not demonstrate automatic phase transitions. Placeholder attribution: [image credits](Project/docs/IMAGE_CREDITS.md).

Architecture context: [Architecture Decision Records](Project/docs/ADRs.md). This visual completion does not introduce a new architectural decision.

## Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose
- **Platform:** Android
- **Dependency injection:** Koin 4.1

Additional technologies and architectural details will be included as development progresses.

## Development Plan

1. **Foundation** — Establish the initial application structure and core functionality.
2. **MVP** — Deliver a focused, usable experience built around video-based technique analysis.
3. **Release** — Publish the first version on Google Play.
4. **Validation** — Gather real user feedback and evaluate the product's usefulness.
5. **Iteration** — Address issues and improve the experience based on feedback.
6. **Expansion** — Introduce additional capabilities guided by validated user needs.
