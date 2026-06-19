# ARgorithm Android App - Recommended Folder Structure

## Overview
This document organizes the 70+ UI screens from the `screen/` folder into a coherent Android app module structure using MVVM + Clean Architecture pattern.

---

## Root App Structure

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
│   │   ├── Color.kt (existing)
│   │   ├── Type.kt (existing)
│   │   ├── Theme.kt (existing)
│   │   └── DarkTheme.kt
│   ├── common/                  # Shared UI components
│   │   ├── ui/
│   │   ├── navigation/
│   │   └── utils/
│   ├── auth/                    # 🔐 Auth Module
│   │   ├── splash/
│   │   ├── login/
│   │   ├── registration/
│   │   └── onboarding/
│   ├── dashboard/               # 📊 Dashboard/Home Module
│   │   ├── home/
│   │   ├── welcome/
│   │   └── profile/
│   ├── algorithms/              # 🧮 Algorithm Selection Module
│   │   ├── selection/
│   │   ├── list/
│   │   └── details/
│   ├── visualizer/              # 🎨 AR Visualizer Module
│   │   ├── quick_sort/
│   │   ├── comparisons/
│   │   ├── code_tracer/
│   │   ├── sandbox/
│   │   └── formula_overlay/
│   ├── quiz/                    # ❓ Quiz/Arena Module
│   │   ├── questions/
│   │   ├── results/
│   │   └── feedback/
│   ├── leaderboard/             # 🏆 Leaderboard Module
│   │   ├── rankings/
│   │   ├── filters/
│   │   └── achievements/
│   ├── profile/                 # 👤 User Profile Module
│   │   ├── setup/
│   │   ├── domains/
│   │   ├── goals/
│   │   └── stats/
│   └── utils/                   # Utilities
│       ├── components/
│       ├── dialogs/
│       └── helpers/
├── res/
│   ├── drawable/
│   ├── values/
│   ├── values-night/
│   └── layout/
└── AndroidManifest.xml
```

---

## Detailed Module Breakdown

### 📁 1. AUTH Module (`presentation/auth/`)
**Related UI Screens** (4 screens):
```
auth/
├── splash/
│   ├── SplashScreen.kt
│   ├── SplashViewModel.kt
│   ├── SplashComposable.kt
│   └── splash_screen.png          # From: argorithm_splash_screen_3d_logo/
├── login/
│   ├── LoginScreen.kt
│   ├── LoginViewModel.kt
│   ├── LoginComposable.kt
│   └── login_screen.png           # From: argorithm_login_with_toggle/
└── registration/
    ├── RegistrationScreen.kt
    ├── RegistrationViewModel.kt
    ├── RegistrationComposable.kt
    └── registration_screen.png    # From: argorithm_registration_with_toggle/

SCREEN MAPPING:
✓ argorithm_splash_screen_3d_logo
✓ argorithm_splash_screen_starfield_effect
✓ argorithm_splash_screen_with_logo
✓ argorithm_splash_starfield_with_toggle
✓ argorithm_login
✓ argorithm_login_with_toggle
✓ argorithm_registration
✓ argorithm_registration_with_toggle
```

### 📁 2. ONBOARDING Module (Sub-part of Auth, `presentation/auth/onboarding/`)
**Related UI Screens** (6 screens):
```
auth/onboarding/
├── OnboardingScreen.kt
├── OnboardingViewModel.kt
├── OnboardingFlow.kt
├── components/
│   ├── DisciplinesStep.kt
│   ├── BadgesStep.kt
│   ├── GoalsStep.kt
│   └── VisualizationStep.kt
└── onboarding_screens.png

SCREEN MAPPING:
✓ onboarding_disciplines_with_toggle
✓ onboarding_badges_with_toggle
✓ onboarding_earn_badges
✓ onboarding_engineering_disciplines
✓ onboarding_visualize_algorithms
✓ onboarding_visualize_with_toggle
✓ profile_setup_learning_goals
✓ profile_setup_goals_with_toggle
```

### 📁 3. DASHBOARD Module (`presentation/dashboard/`)
**Related UI Screens** (5 screens):
```
dashboard/
├── home/
│   ├── HomeScreen.kt
│   ├── HomeViewModel.kt
│   ├── HomeComposable.kt
│   ├── components/
│   │   ├── WelcomeCard.kt
│   │   ├── StatsCard.kt
│   │   ├── QuickAccessCard.kt
│   │   └── motivational_quotes.json
│   └── home_screen.png
├── welcome/
│   ├── WelcomeScreen.kt
│   ├── welcome_screen.png
│   └── returning_user_welcome.png
└── components/
    ├── BottomNavigation.kt
    └── DashboardScaffold.kt

