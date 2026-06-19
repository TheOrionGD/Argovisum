# ARgorithm - Quick Folder Structure Reference & Implementation Guide

## 🎯 Quick Navigation

This guide maps each screen folder to its corresponding app module, providing a quick reference for developers.

---

## 📊 Module Organization Quick Reference

### 1️⃣ AUTHENTICATION & ONBOARDING
**Location**: `app/src/main/java/com/idianfuture/argorithm/presentation/auth/`

```
auth/
├── splash/                    ← Screens 1-4 (splash variants)
├── login/                     ← Screens 5-6 (login screens)
├── registration/              ← Screens 7-8 (registration screens)
└── onboarding/               ← Screens 9-14 (onboarding flow)
    ├── DisciplinesStep.kt
    ├── BadgesStep.kt
    ├── GoalsStep.kt
    └── VisualizationStep.kt
```

**Screen Mapping**:
| Screen Folder | File | Module | Component |
|---|---|---|---|
| argorithm_splash_screen_3d_logo | code.html | splash | SplashScreen |
| argorithm_splash_screen_starfield_effect | code.html | splash | SplashScreen variant |
| argorithm_splash_screen_with_logo | code.html | splash | SplashScreen simple |
| argorithm_splash_starfield_with_toggle | code.html | splash | SplashScreen + theme |
| argorithm_login | code.html | login | LoginScreen |
| argorithm_login_with_toggle | code.html | login | LoginScreen + theme |
| argorithm_registration | code.html | registration | RegistrationScreen |
| argorithm_registration_with_toggle | code.html | registration | RegistrationScreen + theme |
| onboarding_disciplines_with_toggle | code.html | onboarding | DisciplinesStep |
| onboarding_badges_with_toggle | code.html | onboarding | BadgesStep |
| onboarding_earn_badges | code.html | onboarding | BadgesEducational |
| onboarding_engineering_disciplines | code.html | onboarding | DisciplinesStep extended |
| onboarding_visualize_algorithms | code.html | onboarding | VisualizationStep |
| onboarding_visualize_with_toggle | code.html | onboarding | VisualizationStep + theme |

---

### 2️⃣ DASHBOARD / HOME
**Location**: `app/src/main/java/com/idianfuture/argorithm/presentation/dashboard/`

```
dashboard/
├── home/                      ← Screens 15-16
│   ├── HomeScreen.kt
│   ├── HomeViewModel.kt
│   └── components/
│       ├── WelcomeCard.kt
│       ├── StatsCard.kt
│       └── DomainProgressWidget.kt
├── welcome/                   ← Screens 66-67
│   ├── WelcomeScreen.kt
│   └── WelcomeViewModel.kt
└── components/
    └── BottomNavigation.kt
```

**Screen Mapping**:
| Screen Folder | File | Component |
|---|---|---|
| argorithm_home_dashboard | code.html | HomeScreen |
| home_dashboard_with_toggle | code.html | HomeScreen + theme |
| returning_user_welcome_godfrey | code.html | WelcomeScreen |
| welcome_godfrey_with_toggle | code.html | WelcomeScreen + theme |

---

### 3️⃣ PROFILE & USER SETUP
**Location**: `app/src/main/java/com/idianfuture/argorithm/presentation/profile/`

```
profile/
├── setup/                     ← Screens 23-28
│   ├── ProfileSetupFlow.kt
│   ├── ProfileSetupViewModel.kt
│   └── steps/
│       ├── AcademicDetailsStep.kt
│       ├── DomainSelectionStep.kt
│       └── GoalsSelectionStep.kt
├── domains/                   ← Screens 29-30
│   ├── DomainsProgressScreen.kt
│   ├── DomainsProgressViewModel.kt
│   └── components/
│       ├── DomainProgressCard.kt
│       └── DomainsGrid.kt
├── trophy_room/               ← Screen 31
│   ├── TrophyRoomScreen.kt
│   ├── TrophyRoomViewModel.kt
│   └── components/
│       ├── BadgeGrid.kt
│       ├── BadgeCard.kt
│       └── AchievementTimeline.kt
└── stats/
    ├── UserStatsScreen.kt
    └── components/
        ├── StatCard.kt
        └── ChartsWidget.kt
```

