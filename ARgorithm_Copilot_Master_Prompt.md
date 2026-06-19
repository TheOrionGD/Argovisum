# ARgorithm — GitHub Copilot Master Prompt (Refined)
### Native Kotlin Android + ARCore/Sceneview + Node.js/Express + MongoDB Atlas
### Project: `argorithm` | Package: `com.idianfuture.argorithm`

---

> **HOW TO USE THIS DOCUMENT**
> - Android Studio project is already created (do not recreate it)
> - Open Copilot Chat: `Ctrl+Shift+I`
> - Paste the **SESSION OPENER** first in every new chat session
> - Then paste **one section at a time**
> - Always sync Gradle and confirm **BUILD SUCCESSFUL** before the next section
> - Never paste two sections in the same message

---

## SESSION OPENER
### Paste this every time you open a new Copilot Chat session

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

---

## SECTION 1 — Gradle Configuration & Dependencies
### Prerequisite: Android Studio project created, first Gradle sync done

```
SECTION 1 TASK — Configure Gradle for all ARgorithm dependencies.
Follow all 10 rules. Do not create any .kt files in this section.

STEP 1 — local.properties
Open local.properties (root folder).
ADD these lines below the existing sdk.dir line. Do not touch sdk.dir:

BACKEND_BASE_URL="http://10.0.2.2:5000/api/"
KEYSTORE_PATH=
KEYSTORE_PASSWORD=
KEY_ALIAS=
KEY_PASSWORD=

STEP 2 — Project-level build.gradle.kts
Open the ROOT build.gradle.kts (not app-level).
In plugins {} block ADD only:
    id("com.google.dagger.hilt.android") version "2.50" apply false
Do not touch anything else.

STEP 3 — settings.gradle.kts
Open settings.gradle.kts.
Inside dependencyResolutionManagement { repositories {} } ADD:
    maven { url = uri("https://jitpack.io") }
Do not touch anything else.

STEP 4 — App-level build.gradle.kts
Open app/build.gradle.kts.

4a. In plugins {} block ADD:
    id("kotlin-kapt")
    id("com.google.dagger.hilt.android")
    id("kotlin-parcelize")

4b. ABOVE the android {} block ADD:
    val localProps = java.util.Properties()
    val localPropsFile = rootProject.file("local.properties")
    if (localPropsFile.exists()) {
        localProps.load(localPropsFile.inputStream())
    }

4c. Inside android { defaultConfig {} } ADD:
    buildConfigField(
        "String", "BASE_URL",
        localProps.getProperty("BACKEND_BASE_URL",
            "\"http://10.0.2.2:5000/api/\"")
    )

4d. Inside android {} ADD:
    buildFeatures { buildConfig = true }

4e. Set these inside android { defaultConfig {} }:
    minSdk = 26
    targetSdk = 34
    compileSdk = 34

4f. In dependencies {} ADD all of the following.
    Do NOT remove any existing lines:

    // ARCore + Sceneview
    implementation("io.github.sceneview:arsceneview:2.2.1")
    implementation("com.google.ar:core:1.42.0")

    // Retrofit2 + OkHttp
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    // Room
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    kapt("androidx.room:room-compiler:2.6.1")

    // Hilt
    implementation("com.google.dagger:hilt-android:2.50")
    kapt("com.google.dagger:hilt-android-compiler:2.50")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")

    // Lifecycle
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-common-java8:2.7.0")

    // Navigation
    implementation("androidx.navigation:navigation-fragment-ktx:2.7.6")
    implementation("androidx.navigation:navigation-ui-ktx:2.7.6")

    // DataStore
    implementation("androidx.datastore:datastore-preferences:1.0.0")

    // Lottie (badge animations)
    implementation("com.airbnb.android:lottie:6.3.0")

    // Glide (profile photos)
    implementation("com.github.bumptech.glide:glide:4.16.0")
    kapt("com.github.bumptech.glide:compiler:4.16.0")

    // MPAndroidChart (telemetry graphs)
    implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")

    // Gson
    implementation("com.google.code.gson:gson:2.10.1")

    // Standard AndroidX
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.fragment:fragment-ktx:1.6.2")
    implementation("androidx.activity:activity-ktx:1.8.2")

Show me the complete modified app/build.gradle.kts when done.
Then tell me to click Sync Now in Android Studio before Section 2.
```

---

## SECTION 2 — Core Utility Classes
### Prerequisite: Gradle sync shows BUILD SUCCESSFUL