SCREEN MAPPING:
✓ argorithm_home_dashboard
✓ home_dashboard_with_toggle
✓ returning_user_welcome_godfrey
✓ welcome_godfrey_with_toggle
✓ argorithm_brand_logo (branding)
```

### 📁 4. ALGORITHMS Module (`presentation/algorithms/`)
**Related UI Screens** (5 screens):
```
algorithms/
├── selection/
│   ├── AlgorithmSelectionScreen.kt
│   ├── AlgorithmSelectionViewModel.kt
│   ├── AlgorithmSelectionComposable.kt
│   └── selection_screen.png
├── list/
│   ├── AlgorithmListScreen.kt
│   ├── AlgorithmListComposable.kt
│   └── list_screen.png
├── details/
│   ├── AlgorithmDetailsScreen.kt
│   └── details_screen.png
├── models/
│   ├── Algorithm.kt
│   ├── AlgorithmCategory.kt
│   └── AlgorithmMetadata.kt
└── algorithms_repository.kt

SCREEN MAPPING:
✓ cs_it_algorithms_selection
✓ algorithm_selection_with_toggle
✓ ar_comparison_bubble_vs_quick_sort
✓ ar_comparison_sequential_setup_guide
✓ ar_comparison_setup_with_toggle
```

### 📁 5. VISUALIZER Module (`presentation/visualizer/`)
**Related UI Screens** (8+ screens):
```
visualizer/
├── quick_sort/
│   ├── QuickSortScreen.kt
│   ├── QuickSortViewModel.kt
│   ├── QuickSortARView.kt
│   ├── QuickSortComposable.kt
│   └── quick_sort_screens.png
├── comparisons/
│   ├── ComparisonScreen.kt
│   ├── ComparisonViewModel.kt
│   ├── comparison_screens.png
│   └── models/
│       └── ComparisonData.kt
├── code_tracer/
│   ├── CodeTracerScreen.kt
│   ├── CodeTracerViewModel.kt
│   ├── CodeTracerComposable.kt
│   ├── code_highlight_engine.kt
│   └── code_tracer_screens.png
├── sandbox/
│   ├── SandboxScreen.kt
│   ├── SandboxViewModel.kt
│   ├── sandbox_screens.png
│   └── components/
│       ├── CodeEditor.kt
│       ├── ARCanvas.kt
│       └── ControlPanel.kt
├── formula_overlay/
│   ├── FormulaOverlayScreen.kt
│   ├── formula_overlay_screens.png
│   └── formula_engine.kt
├── components/
│   ├── ARVisualizerCommon.kt
│   ├── AlgorithmControls.kt
│   ├── PlaybackControls.kt
│   ├── DataStructureVisualization.kt
│   └── MemoryDiagnostics.kt
├── ar_models/
│   ├── cube_model.glb
│   ├── array_model.glb
│   └── 3d_assets.json
└── telemetry/
    ├── DiagnosticsScreen.kt
    ├── MemoryAnalytics.kt
    └── telemetry_screens.png

SCREEN MAPPING:
✓ ar_visualizer_quick_sort
✓ ar_visualizer_quick_sort_upgraded
✓ ar_visualizer_quick_sort_upgraded_with_toggle
✓ ar_visualizer_quick_sort_with_theme_toggle
✓ ar_comparison_with_theme_toggle
✓ ar_code_sandbox_playground
✓ ar_code_sandbox_with_theme_toggle
✓ ar_sandbox_upgraded_spatial_ui
✓ ar_sandbox_upgraded_with_toggle
✓ quick_sort_code_tracer
✓ code_tracer_with_toggle
✓ formula_overlay_with_toggle
✓ quick_sort_formula_overlay
✓ quick_sort_telemetry_diagnostics
✓ telemetry_diagnostics_with_toggle
```

### 📁 6. QUIZ Module (`presentation/quiz/`)
**Related UI Screens** (6+ screens):
```
quiz/
├── arena/
│   ├── QuizArenaScreen.kt
│   ├── QuizArenaViewModel.kt
│   ├── arena_screen.png
│   └── components/
│       ├── QuestionCard.kt
│       ├── AnswerOptions.kt
│       └── TimerBar.kt
├── question/
│   ├── QuestionScreen.kt
│   ├── QuestionViewModel.kt
│   ├── question_screen.png
│   └── question_engine.kt
├── results/
│   ├── ResultsScreen.kt
│   ├── ResultsViewModel.kt
│   ├── results_screen.png
│   └── components/
│       ├── ScoreCard.kt
│       ├── BadgeRewardCard.kt
│       └── PerformanceChart.kt
├── feedback/
│   ├── FeedbackScreen.kt
│   ├── IncorrectAnswerExplanation.kt
│   ├── feedback_screen.png
│   └── explanation_engine.kt
├── models/
│   ├── Quiz.kt
│   ├── Question.kt
│   ├── QuizResult.kt
│   └── Badge.kt
└── quiz_repository.kt

