package com.example.talayevl4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.talayevl4.ui.theme.TalayevL4Theme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TalayevL4Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavigation(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// Model
data class Project(
    val title: String,
    val tasksCount: Int,
    val imageResId: Int = R.drawable.projectimage4 // Ресурс изображения по умолчанию
)

// ViewModel
class Screen1ViewModel : ViewModel() {
    // Состояние UI
    private val _uiState = MutableStateFlow(Screen1UiState())
    val uiState: StateFlow<Screen1UiState> = _uiState

    init {
        loadProjects() // Загружаем проекты при создании ViewModel
    }

    // Функция для имитации загрузки данных
    private fun loadProjects() {
        viewModelScope.launch {
            val projects = listOf(
                Project("Внести правки по дизайну\nна экран регистрации", 4),
                Project("Разработать новый экран\nдля профиля пользователя", 2),
                Project("Оптимизировать загрузку\nданных на главной странице", 7),
                Project("Создать анимацию\nдля переходов между экранами", 1)
            )
            _uiState.value = Screen1UiState(projects = projects)
        }
    }

    // Обработка клика по проекту
    fun onProjectClick(project: Project): String? {
        return when (project.title) {
            "Внести правки по дизайну\nна экран регистрации" -> "screen2"
            else -> null // Нет навигации для других проектов
        }
    }
}

// Состояние экрана
data class Screen1UiState(
    val projects: List<Project> = emptyList()
)

// View
@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "screen1") {
        composable("screen1") { Screen1(modifier, navController::navigate) }
        composable("screen2") { Screen2(modifier, navController::navigate) }
        composable("screen3") { Screen3(modifier, navController::navigate) }
        composable("screen4") { Screen4(modifier, navController::navigate) }
        composable("screen5") { Screen5(modifier, navController::navigate) }
    }
}

@Composable
fun Screen1(
    modifier: Modifier = Modifier,
    navigate: (String) -> Unit,
    viewModel: Screen1ViewModel = viewModel() // Подключаем ViewModel
) {
    val uiState = viewModel.uiState.collectAsState() // Получаем состояние
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White, shape = RoundedCornerShape(20.dp))
            .verticalScroll(scrollState)
            .padding(0.dp),
        verticalArrangement = Arrangement.spacedBy(48.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .width(412.dp)
                .height(1148.8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .width(412.dp)
                    .height(120.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TopAppBar()
                SearchBar()
            }

            Column(
                modifier = Modifier
                    .width(412.dp)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Отображаем проекты из состояния
                uiState.value.projects.forEach { project ->
                    ProjectCard(
                        title = project.title,
                        tasksCount = project.tasksCount,
                        onClick = {
                            viewModel.onProjectClick(project)?.let { route ->
                                navigate(route)
                            }
                        }
                    )
                }
            }
        }

        TabBar(navigate, currentScreen = "screen1")
    }
}

