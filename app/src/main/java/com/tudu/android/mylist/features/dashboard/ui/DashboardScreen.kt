package com.tudu.android.mylist.features.dashboard.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.List
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavBackStackEntry
import com.tudu.android.mylist.R
import com.tudu.android.mylist.features.todo.all.ui.ItemAllState
import com.tudu.android.mylist.features.todo.main.ui.ItemMainState
import com.tudu.android.mylist.features.todo.main.ui.ToDoMainAction
import com.tudu.android.mylist.features.todo.main.ui.ToDoMainScreen
import com.tudu.android.mylist.features.todo.main.ui.ToDoMainViewModel
import com.tudu.android.mylist.features.todo.search.ui.SearchAction
import com.tudu.android.mylist.features.todo.search.ui.SearchContent
import com.tudu.android.mylist.features.todo.search.ui.SearchViewModel
import com.tudu.android.mylist.features.todo.search.ui.SearchWidget
import com.tudu.android.mylist.foundation.uicomponent.PgPageLayout
import com.tudu.android.mylist.foundation.uicomponent.SwipeSearch
import com.tudu.android.mylist.foundation.uicomponent.SwipeSearchValue
import com.tudu.android.mylist.foundation.uicomponent.rememberSwipeSearchState
import com.tudu.android.mylist.model.ToDoTask
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel,
    toDoMainViewModel: ToDoMainViewModel,
    searchViewModel: SearchViewModel,
    onSettingClick: () -> Unit,
    onAddNewListClick: () -> Unit,
    onAddNewGroupClick: () -> Unit,
    onClickGroup: (String) -> Unit,
    onClickList: (String) -> Unit,
    onClickScheduledTodayTask: () -> Unit,
    onClickScheduledTask: () -> Unit,
    onClickAllTask: () -> Unit,
    onSearchTaskItemClick: (String, String) -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val todoMainState by toDoMainViewModel.state.collectAsStateWithLifecycle()
    val searchState by searchViewModel.state.collectAsStateWithLifecycle()

    DashboardScreenInternal(
        email = state.user.email,
        searchText = searchState.searchText,
        todoData = todoMainState.items,
        currentDate = todoMainState.currentDate,
        scheduledTodayTaskCount = todoMainState.scheduledTodayTaskCount,
        scheduledTaskCount = todoMainState.scheduledTaskCount,
        allTaskCount = todoMainState.allTaskCount,
        isAllTaskSelected = todoMainState.isAllTaskSelected,
        isScheduledTodayTaskSelected = todoMainState.isScheduledTodayTaskSelected,
        isScheduledTaskSelected = todoMainState.isScheduledTaskSelected,
        searchResultItems = searchState.items,
        onSearchChange = { searchViewModel.dispatch(SearchAction.ChangeSearchText(it)) },
        onSearchClosed = { searchViewModel.dispatch(SearchAction.ChangeSearchText(TextFieldValue())) },
        onSettingClick = onSettingClick,
        onAddNewListClick = onAddNewListClick,
        onAddNewGroupClick = onAddNewGroupClick,
        onClickGroup = { onClickGroup(it.group.id) },
        onClickList = { onClickList(it.list.id) },
        onSwipeToDelete = { toDoMainViewModel.dispatch(ToDoMainAction.DeleteList(it)) },
        onClickScheduledTodayTask = onClickScheduledTodayTask,
        onClickScheduledTask = onClickScheduledTask,
        onClickAllTask = onClickAllTask,
        onSearchTaskItemClick = { onSearchTaskItemClick(it.task.id, it.list.id) },
        onSearchTaskStatusItemClick = { searchViewModel.dispatch(SearchAction.TaskAction.OnToggleStatus(it)) },
        onSearchTaskSwipeToDelete = { searchViewModel.dispatch(SearchAction.TaskAction.Delete(it)) },
    )
}

