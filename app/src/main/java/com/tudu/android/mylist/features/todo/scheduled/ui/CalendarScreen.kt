package com.tudu.android.mylist.features.todo.scheduled.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ChevronLeft
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tudu.android.mylist.R
import com.tudu.android.mylist.foundation.extension.toColor
import com.tudu.android.mylist.foundation.theme.AlphaDisabled
import com.tudu.android.mylist.foundation.theme.ListBlue
import com.tudu.android.mylist.foundation.uicomponent.PgIcon
import com.tudu.android.mylist.foundation.uicomponent.PgIconButton
import com.tudu.android.mylist.foundation.uicomponent.PgPageLayout
import com.tudu.android.mylist.foundation.uicomponent.PgToDoItemCell
import com.tudu.android.mylist.foundation.uicomponent.itemInfoDisplayable
import com.tudu.android.mylist.model.ToDoTask
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun CalendarScreen(
    viewModel: ScheduledViewModel,
    backIcon: ImageVector,
    onClickBack: () -> Unit,
    onTaskItemClick: (String, String) -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    CalendarContent(
        items = state.items,
        backIcon = backIcon,
        onClickBack = onClickBack,
        onTaskItemClick = { onTaskItemClick(it.task.id, it.list.id) },
        onTaskStatusItemClick = { viewModel.dispatch(ScheduledAction.TaskAction.OnToggleStatus(it)) },
        onTaskSwipeToDelete = { viewModel.dispatch(ScheduledAction.TaskAction.Delete(it)) }
    )
}