```
SECTION 2 TASK — Create 5 core utility files.
Package base: com.idianfuture.argorithm.utils
One file at a time. State full path before each file. Wait for "next file".

FILE 1
Path: app/src/main/java/com/idianfuture/argorithm/utils/Constants.kt

object Constants {
    val BASE_URL = BuildConfig.BASE_URL
    const val TOKEN_KEY = "argorithm_jwt_token"
    const val USER_ID_KEY = "argorithm_user_id"
    const val PREFS_NAME = "argorithm_prefs"

    // Badge tier thresholds
    const val GOLD_SCORE = 100
    const val GOLD_TIME = 60
    const val SILVER_SCORE = 80
    const val SILVER_TIME = 90
    const val BRONZE_SCORE = 60
    const val PASS_SCORE = 60

    // XP per badge tier
    const val XP_GOLD = 100
    const val XP_SILVER = 75
    const val XP_BRONZE = 50
    const val XP_PER_LEVEL = 500
}

FILE 2
Path: app/src/main/java/com/idianfuture/argorithm/utils/NetworkResult.kt

sealed class NetworkResult<T>(
    val data: T? = null,
    val message: String? = null,
    val statusCode: Int? = null
) {
    class Success<T>(data: T) : NetworkResult<T>(data)
    class Error<T>(
        message: String,
        data: T? = null,
        statusCode: Int? = null
    ) : NetworkResult<T>(data, message, statusCode)
    class Loading<T> : NetworkResult<T>()
}

FILE 3
Path: app/src/main/java/com/idianfuture/argorithm/utils/Extensions.kt

Include:
- View.visible() / gone() / invisible()
- Context.showToast(msg: String)
- String.isValidEmail() using Patterns.EMAIL_ADDRESS
- String.isValidPassword() — returns true if length >= 6
- String.isValidUsername() — no spaces, length >= 3
- Int.toXpLevel() — returns level = (this / 500) + 1
- View.enable() / disable() with alpha change
- Fragment.hideKeyboard()

FILE 4
Path: app/src/main/java/com/idianfuture/argorithm/utils/SessionManager.kt

Use Jetpack DataStore Preferences.
Implement as @Singleton class injected via Hilt.
Constructor: @Inject constructor(@ApplicationContext context: Context)
Use preferencesDataStore delegate with name "argorithm_session"

Keys:
- TOKEN_KEY = stringPreferencesKey("jwt_token")
- USER_ID_KEY = stringPreferencesKey("user_id")
- ONBOARDING_KEY = booleanPreferencesKey("onboarding_done")

Functions (all suspend or returning Flow):
- suspend fun saveToken(token: String)
- fun getToken(): Flow<String?>
- suspend fun saveUserId(id: String)
- fun getUserId(): Flow<String?>
- suspend fun setOnboardingDone()
- fun isOnboardingDone(): Flow<Boolean>
- fun isLoggedIn(): Flow<Boolean> — true if token is not null/empty
- suspend fun clearSession() — clears token and userId only

FILE 5
Path: app/src/main/java/com/idianfuture/argorithm/utils/ARgorithmApp.kt

@HiltAndroidApp
class ARgorithmApp : Application()

After creating File 5, open AndroidManifest.xml and ADD ONLY:
android:name=".ARgorithmApp"
to the existing <application> tag. Do not change any other attribute.

After all 5 files: run Build → Make Project.
Confirm BUILD SUCCESSFUL before Section 3.
```

---

## SECTION 3 — Data Transfer Objects (DTOs)
### Prerequisite: Section 2 BUILD SUCCESSFUL

```
SECTION 3 TASK — Create all Request and Response DTO data classes.
These are plain Kotlin data classes with @SerializedName annotations.
No logic, no functions — only data fields.
Base package: com.idianfuture.argorithm.data.remote.dto

Create these folders first, then files one at a time:
  data/remote/dto/request/
  data/remote/dto/response/

REQUEST DTOs:

FILE 1 — LoginRequest.kt
data class LoginRequest(
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String
)

FILE 2 — RegisterRequest.kt
data class RegisterRequest(
    @SerializedName("name") val name: String,
    @SerializedName("email") val email: String,
    @SerializedName("username") val username: String,
    @SerializedName("password") val password: String
)

FILE 3 — UpdateProfileRequest.kt
Fields: name, institution, country (String),
        yearOfStudy (Int),
        primaryDomain, learningGoal (String),
        selectedDomains (List<String>),
        profilePhoto (String)
All with @SerializedName matching snake_case backend fields.

FILE 4 — QuizSubmitRequest.kt
Fields: algorithmId (String), score (Int),
        totalQuestions (Int), timeTaken (Int)

RESPONSE DTOs:

FILE 5 — AuthResponse.kt
Fields: id, name, email, username, token (String)
@SerializedName("_id") for id field.

FILE 6 — UserResponse.kt
Fields: id, name, email, username, profilePhoto,
        institution, country (String),
        yearOfStudy, xp, level, streakCount (Int),
        primaryDomain, learningGoal (String),
        selectedDomains (List<String>)
@SerializedName("_id") for id field.

FILE 7 — AlgorithmResponse.kt
Fields: id, name, domain, complexity,
        difficulty, description, formula (String),
        pseudoCode (List<String>)
@SerializedName("_id") for id field.

FILE 8 — BadgeResponse.kt
Fields: id, algorithmId, algorithmName,
        domain, tier (String),
        accuracy, timeTaken (Int),
        earnedAt (String)
@SerializedName("_id") for id field.

FILE 9 — QuizResultResponse.kt
Fields: id, algorithmId (String),
        score, totalQuestions, timeTaken (Int),
        passed (Boolean),
        badgeAwarded (String),
        xpGained (Int),
        createdAt (String)

FILE 10 — LeaderboardResponse.kt
Fields: rank (Int),
        userId, name, username, profilePhoto (String),
        totalBadges, xp (Int),
        fastestTime (Int),
        primaryDomain (String)

FILE 11 — UserStatsResponse.kt
Fields: xp, level, streakCount,
        totalBadges, studyMinutes (Int),
        lastActiveDate (String)

After all files: Build → Make Project → confirm BUILD SUCCESSFUL.
```

---

## SECTION 4 — Retrofit API Service Interfaces
### Prerequisite: Section 3 BUILD SUCCESSFUL