**Screen Mapping**:
| Screen Folder | File | Component |
|---|---|---|
| profile_setup_academic_details | code.html | AcademicDetailsStep |
| profile_setup_academic_with_toggle | code.html | AcademicDetailsStep + theme |
| profile_setup_domain_selection | code.html | DomainSelectionStep |
| profile_setup_domain_with_toggle | code.html | DomainSelectionStep + theme |
| profile_setup_goals_with_toggle | code.html | GoalsSelectionStep + theme |
| profile_setup_learning_goals | code.html | GoalsSelectionStep |
| user_profile_domains_progress_added | code.html | DomainsProgressScreen |
| user_profile_domains_with_toggle | code.html | DomainsProgressScreen + theme |
| user_profile_trophy_room | code.html | TrophyRoomScreen |

---

### 4️⃣ ALGORITHMS MODULE
**Location**: `app/src/main/java/com/idianfuture/argorithm/presentation/algorithms/`

```
algorithms/
├── selection/                 ← Screens 21-22
│   ├── AlgorithmSelectionScreen.kt
│   ├── AlgorithmSelectionViewModel.kt
│   └── AlgorithmSelectionComposable.kt
├── list/
│   ├── AlgorithmListScreen.kt
│   └── AlgorithmListComposable.kt
├── details/
│   ├── AlgorithmDetailsScreen.kt
│   └── AlgorithmDetailsViewModel.kt
└── models/
    ├── Algorithm.kt
    ├── AlgorithmCategory.kt
    └── AlgorithmMetadata.kt
```

**Screen Mapping**:
| Screen Folder | File | Component |
|---|---|---|
| cs_it_algorithms_selection | code.html | AlgorithmSelectionScreen |
| algorithm_selection_with_toggle | code.html | AlgorithmSelectionScreen + theme |
| ar_comparison_bubble_vs_quick_sort | code.html | ComparisonScreen |
| ar_comparison_sequential_setup_guide | code.html | ComparisonSetupGuide |
| ar_comparison_setup_with_toggle | code.html | ComparisonSetupScreen + theme |
| ar_comparison_with_theme_toggle | code.html | ComparisonVisualizerScreen + theme |

---

### 5️⃣ AR VISUALIZER MODULE (CRITICAL)
**Location**: `app/src/main/java/com/idianfuture/argorithm/presentation/visualizer/`

```
visualizer/
├── quick_sort/                ← Screens 32-35 (15 screens total)
│   ├── QuickSortScreen.kt
│   ├── QuickSortViewModel.kt
│   ├── QuickSortARView.kt
│   └── QuickSortComposable.kt
├── comparisons/               ← Screens 36-39
│   ├── ComparisonScreen.kt
│   ├── ComparisonViewModel.kt
│   ├── DualARView.kt
│   ├── ComparisonSetupGuide.kt
│   └── models/ComparisonData.kt
├── sandbox/                   ← Screens 40-43
│   ├── SandboxScreen.kt
│   ├── SandboxViewModel.kt
│   └── components/
│       ├── CodeEditor.kt
│       ├── ARCanvas.kt
│       └── ControlPanel.kt
├── code_tracer/               ← Screens 44-45
│   ├── CodeTracerScreen.kt
│   ├── CodeTracerViewModel.kt
│   ├── CodeHighlighter.kt
│   └── CodeTracerComposable.kt
├── formula_overlay/           ← Screens 46-47
│   ├── FormulaOverlayScreen.kt
│   ├── FormulaOverlayComposable.kt
│   ├── formula_engine.kt
│   └── ComplexityFormulas.kt
├── telemetry/                 ← Screens 48-49
│   ├── DiagnosticsScreen.kt
│   ├── DiagnosticsViewModel.kt
│   ├── MemoryAnalytics.kt
│   └── components/
│       ├── MemoryCard.kt
│       ├── MetricsDisplay.kt
│       └── ProgressTracker.kt
├── components/
│   ├── PlaybackControls.kt
│   ├── AlgorithmControls.kt
│   ├── DataStructureVisualization.kt
│   └── ARVisualizerCommon.kt
├── ar_models/
│   ├── cube_model.glb
│   ├── array_model.glb
│   └── 3d_assets.json
└── models/
    ├── VisualizationState.kt
    ├── AlgorithmStep.kt
    └── VisualizationMetrics.kt
```