SCREEN MAPPING:
✓ quiz_arena_quick_sort
✓ quiz_arena_quick_sort_incorrect_answer
✓ quiz_arena_quick_sort_with_theme_toggle
✓ quiz_incorrect_answer_with_toggle
✓ quiz_results_gold_badge_earned
✓ quiz_results_gold_badge_with_toggle
```

### 📁 7. LEADERBOARD Module (`presentation/leaderboard/`)
**Related UI Screens** (4 screens):
```
leaderboard/
├── rankings/
│   ├── LeaderboardScreen.kt
│   ├── LeaderboardViewModel.kt
│   ├── LeaderboardComposable.kt
│   ├── rankings_screen.png
│   └── components/
│       ├── RankingCard.kt
│       ├── UserRankItem.kt
│       └── TimeFilterChips.kt
├── filters/
│   ├── FilterBottomSheet.kt
│   ├── FilterViewModel.kt
│   ├── filters_screen.png
│   └── filter_options.json
├── achievements/
│   ├── AchievementsScreen.kt
│   ├── achievements_screen.png
│   └── components/
│       ├── BadgeGrid.kt
│       └── AchievementCard.kt
├── models/
│   ├── Leaderboard.kt
│   ├── UserRank.kt
│   └── Achievement.kt
└── leaderboard_repository.kt

SCREEN MAPPING:
✓ algorithm_leaderboard_weekly_rankings
✓ leaderboard_weekly_rankings_with_theme_toggle
✓ leaderboard_filter_bottom_sheet
✓ leaderboard_filter_with_toggle
```

### 📁 8. PROFILE Module (`presentation/profile/`)
**Related UI Screens** (8 screens):
```
profile/
├── setup/
│   ├── ProfileSetupFlow.kt
│   ├── ProfileSetupViewModel.kt
│   ├── setup_screens.png
│   └── components/
│       ├── AcademicDetailsStep.kt
│       ├── DomainSelectionStep.kt
│       ├── GoalsSelectionStep.kt
│       └── ProgressIndicator.kt
├── domains/
│   ├── DomainsProgressScreen.kt
│   ├── DomainsProgressViewModel.kt
│   ├── domains_screen.png
│   └── components/
│       ├── DomainProgressCard.kt
│       └── DomainsGrid.kt
├── trophy_room/
│   ├── TrophyRoomScreen.kt
│   ├── trophy_room_screen.png
│   └── components/
│       ├── TrophyDisplay.kt
│       └── AchievementTimeline.kt
├── stats/
│   ├── UserStatsScreen.kt
│   ├── stats_screen.png
│   └── components/
│       ├── StatCard.kt
│       └── ChartsWidget.kt
├── models/
│   ├── UserProfile.kt
│   ├── UserStats.kt
│   ├── Domain.kt
│   └── Goal.kt
└── profile_repository.kt

SCREEN MAPPING:
✓ profile_setup_academic_details
✓ profile_setup_academic_with_toggle
✓ profile_setup_domain_selection
✓ profile_setup_domain_with_toggle
✓ profile_setup_goals_with_toggle
✓ user_profile_domains_progress_added
✓ user_profile_domains_with_toggle
✓ user_profile_trophy_room
```

### 📁 9. COMMON/Shared Components (`presentation/common/`)
**Related UI Components** (3+ screens):
```
common/
├── ui/
│   ├── ExitConfirmationDialog.kt      # exit_dialog_with_toggle, exit_confirmation_dialog
│   ├── ThemeToggle.kt                 # *_with_toggle screens
│   ├── BottomSheet.kt                 # General bottom sheets
│   ├── Cards.kt                       # Reusable card components
│   ├── Buttons.kt                     # Standard buttons
│   ├── ProgressIndicators.kt          # Progress bars, spinners
│   └── Dialogs.kt                     # Generic dialogs
├── navigation/
│   ├── AppNavigation.kt
│   ├── NavController.kt
│   ├── Routes.kt
│   └── DeepLinking.kt
├── theme/
│   ├── Color.kt (existing)
│   ├── Type.kt (existing)
│   ├── Theme.kt (existing)
│   ├── DarkTheme.kt
│   ├── ThemeManager.kt
│   └── ColorScheme.kt
└── utils/
    ├── Modifiers.kt
    ├── Extensions.kt
    ├── Constants.kt
    └── ResourceManager.kt