@Composable
fun Screen2(modifier: Modifier = Modifier, navigate: (String) -> Unit) {
    val scrollState = rememberScrollState()
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White, shape = RoundedCornerShape(20.dp))
            .verticalScroll(scrollState)
            .padding(0.dp),
        verticalArrangement = Arrangement.spacedBy(48.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .width(412.dp)
                .height(1326.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .width(412.dp)
                    .height(56.dp)
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TopAppBar()
                IconButton(onClick = { /* TODO: Настройки */ }) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Settings",
                        tint = Color(0xFF262626),
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .width(412.dp)
                    .padding(horizontal = 16.dp, vertical = 0.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Column(
                    modifier = Modifier
                        .width(380.dp)
                        .height(348.dp),
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .width(380.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Разработка мобильного приложения для онлайн банка",
                            color = Color(0xFF262626),
                            fontFamily = FontFamily.SansSerif,
                            fontWeight = FontWeight.Normal,
                            fontSize = 24.sp,
                            lineHeight = 32.sp
                        )
                        Row(
                            modifier = Modifier
                                .width(380.dp)
                                .height(24.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                modifier = Modifier
                                    .width(143.dp)
                                    .height(24.dp)
                                    .background(Color(0xFFE4F1FF), RoundedCornerShape(20.dp))
                                    .border(1.dp, Color(0xFF78B6FF), RoundedCornerShape(20.dp))
                                    .padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "4 актуальные задачи",
                                    color = Color(0xFF1681FF),
                                    fontFamily = FontFamily.SansSerif,
                                    fontSize = 12.sp,
                                    lineHeight = 16.sp,
                                    letterSpacing = 0.4.sp
                                )
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy((-6).dp)) {
                                repeat(3) {
                                    Image(
                                        painter = painterResource(id = R.drawable.persons),
                                        contentDescription = "Avatar",
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                        }
                    }
                    Image(
                        painter = painterResource(id = R.drawable.projectimage3),
                        contentDescription = "Project Image",
                        modifier = Modifier
                            .width(380.dp)
                            .height(152.dp)
                    )
                    Row(
                        modifier = Modifier
                            .width(380.dp)
                            .height(48.dp)
                            .background(Color(0x0D1681FF), RoundedCornerShape(100.dp))
                            .clickable { navigate("screen3") }
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            contentDescription = null,
                            tint = Color(0xFF1681FF),
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Подробнее",
                            color = Color(0xFF1681FF),
                            fontFamily = FontFamily.SansSerif,
                            fontWeight = FontWeight.Medium,
                            fontSize = 12.sp,
                            lineHeight = 20.sp,
                            letterSpacing = 0.1.sp
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .width(412.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .width(380.dp)
                            .height(52.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Задачи по проекту",
                            color = Color(0xFF262626),
                            fontFamily = FontFamily.SansSerif,
                            fontWeight = FontWeight.Medium,
                            fontSize = 16.sp,
                            lineHeight = 24.sp,
                            letterSpacing = 0.15.sp
                        )
                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            contentDescription = null,
                            tint = Color(0xFF262626),
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    TaskCard("В работе", Color(0xFFE6FFFB), Color(0xFF87E8DE), Color(0xFF13C2C2))
                    TaskCard("Завершена", Color(0xFFF6FFED), Color(0xFFB7EB8F), Color(0xFF52C41A))
                    TaskCard("Прервана", Color(0xFFFFF0F6), Color(0xFFFFADD2), Color(0xFFEB2F96))
                    TaskCard("Открыта", Color(0xFFF9F9F9), Color(0xFFD6D6D6), Color(0xFF8F8F8F))
                }
            }
        }

        TabBar(navigate, currentScreen = "screen2")
    }
}

@Composable
fun Screen3(modifier: Modifier = Modifier, navigate: (String) -> Unit) {
    val scrollState = rememberScrollState()
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White, shape = RoundedCornerShape(20.dp))
            .verticalScroll(scrollState)
            .padding(0.dp),
        verticalArrangement = Arrangement.spacedBy(48.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .width(412.dp)
                .height(866.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .width(412.dp)
                    .height(56.dp)
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TopAppBar()
            }

            Column(
                modifier = Modifier
                    .width(412.dp)
                    .height(776.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Column(
                    modifier = Modifier
                        .width(380.dp)
                        .height(228.dp)
                        .padding(horizontal = 16.dp, vertical = 0.dp),
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .width(380.dp)
                            .height(92.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Разработка мобильного приложения",
                            color = Color(0xFF8F8F8F),
                            fontFamily = FontFamily.SansSerif,
                            fontSize = 16.sp,
                            lineHeight = 24.sp,
                            letterSpacing = 0.5.sp
                        )
                        Text(
                            text = "Внести правки по дизайну\nна экран регистрации",
                            color = Color(0xFF262626),
                            fontFamily = FontFamily.SansSerif,
                            fontWeight = FontWeight.Normal,
                            fontSize = 24.sp,
                            lineHeight = 32.sp
                        )
                    }
                    Row(
                        modifier = Modifier
                            .width(380.dp)
                            .height(24.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            modifier = Modifier
                                .width(83.dp)
                                .height(24.dp)
                                .background(Color(0xFFF6FFED), RoundedCornerShape(20.dp))
                                .border(1.dp, Color(0xFFB7EB8F), RoundedCornerShape(20.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Завершена",
                                color = Color(0xFF52C41A),
                                fontFamily = FontFamily.SansSerif,
                                fontSize = 12.sp,
                                lineHeight = 16.sp,
                                letterSpacing = 0.4.sp
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy((-6).dp)) {
                            repeat(3) {
                                Image(
                                    painter = painterResource(id = R.drawable.persons),
                                    contentDescription = "Avatar",
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                    }
                    Row(
                        modifier = Modifier
                            .width(380.dp)
                            .height(48.dp)
                            .background(Color(0x0D1681FF), RoundedCornerShape(100.dp))
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            contentDescription = null,
                            tint = Color(0xFF1681FF),
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Подробнее",
                            color = Color(0xFF1681FF),
                            fontFamily = FontFamily.SansSerif,
                            fontWeight = FontWeight.Medium,
                            fontSize = 12.sp,
                            lineHeight = 20.sp,
                            letterSpacing = 0.1.sp
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .width(412.dp)
                        .height(128.dp)
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .width(380.dp)
                            .height(52.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Ответственные",
                            color = Color(0xFF262626),
                            fontFamily = FontFamily.SansSerif,
                            fontWeight = FontWeight.Medium,
                            fontSize = 16.sp,
                            lineHeight = 24.sp,
                            letterSpacing = 0.15.sp
                        )
                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            contentDescription = null,
                            tint = Color(0xFF262626),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Row(
                        modifier = Modifier
                            .width(380.dp)
                            .height(72.dp)
                            .wrapContentHeight(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        InputChip("Иван Иванов", 137.dp)
                        InputChip("Петр Петров", 107.dp)
                        InputChip("Алексей Сидоров", 142.dp)
                        InputChip("Анна", 90.dp)
                        InputChip("Мария К.", 113.dp)
                    }
                }

                Column(
                    modifier = Modifier
                        .width(412.dp)
                        .height(128.dp)
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .width(380.dp)
                            .height(52.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Исполнители",
                            color = Color(0xFF262626),
                            fontFamily = FontFamily.SansSerif,
                            fontWeight = FontWeight.Medium,
                            fontSize = 16.sp,
                            lineHeight = 24.sp,
                            letterSpacing = 0.15.sp
                        )
                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            contentDescription = null,
                            tint = Color(0xFF262626),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Row(
                        modifier = Modifier
                            .width(380.dp)
                            .height(72.dp)
                            .wrapContentHeight(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        InputChip("Иван Иванов", 137.dp)
                        InputChip("Петр Петров", 107.dp)
                        InputChip("Алексей Сидоров", 142.dp)
                        InputChip("Анна", 90.dp)
                        InputChip("Мария К.", 113.dp)
                    }
                }

                Column(
                    modifier = Modifier
                        .width(412.dp)
                        .height(128.dp)
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .width(380.dp)
                            .height(52.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Наблюдатели",
                            color = Color(0xFF262626),
                            fontFamily = FontFamily.SansSerif,
                            fontWeight = FontWeight.Medium,
                            fontSize = 16.sp,
                            lineHeight = 24.sp,
                            letterSpacing = 0.15.sp
                        )
                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            contentDescription = null,
                            tint = Color(0xFF262626),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Row(
                        modifier = Modifier
                            .width(380.dp)
                            .height(72.dp)
                            .wrapContentHeight(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        InputChip("Иван Иванов", 137.dp)
                        InputChip("Петр Петров", 107.dp)
                        InputChip("Алексей Сидоров", 142.dp)
                        InputChip("Анна", 90.dp)
                        InputChip("Мария К.", 113.dp)
                    }
                }
            }
        }

        TabBar(navigate, currentScreen = "screen3")
    }
}

@Composable
fun Screen4(modifier: Modifier = Modifier, navigate: (String) -> Unit) {
    val scrollState = rememberScrollState()
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(scrollState)
            .padding(0.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(48.dp)
    ) {
        Column(
            modifier = Modifier
                .width(412.dp)
                .height(1002.2.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .width(412.dp)
                    .height(100.dp)
                    .background(Color.White)
                    .border(0.dp, Color(0xFFECECEC), shape = RoundedCornerShape(customBottomBorder = 1.dp))
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { /* TODO: Настройки */ }) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Settings",
                        tint = Color(0xFF262626),
                        modifier = Modifier.size(24.dp)
                    )
                }
                IconButton(onClick = { /* TODO: Уведомления */ }) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "Notifications",
                        tint = Color(0xFF262626),
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(84.dp)
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.width(205.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.person),
                        contentDescription = "Profile Image",
                        modifier = Modifier.size(48.dp)
                    )
                    Text(
                        text = buildAnnotatedString {
                            append("Здравствуйте,\n")
                            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                                append("Илья")
                            }
                        },
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Light,
                        fontSize = 20.sp,
                        lineHeight = 24.sp,
                        color = Color(0xFF262626)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Ближайшие задачи",
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Medium,
                        fontSize = 16.sp,
                        lineHeight = 24.sp,
                        letterSpacing = 0.15.sp,
                        color = Color(0xFF262626)
                    )
                }

                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    DashboardTaskCard(
                        title = "Внести правки по дизайну\nна экран регистрации",
                        subtitle = "Разработка мобильного приложения",
                        tagText = "Ревью",
                        tagColor = Color(0xFFFFF2E8),
                        tagBorderColor = Color(0xFFFFBB96),
                        tagTextColor = Color(0xFFFA541C)
                    )
                    DashboardTaskCard(
                        title = "Внести правки по дизайну\nна экран регистрации",
                        subtitle = "Разработка мобильного приложения",
                        tagText = "В работе",
                        tagColor = Color(0xFFE6FFFB),
                        tagBorderColor = Color(0xFF87E8DE),
                        tagTextColor = Color(0xFF13C2C2)
                    )
                    DashboardTaskCard(
                        title = "Внести правки по дизайну\nна экран регистрации",
                        subtitle = "Разработка мобильного приложения",
                        tagText = "Завершена",
                        tagColor = Color(0xFFF6FFED),
                        tagBorderColor = Color(0xFFB7EB8F),
                        tagTextColor = Color(0xFF52C41A)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Проекты",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Medium,
                    fontSize = 16.sp,
                    lineHeight = 24.sp,
                    letterSpacing = 0.15.sp,
                    color = Color(0xFF262626)
                )

                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    DashboardProjectCard(
                        title = "Внести правки по дизайну\nна экран регистрации",
                        tagText = "4 актуальные задачи"
                    )
                    DashboardProjectCard(
                        title = "Внести правки по дизайну\nна экран регистрации",
                        tagText = "4 актуальные задачи"
                    )
                    DashboardProjectCard(
                        title = "Внести правки по дизайну\nна экран регистрации",
                        tagText = "4 актуальные задачи"
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Уведомления",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Medium,
                    fontSize = 16.sp,
                    lineHeight = 24.sp,
                    letterSpacing = 0.15.sp,
                    color = Color(0xFF262626)
                )

                Column(
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    repeat(4) {
                        NotificationItem()
                    }
                }
            }
        }
        TabBar(navigate, currentScreen = "screen4")
    }
}

@Composable
fun Screen5(modifier: Modifier = Modifier, navigate: (String) -> Unit) {
    val scrollState = rememberScrollState()
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White, shape = RoundedCornerShape(20.dp))
            .verticalScroll(scrollState)
            .padding(0.dp),
        verticalArrangement = Arrangement.spacedBy(48.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .width(412.dp)
                .height(954.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .width(412.dp)
                    .height(120.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TopAppBar()
                SearchBar()
            }

            Column(
                modifier = Modifier
                    .width(412.dp)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .width(412.dp)
                        .wrapContentHeight()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    FilterButton("Все", Color(0x0D1681FF), Color(0xFF1681FF), true)
                    FilterButton("Мои задачи", Color(0xFFF9F9F9), Color(0xFF8F8F8F), false)
                    FilterButton("Просрочено", Color(0xFFF9F9F9), Color(0xFF8F8F8F), false)
                    FilterButton("В работе", Color(0xFFF9F9F9), Color(0xFF8F8F8F), false)
                    FilterButton("Завершено", Color(0xFFF9F9F9), Color(0xFF8F8F8F), false)
                }

                Column(
                    modifier = Modifier
                        .width(412.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TaskCard("В работе", Color(0xFFE6FFFB), Color(0xFF87E8DE), Color(0xFF13C2C2))
                    TaskCard("Завершена", Color(0xFFF6FFED), Color(0xFFB7EB8F), Color(0xFF52C41A))
                    TaskCard("Прервана", Color(0xFFFFF0F6), Color(0xFFFFADD2), Color(0xFFEB2F96))
                    TaskCard("Открыта", Color(0xFFF9F9F9), Color(0xFFD6D6D6), Color(0xFF8F8F8F))
                    TaskCard("Прервана", Color(0xFFFFF0F6), Color(0xFFFFADD2), Color(0xFFEB2F96))
                }
            }
        }

        TabBar(navigate, currentScreen = "screen5")
    }
}

@Composable
fun TopAppBar() {
    Row(
        modifier = Modifier
            .width(412.dp)
            .height(56.dp)
            .background(Color.White)
            .padding(horizontal = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = { /* TODO */ }) {
            Icon(
                imageVector = Icons.Default.ArrowDropDown,
                contentDescription = null,
                tint = Color(0xFF49454F),
                modifier = Modifier.size(24.dp)
            )
        }
        Text(
            text = "Москва",
            color = Color(0xFF1D1B20),
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp,
            lineHeight = 24.sp,
            letterSpacing = 0.15.sp,
            modifier = Modifier.weight(1f),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
        Spacer(modifier = Modifier.width(48.dp))
    }
}

@Composable
fun SearchBar() {
    Row(
        modifier = Modifier
            .width(380.dp)
            .height(56.dp)
            .background(Color(0xFFF9F9F9), RoundedCornerShape(28.dp))
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "Поиск",
            color = Color(0xFF8F8F8F),
            fontFamily = FontFamily.SansSerif,
            fontSize = 16.sp,
            lineHeight = 24.sp,
            letterSpacing = 0.5.sp
        )
        Spacer(modifier = Modifier.weight(1f))
        Icon(
            imageVector = Icons.Default.Search,
            contentDescription = null,
            tint = Color(0xFF49454F),
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
fun ProjectCard(title: String, tasksCount: Int, onClick: (() -> Unit)? = null) {
    Column(
        modifier = Modifier
            .width(380.dp)
            .height(251.2.dp)
            .background(Color(0x0D1681FF), RoundedCornerShape(20.dp))
            .clickable(enabled = onClick != null) { onClick?.invoke() }
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.projectimage4),
            contentDescription = "Project Image",
            modifier = Modifier
                .width(348.dp)
                .height(139.2.dp)
        )
        Row(
            modifier = Modifier
                .width(348.dp)
                .height(32.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                color = Color(0xFF262626),
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Medium,
                fontSize = 14.sp,
                lineHeight = 16.sp,
                letterSpacing = 0.1.sp,
                modifier = Modifier.weight(1f)
            )
            Row(horizontalArrangement = Arrangement.spacedBy((-6).dp)) {
                repeat(3) {
                    Image(
                        painter = painterResource(id = R.drawable.persons),
                        contentDescription = "Avatar",
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
        Row(
            modifier = Modifier
                .width(147.dp)
                .height(24.dp)
                .background(Color(0xFFE4F1FF), RoundedCornerShape(20.dp))
                .border(1.dp, Color(0xFF78B6FF), RoundedCornerShape(20.dp))
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "$tasksCount актуальные задачи",
                color = Color(0xFF1681FF),
                fontFamily = FontFamily.SansSerif,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                letterSpacing = 0.4.sp
            )
        }
    }
}

@Composable
fun TaskCard(status: String, bgColor: Color, borderColor: Color, textColor: Color) {
    Column(
        modifier = Modifier
            .width(380.dp)
            .height(120.dp)
            .border(1.dp, Color(0xFFEDEDED), RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier
                .width(348.dp)
                .height(52.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .width(276.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Разработка мобильного приложения",
                    color = Color(0xFF8F8F8F),
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 12.sp,
                    lineHeight = 16.sp,
                    letterSpacing = 0.4.sp
                )
                Text(
                    text = "Внести правки по дизайну\nна экран регистрации",
                    color = Color(0xFF262626),
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    lineHeight = 16.sp,
                    letterSpacing = 0.1.sp
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy((-6).dp)) {
                repeat(3) {
                    Image(
                        painter = painterResource(id = R.drawable.persons),
                        contentDescription = "Avatar",
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
        Row(
            modifier = Modifier
                .width(75.dp)
                .height(24.dp)
                .background(bgColor, RoundedCornerShape(20.dp))
                .border(1.dp, borderColor, RoundedCornerShape(20.dp))
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = status,
                color = textColor,
                fontFamily = FontFamily.SansSerif,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                letterSpacing = 0.4.sp
            )
        }
    }
}

@Composable
fun DashboardTaskCard(
    title: String,
    subtitle: String,
    tagText: String,
    tagColor: Color,
    tagBorderColor: Color,
    tagTextColor: Color
) {
    Card(
        modifier = Modifier
            .width(340.dp)
            .height(120.dp),
        border = BorderStroke(1.dp, Color(0xFFEDEDED)),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                modifier = Modifier.width(236.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = subtitle,
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Normal,
                    fontSize = 12.sp,
                    lineHeight = 16.sp,
                    letterSpacing = 0.4.sp,
                    color = Color(0xFF8F8F8F)
                )
                Text(
                    text = title,
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    lineHeight = 16.sp,
                    letterSpacing = 0.1.sp,
                    color = Color(0xFF262626)
                )
            }
            Box(
                modifier = Modifier
                    .border(1.dp, tagBorderColor, RoundedCornerShape(20.dp))
                    .background(tagColor)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = tagText,
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Normal,
                    fontSize = 12.sp,
                    lineHeight = 16.sp,
                    letterSpacing = 0.4.sp,
                    color = tagTextColor
                )
            }
        }
    }
}

@Composable
fun DashboardProjectCard(
    title: String,
    tagText: String
) {
    Card(
        modifier = Modifier
            .width(340.dp)
            .height(235.2.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0x0D1681FF))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.projectimage2),
                contentDescription = "Project Image",
                modifier = Modifier
                    .width(308.dp)
                    .height(123.2.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    lineHeight = 16.sp,
                    letterSpacing = 0.1.sp,
                    color = Color(0xFF262626),
                    modifier = Modifier.width(236.dp)
                )
            }
            Box(
                modifier = Modifier
                    .border(1.dp, Color(0xFF78B6FF), RoundedCornerShape(20.dp))
                    .background(Color(0xFFE4F1FF))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = tagText,
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Normal,
                    fontSize = 12.sp,
                    lineHeight = 16.sp,
                    letterSpacing = 0.4.sp,
                    color = Color(0xFF1681FF)
                )
            }
        }
    }
}

@Composable
fun NotificationItem() {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(36.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.width(260.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Разработка мобильного приложения",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Normal,
                    fontSize = 12.sp,
                    lineHeight = 16.sp,
                    letterSpacing = 0.4.sp,
                    color = Color(0xFF8F8F8F)
                )
                Text(
                    text = "Статус задачи изменен!",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    lineHeight = 16.sp,
                    letterSpacing = 0.1.sp,
                    color = Color(0xFF262626)
                )
            }
            Button(
                onClick = { /* TODO */ },
                modifier = Modifier
                    .width(96.dp)
                    .height(36.dp),
                shape = RoundedCornerShape(100.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0x0D1681FF)),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text(
                    text = "Подробнее",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Medium,
                    fontSize = 12.sp,
                    lineHeight = 20.sp,
                    letterSpacing = 0.1.sp,
                    color = Color(0xFF1681FF)
                )
            }
        }
        Divider(
            modifier = Modifier
                .padding(start = 16.dp)
                .width(364.dp),
            thickness = 1.dp,
            color = Color(0xFFCAC4D0)
        )
    }
}