**Screen Mapping**:
| Screen Folder | File | Component |
|---|---|---|
| ar_visualizer_quick_sort | code.html | QuickSortScreen |
| ar_visualizer_quick_sort_upgraded | code.html | QuickSortScreen enhanced |
| ar_visualizer_quick_sort_upgraded_with_toggle | code.html | QuickSortScreen + theme |
| ar_visualizer_quick_sort_with_theme_toggle | code.html | QuickSortScreen + theme |
| ar_code_sandbox_playground | code.html | SandboxScreen |
| ar_code_sandbox_with_theme_toggle | code.html | SandboxScreen + theme |
| ar_sandbox_upgraded_spatial_ui | code.html | SandboxScreen enhanced |
| ar_sandbox_upgraded_with_toggle | code.html | SandboxScreen + theme |
| quick_sort_code_tracer | code.html | CodeTracerScreen |
| code_tracer_with_toggle | code.html | CodeTracerScreen + theme |
| formula_overlay_with_toggle | code.html | FormulaOverlay + theme |
| quick_sort_formula_overlay | code.html | FormulaOverlay |
| quick_sort_telemetry_diagnostics | code.html | DiagnosticsScreen |
| telemetry_diagnostics_with_toggle | code.html | DiagnosticsScreen + theme |

---

### 6️⃣ QUIZ & ARENA MODULE
**Location**: `app/src/main/java/com/idianfuture/argorithm/presentation/quiz/`

```
quiz/
├── arena/                     ← Screens 50-52
│   ├── QuizArenaScreen.kt
│   ├── QuizArenaViewModel.kt
│   ├── QuizArenaComposable.kt
│   └── components/
│       ├── QuestionCard.kt
│       ├── AnswerOptions.kt
│       ├── TimerBar.kt
│       └── ProgressIndicator.kt
├── results/                   ← Screens 54-55
│   ├── ResultsScreen.kt
│   ├── ResultsViewModel.kt
│   └── components/
│       ├── ScoreCard.kt
│       ├── BadgeRewardCard.kt
│       └── PerformanceChart.kt
├── feedback/                  ← Screens 51, 53
│   ├── FeedbackScreen.kt
│   ├── IncorrectAnswerExplanation.kt
│   ├── ExplanationEngine.kt
│   └── FeedbackComposable.kt
├── models/
│   ├── Quiz.kt
│   ├── Question.kt
│   ├── QuizResult.kt
│   └── Badge.kt
└── question/
    ├── QuestionScreen.kt
    ├── QuestionEngine.kt
    └── question_bank.json
```

**Screen Mapping**:
| Screen Folder | File | Component |
|---|---|---|
| quiz_arena_quick_sort | code.html | QuizArenaScreen |
| quiz_arena_quick_sort_incorrect_answer | code.html | IncorrectAnswerExplanation |
| quiz_arena_quick_sort_with_theme_toggle | code.html | QuizArenaScreen + theme |
| quiz_incorrect_answer_with_toggle | code.html | FeedbackScreen + theme |
| quiz_results_gold_badge_earned | code.html | ResultsScreen |
| quiz_results_gold_badge_with_toggle | code.html | ResultsScreen + theme |

---

### 7️⃣ LEADERBOARD MODULE
**Location**: `app/src/main/java/com/idianfuture/argorithm/presentation/leaderboard/`

```
leaderboard/
├── rankings/                  ← Screens 56-57
│   ├── LeaderboardScreen.kt
│   ├── LeaderboardViewModel.kt
│   ├── LeaderboardComposable.kt
│   └── components/
│       ├── RankingCard.kt
│       ├── UserRankItem.kt
│       └── RankingsList.kt
├── filters/                   ← Screens 58-59
│   ├── FilterBottomSheet.kt
│   ├── FilterViewModel.kt
│   ├── FilterComposable.kt
│   └── filter_options.json
├── achievements/
│   ├── AchievementsScreen.kt
│   └── components/
│       ├── BadgeGrid.kt
│       └── AchievementCard.kt
└── models/
    ├── Leaderboard.kt
    ├── UserRank.kt
    ├── Achievement.kt
    └── LeaderboardFilter.kt
```