```
SECTION 4 TASK — Create 5 Retrofit API service interfaces.
Base package: com.idianfuture.argorithm.data.remote.api
All functions are suspend functions returning Response<T>.

FILE 1
Path: .../data/remote/api/AuthApiService.kt

interface AuthApiService {
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @GET("auth/me")
    suspend fun getMe(): Response<UserResponse>
}

FILE 2
Path: .../data/remote/api/UserApiService.kt

interface UserApiService {
    @GET("users/profile")
    suspend fun getProfile(): Response<UserResponse>

    @PUT("users/profile")
    suspend fun updateProfile(
        @Body request: UpdateProfileRequest
    ): Response<UserResponse>

    @GET("users/badges")
    suspend fun getBadges(): Response<List<BadgeResponse>>

    @GET("users/stats")
    suspend fun getStats(): Response<UserStatsResponse>
}

FILE 3
Path: .../data/remote/api/AlgorithmApiService.kt

interface AlgorithmApiService {
    @GET("algorithms")
    suspend fun getAllAlgorithms(
        @Query("domain") domain: String? = null
    ): Response<List<AlgorithmResponse>>

    @GET("algorithms/{id}")
    suspend fun getAlgorithmById(
        @Path("id") id: String
    ): Response<AlgorithmResponse>
}

FILE 4
Path: .../data/remote/api/QuizApiService.kt

interface QuizApiService {
    @POST("quiz/submit")
    suspend fun submitQuiz(
        @Body request: QuizSubmitRequest
    ): Response<QuizResultResponse>

    @GET("quiz/history")
    suspend fun getQuizHistory(): Response<List<QuizResultResponse>>
}

FILE 5
Path: .../data/remote/api/LeaderboardApiService.kt

interface LeaderboardApiService {
    @GET("leaderboard")
    suspend fun getLeaderboard(
        @Query("filter") filter: String = "weekly"
    ): Response<List<LeaderboardResponse>>
}

After all files: Build → Make Project → confirm BUILD SUCCESSFUL.
```

---

## SECTION 5 — Hilt Dependency Injection Modules
### Prerequisite: Section 4 BUILD SUCCESSFUL

```
SECTION 5 TASK — Create 3 Hilt DI modules.
Base package: com.idianfuture.argorithm.di
All modules use @Module @InstallIn(SingletonComponent::class).

FILE 1
Path: .../di/NetworkModule.kt

Provide the following as @Singleton beans:

1. AuthInterceptor (inner class or separate file):
   Implements Interceptor.
   In intercept(): read token from SessionManager
   using runBlocking { sessionManager.getToken().first() }
   If token is not null/empty, add header:
   "Authorization" to "Bearer $token"
   Proceed with modified request.

2. OkHttpClient:
   Add AuthInterceptor
   Add HttpLoggingInterceptor at BODY level
   (only when BuildConfig.DEBUG is true)
   connectTimeout 30 seconds
   readTimeout 30 seconds
   writeTimeout 30 seconds

3. Retrofit instance:
   baseUrl: BuildConfig.BASE_URL
   (read from BuildConfig — never hardcoded)
   GsonConverterFactory
   OkHttpClient above

4. All 5 ApiService interfaces created from the
   Retrofit instance via retrofit.create(XApiService::class.java)

FILE 2
Path: .../di/DatabaseModule.kt

Provide:
1. AppDatabase as @Singleton:
   Room.databaseBuilder(context, AppDatabase::class.java, "argorithm_db")
   .fallbackToDestructiveMigration()
   .build()

2. UserDao, BadgeDao, SessionDao
   — each provided from the AppDatabase @Singleton

FILE 3
Path: .../di/RepositoryModule.kt

Use @Binds to bind each Repository interface
to its implementation:
- AuthRepository → AuthRepositoryImpl
- UserRepository → UserRepositoryImpl
- AlgorithmRepository → AlgorithmRepositoryImpl
- QuizRepository → QuizRepositoryImpl
- LeaderboardRepository → LeaderboardRepositoryImpl
All bound as @Singleton.

After all files: Build → Make Project → confirm BUILD SUCCESSFUL.
```

---

## SECTION 6 — Room Local Database
### Prerequisite: Section 5 BUILD SUCCESSFUL

```
SECTION 6 TASK — Create Room entities, DAOs, and AppDatabase.
Base package: com.idianfuture.argorithm.data.local

FILE 1
Path: .../data/local/entities/UserEntity.kt

@Entity(tableName = "users")
Fields:
@PrimaryKey val id: String
val name: String
val email: String
val username: String
val profilePhoto: String
val institution: String
val country: String
val yearOfStudy: Int
val primaryDomain: String
val learningGoal: String
val xp: Int
val level: Int
val streakCount: Int
val selectedDomains: String  // stored as JSON string

FILE 2
Path: .../data/local/entities/BadgeEntity.kt

@Entity(tableName = "badges")
Fields:
@PrimaryKey val id: String
val algorithmId: String
val algorithmName: String
val domain: String
val tier: String           // "Gold" | "Silver" | "Bronze"
val accuracy: Int
val timeTaken: Int
val earnedAt: String

FILE 3
Path: .../data/local/entities/SessionEntity.kt

@Entity(tableName = "algo_sessions")
Fields:
@PrimaryKey val algorithmId: String
val algorithmName: String
val lastStep: Int
val totalSteps: Int
val completed: Boolean
val updatedAt: Long        // System.currentTimeMillis()

FILE 4
Path: .../data/local/dao/UserDao.kt

@Dao interface UserDao {
    @Query("SELECT * FROM users LIMIT 1")
    fun getUser(): Flow<UserEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    @Query("DELETE FROM users")
    suspend fun clearUser()
}

FILE 5
Path: .../data/local/dao/BadgeDao.kt

@Dao interface BadgeDao {
    @Query("SELECT * FROM badges ORDER BY earnedAt DESC")
    fun getAllBadges(): Flow<List<BadgeEntity>>

    @Query("SELECT COUNT(*) FROM badges")
    suspend fun getBadgeCount(): Int

    @Query("SELECT COUNT(*) FROM badges WHERE tier = :tier")
    suspend fun getBadgeCountByTier(tier: String): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBadges(badges: List<BadgeEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBadge(badge: BadgeEntity)

    @Query("DELETE FROM badges")
    suspend fun clearBadges()
}

FILE 6
Path: .../data/local/dao/SessionDao.kt

@Dao interface SessionDao {
    @Query("SELECT * FROM algo_sessions WHERE algorithmId = :id")
    suspend fun getSession(id: String): SessionEntity?

    @Query("SELECT * FROM algo_sessions ORDER BY updatedAt DESC")
    fun getAllSessions(): Flow<List<SessionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveSession(session: SessionEntity)

    @Query("DELETE FROM algo_sessions")
    suspend fun clearSessions()
}

FILE 7
Path: .../data/local/AppDatabase.kt

@Database(
    entities = [UserEntity::class, BadgeEntity::class, SessionEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun badgeDao(): BadgeDao
    abstract fun sessionDao(): SessionDao
}

After all files: Build → Make Project → confirm BUILD SUCCESSFUL.
```

