package com.idianfuture.argorithm.presentation.auth.onboarding

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.idianfuture.argorithm.presentation.common.navigation.Route
import com.idianfuture.argorithm.presentation.common.ui.ARgorithmButton
import com.idianfuture.argorithm.presentation.common.ui.ARgorithmProgressBar
import com.idianfuture.argorithm.ui.theme.*

@Composable
fun OnboardingScreen(navController: NavHostController) {
    var currentStep by remember { mutableStateOf(0) }
    val totalSteps = 3

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBG)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Header with progress
            OnboardingHeader(
                currentStep = currentStep,
                totalSteps = totalSteps,
                onSkip = {
                    navController.navigate(Route.Dashboard.route) {
                        popUpTo(Route.Onboarding.route) { inclusive = true }
                    }
                }
            )

            // Content
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                AnimatedContent(
                    targetState = currentStep,
                    transitionSpec = {
                        slideInHorizontally(initialOffsetX = { if (targetState > initialState) 1000 else -1000 }) togetherWith
                                slideOutHorizontally(targetOffsetX = { if (targetState > initialState) -1000 else 1000 })
                    }
                ) { step ->
                    when (step) {
                        0 -> DisciplinesStep()
                        1 -> BadgesStep()
                        2 -> GoalsStep()
                        else -> DisciplinesStep()
                    }
                }
            }

            // Navigation buttons
            OnboardingFooter(
                currentStep = currentStep,
                totalSteps = totalSteps,
                onNext = { if (currentStep < totalSteps - 1) currentStep++ },
                onPrevious = { if (currentStep > 0) currentStep-- },
                onFinish = {
                    navController.navigate(Route.Dashboard.route) {
                        popUpTo(Route.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }
    }
}

@Composable
private fun OnboardingHeader(
    currentStep: Int,
    totalSteps: Int,
    onSkip: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(SurfaceDark)
            .padding(horizontal = 24.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "ARgorithm",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = CyanNeon
            )

            Text(
                text = "Skip",
                fontSize = 12.sp,
                color = MagentaNeon,
                modifier = Modifier
                    .clickable(onClick = onSkip)
                    .padding(8.dp)
            )
        }

        ARgorithmProgressBar(
            progress = (currentStep + 1) / totalSteps.toFloat()
        )
    }
}

@Composable
private fun DisciplinesStep() {
    val disciplines = listOf(
        Discipline("Circuits", "⚡", CyanNeon),
        Discipline("Robotics", "🤖", MagentaNeon),
        Discipline("CS & IT", "💻", PurpleNeon),
        Discipline("Bio", "🧬", LimeGreen)
    )
    var selectedDisciplines by remember { mutableStateOf(setOf<String>()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Select Your Disciplines",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = TextWhite,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        disciplines.forEach { discipline ->
            DisciplineCard(
                discipline = discipline,
                isSelected = selectedDisciplines.contains(discipline.name),
                onSelect = {
                    selectedDisciplines = if (selectedDisciplines.contains(discipline.name)) {
                        selectedDisciplines - discipline.name
                    } else {
                        selectedDisciplines + discipline.name
                    }
                },
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
    }
}

@Composable
private fun BadgesStep() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Earn Badges & Climb the Leaderboard",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = TextWhite,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // Trophy Icon (Simplified)
        Box(
            modifier = Modifier
                .size(120.dp)
                .background(GoldenYellow.copy(alpha = 0.1f), RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "🏆",
                fontSize = 80.sp
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Gamify your learning experience by collecting rare badges and climbing the global ranks as you master complex data structures.",
            fontSize = 14.sp,
            color = TextGray,
            modifier = Modifier.padding(horizontal = 8.dp)
        )
    }
}

@Composable
private fun GoalsStep() {
    var selectedGoal by remember { mutableStateOf<String?>(null) }

    val goals = listOf(
        "Quick Mastery",
        "Deep Understanding",
        "Competitive Ranking"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "What's Your Learning Goal?",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = TextWhite,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        goals.forEach { goal ->
            GoalOption(
                goal = goal,
                isSelected = selectedGoal == goal,
                onSelect = { selectedGoal = goal },
                modifier = Modifier.padding(vertical = 12.dp)
            )
        }
    }
}

@Composable
private fun DisciplineCard(
    discipline: Discipline,
    isSelected: Boolean,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(80.dp)
            .background(
                if (isSelected) discipline.color.copy(alpha = 0.2f) else SurfaceDark,
                RoundedCornerShape(12.dp)
            )
            .border(
                2.dp,
                if (isSelected) discipline.color else TextDarkGray.copy(alpha = 0.3f),
                RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onSelect)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(text = discipline.icon, fontSize = 32.sp)
                Text(
                    text = discipline.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextWhite
                )
            }

            if (isSelected) {
                Icon(
                    Icons.Default.Check,
                    contentDescription = null,
                    tint = discipline.color,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

@Composable
private fun GoalOption(
    goal: String,
    isSelected: Boolean,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(
                if (isSelected) CyanNeon.copy(alpha = 0.2f) else SurfaceDark,
                RoundedCornerShape(12.dp)
            )
            .border(
                2.dp,
                if (isSelected) CyanNeon else TextDarkGray.copy(alpha = 0.3f),
                RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onSelect)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = goal,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextWhite
        )
    }
}

@Composable
private fun OnboardingFooter(
    currentStep: Int,
    totalSteps: Int,
    onNext: () -> Unit,
    onPrevious: () -> Unit,
    onFinish: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(SurfaceDark)
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ARgorithmButton(
            text = if (currentStep == totalSteps - 1) "Get Started" else "Next",
            onClick = { if (currentStep == totalSteps - 1) onFinish() else onNext() }
        )

        if (currentStep > 0) {
            Text(
                text = "← Previous",
                fontSize = 14.sp,
                color = TextGray,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .clickable(onClick = onPrevious)
                    .padding(8.dp)
            )
        }
    }
}

private data class Discipline(
    val name: String,
    val icon: String,
    val color: Color
)