@Composable
fun InputChip(label: String, width: Dp) {
    Row(
        modifier = Modifier
            .width(width)
            .height(32.dp)
            .border(1.dp, Color(0xFFEDEDED), RoundedCornerShape(30.dp))
            .padding(horizontal = 8.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(24.dp)
                .background(Color(0x191681FF), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label.first().toString(),
                color = Color(0xFF1681FF),
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp,
                lineHeight = 24.sp,
                letterSpacing = 0.1.sp
            )
        }
        Text(
            text = label,
            color = Color(0xFF262626),
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp,
            lineHeight = 20.sp,
            letterSpacing = 0.1.sp
        )
    }
}

@Composable
fun FilterButton(label: String, bgColor: Color, textColor: Color, isSelected: Boolean) {
    val width = when (label) {
        "Все" -> 82.dp
        "Мои задачи" -> 97.dp
        "Просрочено" -> 88.dp
        "В работе" -> 83.dp
        "Завершено" -> 83.dp
        else -> 80.dp
    }
    Row(
        modifier = Modifier
            .width(width)
            .height(36.dp)
            .background(bgColor, RoundedCornerShape(100.dp))
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = label,
            color = textColor,
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp,
            lineHeight = 20.sp,
            letterSpacing = 0.1.sp
        )
    }
}