SCREEN MAPPING:
✓ exit_confirmation_dialog
✓ exit_dialog_with_toggle
✓ formula_overlay_with_toggle (shared overlay component)
✓ All screens with *_with_toggle (theme toggle feature)
```

### 📁 10. DESIGN SYSTEMS & ASSETS (`presentation/theme/`)
```
theme/
├── Color.kt (existing - update)
├── Type.kt (existing - update)
├── Theme.kt (existing - update)
├── DarkTheme.kt (new)
├── components/
│   └── design_system_components.kt
├── design_specs/
│   ├── argorithm_light_design_system_spec.json
│   └── argorithm_spatial_design_system.json
└── assets/
    ├── argorithm_brand_logo.png
    ├── 3d_hero_illustrations/
    │   ├── floating_3d_array.png
    │   ├── glowing_gold_structure.png
    │   └── various_3d_assets.png
    └── theme_variations/
        ├── light_theme_assets/
        └── dark_theme_assets/

SCREEN MAPPING:
✓ argorithm_light_design_system_spec
✓ argorithm_spatial_design_system
✓ argorithm_light
✓ argorithm_brand_logo
✓ a_futuristic_3d_hero_illustration_for_an_ar_learning_app.*
✓ a_high_fidelity_3d_hero_illustration_for_an_ar_learning_app.*
```

### 📁 11. SESSION & EXIT (`presentation/session/`)
**Related UI Screens** (2+ screens):
```
session/
├── farewell/
│   ├── FarewellScreen.kt
│   ├── FarewellViewModel.kt
│   ├── farewell_screen.png
│   └── components/
│       ├── SessionSummary.kt
│       ├── AchievementsReview.kt
│       └── TeamCredits.kt
├── session_summary/
│   ├── SessionSummaryScreen.kt
│   ├── summary_screen.png
│   └── components/
│       ├── XPEarnedCard.kt
│       ├── BadgesUnlockedCard.kt
│       └── StudyTimeCard.kt
└── exit_confirmation/
    ├── ExitConfirmationDialog.kt (shared in common)
    └── exit_screen.png

SCREEN MAPPING:
✓ argorithm_farewell_team_credits
✓ argorithm_farewell_with_cosmic_background
✓ argorithm_farewell_with_theme_toggle
✓ session_summary_today_s_achievements
```

---

## Data Models (`domain/models/` & `data/models/`)

```
models/
├── User.kt                    # From auth & profile screens
├── Algorithm.kt               # From algorithms screens
├── Quiz.kt                    # From quiz screens
├── Badge.kt                   # From achievements
├── Leaderboard.kt             # From leaderboard screens
├── UserStats.kt               # From profile stats
├── AlgorithmVisualization.kt  # From AR visualizer
├── CodeTrace.kt               # From code tracer
├── Session.kt                 # From session management
└── ThemeSettings.kt           # From theme screens
```

---

## Repository Layer (`data/repository/`)

```
repository/
├── AuthRepository.kt          # Auth, Splash, Onboarding
├── AlgorithmRepository.kt     # Algorithm selection & details
├── VisualizerRepository.kt    # AR Visualizer, Code tracer
├── QuizRepository.kt          # Quiz & Arena
├── LeaderboardRepository.kt   # Rankings, filters, achievements
├── ProfileRepository.kt       # User profile, setup, stats
├── SessionRepository.kt       # Session management
└── UserPreferencesRepository.kt # Theme, settings
```

---

## Use Cases (`domain/usecase/`)

```
usecase/
├── auth/
│   ├── LoginUseCase.kt
│   ├── RegisterUseCase.kt
│   └── LogoutUseCase.kt
├── algorithms/
│   ├── GetAlgorithmsUseCase.kt
│   ├── GetAlgorithmDetailsUseCase.kt
│   └── FilterAlgorithmsUseCase.kt
├── visualizer/
│   ├── StartVisualizationUseCase.kt
│   ├── GetVisualizationDataUseCase.kt
│   └── TraceCodeUseCase.kt
├── quiz/
│   ├── GetQuizUseCase.kt
│   ├── SubmitAnswerUseCase.kt
│   └── GetResultsUseCase.kt
├── leaderboard/
│   ├── GetLeaderboardUseCase.kt
│   ├── GetUserRankUseCase.kt
│   └── FilterLeaderboardUseCase.kt
└── profile/
    ├── UpdateUserProfileUseCase.kt
    ├── GetUserStatsUseCase.kt
    └── GetAchievementsUseCase.kt