**Screen Mapping**:
| Screen Folder | File | Component |
|---|---|---|
| algorithm_leaderboard_weekly_rankings | code.html | LeaderboardScreen |
| leaderboard_weekly_rankings_with_theme_toggle | code.html | LeaderboardScreen + theme |
| leaderboard_filter_bottom_sheet | code.html | FilterBottomSheet |
| leaderboard_filter_with_toggle | code.html | FilterBottomSheet + theme |

---

### 8️⃣ SESSION & FAREWELL MODULE
**Location**: `app/src/main/java/com/idianfuture/argorithm/presentation/session/`

```
session/
├── summary/                   ← Screen 62
│   ├── SessionSummaryScreen.kt
│   ├── SessionSummaryViewModel.kt
│   └── components/
│       ├── AchievementCard.kt
│       ├── StatsCard.kt
│       └── ActionButtons.kt
├── farewell/                  ← Screens 63-65
│   ├── FarewellScreen.kt
│   ├── FarewellViewModel.kt
│   ├── TeamCreditsView.kt
│   └── CosmicBackground.kt
└── models/
    ├── SessionData.kt
    ├── DailyAchievements.kt
    └── Streak.kt
```

**Screen Mapping**:
| Screen Folder | File | Component |
|---|---|---|
| session_summary_today_s_achievements | code.html | SessionSummaryScreen |
| argorithm_farewell_with_theme_toggle | code.html | FarewellScreen + theme |
| argorithm_farewell_with_cosmic_background | code.html | FarewellScreen cosmic |
| argorithm_farewell_team_credits | code.html | TeamCreditsView |

---

### 9️⃣ COMMON & SHARED COMPONENTS
**Location**: `app/src/main/java/com/idianfuture/argorithm/presentation/common/`

```
common/
├── ui/
│   ├── ExitConfirmationDialog.kt   ← Screens 60-61
│   ├── ThemeToggle.kt              ← Used in ~40 screens
│   ├── BottomSheet.kt
│   ├── Cards.kt
│   ├── Buttons.kt
│   ├── ProgressIndicators.kt
│   └── Dialogs.kt
├── navigation/
│   ├── AppNavigation.kt
│   ├── Routes.kt
│   ├── DeepLinking.kt
│   └── NavigationState.kt
├── theme/
│   ├── Color.kt (existing)
│   ├── Type.kt (existing)
│   ├── Theme.kt (existing)
│   ├── DarkTheme.kt
│   └── ThemeManager.kt
└── utils/
    ├── Extensions.kt
    ├── Modifiers.kt
    ├── Constants.kt
    └── ResourceManager.kt
```

**Screen Mapping**:
| Screen Folder | File | Component |
|---|---|---|
| exit_confirmation_dialog | code.html | ExitConfirmationDialog |
| exit_dialog_with_toggle | code.html | ExitConfirmationDialog + theme |
| (All *_with_toggle screens) | code.html | + ThemeToggle component |

---

### 🔟 DESIGN SYSTEM & ASSETS
**Location**: `app/src/main/java/com/idianfuture/argorithm/presentation/theme/`

```
theme/
├── Color.kt (UPDATE EXISTING)
├── Type.kt (UPDATE EXISTING)
├── Theme.kt (UPDATE EXISTING)
├── DarkTheme.kt (NEW)
├── components/
│   └── design_system_components.kt
├── design_specs/
│   ├── argorithm_light_design_system_spec.json
│   └── argorithm_spatial_design_system.json
└── assets/
    ├── argorithm_brand_logo.png
    └── 3d_illustrations/
        ├── floating_3d_array.png
        ├── glowing_gold_structure.png
        └── various_3d_assets.png
```

