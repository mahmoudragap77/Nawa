# Development Log

How **Nawa** was built, from the first commit to the Firestore-backed version.
It evolved from an earlier private prototype, which is why the history below starts before this repository existed.

| | |
|---|---|
| Period | 10 Oct 2026 → 23 Dec 2026 (about 10 weeks) |
| Pull requests | 30 (27 merged) |
| Commits | 60+ |
| Working style | One task per branch, reviewed through a pull request, built alone as a beginner Android developer |

---

## Phase 1: Foundations (Oct 2026)

Project setup and the first reusable UI pieces.

- First donation card for the home screen (PR #1)
- Bottom bar icon and label fixes (PR #2)
- Light and dark Material 3 color schemes, then a dedicated theme task (PRs #3, #4)

**Skills practiced:** Jetpack Compose basics, Material 3 theming, Git branches and pull requests.

## Phase 2: Projects, details and Home (Nov 2026)

The core screens of the app, built from a Figma design.

- Projects list with a reusable `ProjectCard` (PR #5)
- Funding goal card with a progress indicator (PR #6)
- Donation amount chips and the project payment card (PR #7)
- Project details screen (PR #8)
- UI refactor: previews use the theme, cleaner components (PR #9)
- Home header, category model and vector assets (PR #10)
- Project card and Home layout, category selection fix (PRs #11, #12)

**Skills practiced:** Reusable composables, previews in light and dark mode, state hoisting, RTL Arabic layouts.

## Phase 3: Donation flow and navigation (Dec 1–15, 2026)

Turning static screens into a flow.

- Donation bottom sheet with a monthly or one-time toggle and payment methods (PR #14)
- My Donations screen with summary, filters and status badges (PRs #15, #18)
- Custom bottom bar and tab navigation (PR #19)
- New color palette, light and dark (PR #20)
- `MainScaffold` refactor so each tab owns its bar, with tab transitions disabled (PR #21)
- Category filtering and the first `ProjectsViewModel` (PR #22)
- About screen and its navigation (PR #23)

**Skills practiced:** `ViewModel` with `StateFlow`, Route / Screen separation, Repository pattern with a fake data source, Navigation 3 (`NavKey`, `NavDisplay`).

## Phase 4: Architecture and backend (Dec 16–23, 2026)

Moving from a UI prototype toward a maintainable app.

- Contact options dialog and a spring press-scale animation on buttons (PR #24)
- Donate tab removed from the bottom bar to keep v1 focused (PR #26)
- Receipt workflow: Photo Picker, uploading and sent states, and a clipboard helper (PR #27)
- Hilt dependency injection, assisted injection for ViewModels with navigation arguments, and the Android 12+ splash screen API (PR #28)
- Cloud Firestore: live project reads through a `callbackFlow` snapshot listener, a DTO with a mapper, a repository behind an interface, and a details `ViewModel` (PR #29)
- Featured project on Home loaded from Firestore with a stable choice across live updates (PR #30)
- Also in this phase: notifications screen, shared loading / empty / error views with retry, and back-stack handling that keeps tab state alive

**Skills practiced:** Dependency injection, Flow and coroutines, Firebase integration, error handling, state modeling.

---

## Engineering decisions worth noting

- **Route / Screen split.** A `Route` composable owns the `ViewModel` and side effects; the `Screen` is stateless and previewable.
- **Repository interfaces.** ViewModels depend on interfaces, so swapping a fake data source for Firestore changed no UI code.
- **Derive, don't store.** Totals, counts, filtered lists and the "today" notification group are computed from the source list.
- **Stable random choice.** The featured project id is remembered, so live Firestore updates change its data but never swap the card.
- **Security first.** Firestore rules allow public reads and no client writes; `google-services.json` is never committed.

## Problems solved along the way

- **Tabs reloading on every switch.** Clearing the back stack destroyed ViewModels. Moving the selected tab to the top of the stack keeps them alive.
- **Back button loop between tabs.** An extra `BackHandler` fought with the default pop. Handling back inside `NavDisplay` fixed it.
- **Crash on a failed Flow.** A collector without `.catch` crashed the app when Firestore returned an error. Every collector now handles errors.
- **Blurry logo.** A 44 px bitmap was scaled up. It was replaced by a vector asset.
- **One interaction source shared by two buttons.** Each button now owns its own `MutableInteractionSource`.

## Next

- Domain layer with use cases
- Unit tests for use cases and ViewModels, plus CI
- Donations in Firestore with anonymous authentication and a mock payment gateway
- Push notifications with Firebase Cloud Messaging