```

---

## Navigation Structure

```
Navigation Graph:
├── Splash Screen → Login/Register or Home (based on auth state)
├── Auth Flow
│   ├── Splash
│   ├── Login
│   ├── Registration
│   └── Onboarding (multi-step)
├── Main App (Bottom Tab Navigation)
│   ├── Dashboard Tab
│   │   ├── Home
│   │   ├── Welcome (returning user)
│   │   └── Profile
│   ├── Algorithms Tab
│   │   ├── Selection
│   │   ├── List
│   │   └── Details
│   ├── Visualizer Tab
│   │   ├── Quick Sort
│   │   ├── Comparisons
│   │   ├── Code Tracer
│   │   ├── Sandbox
│   │   └── Formula Overlay
│   ├── Quiz Tab
│   │   ├── Arena
│   │   ├── Results
│   │   └── Feedback
│   └── Profile Tab
│       ├── Domains Progress
│       ├── Trophy Room
│       └── User Stats
├── Leaderboard (Full Screen Modal)
├── Session Summary (on exit)
└── Farewell Screen
```

---

## Theme/Configuration Files

```
res/
├── values/
│   ├── strings.xml            # All text strings
│   ├── colors.xml (generated from Color.kt)
│   ├── styles.xml
│   ├── dimens.xml
│   └── config.xml
├── values-night/
│   ├── colors.xml (dark theme)
│   └── styles.xml (dark theme)
└── drawable/
    ├── ic_*.xml               # Icons
    ├── bg_*.xml               # Background drawables
    └── shape_*.xml            # Shape definitions
```

---

## Summary of Screen Mapping

| Category | Count | Location | Key Screens |
|----------|-------|----------|-------------|
| **Auth & Onboarding** | 8 | `auth/` | splash, login, registration, onboarding |
| **Dashboard** | 5 | `dashboard/` | home, welcome, brand |
| **Algorithms** | 5 | `algorithms/` | selection, list, comparisons |
| **AR Visualizer** | 15 | `visualizer/` | quick_sort, sandbox, code_tracer, formula, telemetry |
| **Quiz** | 6 | `quiz/` | arena, results, feedback |
| **Leaderboard** | 4 | `leaderboard/` | rankings, filters, achievements |
| **Profile** | 8 | `profile/` | setup, domains, trophy_room, stats |
| **Common/Shared** | 3 | `common/` | dialogs, toggles, components |
| **Design Systems** | 3 | `theme/` | light, spatial, brand |
| **Session** | 4 | `session/` | farewell, summary |
| **Utilities/Assets** | 6 | Various | 3D models, illustrations, config |
| **TOTAL** | **70+** | | Complete app coverage |

---

## Implementation Priority

### Phase 1 (Auth & Core Navigation)
1. ✓ Splash Screen
2. ✓ Login/Registration
3. ✓ Onboarding Flow
4. ✓ Navigation Setup

### Phase 2 (Core Features)
5. Dashboard/Home
6. Algorithm Selection
7. Profile Setup
8. Basic AR Visualizer (Quick Sort)

### Phase 3 (Enhanced Features)
9. Quiz/Arena System
10. Leaderboard
11. Advanced Visualizers
12. Code Tracer

### Phase 4 (Polish & Deploy)
13. Theme System (Light/Dark)
14. Session Management
15. Analytics & Telemetry
16. Performance Optimization

---

## File Naming Conventions

```
Composables:       {FeatureName}Screen.kt, {Component}Composable.kt
ViewModels:        {Feature}ViewModel.kt
Repositories:      {Feature}Repository.kt
UseCases:          {Action}{Feature}UseCase.kt
Models:            {ModelName}.kt
Navigation:        {Feature}Route.kt
```

---

## Integration with Existing Files

```
EXISTING:
✓ MainActivity.kt                    → Update with Navigation & Theming
✓ presentation/theme/Color.kt        → Extend with theme variations
✓ presentation/theme/Type.kt         → Keep typography system
✓ presentation/theme/Theme.kt        → Enhance with dark theme support

NEW TO CREATE:
→ All feature modules (auth, dashboard, algorithms, visualizer, etc.)
→ All data layer (models, repositories, remote/local)
→ All domain layer (use cases, interfaces)
→ Navigation graphs and routes
→ Shared components library
```

---

**Total Estimated Code Files to Create: 150-200 Kotlin files**
**Total UI Screens Covered: 70+**
**Architecture: MVVM + Clean Architecture + Jetpack Compose**