---

## SECTION 7 — Repository Layer
### Prerequisite: Section 6 BUILD SUCCESSFUL

```
SECTION 7 TASK — Create 5 Repository implementations.
Each Repository:
- Has an interface file and an implementation file
- Implementation is annotated @Singleton and uses @Inject constructor
- Uses offline-first pattern: emit Room cache immediately,
  fetch from API in background, update cache on success
- Wraps all API calls in try/catch returning NetworkResult

Base package: com.idianfuture.argorithm.data.repository

FILE 1 — AuthRepositoryImpl.kt
Interface: AuthRepository
Functions:
suspend fun login(email, password): NetworkResult<AuthResponse>
  → call AuthApiService.login()
  → on success: SessionManager.saveToken() + saveUserId()
  → return NetworkResult.Success

suspend fun register(name, email, username, password): NetworkResult<AuthResponse>
  → call AuthApiService.register()
  → on success: save token and userId
  → return NetworkResult.Success

suspend fun logout()
  → SessionManager.clearSession()
  → UserDao.clearUser()
  → BadgeDao.clearBadges()
  → SessionDao.clearSessions()

fun isLoggedIn(): Flow<Boolean>
  → delegate to SessionManager.isLoggedIn()

FILE 2 — UserRepositoryImpl.kt
Interface: UserRepository
Functions:
fun getUserProfile(): Flow<UserEntity?>
  → emit UserDao.getUser() immediately (offline cache)
  → in coroutine: fetch UserApiService.getProfile()
  → on success: map UserResponse → UserEntity, call UserDao.insertUser()

suspend fun updateProfile(request: UpdateProfileRequest): NetworkResult<UserResponse>
  → call UserApiService.updateProfile()
  → on success: update Room cache

fun getBadges(): Flow<List<BadgeEntity>>
  → emit BadgeDao.getAllBadges() immediately
  → fetch UserApiService.getBadges() in background
  → map BadgeResponse → BadgeEntity list, call BadgeDao.insertBadges()

suspend fun getStats(): NetworkResult<UserStatsResponse>
  → call UserApiService.getStats()

FILE 3 — AlgorithmRepositoryImpl.kt
Interface: AlgorithmRepository
Functions:
suspend fun getAllAlgorithms(domain: String?): NetworkResult<List<AlgorithmResponse>>
  → call AlgorithmApiService.getAllAlgorithms(domain)

suspend fun getAlgorithmById(id: String): NetworkResult<AlgorithmResponse>
  → call AlgorithmApiService.getAlgorithmById(id)

FILE 4 — QuizRepositoryImpl.kt
Interface: QuizRepository
Functions:
suspend fun submitQuiz(request: QuizSubmitRequest): NetworkResult<QuizResultResponse>
  → call QuizApiService.submitQuiz()
  → on success: if badgeAwarded != "None", call BadgeDao.insertBadge()
  → refresh UserDao cache by calling UserApiService.getProfile()

suspend fun getQuizHistory(): NetworkResult<List<QuizResultResponse>>
  → call QuizApiService.getQuizHistory()

FILE 5 — LeaderboardRepositoryImpl.kt
Interface: LeaderboardRepository
Functions:
suspend fun getLeaderboard(filter: String): NetworkResult<List<LeaderboardResponse>>
  → call LeaderboardApiService.getLeaderboard(filter)

HELPER — Create a safeApiCall wrapper function in utils/:
Path: .../utils/SafeApiCall.kt

suspend fun <T> safeApiCall(apiCall: suspend () -> Response<T>): NetworkResult<T> {
    return try {
        val response = apiCall()
        if (response.isSuccessful) {
            NetworkResult.Success(response.body()!!)
        } else {
            NetworkResult.Error(
                message = response.errorBody()?.string() ?: "Server error",
                statusCode = response.code()
            )
        }
    } catch (e: Exception) {
        NetworkResult.Error(message = e.localizedMessage ?: "Network error")
    }
}

Use safeApiCall {} wrapper inside every repository API call.

After all files: Build → Make Project → confirm BUILD SUCCESSFUL.
```

---

## SECTION 8 — Domain Models & Use Cases
### Prerequisite: Section 7 BUILD SUCCESSFUL

