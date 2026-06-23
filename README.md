# ARgorithm — Learning Suite Documentation

Welcome to the **ARgorithm** project documentation. ARgorithm is a native Kotlin Android application designed to visualize complex engineering algorithms in Augmented Reality using ARCore, Sceneview (Google Filament), with a Node.js Express & MongoDB Atlas backend.

This document serves as the consolidated repository wiki, merging the folder structure layouts, master AI copiloting prompts, batch screen analysis, full implementation roadmap, and quick guides.

---

## 📂 Table of Contents
1. [App Folder Structure Reference](#-1-app-folder-structure-reference)
2. [GitHub Copilot Master Prompt](#-2-github-copilot-master-prompt)
3. [Batch-wise Screen Analysis](#-3-batch-wise-screen-analysis)
4. [Full Screen Implementation Roadmap](#-4-full-screen-implementation-roadmap)
5. [Quick Reference & Module Organization Guide](#-5-quick-reference--module-organization-guide)

---

## 📁 1. App Folder Structure Reference

### Overview
This section outlines the organization of the 70+ UI screens into a coherent Android app module structure using the MVVM + Clean Architecture pattern.

```
app/src/main/java/com/idianfuture/argorithm/
├── MainActivity.kt
├── di/                          # Dependency Injection (Hilt modules)
├── data/                        # Data Layer
│   ├── models/
│   ├── remote/
│   ├── local/
│   └── repository/
├── domain/                      # Domain Layer
│   ├── models/
│   ├── repository/
│   └── usecase/
├── presentation/                # Presentation Layer
│   ├── theme/
│   │   ├── Color.kt
│   │   ├── Type.kt
│   │   └── Theme.kt
│   ├── common/                  # Shared UI components
│   │   ├── ui/
│   │   ├── navigation/
│   │   └── utils/
│   ├── auth/                    # 🔐 Auth & Onboarding Module
│   │   ├── splash/
│   │   ├── login/
│   │   ├── registration/
│   │   └── onboarding/
│   ├── dashboard/               # 📊 Dashboard/Home Module
│   │   ├── home/
│   │   └── welcome/
│   ├── algorithms/              # 🧮 Algorithm Selection Module
│   │   ├── selection/
│   │   └── details/
│   ├── visualizer/              # 🎨 AR Visualizer Module
│   │   ├── quick_sort/
│   │   ├── comparisons/
│   │   ├── code_tracer/
│   │   ├── sandbox/
│   │   └── formula_overlay/
│   ├── quiz/                    # ❓ Quiz/Arena Module
│   │   ├── arena/
│   │   ├── results/
│   │   └── feedback/
│   ├── leaderboard/             # 🏆 Leaderboard Module
│   │   ├── rankings/
│   │   └── filters/
│   ├── profile/                 # 👤 User Profile Module
│   │   ├── setup/
│   │   ├── domains/
│   │   └── stats/
│   └── session/                 # 👤 Exit & Farewell Module
│       ├── farewell/
│       └── summary/
```

---

## 🤖 2. GitHub Copilot Master Prompt

### Session Opener (For AI Copilot Chats)
```
You are a senior Android + backend engineer working on a project
called ARgorithm — a native Kotlin Android app that visualizes
engineering algorithms in Augmented Reality using ARCore and Sceneview.

PROJECT FACTS:
- Android Studio project already exists — do NOT recreate it
- Root folder: argorithm
- Package: com.idianfuture.argorithm
- Language: Kotlin
- Build system: Kotlin DSL (build.gradle.kts)
- Architecture: MVVM + Repository + Clean Architecture
- AR engine: ARCore + Sceneview
- HTTP client: Retrofit2 + OkHttp
- Local DB: Room Database
- DI: Hilt
- Async: Kotlin Coroutines + StateFlow/LiveData
- Backend: Node.js + Express + MongoDB Atlas (in backend/ subfolder)
- XML layouts: already built — do NOT modify layout XML files
- 16 screens, 20 algorithms, 7 engineering domains

10 STRICT RULES — apply to every single response:
1. NEVER delete or recreate files Android Studio already generated
2. NEVER modify settings.gradle.kts unless explicitly asked
3. NEVER change the package name com.idianfuture.argorithm
4. ONLY create NEW .kt files inside correct package subfolders
5. ONLY edit build.gradle.kts to ADD dependencies — never remove lines
6. ONLY edit AndroidManifest.xml to ADD permissions and Activity tags
7. NEVER hardcode any URL, key, password, or token in any .kt file
8. ALL secrets go in local.properties and read via BuildConfig only
9. State the EXACT full file path before writing every file
10. One file at a time — wait for "next file" before continuing

Confirm all 10 rules understood before we begin.
```

### Module Specifications Summary

- **Gradle Config**: Uses Hilt, Room, Retrofit, Coroutines, DataStore, Lottie, Glide, and Sceneview AR SDK (v2.2.1).
- **Core Utilities**: Session management, NetworkResult states, Safe API callers, and Android Application annotations.
- **DTO schemas**: Maps AuthResponse, UserResponse, AlgorithmResponse, BadgeResponse, LeaderboardResponse, and QuizResultResponse from REST endpoints.
- **Room Cache**: Implements UserEntity, BadgeEntity, and SessionEntity caches with reactive Flow DAOs.
- **Use Cases**: Decouples API repositories via GetAlgorithmsUseCase, GetLeaderboardUseCase, GetQuizQuestionsUseCase, and GetSimulationStepsUseCase.
- **Backend Spec**: Node.js Express server with mongoose models, JWT bearer authentication middlewares, seed configuration covering 20 algorithms across CS/Robotics/Applied Math, and modular routing handlers.

---

## 📊 3. Batch-wise Screen Analysis

### Batch 1: Authentication & Onboarding Core
1. **argorithm_splash_screen_3d_logo**: Initial app loading with logo animation.
2. **argorithm_splash_screen_starfield_effect**: Splash screen variation showing animated particle/starfield background.
3. **argorithm_splash_screen_with_logo**: Standard layout showing the neon trademark brand.
4. **argorithm_splash_starfield_with_toggle**: Splash layout wrapping the standard theme toggle.
5. **argorithm_login**: Login authentication form (email/password fields, validation, Google & Github OAuth options).
6. **argorithm_login_with_toggle**: Login card with theme switch capabilities.
7. **argorithm_registration**: Create account fields (validation, email match, T&C verification).
8. **argorithm_registration_with_toggle**: Registration with dark/light themes.
9. **onboarding_disciplines_with_toggle**: Select engineering discipline (Circuits, Robotics, CS & IT, Bio).
10. **onboarding_badges_with_toggle**: Show achievements and badges to be earned.
11. **onboarding_earn_badges**: Educational guide on points and badge tiers (Gold, Silver, Bronze).
12. **onboarding_engineering_disciplines**: neon 3D hexagonal selectors for selecting student domain streams.
13. **onboarding_visualize_algorithms**: Visual representation demo of 3D array blocks.
14. **onboarding_visualize_with_toggle**: Visualize algorithms demo step with theme switch.
15. **argorithm_home_dashboard**: Greeting header, streaks, XP count, domain progress rings.
16. **home_dashboard_with_toggle**: Dashboard view under standard light/dark modes.
17. **argorithm_light_design_system_spec**: Spacing, text typography, and neon token bounds.
18. **argorithm_spatial_design_system**: Layout specs for 3D spatial widgets and camera streams.
19. **argorithm_brand_logo**: Brand design specifications.
20. **argorithm_light**: Light mode presentation specifications.

### Batch 2: Selection & Visualizer Module
21. **cs_it_algorithms_selection**: Categorized sorting, searching, and graph algorithm cards.
22. **algorithm_selection_with_toggle**: Selection RecyclerView with theme toggler.
23. **profile_setup_academic_details**: Fields collecting degree, year of study, and college.
24. **profile_setup_academic_with_toggle**: Academic form wrapper with theme toggle.
25. **profile_setup_domain_selection**: 3D hexagonal domain selector cards.
26. **profile_setup_domain_with_toggle**: Academic setup domain cards with theme toggle.
27. **profile_setup_goals_with_toggle**: Goal checklist with theme toggle.
28. **profile_setup_learning_goals**: Select Mastery, Depth, or Competitive targets.
29. **user_profile_domains_progress_added**: Domains progress circles (Circuits, CS/IT, etc.).
30. **user_profile_domains_with_toggle**: Progress circles with theme toggle.
31. **user_profile_trophy_room**: 3-column badge grid (earned date, title, tier).
32. **ar_visualizer_quick_sort**: 3D array rendering in ARCore camera space.
33. **ar_visualizer_quick_sort_upgraded**: Higher fidelity 3D layout showing markers and pointers.
34. **ar_visualizer_quick_sort_upgraded_with_toggle**: Upgraded visualizer with theme toggling.
35. **ar_visualizer_quick_sort_with_theme_toggle**: Standard quick sort visualizer layout with theme toggle.
36. **ar_comparison_bubble_vs_quick_sort**: Dual viewport panels showing side-by-side array sort steps.
37. **ar_comparison_sequential_setup_guide**: Onscreen instruction list explaining camera placement.
38. **ar_comparison_setup_with_toggle**: Sequential setup guide with theme toggle.
39. **ar_comparison_with_theme_toggle**: Comparison rendering with theme toggle.
40. **ar_code_sandbox_playground**: Text editor showing code template and AR live preview.

### Batch 3: Quiz, Leaderboard & Feedbacks
41. **ar_code_sandbox_with_theme_toggle**: Sandbox editor with theme toggle.
42. **ar_sandbox_upgraded_spatial_ui**: Sandboxed code playground with modular spatial elements.
43. **ar_sandbox_upgraded_with_toggle**: Spatial sandbox with theme toggling.
44. **quick_sort_code_tracer**: Highlighting current lines of code next to active variables.
45. **code_tracer_with_toggle**: Trace line highlights with theme toggle.
46. **formula_overlay_with_toggle**: O-Notation specifications (Average, Best, Worst case complexity) with theme support.
47. **quick_sort_formula_overlay**: Formula specifications sheet overlay for Quick Sort.
48. **quick_sort_telemetry_diagnostics**: Memory stack, comparisons count, and active pointers telemetry window.
49. **telemetry_diagnostics_with_toggle**: Telemetry overlay with theme toggle support.
50. **quiz_arena_quick_sort**: Multiple choice questions (timer countdown, progress tracker, submit actions).
51. **quiz_arena_quick_sort_incorrect_answer**: Selected choice feedback showing red-incorrect / green-correct labels.

### Batch 4: Rankings & Exit
52. **quiz_arena_quick_sort_with_theme_toggle**: Quiz screen with theme toggle.
53. **quiz_incorrect_answer_with_toggle**: Answer feed with explanation and theme toggle.
54. **quiz_results_gold_badge_earned**: Gold Badge reward popup showing accuracy/time taken.
55. **quiz_results_gold_badge_with_toggle**: Gold badge success screen with theme toggle.
56. **algorithm_leaderboard_weekly_rankings**: Rank list showing name, XP, badges count, and study time.
57. **leaderboard_weekly_rankings_with_theme_toggle**: Rankings board with theme toggle.
58. **leaderboard_filter_bottom_sheet**: Weekly/Monthly/All-time chips, domain category filters.
59. **leaderboard_filter_with_toggle**: Filter dialog with theme toggle support.
60. **exit_confirmation_dialog**: Exit modal (Proceed to Exit / Return to App).
61. **exit_dialog_with_toggle**: Exit modal with theme toggle support.
62. **session_summary_today_s_achievements**: Daily achievements summary (XP earned, badges count, minutes read).
63. **argorithm_farewell_with_theme_toggle**: Farewell screen with theme support.
64. **argorithm_farewell_with_cosmic_background**: Farewell screen with starfield animation.
65. **argorithm_farewell_team_credits**: Development team credits view.
66. **returning_user_welcome_godfrey**: Personalized dashboard loading panel.
67. **welcome_godfrey_with_toggle**: Welcome screen with theme support.
68-70. **3D Hero Illustrations**: Asset packs for empty states.
71. **Three.js Supporting Files**: WebGL rendering components.

---

## 📈 4. Full Screen Implementation Roadmap

### System Status (Audit June 2026)
- **Compose UI Layer**: Fully implemented (100% UI screens complete, all toggles and routing integrated).
- **AR Rendering Engine**: Native `ARScene` and `Scene` rendering integration complete.
- **DI & Network Layers**: Constructor-injected ViewModels bound to Room DAOs and Retrofit services.
- **Node.js Express Server**: Local server connected, routes initialized.
 
### Database Schema Mappings
- `UserDao` caches local user parameters.
- `BadgeDao` maintains all unlocked achievements.
- `SessionDao` saves algorithm visual progress.

---

## 👥 Development Team & Credits

ARgorithm is built with passion by **Team IDIAN FUTURE**:

*   **Godfrey** - Lead AR Systems Architect & ARCore Engineer
*   **Nandini** - AR Product Manager & Technical Producer
*   **Grish** - Hybrid Developer & Native Graphics Engineer
*   **Rexcia** - Lead AR Interaction & UI/UX Designer
*   **Sachin** - 3D Graphics Developer & Technical Artist
*   **Manasha** - AR Quality Assurance Lead & Technical Writer

---

## 🧠 5. Quick Reference & Module Organization Guide

### Key Implementation Patterns

#### Compose Screen Scaffold
```kotlin
@Composable
fun ScreenNameScreen(navController: NavHostController) {
    Box(modifier = Modifier.fillMaxSize().background(DarkBG)) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Neon Header
            // Interactive UI Card Content
            // Action Button / Bottom Navigation
        }
    }
}
```

#### Shared Components
All neon visual styling is defined in `presentation/common/ui/CommonComponents.kt`:
- **Cyan Button**: `ARgorithmButton`
- **Neon-bordered Card**: `ARgorithmCard`
- **Neon Input text**: `ARgorithmTextField`
- **Typography system**: Defined in `ui/theme/Type.kt` using Outfit / Inter fonts.

#### Theming
Theme wrapper handles colors from `ui/theme/Color.kt` (CyanNeon, MagentaNeon, PurpleNeon, DarkBG).
All `_with_toggle` screen options are unified and dynamically updated by the standard Hilt `ThemeManager` inside `MainActivity.kt`.