@Composable
private fun CalendarContent(
    items: List<ItemScheduledState>,
    backIcon: ImageVector,
    onClickBack: () -> Unit,
    onTaskItemClick: (ItemScheduledState.Task) -> Unit,
    onTaskStatusItemClick: (ToDoTask) -> Unit,
    onTaskSwipeToDelete: (ToDoTask) -> Unit
) {
    val datesWithTasks = remember(items) {
        items.filterIsInstance<ItemScheduledState.Header>()
            .map { LocalDate.of(it.date.year, it.date.monthValue, it.date.dayOfMonth) }
            .toSet()
    }

    var selectedDate by remember { mutableStateOf(LocalDate.now()) }
    var currentMonth by remember { mutableStateOf(YearMonth.now()) }

    val tasksForSelectedDate = remember(items, selectedDate) {
        var collecting = false
        val result = mutableListOf<ItemScheduledState>()
        for (item in items) {
            when (item) {
                is ItemScheduledState.Header -> {
                    collecting = LocalDate.of(
                        item.date.year, item.date.monthValue, item.date.dayOfMonth
                    ) == selectedDate
                }
                is ItemScheduledState.Task -> if (collecting) result.add(item)
            }
        }
        result
    }

    val coroutineScope = rememberCoroutineScope()
    val resources = LocalContext.current.resources

    PgPageLayout {
        // Заголовок
        Box(
            modifier = Modifier.height(56.dp).fillMaxWidth()
        ) {
            Box(modifier = Modifier.padding(start = 4.dp).align(Alignment.CenterStart)) {
                PgIconButton(onClick = onClickBack, color = Color.Transparent) {
                    PgIcon(imageVector = backIcon)
                }
            }
            Text(
                text = stringResource(R.string.nav_calendar),
                color = ListBlue,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize().weight(1F),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            // Календарь
            item {
                CalendarWidget(
                    currentMonth = currentMonth,
                    datesWithTasks = datesWithTasks,
                    selectedDate = selectedDate,
                    onDateSelected = { selectedDate = it },
                    onPreviousMonth = { currentMonth = currentMonth.minusMonths(1) },
                    onNextMonth = { currentMonth = currentMonth.plusMonths(1) }
                )
                Spacer(Modifier.height(8.dp))
            }

            // Заголовок с выбранной датой
            item {
                Text(
                    text = selectedDate.format(
                        DateTimeFormatter.ofPattern("EEE, dd MMM yyyy", Locale.getDefault())
                    ),
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }

            // Задачи или пустое состояние
            if (tasksForSelectedDate.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = stringResource(R.string.todo_no_task),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                        )
                    }
                }
            } else {
                items(tasksForSelectedDate) { item ->
                    when (item) {
                        is ItemScheduledState.Header -> {}
                        is ItemScheduledState.Task.Complete -> {
                            PgToDoItemCell(
                                name = item.task.name,
                                color = item.list.color.toColor().copy(alpha = AlphaDisabled),
                                contentPaddingValues = PaddingValues(all = 8.dp),
                                leftIcon = Icons.Rounded.CheckCircle,
                                textDecoration = TextDecoration.LineThrough,
                                onClick = { onTaskItemClick(item) },
                                onSwipeToDelete = { onTaskSwipeToDelete(item.task) },
                                onStatusClick = { onTaskStatusItemClick(item.task) },
                                info = item.task.itemInfoDisplayable(
                                    resources, MaterialTheme.colorScheme.error, item.list.name
                                )
                            )
                        }
                        is ItemScheduledState.Task.InProgress -> {
                            var isChecked by remember { mutableStateOf(false) }
                            var debounceJob: Job? by remember { mutableStateOf(null) }

                            PgToDoItemCell(
                                name = item.task.name,
                                color = item.list.color.toColor(),
                                contentPaddingValues = PaddingValues(all = 8.dp),
                                leftIcon = if (isChecked) Icons.Rounded.CheckCircle
                                else Icons.Rounded.RadioButtonUnchecked,
                                textDecoration = TextDecoration.None,
                                onClick = { onTaskItemClick(item) },
                                onSwipeToDelete = { onTaskSwipeToDelete(item.task) },
                                onStatusClick = {
                                    isChecked = !isChecked
                                    debounceJob?.cancel()
                                    if (isChecked) {
                                        debounceJob = coroutineScope.launch {
                                            delay(1000)
                                            onTaskStatusItemClick(item.task)
                                        }
                                    }
                                },
                                info = item.task.itemInfoDisplayable(
                                    resources, MaterialTheme.colorScheme.error, item.list.name
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CalendarWidget(
    currentMonth: YearMonth,
    datesWithTasks: Set<LocalDate>,
    selectedDate: LocalDate,
    onDateSelected: (LocalDate) -> Unit,
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit
) {
    val daysOfWeek = remember {
        (0..6).map { DayOfWeek.MONDAY.plus(it.toLong()) }
    }

    Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
    ) {
        // Навигация
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onPreviousMonth) {
                Icon(Icons.Rounded.ChevronLeft, contentDescription = null)
            }
            Text(
                text = currentMonth.month.getDisplayName(TextStyle.FULL, Locale.getDefault())
                    .replaceFirstChar { it.uppercase() } + " " + currentMonth.year,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            IconButton(onClick = onNextMonth) {
                Icon(Icons.Rounded.ChevronRight, contentDescription = null)
            }
        }

        // Дни недели
        Row(modifier = Modifier.fillMaxWidth()) {
            daysOfWeek.forEach { day ->
                Text(
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    text = day.getDisplayName(TextStyle.SHORT, Locale.getDefault())
                        .replaceFirstChar { it.uppercase() }
                )
            }
        }

        Spacer(Modifier.height(4.dp))

        // Сетка дней
        val firstDayOfMonth = currentMonth.atDay(1)
        val firstDayOffset = (firstDayOfMonth.dayOfWeek.value - 1) // Пн=0
        val daysInMonth = currentMonth.lengthOfMonth()
        val rows = (firstDayOffset + daysInMonth + 6) / 7

        for (row in 0 until rows) {
            Row(modifier = Modifier.fillMaxWidth()) {
                for (col in 0..6) {
                    val dayNumber = row * 7 + col - firstDayOffset + 1
                    if (dayNumber < 1 || dayNumber > daysInMonth) {
                        Box(modifier = Modifier.weight(1f).aspectRatio(1f))
                    } else {
                        val date = currentMonth.atDay(dayNumber)
                        val isSelected = date == selectedDate
                        val isToday = date == LocalDate.now()
                        val hasTask = date in datesWithTasks

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f)
                                .padding(2.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        isSelected -> MaterialTheme.colorScheme.primary
                                        isToday -> MaterialTheme.colorScheme.primaryContainer
                                        else -> Color.Transparent
                                    }
                                )
                                .clickable { onDateSelected(date) },
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = dayNumber.toString(),
                                    fontSize = 13.sp,
                                    color = when {
                                        isSelected -> MaterialTheme.colorScheme.onPrimary
                                        isToday -> MaterialTheme.colorScheme.primary
                                        else -> MaterialTheme.colorScheme.onSurface
                                    },
                                    fontWeight = if (isToday || isSelected) FontWeight.Bold
                                    else FontWeight.Normal
                                )
                                if (hasTask) {
                                    Spacer(Modifier.height(1.dp))
                                    Box(
                                        modifier = Modifier
                                            .size(4.dp)
                                            .clip(CircleShape)
                                            .background(
                                                if (isSelected) MaterialTheme.colorScheme.onPrimary
                                                else MaterialTheme.colorScheme.primary
                                            )
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}