```
SECTION 8 TASK — Create domain models and use case classes.
Base package: com.idianfuture.argorithm.domain

DOMAIN MODELS (plain Kotlin data classes, no Android imports):

FILE 1 — domain/model/User.kt
data class User(
    val id: String,
    val name: String,
    val email: String,
    val username: String,
    val profilePhoto: String,
    val institution: String,
    val country: String,
    val yearOfStudy: Int,
    val primaryDomain: String,
    val learningGoal: String,
    val xp: Int,
    val level: Int,
    val streakCount: Int,
    val selectedDomains: List<String>
)

FILE 2 — domain/model/Algorithm.kt
data class Algorithm(
    val id: String,
    val name: String,
    val domain: String,
    val complexity: String,
    val difficulty: String,
    val description: String,
    val pseudoCode: List<String>,
    val formula: String
)

FILE 3 — domain/model/Badge.kt
data class Badge(
    val id: String,
    val algorithmId: String,
    val algorithmName: String,
    val domain: String,
    val tier: String,
    val accuracy: Int,
    val timeTaken: Int,
    val earnedAt: String
)

FILE 4 — domain/model/QuizResult.kt
data class QuizResult(
    val id: String,
    val algorithmId: String,
    val score: Int,
    val totalQuestions: Int,
    val timeTaken: Int,
    val passed: Boolean,
    val badgeAwarded: String,
    val xpGained: Int
)

FILE 5 — domain/model/LeaderboardEntry.kt
data class LeaderboardEntry(
    val rank: Int,
    val userId: String,
    val name: String,
    val username: String,
    val profilePhoto: String,
    val totalBadges: Int,
    val xp: Int,
    val fastestTime: Int,
    val primaryDomain: String
)

USE CASES:

FILE 6 — domain/usecase/LoginUseCase.kt
class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String) =
        authRepository.login(email, password)
}

FILE 7 — domain/usecase/RegisterUseCase.kt
Same pattern for register(name, email, username, password).

FILE 8 — domain/usecase/GetAlgorithmsUseCase.kt
suspend operator fun invoke(domain: String?) =
    algorithmRepository.getAllAlgorithms(domain)

FILE 9 — domain/usecase/SubmitQuizUseCase.kt
suspend operator fun invoke(request: QuizSubmitRequest) =
    quizRepository.submitQuiz(request)

FILE 10 — domain/usecase/GetLeaderboardUseCase.kt
suspend operator fun invoke(filter: String) =
    leaderboardRepository.getLeaderboard(filter)

After all files: Build → Make Project → confirm BUILD SUCCESSFUL.
```

---

## SECTION 9 — ViewModels
### Prerequisite: Section 8 BUILD SUCCESSFUL

```
SECTION 9 TASK — Create all ViewModels.
All ViewModels:
- Annotated @HiltViewModel
- Constructor annotated @Inject
- Use viewModelScope.launch for all coroutine calls
- Expose state via MutableStateFlow / StateFlow (prefer over LiveData)
- Include input validation before API calls
- Include loading, success, and error states

Base package: com.idianfuture.argorithm.presentation

FILE 1 — auth/LoginViewModel.kt
Inject: LoginUseCase, SessionManager
StateFlow: loginState: StateFlow<NetworkResult<AuthResponse>?>
Function: fun login(email: String, password: String)
Validation:
  - email.isValidEmail() → emit Error "Invalid email format"
  - password.isValidPassword() → emit Error "Password too short"
  - else: emit Loading → call LoginUseCase → emit result

FILE 2 — auth/RegisterViewModel.kt
Inject: RegisterUseCase
StateFlow: registerState
Function: fun register(name, email, username, password, confirmPassword)
Validation:
  - name.isBlank() → "Name is required"
  - email.isValidEmail() → "Invalid email"
  - username.isValidUsername() → "Username invalid"
  - password.isValidPassword() → "Password too short"
  - password != confirmPassword → "Passwords do not match"
  - else: emit Loading → call RegisterUseCase → emit result

FILE 3 — profile/ProfileSetupViewModel.kt
Inject: UserRepository
Shared across 3 setup steps using activityViewModels().
Hold collected form data in StateFlow:
  - name, institution, country, yearOfStudy
  - primaryDomain, selectedDomains, learningGoal
Function: fun updateProfile() — calls UserRepository.updateProfile()
StateFlow: updateState: StateFlow<NetworkResult<UserResponse>?>

FILE 4 — dashboard/DomainViewModel.kt
Inject: UserRepository, AlgorithmRepository
StateFlow: userProfile: StateFlow<UserEntity?>
  — collects from UserRepository.getUserProfile()
StateFlow: algorithmsByDomain: StateFlow<NetworkResult<List<AlgorithmResponse>>?>
Function: fun loadAlgorithms(domain: String)

FILE 5 — algorithm/AlgorithmViewModel.kt
Inject: AlgorithmRepository, SessionDao
StateFlow: algorithms: StateFlow<NetworkResult<List<AlgorithmResponse>>?>
StateFlow: selectedAlgorithm: StateFlow<AlgorithmResponse?>
StateFlow: sessionProgress: StateFlow<SessionEntity?>
Function: fun loadAlgorithms(domain: String)
Function: fun selectAlgorithm(id: String)
Function: fun saveProgress(algorithmId: String, step: Int, total: Int)
  — calls SessionDao.saveSession()

FILE 6 — quiz/QuizViewModel.kt
Inject: SubmitQuizUseCase, UserRepository
StateFlow: quizResultState: StateFlow<NetworkResult<QuizResultResponse>?>
Function: fun submitQuiz(algorithmId, score, totalQuestions, timeTaken)
  — emits Loading → calls SubmitQuizUseCase → emits result
  — on success: if xpGained > 0, trigger profile refresh

FILE 7 — profile/ProfileViewModel.kt
Inject: UserRepository
StateFlow: userProfile: StateFlow<UserEntity?>
  — collects from UserRepository.getUserProfile()
StateFlow: badges: StateFlow<List<BadgeEntity>>
  — collects from UserRepository.getBadges()
StateFlow: statsState: StateFlow<NetworkResult<UserStatsResponse>?>
Function: fun refreshAll() — refreshes profile + badges from API

FILE 8 — leaderboard/LeaderboardViewModel.kt
Inject: GetLeaderboardUseCase, SessionManager
StateFlow: leaderboardState: StateFlow<NetworkResult<List<LeaderboardResponse>>?>
StateFlow: currentUserId: StateFlow<String?>
  — collects from SessionManager.getUserId()
Function: fun loadLeaderboard(filter: String = "weekly")

After all files: Build → Make Project → confirm BUILD SUCCESSFUL.
```

