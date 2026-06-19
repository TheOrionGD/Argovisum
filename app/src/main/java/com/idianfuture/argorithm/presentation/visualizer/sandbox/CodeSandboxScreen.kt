package com.idianfuture.argorithm.presentation.visualizer.sandbox

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.idianfuture.argorithm.presentation.common.ui.ARgorithmCard
import com.idianfuture.argorithm.ui.theme.*
import kotlinx.coroutines.delay

import androidx.lifecycle.viewmodel.compose.viewModel
import com.idianfuture.argorithm.presentation.algorithms.AlgorithmViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CodeSandboxScreen(
    navController: NavHostController,
    algorithmId: String? = "quick_sort",
    viewModel: AlgorithmViewModel = viewModel()
) {
    LaunchedEffect(algorithmId) {
        viewModel.selectAlgorithm(algorithmId ?: "quick_sort")
    }

    val selectedAlgoState = viewModel.selectedAlgorithm.collectAsState()
    val algo = selectedAlgoState.value
    val stepsState = viewModel.simulationSteps.collectAsState()
    val steps = stepsState.value

    val templateCode = algo?.codeTemplate ?: "// Loading code template..."

    var codeText by remember(algo) { mutableStateOf(templateCode) }
    var isRunning by remember { mutableStateOf(false) }
    var currentStep by remember { mutableStateOf(0) }

    val mockRunStates = if (steps.isNotEmpty()) steps.map { it.array } else listOf(listOf(1, 2, 3))

    LaunchedEffect(isRunning) {
        if (isRunning) {
            while (currentStep < mockRunStates.size - 1) {
                delay(1000)
                currentStep++
            }
            isRunning = false
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBG)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header
            TopAppBar(
                title = {
                    Text(
                        text = "Spatial Code Sandbox",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextWhite
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = CyanNeon
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = SurfaceDark)
            )

            // Content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Code Editor panel
                Text(
                    text = "SANDBOX COMPILATION PLAYGROUND",
                    fontSize = 12.sp,
                    color = TextDarkGray,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )

                ARgorithmCard(borderColor = PurpleNeon) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .background(SurfaceDark)
                            .padding(12.dp)
                    ) {
                        BasicTextField(
                            value = codeText,
                            onValueChange = { codeText = it },
                            modifier = Modifier.fillMaxSize(),
                            textStyle = TextStyle(
                                color = TextWhite,
                                fontSize = 13.sp,
                                fontFamily = FontFamily.Monospace
                            )
                        )
                    }
                }

                // Sandbox Visual Output Canvas
                Text(
                    text = "SPATIAL AR PREVIEW",
                    fontSize = 12.sp,
                    color = TextDarkGray,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .background(SurfaceDark, RoundedCornerShape(12.dp))
                        .border(1.dp, CyanNeon.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                        .padding(16.dp)
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val array = mockRunStates[currentStep]
                        val barWidth = size.width / (array.size * 1.5f)
                        val spacing = barWidth / 2f

                        array.forEachIndexed { index, item ->
                            val heightPercent = item / 20f
                            val barHeight = size.height * heightPercent
                            val x = index * (barWidth + spacing) + spacing / 2
                            val y = size.height - barHeight

                            drawRect(
                                color = CyanNeon,
                                topLeft = Offset(x, y),
                                size = Size(barWidth, barHeight)
                            )
                        }
                    }
                }

                // Play Controls
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {
                            currentStep = 0
                            isRunning = false
                        },
                        modifier = Modifier
                            .background(SurfaceDark, RoundedCornerShape(8.dp))
                            .border(1.dp, PurpleNeon, RoundedCornerShape(8.dp))
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = "Reset", tint = PurpleNeon)
                    }

                    Button(
                        onClick = { isRunning = !isRunning },
                        colors = ButtonDefaults.buttonColors(containerColor = CyanNeon),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.PlayArrow, contentDescription = "Run", tint = DarkBG)
                            Text("Execute Sandbox", color = DarkBG, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