@Composable
fun TabBar(navigate: (String) -> Unit, currentScreen: String) {
    Column(
        modifier = Modifier
            .width(412.dp)
            .height(86.dp)
            .background(Color.White)
            .border(1.dp, Color(0xFFECECEC), shape = RoundedCornerShape(topStart = 0.dp, topEnd = 0.dp)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .width(412.dp)
                .height(52.dp)
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TabItem(
                icon = Icons.Default.Home,
                label = "Главная",
                color = if (currentScreen == "screen4") Color(0xFF1681FF) else Color(0xFF8F8F8F),
                onClick = { navigate("screen4") }
            )
            TabItem(
                icon = Icons.Default.Menu,
                label = "Проекты",
                color = if (currentScreen == "screen1") Color(0xFF1681FF) else Color(0xFF8F8F8F),
                onClick = { navigate("screen1") }
            )
            TabItem(
                icon = Icons.Default.Menu,
                label = "Задачи",
                color = if (currentScreen == "screen5") Color(0xFF1681FF) else Color(0xFF8F8F8F),
                onClick = { navigate("screen5") }
            )
        }
        Box(
            modifier = Modifier
                .width(134.dp)
                .height(5.dp)
                .background(Color(0xFF262626), RoundedCornerShape(100.dp))
        )
    }
}