---

## SECTION 10 — Wire Activities to ViewModels
### Prerequisite: Section 9 BUILD SUCCESSFUL

```
SECTION 10 TASK — Connect every Activity to its ViewModel.
XML layouts already exist — do NOT modify any layout XML file.
Only modify the .kt Activity/Fragment files.

RULES FOR EVERY ACTIVITY:
1. Add @AndroidEntryPoint annotation above the class
2. Inject ViewModel: private val viewModel: XViewModel by viewModels()
   (use activityViewModels() for shared ViewModels like ProfileSetupViewModel)
3. Observe StateFlow in lifecycleScope.launch { repeatOnLifecycle(STARTED) {} }
4. Remove ALL hardcoded strings, mock lists, static data
5. Every loading state must show a ProgressBar or shimmer
6. Every error state must show a Toast or Snackbar with the message

Apply to each Activity in this exact order:

--- SplashActivity ---
Collect SessionManager.isLoggedIn() once.
Also collect SessionManager.isOnboardingDone() once.
If not logged in AND onboarding not done → OnboardingActivity
If not logged in AND onboarding done → LoginActivity
If logged in → DomainSelectorActivity
Also run ARCore availability check:
  ArCoreApk.getInstance().checkAvailability(this)
  If UNSUPPORTED_DEVICE → show AlertDialog "AR Not Supported" → finish()

--- OnboardingActivity ---
On "Get Started" button click:
  viewModelScope / lifecycleScope:
  sessionManager.setOnboardingDone()
  navigate to LoginActivity

--- LoginActivity ---
On login button click: viewModel.login(emailField.text, passwordField.text)
Collect loginState:
  Loading → show progress, disable button
  Success → save complete, navigate to DomainSelectorActivity
  Error → hide progress, enable button, show Snackbar(message)

--- RegisterActivity ---
On register button click: viewModel.register(all fields)
Collect registerState:
  Loading → show progress
  Success → navigate to ProfileSetupActivity (Step 1)
  Error → show Snackbar(message)

--- ProfileSetupActivity (3 fragments, shared ViewModel) ---
Step 1 (institution, country, yearOfStudy chips):
  Save to shared ProfileSetupViewModel state on Next
Step 2 (domain grid — multi-select cards):
  Save selectedDomains list to shared ViewModel on Next
Step 3 (goal selection):
  Save learningGoal to shared ViewModel
  On "Complete Setup" button: viewModel.updateProfile()
  Collect updateState:
    Success → navigate to DomainSelectorActivity
    Error → show Snackbar

--- DomainSelectorActivity ---
Collect userProfile: bind user.name to greeting TextView
Collect algorithmsByDomain: group by domain, bind badge counts
  to each domain card's progress bar and badge count text
On domain card click: navigate to AlgorithmSelectorActivity
  passing domain string as Intent extra "DOMAIN_KEY"

--- AlgorithmSelectorActivity ---
Receive "DOMAIN_KEY" from Intent extras
Call viewModel.loadAlgorithms(domain) in onCreate
Collect algorithms state → bind to RecyclerView adapter
Each card shows: name, complexity, difficulty, highest badge tier
  (query from local BadgeDao by algorithmId)
On card click: navigate to SandboxConfigActivity
  passing algorithmId and algorithmName as Intent extras

--- SandboxConfigActivity ---
Receive algorithmId + algorithmName from Intent
Display algorithm name in toolbar
Collect sessionProgress for this algorithmId from SessionDao
  (show "Resume from Step X" if lastStep > 0)
On "Launch AR" (single): navigate to ARVisualizerActivity
On "Compare" button: navigate to ARCompareActivity
Pass config values (array size, speed) as Intent extras

--- ARVisualizerActivity ---
Receive algorithmId, algorithmName, config from Intent
Display algorithmName in toolbar — never hardcoded
Load pseudoCode from AlgorithmViewModel.selectedAlgorithm
  bind to CodePlaygroundFragment
Load formula from selectedAlgorithm.formula
  bind to FormulaOverlayFragment
On each AR step completion: viewModel.saveProgress(id, step, total)
Bottom overlay buttons: play, pause, step forward, step back, reset
  all control the AR animation state machine only

--- ARCompareActivity ---
Same as ARVisualizerActivity but manages two algorithm instances
Receive algorithmIdA + algorithmIdB from Intent
Display both algorithm names in split labels
Metrics overlay: update comparison values on each step

--- QuizActivity ---
Receive algorithmId + algorithmName from Intent
Display algorithmName in toolbar
On quiz completion: navigate to QuizResultsActivity
  passing algorithmId, score, totalQuestions, timeTaken as extras

--- QuizResultsActivity ---
Receive algorithmId, score, totalQuestions, timeTaken from Intent
On create: viewModel.submitQuiz(algorithmId, score, totalQuestions, timeTaken)
Collect quizResultState:
  Loading → show progress overlay
  Success →
    bind score, timeTaken to TextViews
    play Lottie animation based on badgeAwarded:
      "Gold" → gold_badge.json
      "Silver" → silver_badge.json
      "Bronze" → bronze_badge.json
      "None" → failed_shield.json
    show xpGained text
    if passed: show "View Profile" and "Leaderboard" buttons
    if not passed: show "Retake Quiz" button (navigate back to QuizActivity)
  Error → show Snackbar

--- ProfileActivity ---
Collect userProfile → bind name, level, xp, streakCount
  to their respective TextViews (no hardcoded values)
Collect badges → bind to RecyclerView trophy grid
  each card shows algorithmName, tier icon, earnedAt date
Call viewModel.refreshAll() on create + on swipe-to-refresh

--- LeaderboardActivity ---
Collect currentUserId to know which row to highlight
Tab change (Weekly/Monthly/All Time):
  viewModel.loadLeaderboard(filter)
Collect leaderboardState:
  Success → bind to RecyclerView
    highlight row where entry.userId == currentUserId
    with a cyan border drawable
  Error → show Snackbar

--- SessionSummaryActivity (exit flow) ---
Load stats from UserRepository.getStats()
Bind: studyMinutes, xpGained today, badgesUnlocked today
  all from real API response

--- FarewellActivity (final closing screen) ---
Collect userProfile → bind name to farewell text
All 6 developer LinkedIn buttons open real URLs
Google Form feedback button opens real form URL
"Close App" button → finishAffinity()

After all Activities wired: Build → Make Project.
Run on emulator or device. Confirm all screens navigate correctly.
```