**File Mapping**:
| Folder | File | Usage |
|---|---|---|
| argorithm_light_design_system_spec | code.html | Design system reference |
| argorithm_spatial_design_system | code.html | 3D design guidelines |
| argorithm_light | (images) | Light theme colors |
| argorithm_brand_logo | (logo) | App branding |
| 3D hero illustrations | (images) | Splash/onboarding backgrounds |

---

## 📋 Implementation Checklist

### Phase 1: Foundation (Week 1-2)
- [ ] Create `presentation/` folder structure
- [ ] Create `common/` module with shared components
- [ ] Implement theme system (Color.kt, Type.kt, Theme.kt, DarkTheme.kt)
- [ ] Create navigation framework
- [ ] Create bottom navigation with 5 main tabs

### Phase 2: Authentication (Week 2-3)
- [ ] Create `auth/` module with splash, login, registration
- [ ] Implement onboarding flow
- [ ] Create `domain/` and `data/` layers for auth
- [ ] Set up authentication repository

### Phase 3: Dashboard & Profile (Week 3-4)
- [ ] Create `dashboard/` module (home, welcome)
- [ ] Create `profile/` module (setup, domains, trophy room)
- [ ] Implement profile data models
- [ ] Create profile repository

### Phase 4: Algorithms (Week 4-5)
- [ ] Create `algorithms/` module
- [ ] Implement algorithm selection screen
- [ ] Set up algorithm data models and repository

### Phase 5: AR Visualizer (Week 5-7)
- [ ] Create `visualizer/` module
- [ ] Implement Quick Sort visualizer
- [ ] Add code tracer functionality
- [ ] Add formula overlay
- [ ] Add sandbox environment
- [ ] Implement telemetry/diagnostics

### Phase 6: Quiz & Leaderboard (Week 7-8)
- [ ] Create `quiz/` module
- [ ] Implement quiz arena screens
- [ ] Create `leaderboard/` module
- [ ] Implement rankings and filters

### Phase 7: Polish & Deploy (Week 8+)
- [ ] Complete session management
- [ ] Add farewell/exit flow
- [ ] Performance optimization
- [ ] Testing and bug fixes

---

## 🔗 Screen Count by Module

| Module | Screen Count | Folder Count | Status |
|---|---|---|---|
| Authentication | 8 | 1 | Primary |
| Dashboard | 4 | 1 | Primary |
| Profile | 9 | 1 | Primary |
| Algorithms | 6 | 1 | Primary |
| **AR Visualizer** | **15** | **6** | **Critical** |
| Quiz | 6 | 1 | Primary |
| Leaderboard | 4 | 1 | Primary |
| Session | 4 | 1 | Secondary |
| Common/Shared | 4 | 1 | Foundation |
| Design/Assets | 5 | 1 | Supporting |
| **TOTAL** | **70+** | **16** | Ready to Implement |

---

## 💡 Quick Tips

1. **Start with Common**: Build shared components first (buttons, cards, dialogs)
2. **Implement Theme Early**: Set up theming infrastructure for all 40+ toggle screens
3. **AR/3D is Heavy**: Allocate most time to visualizer module
4. **Navigation First**: Implement navigation graph early to connect all screens
5. **Parallel Development**: Multiple developers can work on different modules independently
6. **Reuse Components**: Use inheritance and composition for *_with_toggle variants
7. **Test Navigation**: Ensure all navigation flows work before feature implementation
8. **Monitor Performance**: AR/3D rendering will be the biggest performance bottleneck

---

## 📁 Suggested Git Folder Structure

```
argorithm/
├── app/
│   └── src/main/
│       ├── java/com/idianfuture/argorithm/
│       │   ├── MainActivity.kt
│       │   ├── presentation/          ← All UI code
│       │   ├── data/                  ← Data layer
│       │   ├── domain/                ← Business logic
│       │   └── di/                    ← Dependency injection
│       ├── res/                       ← Resources
│       └── AndroidManifest.xml
├── gradle/                            ← Gradle configuration
├── APP_FOLDER_STRUCTURE.md           ← This file
└── BATCH_WISE_SCREEN_ANALYSIS.md     ← Analysis breakdown
```