@Composable
fun TabItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    color: Color,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .width(61.dp)
            .height(48.dp)
            .clickable { onClick() }
            .padding(vertical = 2.dp, horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = color,
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = label,
            color = color,
            fontFamily = FontFamily.SansSerif,
            fontSize = 12.sp,
            lineHeight = 16.sp,
            letterSpacing = 0.4.sp,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
    }
}

@Composable
fun RoundedCornerShape(customBottomBorder: Dp): RoundedCornerShape {
    return RoundedCornerShape(
        topStart = 0.dp,
        topEnd = 0.dp,
        bottomEnd = customBottomBorder,
        bottomStart = customBottomBorder
    )
}

@Preview(showBackground = true)
@Composable
fun Screen1Preview() {
    TalayevL4Theme {
        Screen1(navigate = {})
    }
}

@Preview(showBackground = true)
@Composable
fun Screen2Preview() {
    TalayevL4Theme {
        Screen2(navigate = {})
    }
}

@Preview(showBackground = true)
@Composable
fun Screen3Preview() {
    TalayevL4Theme {
        Screen3(navigate = {})
    }
}

@Preview(showBackground = true)
@Composable
fun Screen4Preview() {
    TalayevL4Theme {
        Screen4(navigate = {})
    }
}

@Preview(showBackground = true)
@Composable
fun Screen5Preview() {
    TalayevL4Theme {
        Screen5(navigate = {})
    }
}