---

## SECTION 11 — AndroidManifest Completion
### Prerequisite: Section 10 BUILD SUCCESSFUL

```
SECTION 11 TASK — Complete AndroidManifest.xml.
Only ADD entries. Never remove existing entries.
Open app/src/main/AndroidManifest.xml.

STEP 1 — Permissions: ADD inside <manifest> before <application>:
<uses-permission android:name="android.permission.INTERNET"/>
<uses-permission android:name="android.permission.CAMERA"/>
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE"/>

STEP 2 — ARCore feature: ADD inside <manifest>:
<uses-feature android:name="android.hardware.camera.ar"
              android:required="true"/>

STEP 3 — ARCore meta-data: ADD inside <application>:
<meta-data android:name="com.google.ar.core"
           android:value="required"/>

STEP 4 — Register ALL Activities. ADD inside <application>:
(Do not re-register MainActivity if it already exists)

<activity android:name=".presentation.onboarding.OnboardingActivity"/>
<activity android:name=".presentation.auth.LoginActivity"/>
<activity android:name=".presentation.auth.RegisterActivity"/>
<activity android:name=".presentation.profile.ProfileSetupActivity"/>
<activity android:name=".presentation.dashboard.DomainSelectorActivity"/>
<activity android:name=".presentation.algorithm.AlgorithmSelectorActivity"/>
<activity android:name=".presentation.algorithm.SandboxConfigActivity"/>
<activity android:name=".presentation.ar.ARVisualizerActivity"/>
<activity android:name=".presentation.ar.ARCompareActivity"/>
<activity android:name=".presentation.ar.CodeSandboxActivity"/>
<activity android:name=".presentation.quiz.QuizActivity"/>
<activity android:name=".presentation.quiz.QuizResultsActivity"/>
<activity android:name=".presentation.profile.ProfileActivity"/>
<activity android:name=".presentation.leaderboard.LeaderboardActivity"/>
<activity android:name=".presentation.exit.SessionSummaryActivity"/>
<activity android:name=".presentation.exit.FarewellActivity"/>

STEP 5 — Make SplashActivity the launcher:
Ensure SplashActivity (or MainActivity acting as splash) has:
<intent-filter>
    <action android:name="android.intent.action.MAIN"/>
    <category android:name="android.intent.category.LAUNCHER"/>
</intent-filter>

STEP 6 — Network security (required for HTTP on emulator):
Create file: app/src/main/res/xml/network_security_config.xml
Content:
<?xml version="1.0" encoding="utf-8"?>
<network-security-config>
    <domain-config cleartextTrafficPermitted="true">
        <domain includeSubdomains="true">10.0.2.2</domain>
        <domain includeSubdomains="true">localhost</domain>
    </domain-config>
</network-security-config>

Then in AndroidManifest.xml <application> tag ADD:
android:networkSecurityConfig="@xml/network_security_config"

After all changes: Build → Make Project → confirm BUILD SUCCESSFUL.
```

---

## SECTION 12 — Node.js + Express + MongoDB Atlas Backend
### Prerequisite: Section 11 BUILD SUCCESSFUL | Run inside backend/ folder