@Composable
fun DashboardTabletScreen(
    navBackStackEntry: NavBackStackEntry?,
    viewModel: DashboardViewModel,
    toDoMainViewModel: ToDoMainViewModel,
    onSettingClick: () -> Unit,
    onAddNewGroupClick: () -> Unit,
    onClickGroup: (String) -> Unit,
    onAddNewListClick: () -> Unit,
    onClickList: (String) -> Unit,
    onClickScheduledTodayTask: () -> Unit,
    onClickScheduledTask: () -> Unit,
    onClickAllTask: () -> Unit,
    onClickSearch: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val todoMainState by toDoMainViewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(navBackStackEntry) {
        toDoMainViewModel.dispatch(
            ToDoMainAction.NavBackStackEntryChanged(
                navBackStackEntry?.destination?.route,
                navBackStackEntry?.arguments
            )
        )
    }

    DashboardContent(
        email = state.user.email,
        todoData = todoMainState.items,
        currentDate = todoMainState.currentDate,
        scheduledTodayTaskCount = todoMainState.scheduledTodayTaskCount,
        scheduledTaskCount = todoMainState.scheduledTaskCount,
        allTaskCount = todoMainState.allTaskCount,
        isAllTaskSelected = todoMainState.isAllTaskSelected,
        isScheduledTodayTaskSelected = todoMainState.isScheduledTodayTaskSelected,
        isScheduledTaskSelected = todoMainState.isScheduledTaskSelected,
        onSettingClick = onSettingClick,
        onAddNewListClick = onAddNewListClick,
        onAddNewGroupClick = onAddNewGroupClick,
        onClickGroup = { onClickGroup(it.group.id) },
        onClickList = { onClickList(it.list.id) },
        onSwipeToDelete = { toDoMainViewModel.dispatch(ToDoMainAction.DeleteList(it)) },
        onClickScheduledTodayTask = onClickScheduledTodayTask,
        onClickScheduledTask = onClickScheduledTask,
        onClickAllTask = onClickAllTask,
        onClickSearch = onClickSearch
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DashboardScreenInternal(
    email: String,
    searchText: TextFieldValue,
    todoData: List<ItemMainState>,
    currentDate: String,
    scheduledTodayTaskCount: String,
    scheduledTaskCount: String,
    allTaskCount: String,
    isAllTaskSelected: Boolean,
    isScheduledTodayTaskSelected: Boolean,
    isScheduledTaskSelected: Boolean,
    searchResultItems: List<ItemAllState>,
    onSettingClick: () -> Unit,
    onAddNewListClick: () -> Unit,
    onAddNewGroupClick: () -> Unit,
    onSearchChange: (TextFieldValue) -> Unit,
    onSearchClosed: () -> Unit,
    onClickGroup: (ItemMainState.ItemGroup) -> Unit,
    onClickList: (ItemMainState.ItemListType) -> Unit,
    onSwipeToDelete: (ItemMainState.ItemListType) -> Unit,
    onClickScheduledTodayTask: () -> Unit,
    onClickScheduledTask: () -> Unit,
    onClickAllTask: () -> Unit,
    onSearchTaskItemClick: (ItemAllState.Task) -> Unit,
    onSearchTaskStatusItemClick: (ToDoTask) -> Unit,
    onSearchTaskSwipeToDelete: (ToDoTask) -> Unit
) {
    var swipeSearchValue by remember { mutableStateOf(SwipeSearchValue.Closed) }
    val swipeSearchState = rememberSwipeSearchState(swipeSearchValue)
    val focusManager = LocalFocusManager.current
    val focusRequest = remember { FocusRequester() }
    var selectedTab by remember { mutableIntStateOf(0) }
    var showFabSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()

    LaunchedEffect(swipeSearchState.currentValue) {
        if (swipeSearchState.currentValue == SwipeSearchValue.Opened) {
            focusRequest.requestFocus()
        } else {
            focusManager.clearFocus()
            onSearchClosed()
        }
    }

    val closeSearch = { swipeSearchValue = SwipeSearchValue.Closed }
    val openSearch = { swipeSearchValue = SwipeSearchValue.Opened }

    if (swipeSearchState.currentValue == SwipeSearchValue.Opened) {
        BackHandler(onBack = closeSearch)
    }

    if (showFabSheet) {
        ModalBottomSheet(
            onDismissRequest = { showFabSheet = false },
            sheetState = sheetState
        ) {
            Column(modifier = Modifier.padding(bottom = 32.dp)) {
                androidx.compose.material3.ListItem(
                    headlineContent = { Text(stringResource(R.string.nav_new_list)) },
                    leadingContent = { Icon(Icons.Rounded.List, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth().clickable {
                        scope.launch { sheetState.hide() }.invokeOnCompletion {
                            showFabSheet = false
                            onAddNewListClick()
                        }
                    }
                )
                androidx.compose.material3.ListItem(
                    headlineContent = { Text(stringResource(R.string.nav_new_group)) },
                    leadingContent = { Icon(Icons.Rounded.Add, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth().clickable {
                        scope.launch { sheetState.hide() }.invokeOnCompletion {
                            showFabSheet = false
                            onAddNewGroupClick()
                        }
                    }
                )
            }
        }
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Rounded.Home, contentDescription = null) },
                    label = { Text(stringResource(R.string.nav_home)) }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1; onClickScheduledTask() },
                    icon = { Icon(Icons.Rounded.CalendarMonth, contentDescription = null) },
                    label = { Text(stringResource(R.string.nav_calendar)) }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { showFabSheet = true },
                    icon = {
                        FloatingActionButton(
                            onClick = { showFabSheet = true },
                            containerColor = MaterialTheme.colorScheme.primary
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Add,
                                contentDescription = "Добавить",
                                tint = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    },
                    label = { }
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = { Icon(Icons.Rounded.List, contentDescription = null) },
                    label = { Text(stringResource(R.string.nav_lists)) }
                )
                NavigationBarItem(
                    selected = selectedTab == 3,
                    onClick = { selectedTab = 3; onSettingClick() },
                    icon = { Icon(Icons.Rounded.Settings, contentDescription = null) },
                    label = { Text(stringResource(R.string.nav_settings)) }
                )
            }
        }
    ) { paddingValues ->
        SwipeSearch(
            state = swipeSearchState,
            onFling = { swipeSearchValue = it },
            onSearchAreaClick = closeSearch,
            content = {
                if (selectedTab == 2) {
                    ListsOnlyContent(
                        todoData = todoData,
                        onClickGroup = onClickGroup,
                        onClickList = onClickList,
                        onSwipeToDelete = onSwipeToDelete,
                        modifier = Modifier.padding(paddingValues)
                    )
                } else {
                    DashboardContent(
                        email = email,
                        todoData = todoData,
                        currentDate = currentDate,
                        scheduledTodayTaskCount = scheduledTodayTaskCount,
                        scheduledTaskCount = scheduledTaskCount,
                        allTaskCount = allTaskCount,
                        isAllTaskSelected = isAllTaskSelected,
                        isScheduledTodayTaskSelected = isScheduledTodayTaskSelected,
                        isScheduledTaskSelected = isScheduledTaskSelected,
                        onClickGroup = onClickGroup,
                        onClickList = onClickList,
                        onSwipeToDelete = onSwipeToDelete,
                        onClickScheduledTodayTask = onClickScheduledTodayTask,
                        onClickScheduledTask = onClickScheduledTask,
                        onClickAllTask = onClickAllTask,
                        onSettingClick = onSettingClick,
                        onClickSearch = openSearch,
                        onAddNewListClick = onAddNewListClick,
                        onAddNewGroupClick = onAddNewGroupClick,
                        modifier = Modifier.padding(paddingValues)
                    )
                }
            },
            searchSection = {
                SearchWidget(
                    searchText = searchText,
                    modifier = Modifier.weight(1f),
                    focusRequester = focusRequest,
                    onCancelClick = closeSearch,
                    onSearchChange = onSearchChange
                )
            },
            searchBody = {
                SearchContent(
                    items = searchResultItems,
                    onTaskItemClick = onSearchTaskItemClick,
                    onTaskStatusItemClick = onSearchTaskStatusItemClick,
                    onTaskSwipeToDelete = onSearchTaskSwipeToDelete,
                )
            }
        )
    }
}

private fun getGreeting(): String {
    val hour = LocalTime.now().hour
    return when {
        hour < 6 -> "Доброй ночи 🌙"
        hour < 12 -> "Доброе утро ☀️"
        hour < 18 -> "Добрый день 👋"
        else -> "Добрый вечер 🌆"
    }
}

@Composable
private fun WeekCalendarStrip(onDayClick: () -> Unit = {}) {
    val today = LocalDate.now()
    val days = (-30..30).map { today.plusDays(it.toLong()) }
    val listState = rememberLazyListState(initialFirstVisibleItemIndex = 28)

    LazyRow(
        state = listState,
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 20.dp)
    ) {
        itemsIndexed(days) { _, date ->
            val isToday = date == today
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        if (isToday) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    )
                    .width(52.dp)
                    .height(60.dp)
                    .clickable { onDayClick() },
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = date.dayOfMonth.toString(),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (isToday) Color.White
                    else MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = date.dayOfWeek
                        .getDisplayName(TextStyle.SHORT, Locale.getDefault())
                        .replaceFirstChar { it.uppercase() },
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isToday) Color.White.copy(alpha = 0.8f)
                    else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }
        }
    }
}