```
SECTION 12 TASK — Build the complete backend inside the backend/ folder.
This is a separate Node.js project inside the argorithm root.
Open a terminal → cd argorithm/backend
All files go inside the backend/ folder.

STEP 1 — Initialize and install packages:
Run: npm init -y
Run: npm install express mongoose dotenv bcryptjs jsonwebtoken cors express-async-handler morgan
Run: npm install --save-dev nodemon

STEP 2 — backend/.gitignore:
node_modules/
.env
*.log

STEP 3 — backend/.env (never commit this file):
PORT=5000
NODE_ENV=development
MONGODB_URI=mongodb+srv://<username>:<password>@cluster0.xxxxx.mongodb.net/algorithmDB?retryWrites=true&w=majority
JWT_SECRET=replace_with_long_random_secret_string_min_32_chars
JWT_EXPIRES_IN=30d

STEP 4 — backend/.env.example (safe to commit):
PORT=
NODE_ENV=
MONGODB_URI=
JWT_SECRET=
JWT_EXPIRES_IN=

STEP 5 — backend/config/db.js:
connectDB() using mongoose.connect(process.env.MONGODB_URI)
On success: console.log connected host
On error: console.error + process.exit(1)
Never hardcode connection string.

STEP 6 — backend/utils/generateToken.js:
jwt.sign({ id: userId }, process.env.JWT_SECRET,
  { expiresIn: process.env.JWT_EXPIRES_IN })
Return the signed token.

STEP 7 — backend/models/ (5 files):

User.js schema fields:
name, email (unique), username (unique),
password (min 6, hashed), profilePhoto,
institution, country, yearOfStudy (Number),
primaryDomain, learningGoal,
selectedDomains ([String]),
xp (default 0), level (default 1),
streakCount (default 0), lastActiveDate,
createdAt (default Date.now)
Pre-save hook: hash password with bcryptjs if modified
Method: matchPassword(entered) → bcrypt.compare

Algorithm.js schema fields:
name, domain, complexity, difficulty (enum Easy/Medium/Hard),
description, formula, pseudoCode ([String]),
isActive (default true)

Badge.js schema fields:
userId (ref User), algorithmId (ref Algorithm),
tier (enum Gold/Silver/Bronze),
accuracy (Number), timeTaken (Number),
earnedAt (default Date.now)

QuizResult.js schema fields:
userId (ref User), algorithmId (ref Algorithm),
score, totalQuestions, timeTaken (Number),
passed (Boolean), badgeAwarded (String),
xpGained (Number), attemptNumber (default 1),
createdAt (default Date.now)

Session.js schema fields:
userId (ref User), algorithmId (ref Algorithm),
lastStep (default 0), totalSteps (Number),
completed (default false),
updatedAt (default Date.now)

STEP 8 — backend/middleware/authMiddleware.js:
Extract Bearer token from Authorization header.
jwt.verify with process.env.JWT_SECRET
Attach decoded user to req.user (fetch from DB, exclude password)
Return 401 if missing or invalid.

STEP 9 — backend/controllers/ (5 files):

authController.js:
registerUser: check email+username unique → User.create()
  → return { id, name, email, username, token }
loginUser: find by email → matchPassword()
  → return full user + token
  → on fail: 401 "Invalid credentials"
getMe: return req.user (from protect middleware)

userController.js:
getProfile: return req.user
updateProfile: update fields → return updated user
getBadges: Badge.find({userId}).populate algorithmId name+domain
getStats: return xp, level, streakCount, totalBadges, studyMinutes

algorithmController.js:
getAllAlgorithms: optional ?domain filter → return active algorithms
getAlgorithmById: return single algorithm by id

quizController.js:
submitQuiz: accept algorithmId, score, totalQuestions, timeTaken
  Calculate passed = score >= 60
  Calculate badgeAwarded:
    score===100 AND timeTaken<=60 → "Gold" → xpGained=100
    score>=80 AND timeTaken<=90 → "Silver" → xpGained=75
    score>=60 → "Bronze" → xpGained=50
    else → "None" → xpGained=0
  Save QuizResult
  If badge !== "None": create Badge, add XP to user
    user.level = Math.floor(user.xp / 500) + 1
  Return { passed, badgeAwarded, xpGained, score, quizResult }
getQuizHistory: return all QuizResults for req.user sorted desc

leaderboardController.js:
getLeaderboard: filter param weekly/monthly/alltime
  Aggregate Badge collection by userId
  Count badges, sum user XP
  Populate user name, username, profilePhoto
  Return top 50 sorted by totalBadges desc, xp desc

STEP 10 — backend/routes/ (5 files):
authRoutes: POST /register, POST /login, GET /me (protect)
userRoutes: all routes protected
algorithmRoutes: GET / and GET /:id (public)
quizRoutes: all protected
leaderboardRoutes: GET / (public)

STEP 11 — backend/seed/algorithmSeed.js:
Create seed data for all 20 ARgorithm algorithms.
Include for each: name, domain, complexity, difficulty,
description, formula, pseudoCode array.
All 7 domains covered (CS/IT, Electrical, Robotics,
Mechanical/Civil, Chemical, Data Science, Applied Math).
Run with: node backend/seed/algorithmSeed.js

STEP 12 — backend/server.js:
FIRST LINE: require('dotenv').config()
Then: import express, cors, morgan, connectDB, all routes
Call connectDB()
Middleware: express.json(), cors(), morgan('dev')
Mount routes:
  /api/auth → authRoutes
  /api/users → userRoutes
  /api/algorithms → algorithmRoutes
  /api/quiz → quizRoutes
  /api/leaderboard → leaderboardRoutes
GET / → { message: "ARgorithm API Running ✓", version: "1.0.0" }
Error middleware last (notFound + globalErrorHandler)
app.listen(process.env.PORT)

STEP 13 — backend/package.json scripts:
"start": "node server.js"
"dev": "nodemon server.js"
"seed": "node seed/algorithmSeed.js"

Test the backend:
Run: npm run dev
Open browser: http://localhost:5000
Should show: { "message": "ARgorithm API Running ✓" }
Then run Android emulator and test Login flow end to end.
```

---

## FINAL CHECKLIST — Before Building APK

```
Run through this checklist in Copilot Chat:

Scan every .kt file in the project.
Flag any line that contains:
  - A hardcoded URL string (http:// or https://)
  - A hardcoded password or token string
  - A hardcoded MongoDB connection string
  - Any string starting with "mock" or "test" as actual data
  - Any TODO comment left unimplemented

For each flagged item, show the file path,
line number, and the fix required.

Then confirm:
1. BuildConfig.BASE_URL is the only place the API URL appears
2. local.properties contains all secrets
3. local.properties is listed in .gitignore
4. backend/.env is listed in backend/.gitignore
5. All 16 Activities are registered in AndroidManifest.xml
6. ARCore permission and meta-data are in AndroidManifest.xml
7. networkSecurityConfig.xml exists for emulator HTTP access
8. ARgorithmApp.kt is registered as android:name in manifest
9. All 5 backend routes are mounted in server.js
10. Algorithm seed file covers all 20 algorithms

After all items confirmed clean:
Build → Generate Signed Bundle → APK
for testing on a physical ARCore-supported device.
```

---

*ARgorithm — IDIAN FUTURE Team*
*Technical Lead: Godfrey | Built with Kotlin + ARCore + Sceneview + MongoDB Atlas*