@Composable
private fun ListsOnlyContent(
    todoData: List<ItemMainState>,
    onClickGroup: (ItemMainState.ItemGroup) -> Unit,
    onClickList: (ItemMainState.ItemListType) -> Unit,
    onSwipeToDelete: (ItemMainState.ItemListType) -> Unit,
    modifier: Modifier = Modifier
) {
    PgPageLayout(modifier = modifier) {
        Box(modifier = Modifier.fillMaxSize().weight(1F)) {
            ToDoMainScreen(
                data = todoData,
                currentDate = "",
                scheduledTodayTaskCount = "",
                scheduledTaskCount = "",
                allTaskCount = "",
                isAllTaskSelected = false,
                isScheduledTodayTaskSelected = false,
                isScheduledTaskSelected = false,
                onClickGroup = onClickGroup,
                onClickList = onClickList,
                onSwipeToDelete = onSwipeToDelete,
                onClickScheduledTodayTask = {},
                onClickScheduledTask = {},
                onClickAllTask = {},
                showOnlyLists = true
            )
        }
    }
}

@Composable
private fun DashboardContent(
    email: String,
    todoData: List<ItemMainState>,
    currentDate: String,
    scheduledTodayTaskCount: String,
    scheduledTaskCount: String,
    allTaskCount: String,
    isAllTaskSelected: Boolean,
    isScheduledTodayTaskSelected: Boolean,
    isScheduledTaskSelected: Boolean,
    onClickGroup: (ItemMainState.ItemGroup) -> Unit,
    onClickList: (ItemMainState.ItemListType) -> Unit,
    onSwipeToDelete: (ItemMainState.ItemListType) -> Unit,
    onClickScheduledTodayTask: () -> Unit,
    onClickScheduledTask: () -> Unit,
    onClickAllTask: () -> Unit,
    onSettingClick: () -> Unit,
    onClickSearch: () -> Unit,
    onAddNewListClick: () -> Unit,
    onAddNewGroupClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uriHandler = LocalUriHandler.current
    val accentColor = MaterialTheme.colorScheme.primary

    val activeFilter = when {
        isScheduledTodayTaskSelected -> 0
        isScheduledTaskSelected -> 1
        isAllTaskSelected -> 2
        else -> -1
    }

    Column(modifier = modifier.fillMaxSize()) {

        // Заголовок
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = getGreeting(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                    Text(
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
                Text(
                    text = "Поддержать",
                    style = MaterialTheme.typography.labelMedium,
                    color = accentColor,
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(accentColor.copy(alpha = 0.1f))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                        .clickable {
                            uriHandler.openUri("https://yoomoney.ru/fundraise/1GV365N919A.260405")
                        }
                )
            }

            Spacer(Modifier.height(16.dp))

            // Строка поиска
            OutlinedTextField(
                value = "",
                onValueChange = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .clickable { onClickSearch() },
                enabled = false,
                placeholder = {
                    Text(
                        "Поиск задач...",
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                        style = MaterialTheme.typography.bodyMedium
                    )
                },
                leadingIcon = {
                    Icon(
                        Icons.Rounded.Search,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                    )
                },
                shape = RoundedCornerShape(50.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    disabledBorderColor = Color.Transparent,
                )
            )
        }

        // Календарь-карусель — при нажатии открывает экран Календарь
        WeekCalendarStrip(onDayClick = onClickScheduledTask)

        // Фильтры-таблетки
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                label = stringResource(R.string.todo_today),
                selected = activeFilter == 0,
                accentColor = accentColor,
                onClick = onClickScheduledTodayTask
            )
            FilterChip(
                label = stringResource(R.string.todo_scheduled),
                selected = activeFilter == 1,
                accentColor = accentColor,
                onClick = onClickScheduledTask
            )
            FilterChip(
                label = stringResource(R.string.todo_all),
                selected = activeFilter == 2,
                accentColor = accentColor,
                onClick = onClickAllTask
            )
        }

        Spacer(Modifier.height(8.dp))

        // Список
        Box(modifier = Modifier.fillMaxSize().weight(1F)) {
            ToDoMainScreen(
                data = todoData,
                currentDate = currentDate,
                scheduledTodayTaskCount = scheduledTodayTaskCount,
                scheduledTaskCount = scheduledTaskCount,
                allTaskCount = allTaskCount,
                isAllTaskSelected = isAllTaskSelected,
                isScheduledTodayTaskSelected = isScheduledTodayTaskSelected,
                isScheduledTaskSelected = isScheduledTaskSelected,
                onClickGroup = onClickGroup,
                onClickList = onClickList,
                onSwipeToDelete = onSwipeToDelete,
                onClickScheduledTodayTask = onClickScheduledTodayTask,
                onClickScheduledTask = onClickScheduledTask,
                onClickAllTask = onClickAllTask,
            )
        }
    }
}

@Composable
private fun FilterChip(
    label: String,
    selected: Boolean,
    accentColor: Color,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50.dp))
            .background(
                if (selected) accentColor
                else Color(0xFFF0F0F0)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 24.dp, vertical = 10.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = if (selected) Color.White
            else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
        )
    }
}