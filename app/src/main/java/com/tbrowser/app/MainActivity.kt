package com.tbrowser.app

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Bitmap
import android.net.ConnectivityManager
import android.net.Network
import android.net.Uri
import android.os.Bundle
import android.webkit.CookieManager
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.view.MotionEvent
import android.webkit.SslErrorHandler
import android.net.http.SslError
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CreateNewFolder
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DesktopWindows
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.Tab
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.tbrowser.app.data.Bookmark
import com.tbrowser.app.data.BrowserTheme
import com.tbrowser.app.data.Folder
import com.tbrowser.app.data.SearchEngine
import com.tbrowser.app.data.SearchEngines
import com.tbrowser.app.data.Themes
import com.tbrowser.app.ui.theme.TBrowserTheme
import com.tbrowser.app.ui.viewmodels.BookmarkViewModel
import kotlinx.coroutines.launch
import java.net.URLEncoder

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.TRANSPARENT
        window.navigationBarColor = android.graphics.Color.TRANSPARENT
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            val app = application as TBrowserApp
            val appScope = rememberCoroutineScope()
            val factory = remember { object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T =
                    BookmarkViewModel(app.repository) as T
            } }
            val bookmarksVm: BookmarkViewModel = viewModel(factory = factory)
            val themeId by app.preferences.themeId.collectAsState(initial = "zenit")
            val engineId by app.preferences.searchEngineId.collectAsState(initial = "zen")
            val bgUri by app.preferences.customBackgroundUri.collectAsState(initial = null)
            val logoUri by app.preferences.customLogoUri.collectAsState(initial = null)
            val customName by app.preferences.customAppName.collectAsState(initial = "TBrowser")
            val theme = Themes.getById(themeId)
            TBrowserTheme(theme) {
                BrowserRoot(
                    vm = bookmarksVm,
                    theme = theme,
                    engine = SearchEngines.getById(engineId),
                    backgroundUri = bgUri,
                    logoUri = logoUri,
                    appName = customName,
                    onThemeChange = { id -> appScope.launch { app.preferences.setThemeId(id) } },
                    onEngineChange = { id -> appScope.launch { app.preferences.setSearchEngineId(id) } },
                    onBackgroundChange = { uri -> appScope.launch { app.preferences.setCustomBackgroundUri(uri) } },
                    onLogoChange = { uri -> appScope.launch { app.preferences.setCustomLogoUri(uri) } },
                    onNameChange = { name -> appScope.launch { app.preferences.setCustomAppName(name) } }
                )
            }
        }
    }
}

private enum class MainTab { HOME, BOOKMARKS, SETTINGS }

private fun userAgentForMode(context: Context, desktopMode: Boolean): String {
    val mobileUserAgent = android.webkit.WebSettings.getDefaultUserAgent(context)
    if (!desktopMode) return mobileUserAgent
    return mobileUserAgent
        .replace(Regex("\\(Linux; Android[^)]*\\)"), "(X11; Linux x86_64)")
        .replace("; wv", "")
        .replace("Version/4.0 ", "")
        .replace(" Mobile", "")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BrowserRoot(
    vm: BookmarkViewModel,
    theme: BrowserTheme,
    engine: SearchEngine,
    backgroundUri: String?,
    logoUri: String?,
    appName: String,
    onThemeChange: (String) -> Unit,
    onEngineChange: (String) -> Unit,
    onBackgroundChange: (String?) -> Unit,
    onLogoChange: (String?) -> Unit,
    onNameChange: (String) -> Unit
) {
    val context = LocalContext.current
    val bookmarks by vm.bookmarks.collectAsState()
    val folders by vm.folders.collectAsState()
    val scope = rememberCoroutineScope()
    val snack = remember { SnackbarHostState() }
    var tab by rememberSaveable { mutableStateOf(MainTab.HOME) }
    val tabsState = remember { TabsState() }
    var showTabs by remember { mutableStateOf(false) }
    var addingBookmark by remember { mutableStateOf(false) }
    var editingBookmark by remember { mutableStateOf<Bookmark?>(null) }
    var creatingFolder by remember { mutableStateOf(false) }
    var folderActions by remember { mutableStateOf<Folder?>(null) }
    var selectedFolder by remember { mutableStateOf<Long?>(-1L) }

    BackHandler(enabled = tabsState.visible) {
        val activeTab = tabsState.active
        val wv = activeTab?.let { tabsState.webViews[it.id] }
        if (wv?.canGoBack() == true) wv.goBack() else tabsState.visible = false
    }

    val pickBackground = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        uri?.let {
            runCatching { context.contentResolver.takePersistableUriPermission(it, android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION) }
            onBackgroundChange(it.toString())
        }
    }
    val pickLogo = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        uri?.let {
            runCatching { context.contentResolver.takePersistableUriPermission(it, android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION) }
            onLogoChange(it.toString())
        }
    }

    fun openAddress(input: String) {
        val destination = resolveInput(input, engine) ?: return
        val alreadyOpen = tabsState.items.firstOrNull { it.url == destination || it.address == destination }
        if (alreadyOpen != null) tabsState.select(alreadyOpen.id) else tabsState.openNewTab(destination)
        tab = MainTab.HOME
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0.dp),
        snackbarHost = { SnackbarHost(snack) },
        bottomBar = {
            if (!tabsState.visible) {
                Column {
                    val activeTab = tabsState.active
                    if (activeTab != null) {
                        Surface(color = MaterialTheme.colorScheme.surface, tonalElevation = 2.dp) {
                            Row(
                                modifier = Modifier.fillMaxWidth().clickable { tabsState.visible = true }
                                    .padding(start = 14.dp, end = 4.dp, top = 8.dp, bottom = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.Tab, null, tint = theme.primary, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(10.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(
                                        activeTab.title.ifBlank { activeTab.url.ifBlank { "Новая вкладка" } },
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        if (tabsState.items.size == 1) "Вернуться к вкладке" else "Открыто вкладок: ${tabsState.items.size}",
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = .55f)
                                    )
                                }
                                TextButton(onClick = { showTabs = true }) { Text("Все") }
                            }
                        }
                    }
                    NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                        NavigationBarItem(selected = tab == MainTab.HOME, onClick = { tab = MainTab.HOME }, icon = { Icon(Icons.Default.Home, null) }, label = { Text("Главная") })
                        NavigationBarItem(selected = tab == MainTab.BOOKMARKS, onClick = { tab = MainTab.BOOKMARKS }, icon = { Icon(Icons.Default.Bookmark, null) }, label = { Text("Закладки") })
                        NavigationBarItem(selected = tab == MainTab.SETTINGS, onClick = { tab = MainTab.SETTINGS }, icon = { Icon(Icons.Default.Tune, null) }, label = { Text("Настроить") })
                    }
                }
            }
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            val activeTab = tabsState.active
            if (tabsState.visible && activeTab != null) {
                BrowserPage(
                    tab = activeTab,
                    webViews = tabsState.webViews,
                    saved = bookmarks.any { it.url == activeTab.url || it.url == activeTab.address },
                    onAddressChange = { activeTab.address = it },
                    onGo = { input ->
                        resolveInput(input, engine)?.let { destination ->
                            activeTab.url = destination
                            activeTab.address = destination
                        }
                    },
                    onBack = {
                        val wv = tabsState.webViews[activeTab.id]
                        if (wv?.canGoBack() == true) wv.goBack() else tabsState.visible = false
                    },
                    onForward = { tabsState.webViews[activeTab.id]?.goForward() },
                    onRefresh = { tabsState.webViews[activeTab.id]?.reload() },
                    onSave = {
                        val target = tabsState.webViews[activeTab.id]?.url?.takeIf { it.startsWith("http") } ?: activeTab.url
                        if (target.isNotBlank()) {
                            val found = bookmarks.firstOrNull { it.url == target }
                            if (found != null) {
                                vm.deleteBookmark(found)
                                scope.launch { snack.showSnackbar("Удалено из закладок") }
                            } else {
                                vm.addBookmark(activeTab.title.ifBlank { target }, target)
                                scope.launch { snack.showSnackbar("Добавлено в закладки ⭐") }
                            }
                        }
                    },
                    onToggleDesktopMode = {
                        val nextMode = !activeTab.desktop
                        activeTab.desktop = nextMode
                        tabsState.webViews[activeTab.id]?.let { browser ->
                            browser.settings.userAgentString = userAgentForMode(context, nextMode)
                            browser.reload()
                        }
                    },
                    onOpenTabs = { showTabs = true },
                    onOpenMenu = {
                        tabsState.visible = false
                        tab = MainTab.HOME
                    },
                    tabCount = tabsState.items.size,
                    theme = theme,
                    engine = engine
                )
            } else when (tab) {
                MainTab.HOME -> HomeScreen(
                    appName = appName,
                    theme = theme,
                    engine = engine,
                    backgroundUri = backgroundUri,
                    logoUri = logoUri,
                    bookmarks = bookmarks,
                    folders = folders,
                    selectedFolder = selectedFolder,
                    onSelectFolder = { selectedFolder = it },
                    onOpen = { openAddress(it) },
                    onSearch = { openAddress(it) },
                    onAdd = { addingBookmark = true },
                    onFolderActions = { folderActions = it },
                    onAllBookmarks = { tab = MainTab.BOOKMARKS }
                )
                MainTab.BOOKMARKS -> BookmarksScreen(
                    bookmarks = bookmarks,
                    folders = folders,
                    theme = theme,
                    onOpen = { openAddress(it) },
                    onAddBookmark = { addingBookmark = true },
                    onCreateFolder = { creatingFolder = true },
                    onFolderActions = { folderActions = it },
                    onEdit = { editingBookmark = it },
                    onDelete = { vm.deleteBookmark(it) },
                    onMove = { id, folder -> vm.moveBookmark(id, folder) }
                )
                MainTab.SETTINGS -> SettingsScreen(
                    theme = theme,
                    engine = engine,
                    appName = appName,
                    backgroundUri = backgroundUri,
                    logoUri = logoUri,
                    onThemeChange = onThemeChange,
                    onEngineChange = onEngineChange,
                    onNameChange = onNameChange,
                    onChooseBackground = { pickBackground.launch(arrayOf("image/*")) },
                    onClearBackground = { onBackgroundChange(null) },
                    onChooseLogo = { pickLogo.launch(arrayOf("image/*")) },
                    onClearLogo = { onLogoChange(null) }
                )
            }
        }
    }

    if (addingBookmark) {
        BookmarkDialog(
            folders = folders,
            onDismiss = { addingBookmark = false },
            onSave = { title, url, folder -> vm.addBookmark(title, url, folder); addingBookmark = false }
        )
    }
    if (editingBookmark != null) {
        val b = editingBookmark!!
        BookmarkDialog(
            initialTitle = b.title,
            initialUrl = b.url,
            initialFolderId = b.folderId,
            folders = folders,
            onDismiss = { editingBookmark = null },
            onSave = { title, url, folder -> vm.updateBookmark(b.copy(title = title, url = url, folderId = folder)); editingBookmark = null }
        )
    }
    if (creatingFolder) {
        FolderDialog(onDismiss = { creatingFolder = false }, onSave = { vm.createFolder(it); creatingFolder = false })
    }
    folderActions?.let { folder ->
        FolderEditDialog(
            folder = folder,
            onDismiss = { folderActions = null },
            onRename = { name -> vm.renameFolder(folder, name); folderActions = null },
            onDelete = {
                vm.deleteFolder(folder)
                if (selectedFolder == folder.id) selectedFolder = -1L
                folderActions = null
                scope.launch { snack.showSnackbar("Папка «${folder.name}» удалена") }
            }
        )
    }
    if (showTabs) {
        TabsSheet(
            tabs = tabsState.items,
            activeId = tabsState.activeId,
            theme = theme,
            onSelect = { id ->
                tabsState.select(id)
                showTabs = false
            },
            onClose = { id -> tabsState.close(id) },
            onNew = {
                tabsState.openNewTab("")
                showTabs = false
            },
            onDismiss = { showTabs = false }
        )
    }
}

@Composable
private fun HomeScreen(
    appName: String,
    theme: BrowserTheme,
    engine: SearchEngine,
    backgroundUri: String?,
    logoUri: String?,
    bookmarks: List<Bookmark>,
    folders: List<Folder>,
    selectedFolder: Long?,
    onSelectFolder: (Long?) -> Unit,
    onOpen: (String) -> Unit,
    onSearch: (String) -> Unit,
    onAdd: () -> Unit,
    onFolderActions: (Folder) -> Unit,
    onAllBookmarks: () -> Unit
) {
    var query by remember { mutableStateOf("") }
    var queryFocused by remember { mutableStateOf(false) }
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current
    fun hideKeyboard() {
        keyboardController?.hide()
        focusManager.clearFocus()
    }
    fun submitSearch() {
        hideKeyboard()
        onSearch(query)
    }
    val shown = remember(bookmarks, selectedFolder) {
        bookmarks.filter { when (selectedFolder) { -1L -> true; null -> it.folderId == null; else -> it.folderId == selectedFolder } }
    }
    Box(Modifier.fillMaxSize().statusBarsPadding()) {
        if (backgroundUri != null) {
            AsyncImage(model = backgroundUri, contentDescription = null, modifier = Modifier.fillMaxSize(), contentScale = androidx.compose.ui.layout.ContentScale.Crop, alpha = 0.30f)
        }
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 22.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        if (logoUri != null) AsyncImage(model = logoUri, contentDescription = "Логотип", modifier = Modifier.size(54.dp).clip(RoundedCornerShape(18.dp)), contentScale = androidx.compose.ui.layout.ContentScale.Crop) else TLogo(theme, 54)
                        Column {
                            Text(appName, fontSize = 23.sp, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.onBackground)
                            Text("Твой футбол. Твой интернет.", fontSize = 12.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = .6f))
                        }
                    }
                    Surface(shape = CircleShape, color = theme.primary.copy(alpha = .1f)) {
                        Text("⚽", modifier = Modifier.padding(12.dp), fontSize = 20.sp)
                    }
                }
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(22.dp)).background(MaterialTheme.colorScheme.surface).padding(horizontal = 16.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Search, null, tint = theme.primary)
                    Spacer(Modifier.width(10.dp))
                    BasicTextField(
                        value = query, onValueChange = { query = it }, singleLine = true,
                        modifier = Modifier.weight(1f).padding(vertical = 15.dp).onFocusChanged { queryFocused = it.isFocused },
                        textStyle = MaterialTheme.typography.bodyLarge.copy(color = MaterialTheme.colorScheme.onSurface),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(onSearch = { submitSearch() }),
                        decorationBox = { inner -> Box { if (query.isEmpty()) Text("Искать в ${engine.name} или ввести адрес", color = MaterialTheme.colorScheme.onSurface.copy(alpha = .45f), fontSize = 14.sp); inner() } }
                    )
                    if (queryFocused) IconButton(onClick = { hideKeyboard() }) { Icon(Icons.Default.KeyboardArrowDown, "Скрыть клавиатуру") }
                    else if (query.isNotEmpty()) IconButton(onClick = { submitSearch() }) { Icon(Icons.AutoMirrored.Filled.ArrowForward, "Найти", tint = theme.primary) }
                }
            }
            item {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    Column {
                        Text("Избранное", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
                        Text("Все любимые сайты под рукой", fontSize = 13.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = .55f))
                    }
                    IconButton(onClick = onAdd) { Icon(Icons.Default.Add, "Добавить закладку", tint = theme.primary) }
                }
            }
            item {
                Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FolderPill("Все", selectedFolder == -1L, theme, { onSelectFolder(-1L) }, showAll = true)
                    FolderPill("Без папки", selectedFolder == null, theme, { onSelectFolder(null) })
                    folders.forEach { folder ->
                        FolderPill(
                            name = folder.name,
                            selected = selectedFolder == folder.id,
                            theme = theme,
                            onClick = { onSelectFolder(folder.id) },
                            onEdit = { onFolderActions(folder) }
                        )
                    }
                }
            }
            if (shown.isEmpty()) {
                item {
                    EmptyState(theme, if (selectedFolder == null) "Пока нет избранных сайтов" else "В этой папке пока пусто", "Нажми + чтобы добавить свой первый сайт", onAdd)
                }
            } else {
                val rows = shown.chunked(2)
                items(rows) { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                        row.forEach { bookmark ->
                            BookmarkCard(bookmark, theme, Modifier.weight(1f), onClick = { onOpen(bookmark.url) })
                        }
                        if (row.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
            }
            item {
                OutlinedButton(onClick = onAllBookmarks, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
                    Icon(Icons.Default.Bookmark, null, modifier = Modifier.size(18.dp)); Spacer(Modifier.width(8.dp)); Text("Управлять закладками")
                }
            }
            item { ClubBanner(theme) }
            item {
                Image(
                    painter = painterResource(id = R.drawable.anton_brand_badge),
                    contentDescription = "Фирменный логотип Антона",
                    modifier = Modifier.fillMaxWidth().aspectRatio(340f / 110f).clip(RoundedCornerShape(16.dp)),
                    contentScale = androidx.compose.ui.layout.ContentScale.FillBounds
                )
            }
        }
    }
}

@Composable
private fun ClubBanner(theme: BrowserTheme) {
    Surface(shape = RoundedCornerShape(22.dp), color = theme.primary, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.background(Brush.horizontalGradient(listOf(theme.gradientStart, theme.gradientEnd))).padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(Modifier.weight(1f)) {
                Text("ТВОЯ КЛУБНАЯ ТЕМА", fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp, color = theme.onPrimary.copy(alpha = .78f))
                Spacer(Modifier.height(4.dp))
                Text(theme.name, fontSize = 23.sp, fontWeight = FontWeight.ExtraBold, color = theme.onPrimary)
                Text(theme.description, fontSize = 12.sp, color = theme.onPrimary.copy(alpha = .88f))
            }
            Spacer(Modifier.width(12.dp))
            ClubBadge(theme, 62)
        }
    }
}

@Composable
private fun ClubBadge(theme: BrowserTheme, size: Int) {
    val shape = RoundedCornerShape((size / 3).dp)
    Box(
        modifier = Modifier.size(size.dp)
            .clip(shape)
            .background(Brush.verticalGradient(listOf(theme.gradientEnd, theme.gradientStart)))
            .border(2.dp, Color.White.copy(alpha = .85f), shape),
        contentAlignment = Alignment.Center
    ) {
        Text(theme.clubMark ?: "T", color = Color.White, fontSize = if ((theme.clubMark?.length ?: 1) > 1) 15.sp else 24.sp, fontWeight = FontWeight.Black)
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun FolderPill(
    name: String,
    selected: Boolean,
    theme: BrowserTheme,
    onClick: () -> Unit,
    showAll: Boolean = false,
    onEdit: (() -> Unit)? = null
) {
    Surface(
        modifier = Modifier.combinedClickable(onClick = onClick, onLongClick = onEdit),
        shape = RoundedCornerShape(50),
        color = if (selected) theme.primary else MaterialTheme.colorScheme.surface,
        contentColor = if (selected) Color.White else MaterialTheme.colorScheme.onSurface
    ) {
        Row(
            Modifier.padding(start = 15.dp, end = if (selected && onEdit != null) 8.dp else 15.dp, top = 10.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            if (!showAll) Icon(Icons.Default.Folder, null, modifier = Modifier.size(15.dp))
            Text(name, fontSize = 13.sp, fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal)
            if (selected && onEdit != null) {
                Icon(
                    Icons.Default.Edit,
                    contentDescription = "Изменить или удалить папку",
                    modifier = Modifier.size(26.dp).clip(CircleShape).clickable(onClick = onEdit).padding(5.dp)
                )
            }
        }
    }
}

// Real site icon: the Yandex icon service (crisp 64 px icons) first, then the
// site's own /favicon.ico, and finally the old letter tile when both fail.
private fun siteHost(url: String): String? {
    val normalized = if (url.startsWith("http")) url else "https://$url"
    return runCatching { java.net.URI(normalized).host }.getOrNull()
        ?.removePrefix("www.")
        ?.takeIf { it.isNotBlank() && it.contains('.') }
}

@Composable
private fun SiteIcon(url: String, title: String, theme: BrowserTheme, size: Int) {
    val host = remember(url) { siteHost(url) }
    val sources = remember(host) {
        if (host == null) emptyList() else listOf(
            "https://favicon.yandex.net/favicon/v2/$host?size=64",
            "https://$host/favicon.ico"
        )
    }
    var attempt by remember(url) { mutableIntStateOf(0) }
    val source = sources.getOrNull(attempt)
    var loaded by remember(url, source) { mutableStateOf(false) }
    Surface(
        shape = RoundedCornerShape(13.dp),
        color = if (source == null) theme.primary.copy(alpha = .12f) else Color.White,
        modifier = Modifier.size(size.dp)
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            if (source != null) {
                AsyncImage(
                    model = source,
                    contentDescription = null,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxSize().padding((size / 5).dp),
                    onSuccess = { loaded = true },
                    onError = { attempt += 1 }
                )
            }
            if (!loaded) {
                val letter = remember(title) {
                    (title.firstOrNull() ?: '•').uppercaseChar().toString()
                }
                Text(letter, fontWeight = FontWeight.Bold, fontSize = (size / 2).sp, color = theme.primary)
            }
        }
    }
}

@Composable
private fun BookmarkCard(bookmark: Bookmark, theme: BrowserTheme, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.height(116.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(Modifier.fillMaxSize().padding(14.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                SiteIcon(url = bookmark.url, title = bookmark.title, theme = theme, size = 42)
                Icon(Icons.Default.Star, null, modifier = Modifier.size(17.dp), tint = theme.accent)
            }
            Column {
                Text(bookmark.title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis, color = MaterialTheme.colorScheme.onSurface)
                Text(bookmark.url.removePrefix("https://").removePrefix("www.").trimEnd('/'), fontSize = 10.sp, maxLines = 1, overflow = TextOverflow.Ellipsis, color = MaterialTheme.colorScheme.onSurface.copy(alpha = .48f))
            }
        }
    }
}

@Composable
private fun EmptyState(theme: BrowserTheme, title: String, subtitle: String, onAdd: () -> Unit) {
    Column(Modifier.fillMaxWidth().padding(vertical = 30.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(shape = CircleShape, color = theme.primary.copy(alpha = .1f), modifier = Modifier.size(72.dp)) { Box(contentAlignment = Alignment.Center) { Icon(Icons.Default.BookmarkBorder, null, tint = theme.primary, modifier = Modifier.size(32.dp)) } }
        Spacer(Modifier.height(14.dp)); Text(title, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
        Spacer(Modifier.height(4.dp)); Text(subtitle, color = MaterialTheme.colorScheme.onBackground.copy(alpha = .55f), fontSize = 13.sp)
        Spacer(Modifier.height(12.dp)); Button(onClick = onAdd) { Icon(Icons.Default.Add, null); Spacer(Modifier.width(6.dp)); Text("Добавить сайт") }
    }
}

@Composable
private fun TLogo(theme: BrowserTheme, size: Int) {
    Box(Modifier.size(size.dp).clip(RoundedCornerShape((size / 3).dp)).background(Brush.linearGradient(listOf(theme.gradientStart, theme.gradientEnd))), contentAlignment = Alignment.Center) {
        Text("T", color = Color.White, fontSize = (size * .62).sp, fontWeight = FontWeight.Black, lineHeight = (size * .64).sp)
    }
}

private class TouchFriendlyWebView(context: Context) : WebView(context) {
    override fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN, MotionEvent.ACTION_MOVE -> parent?.requestDisallowInterceptTouchEvent(true)
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> parent?.requestDisallowInterceptTouchEvent(false)
        }
        return super.onTouchEvent(event)
    }
}

private class BrowserTab(val id: Long, initialUrl: String) {
    var url by mutableStateOf(initialUrl)
    var address by mutableStateOf(initialUrl)
    var title by mutableStateOf("")
    var progress by mutableFloatStateOf(0f)
    var error by mutableStateOf<String?>(null)
    var desktop by mutableStateOf(false)
    var finished = false
}

private class TabsState {
    val items = mutableStateListOf<BrowserTab>()
    var activeId by mutableStateOf<Long?>(null)
    var visible by mutableStateOf(false)
    val webViews = mutableMapOf<Long, WebView>()
    private var nextId = 1L

    val active: BrowserTab? get() = items.firstOrNull { it.id == activeId }

    fun openNewTab(url: String): BrowserTab {
        val created = BrowserTab(nextId++, url)
        items.add(created)
        activeId = created.id
        visible = true
        return created
    }

    fun close(id: Long) {
        val index = items.indexOfFirst { it.id == id }
        if (index < 0) return
        items.removeAt(index)
        webViews.remove(id)?.let { view ->
            view.stopLoading()
            view.webViewClient = WebViewClient()
            view.webChromeClient = null
            // Destroy after the current frame so Compose can detach the view first.
            view.post { runCatching { view.destroy() } }
        }
        if (activeId == id) {
            activeId = items.getOrNull(index)?.id ?: items.getOrNull(index - 1)?.id
        }
        if (items.isEmpty()) visible = false
    }

    fun select(id: Long) {
        activeId = id
        visible = true
    }
}

private fun resolveInput(input: String, engine: SearchEngine): String? {
    val query = input.trim()
    if (query.isBlank()) return null
    return if (SearchEngines.isUrl(query)) SearchEngines.normalizeUrl(query)
    else engine.urlTemplate.format(URLEncoder.encode(query, "UTF-8"))
}

@SuppressLint("SetJavaScriptEnabled")
private fun createTabWebView(ctx: Context, tab: BrowserTab): WebView {
    return TouchFriendlyWebView(ctx).apply {
        settings.javaScriptEnabled = true
        settings.domStorageEnabled = true
        settings.loadsImagesAutomatically = true
        settings.useWideViewPort = true
        settings.loadWithOverviewMode = true
        settings.setSupportZoom(true)
        settings.builtInZoomControls = true
        settings.displayZoomControls = false
        // Keep WebView's genuine User-Agent. Partially impersonating Chrome can
        // break anti-bot checks because the underlying browser is still WebView.
        settings.javaScriptCanOpenWindowsAutomatically = true
        settings.setSupportMultipleWindows(false) // Route window.open into this tab.
        settings.safeBrowsingEnabled = true
        settings.userAgentString = userAgentForMode(ctx, tab.desktop)
        CookieManager.getInstance().setAcceptCookie(true)
        CookieManager.getInstance().setAcceptThirdPartyCookies(this, true)
        webViewClient = object : WebViewClient() {
            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                tab.error = null
                tab.finished = false
                tab.progress = 0f
                url?.let { tab.address = it }
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                tab.finished = true
                if (tab.error == "Сайт не прошёл проверку сертификата безопасности") tab.error = null
                view?.evaluateJavascript(
                    "(function(){var s=document.getElementById('tbrowser-touch-style');if(!s){s=document.createElement('style');s.id='tbrowser-touch-style';(document.head||document.documentElement).appendChild(s)}s.textContent='html,body{touch-action:pan-x pan-y pinch-zoom!important;overscroll-behavior:auto!important}';})()",
                    null
                )
                url?.let { tab.address = it }
                tab.title = view?.title.orEmpty()
                tab.progress = 1f

                // Some sites finish the request but leave an empty WebView after
                // a failed CAPTCHA/redirect. Detect a genuinely empty document so
                // the user gets feedback instead of a silent white screen.
                val finishedUrl = url
                view?.let { page ->
                    page.postDelayed({
                        if (finishedUrl != null && page.url == finishedUrl && tab.finished && tab.error == null) {
                            page.evaluateJavascript(
                                "(function(){var b=document.body;if(!b)return true;var text=(b.innerText||'').trim();var media=Array.from(b.querySelectorAll('img,canvas,iframe,video,svg,button,input,textarea,select,main,article,[role=main]'));var visible=media.some(function(e){var r=e.getBoundingClientRect(),s=getComputedStyle(e);return r.width>1&&r.height>1&&s.display!=='none'&&s.visibility!=='hidden'});return !text&&!visible})()"
                            ) { result ->
                                if (result == "true" && page.url == finishedUrl && tab.error == null) {
                                    tab.error = "Сайт загрузился, но оставил пустую страницу. Возможно, встроенный браузер не поддержал переход после CAPTCHA."
                                }
                            }
                        }
                    }, 5_000)
                }
            }

            override fun onReceivedError(
                view: WebView?,
                request: android.webkit.WebResourceRequest?,
                error: android.webkit.WebResourceError?
            ) {
                if (request?.isForMainFrame == true) {
                    val description = error?.description?.toString()?.takeIf { it.isNotBlank() }
                        ?: "Неизвестная ошибка WebView"
                    val code = error?.errorCode?.let { " (код $it)" }.orEmpty()
                    tab.error = "$description$code"
                    tab.progress = 1f
                }
            }

            override fun onReceivedHttpError(
                view: WebView?,
                request: android.webkit.WebResourceRequest?,
                errorResponse: android.webkit.WebResourceResponse?
            ) {
                val status = errorResponse?.statusCode
                if (request?.isForMainFrame == true && status != null && status >= 400) {
                    val reason = errorResponse?.reasonPhrase.orEmpty()
                    tab.error = "Сайт ответил ошибкой HTTP $status${if (reason.isBlank()) "" else ": $reason"}"
                    tab.progress = 1f
                }
            }

            override fun onReceivedSslError(view: WebView?, handler: SslErrorHandler?, error: SslError?) {
                handler?.cancel()
                // Ignore certificate errors from embedded media/CDNs. Only report
                // an SSL failure when it belongs to the main document itself.
                val failedUrl = error?.url?.substringBefore("#")
                val mainDocumentUrl = (view?.url ?: tab.url).substringBefore("#")
                if (!tab.finished && failedUrl != null && failedUrl == mainDocumentUrl) {
                    tab.error = "Сайт не прошёл проверку сертификата безопасности"
                }
            }
        }
        webChromeClient = object : WebChromeClient() {
            override fun onProgressChanged(view: WebView?, newProgress: Int) { tab.progress = newProgress / 100f }
            override fun onReceivedTitle(view: WebView?, title: String?) {
                title?.let { tab.title = it }
            }
        }
        tag = tab.url
        if (tab.url.isNotBlank()) loadUrl(tab.url)
    }
}

@Composable
private fun BrowserPage(
    tab: BrowserTab,
    webViews: MutableMap<Long, WebView>,
    saved: Boolean,
    onAddressChange: (String) -> Unit,
    onGo: (String) -> Unit,
    onBack: () -> Unit,
    onForward: () -> Unit,
    onRefresh: () -> Unit,
    onSave: () -> Unit,
    onToggleDesktopMode: () -> Unit,
    onOpenTabs: () -> Unit,
    onOpenMenu: () -> Unit,
    tabCount: Int,
    theme: BrowserTheme,
    engine: SearchEngine
) {
    val context = LocalContext.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current
    var addressFocused by remember { mutableStateOf(false) }
    fun hideKeyboard() {
        keyboardController?.hide()
        focusManager.clearFocus()
    }
    fun retryPage() {
        tab.error = null
        tab.progress = 0f
        tab.finished = false
        webViews[tab.id]?.reload()
    }

    DisposableEffect(context, tab.id) {
        val connectivity = requireNotNull(context.getSystemService(ConnectivityManager::class.java))
        val callback = object : ConnectivityManager.NetworkCallback() {
            override fun onAvailable(network: Network) {
                // A VPN may become the default network after the first request failed.
                // Retry that page once the system reports the new route.
                webViews[tab.id]?.post {
                    if (tab.error != null && tab.url.isNotBlank()) {
                        retryPage()
                    }
                }
            }
        }
        connectivity.registerDefaultNetworkCallback(callback)
        onDispose { connectivity.unregisterNetworkCallback(callback) }
    }
    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).statusBarsPadding()) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Назад") }
            Row(Modifier.weight(1f).clip(RoundedCornerShape(15.dp)).background(MaterialTheme.colorScheme.surface).padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                BasicTextField(
                    value = tab.address,
                    onValueChange = onAddressChange,
                    singleLine = true,
                    modifier = Modifier.weight(1f).padding(vertical = 12.dp).onFocusChanged { addressFocused = it.isFocused },
                    textStyle = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurface),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Go),
                    keyboardActions = KeyboardActions(onGo = { hideKeyboard(); onGo(tab.address) }),
                    decorationBox = { inner ->
                        Box {
                            if (tab.address.isEmpty()) Text("Поиск в ${engine.name} или адрес", color = MaterialTheme.colorScheme.onSurface.copy(alpha = .45f), fontSize = 13.sp)
                            inner()
                        }
                    }
                )
                if (addressFocused) IconButton(onClick = { hideKeyboard() }, modifier = Modifier.size(36.dp)) {
                    Icon(Icons.Default.KeyboardArrowDown, "Скрыть клавиатуру")
                }
                IconButton(onClick = onSave, modifier = Modifier.size(36.dp)) { Icon(if (saved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder, "Добавить в закладки", tint = theme.primary) }
            }
            Box {
                IconButton(onClick = onOpenTabs) {
                    Icon(Icons.Default.Tab, "Вкладки", tint = if (tabCount > 1) theme.primary else MaterialTheme.colorScheme.onSurface)
                }
                if (tabCount > 1) {
                    Surface(
                        shape = CircleShape,
                        color = theme.primary,
                        modifier = Modifier.align(Alignment.TopEnd).padding(top = 4.dp, end = 4.dp).size(16.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("$tabCount", fontSize = 10.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
        if (tab.progress in 0.01f..0.99f) androidx.compose.material3.LinearProgressIndicator(progress = tab.progress, modifier = Modifier.fillMaxWidth(), color = theme.primary)
        Box(Modifier.weight(1f).fillMaxWidth()) {
            if (tab.url.isBlank()) {
                NewTabScreen(theme, onOpenMenu)
            } else {
                key(tab.id) {
                    AndroidView(
                        modifier = Modifier.fillMaxSize(),
                        factory = { ctx ->
                            val cached = webViews[tab.id]
                            if (cached != null) {
                                // A WebView kept alive for a background tab still belongs to
                                // the old AndroidView holder, so detach it before re-use.
                                (cached.parent as? android.view.ViewGroup)?.removeView(cached)
                                cached
                            } else {
                                createTabWebView(ctx, tab).also { created -> webViews[tab.id] = created }
                            }
                        },
                        update = { view ->
                            if (view.tag != tab.url) {
                                view.tag = tab.url
                                view.loadUrl(tab.url)
                            }
                        }
                    )
                }
            }
            if (tab.error != null) {
                Surface(
                    modifier = Modifier.align(Alignment.TopCenter).fillMaxWidth().padding(horizontal = 8.dp, vertical = 6.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = .97f),
                    shadowElevation = 4.dp
                ) {
                    Column(Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("⚠", fontSize = 20.sp)
                            Spacer(Modifier.width(8.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Не удалось открыть сайт", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface, maxLines = 1)
                                Text(friendlyWebError(tab.error.orEmpty()), color = MaterialTheme.colorScheme.onSurface.copy(alpha = .75f), fontSize = 12.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                Text(tab.error.orEmpty(), fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = .45f), maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            IconButton(onClick = { retryPage() }) { Icon(Icons.Default.Refresh, "Повторить") }
                            IconButton(onClick = { tab.error = null }) { Icon(Icons.Default.Close, "Скрыть сообщение") }
                        }
                        TextButton(
                            onClick = {
                                val target = webViews[tab.id]?.url?.takeIf { it.startsWith("http") } ?: tab.url
                                runCatching {
                                    context.startActivity(android.content.Intent(android.content.Intent.ACTION_VIEW, Uri.parse(target)))
                                }
                            },
                            modifier = Modifier.align(Alignment.End)
                        ) { Text("Открыть в другом браузере") }
                    }
                }
            }
        }
        Row(
            Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surface).navigationBarsPadding().padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Назад") }
            IconButton(onClick = onForward) { Icon(Icons.AutoMirrored.Filled.ArrowForward, "Вперёд") }
            IconButton(onClick = onRefresh) { Icon(Icons.Default.Refresh, "Обновить") }
            TextButton(
                onClick = onToggleDesktopMode,
                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 0.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Default.DesktopWindows,
                        contentDescription = if (tab.desktop) "Переключить на мобильную версию" else "Переключить на версию для ПК",
                        modifier = Modifier.size(20.dp),
                        tint = if (tab.desktop) theme.primary else MaterialTheme.colorScheme.onSurface
                    )
                    Text(if (tab.desktop) "Моб." else "ПК", fontSize = 9.sp, lineHeight = 10.sp)
                }
            }
            TextButton(
                onClick = onOpenMenu,
                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 0.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.Home, "В главное меню", modifier = Modifier.size(20.dp), tint = theme.primary)
                    Text("Меню", fontSize = 9.sp, lineHeight = 10.sp)
                }
            }
        }
    }
}

@Composable
private fun NewTabScreen(theme: BrowserTheme, onOpenMenu: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TLogo(theme, 64)
        Spacer(Modifier.height(16.dp))
        Text("Новая вкладка", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
        Spacer(Modifier.height(6.dp))
        Text(
            "Введи адрес сверху или выбери сайт на главной",
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = .6f)
        )
        Spacer(Modifier.height(16.dp))
        Button(onClick = onOpenMenu, shape = RoundedCornerShape(14.dp)) {
            Icon(Icons.Default.Home, null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text("Открыть главную")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TabsSheet(
    tabs: List<BrowserTab>,
    activeId: Long?,
    theme: BrowserTheme,
    onSelect: (Long) -> Unit,
    onClose: (Long) -> Unit,
    onNew: () -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(onDismissRequest = onDismiss, containerColor = MaterialTheme.colorScheme.background) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 18.dp).navigationBarsPadding()) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Вкладки (${tabs.size})", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
                TextButton(onClick = onNew) {
                    Icon(Icons.Default.Add, null)
                    Spacer(Modifier.width(6.dp))
                    Text("Новая")
                }
            }
            if (tabs.isEmpty()) {
                Text("Нет открытых вкладок", color = MaterialTheme.colorScheme.onBackground.copy(alpha = .6f), modifier = Modifier.padding(vertical = 20.dp))
            } else {
                LazyColumn(Modifier.heightIn(max = 420.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(tabs, key = { it.id }) { item ->
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (item.id == activeId) theme.primary.copy(alpha = .12f) else MaterialTheme.colorScheme.surface
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                Row(
                                    Modifier.weight(1f).clickable { onSelect(item.id) }.padding(start = 12.dp, top = 10.dp, bottom = 10.dp, end = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    SiteIcon(url = item.url, title = item.title, theme = theme, size = 34)
                                    Spacer(Modifier.width(10.dp))
                                    Column {
                                        Text(
                                            item.title.ifBlank { item.url.ifBlank { "Новая вкладка" } },
                                            fontWeight = FontWeight.SemiBold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            item.address.ifBlank { "Пустая вкладка" },
                                            fontSize = 11.sp,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = .5f)
                                        )
                                    }
                                }
                                IconButton(onClick = { onClose(item.id) }) { Icon(Icons.Default.Close, "Закрыть вкладку") }
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(20.dp))
        }
    }
}

private fun friendlyWebError(error: String): String {
    val normalized = error.lowercase()
    return when {
        "err_proxy" in normalized || "err_tunnel" in normalized || "407" in normalized ->
            "VPN или прокси не пропускает соединение. Проверь настройки VPN и попробуй ещё раз."
        "err_name_not_resolved" in normalized ->
            "Не удалось найти адрес сайта. Проверь подключение VPN и его DNS."
        "err_internet_disconnected" in normalized || "err_network_changed" in normalized ->
            "Соединение прервалось. Проверь VPN и нажми «Повторить»."
        "http 401" in normalized -> "Сайт требует входа в аккаунт."
        "http 403" in normalized -> "Сайт запретил доступ с текущего подключения или VPN."
        "http 404" in normalized -> "Такой страницы на сайте нет. Проверь адрес."
        "http 5" in normalized -> "На стороне сайта произошла ошибка. Попробуй позже."
        "тайм-аут" in normalized || "timed out" in normalized || "err_connection_timed_out" in normalized ->
            "Сайт не ответил вовремя. Проверь подключение и настройки VPN, затем нажми «Повторить»."
        "err_connection_refused" in normalized ->
            "Сайт отклонил соединение. Проверь адрес и попробуй открыть его позже."
        "пустую страницу" in normalized ->
            "Сайт не показал содержимое после загрузки. CAPTCHA или перенаправление может не поддерживаться во встроенном браузере. Попробуй открыть страницу во внешнем браузере."
        "сертификат" in normalized || "ssl" in normalized || "cert" in normalized ->
            "Не удалось безопасно проверить сертификат сайта. Проверь дату на телефоне и настройки VPN."
        else -> "Проверь интернет и VPN. Некоторые сайты ограничивают доступ через VPN."
    }
}

@Composable
private fun BookmarksScreen(
    bookmarks: List<Bookmark>, folders: List<Folder>, theme: BrowserTheme,
    onOpen: (String) -> Unit, onAddBookmark: () -> Unit, onCreateFolder: () -> Unit,
    onFolderActions: (Folder) -> Unit,
    onEdit: (Bookmark) -> Unit, onDelete: (Bookmark) -> Unit, onMove: (Long, Long?) -> Unit
) {
    var query by remember { mutableStateOf("") }
    var folderFilter by remember { mutableStateOf<Long?>(-1L) }
    LaunchedEffect(folders) {
        val current = folderFilter
        if (current != -1L && current != null && folders.none { it.id == current }) folderFilter = -1L
    }
    val filtered = remember(bookmarks, folderFilter, query) {
        bookmarks.filter {
            val matchesFolder = when (folderFilter) {
                -1L -> true
                null -> it.folderId == null
                else -> it.folderId == folderFilter
            }
            matchesFolder && (query.isBlank() || it.title.contains(query, true) || it.url.contains(query, true))
        }
    }
    Column(Modifier.fillMaxSize().statusBarsPadding()) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
            Column { Text("Закладки", fontSize = 27.sp, fontWeight = FontWeight.Bold); Text("${bookmarks.size} сайтов • ${folders.size} папок", color = MaterialTheme.colorScheme.onBackground.copy(alpha = .55f), fontSize = 13.sp) }
            IconButton(onClick = onCreateFolder) { Icon(Icons.Default.CreateNewFolder, "Создать папку", tint = theme.primary) }
        }
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp).clip(RoundedCornerShape(16.dp)).background(MaterialTheme.colorScheme.surface).padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Search, null, tint = theme.primary); Spacer(Modifier.width(8.dp))
            BasicTextField(query, { query = it }, modifier = Modifier.weight(1f).padding(vertical = 14.dp), singleLine = true, textStyle = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurface), decorationBox = { inner -> Box { if (query.isEmpty()) Text("Поиск по закладкам", color = MaterialTheme.colorScheme.onSurface.copy(alpha = .45f)); inner() } })
        }
        Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FolderPill("Все", folderFilter == -1L, theme, { folderFilter = -1L }, showAll = true)
            FolderPill("Без папки", folderFilter == null, theme, { folderFilter = null })
            folders.forEach { folder ->
                FolderPill(
                    name = folder.name,
                    selected = folderFilter == folder.id,
                    theme = theme,
                    onClick = { folderFilter = folder.id },
                    onEdit = { onFolderActions(folder) }
                )
            }
        }
        if (filtered.isEmpty()) EmptyState(theme, "Ничего не найдено", "Попробуй изменить запрос или добавь сайт", onAddBookmark)
        else LazyColumn(contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp), verticalArrangement = Arrangement.spacedBy(9.dp), modifier = Modifier.weight(1f)) {
            items(filtered, key = { it.id }) { bookmark -> BookmarkRow(bookmark, folders, theme, onOpen, onEdit, onDelete, onMove) }
        }
        Button(onClick = onAddBookmark, modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp), shape = RoundedCornerShape(15.dp)) { Icon(Icons.Default.Add, null); Spacer(Modifier.width(8.dp)); Text("Добавить закладку") }
    }
}

@Composable
private fun BookmarkRow(bookmark: Bookmark, folders: List<Folder>, theme: BrowserTheme, onOpen: (String) -> Unit, onEdit: (Bookmark) -> Unit, onDelete: (Bookmark) -> Unit, onMove: (Long, Long?) -> Unit) {
    var menu by remember { mutableStateOf(false) }
    var chooseFolder by remember { mutableStateOf(false) }
    Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.fillMaxWidth().clickable { onOpen(bookmark.url) }.padding(start = 13.dp, end = 4.dp, top = 10.dp, bottom = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            SiteIcon(url = bookmark.url, title = bookmark.title, theme = theme, size = 44)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(bookmark.title, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(bookmark.url.removePrefix("https://").removePrefix("www.").trimEnd('/'), fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = .52f), maxLines = 1, overflow = TextOverflow.Ellipsis)
                folders.firstOrNull { it.id == bookmark.folderId }?.let { Text(it.name, fontSize = 10.sp, color = theme.primary, modifier = Modifier.padding(top = 2.dp)) }
            }
            Box {
                IconButton(onClick = { menu = true }) { Icon(Icons.Default.MoreVert, "Действия") }
                DropdownMenu(expanded = menu, onDismissRequest = { menu = false }) {
                    DropdownMenuItem(text = { Text("Изменить") }, leadingIcon = { Icon(Icons.Default.Edit, null) }, onClick = { menu = false; onEdit(bookmark) })
                    DropdownMenuItem(text = { Text("Переместить в папку") }, leadingIcon = { Icon(Icons.Default.Folder, null) }, onClick = { menu = false; chooseFolder = true })
                    DropdownMenuItem(text = { Text("Без папки") }, onClick = { menu = false; onMove(bookmark.id, null) })
                    DropdownMenuItem(text = { Text("Удалить") }, leadingIcon = { Icon(Icons.Default.Delete, null) }, onClick = { menu = false; onDelete(bookmark) })
                }
            }
        }
    }
    if (chooseFolder) {
        AlertDialog(
            onDismissRequest = { chooseFolder = false },
            title = { Text("Переместить закладку") },
            text = {
                Column {
                    if (folders.isEmpty()) Text("Сначала создай папку в разделе закладок.")
                    folders.forEach { folder ->
                        TextButton(onClick = { onMove(bookmark.id, folder.id); chooseFolder = false }, modifier = Modifier.fillMaxWidth()) {
                            Icon(Icons.Default.Folder, null, tint = theme.primary)
                            Spacer(Modifier.width(8.dp))
                            Text(folder.name, modifier = Modifier.weight(1f))
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { chooseFolder = false }) { Text("Готово") } }
        )
    }
}

@Composable
private fun SettingsScreen(
    theme: BrowserTheme, engine: SearchEngine, appName: String, backgroundUri: String?, logoUri: String?,
    onThemeChange: (String) -> Unit, onEngineChange: (String) -> Unit, onNameChange: (String) -> Unit,
    onChooseBackground: () -> Unit, onClearBackground: () -> Unit,
    onChooseLogo: () -> Unit, onClearLogo: () -> Unit
) {
    var name by remember(appName) { mutableStateOf(appName) }
    LazyColumn(Modifier.fillMaxSize().statusBarsPadding(), contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        item {
            Text("Настройки", fontSize = 27.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
            Text("Сделай TBrowser своим", color = MaterialTheme.colorScheme.onBackground.copy(alpha = .58f))
        }
        item {
            SettingsSection("Поисковая система", "Сейчас: ${engine.name}") {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    SearchEngines.all.forEach { item ->
                        Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(if (engine.id == item.id) theme.primary.copy(alpha = .1f) else Color.Transparent).clickable { onEngineChange(item.id) }.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Surface(shape = CircleShape, color = runCatching { Color(android.graphics.Color.parseColor(item.colorHex)) }.getOrDefault(theme.primary), modifier = Modifier.size(34.dp)) { Box(contentAlignment = Alignment.Center) { Text(item.letter, color = Color.White, fontWeight = FontWeight.Bold) } }
                            Spacer(Modifier.width(12.dp)); Text(item.name, modifier = Modifier.weight(1f), fontWeight = if (engine.id == item.id) FontWeight.Bold else FontWeight.Normal)
                            if (engine.id == item.id) Icon(Icons.Default.Check, null, tint = theme.primary)
                        }
                    }
                }
            }
        }
        item {
            SettingsSection("Тема оформления", "Выбери цвета любимой команды") {
                Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                    Themes.all.chunked(2).forEach { row ->
                        Row(horizontalArrangement = Arrangement.spacedBy(9.dp), modifier = Modifier.fillMaxWidth()) {
                            row.forEach { option ->
                                ThemeChoice(option, theme.id == option.id, Modifier.weight(1f)) { onThemeChange(option.id) }
                            }
                            if (row.size == 1) Spacer(Modifier.weight(1f))
                        }
                    }
                }
            }
        }
        item {
            SettingsSection("Название браузера", "Личное имя на главном экране") {
                OutlinedTextField(value = name, onValueChange = { name = it }, modifier = Modifier.fillMaxWidth(), singleLine = true, label = { Text("Название") }, trailingIcon = { TextButton(onClick = { onNameChange(name) }) { Text("Сохранить") } })
            }
        }
        item {
            SettingsSection("Логотип", "Покажи свой знак на главном экране") {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Button(onClick = onChooseLogo, shape = RoundedCornerShape(14.dp)) { Text(if (logoUri == null) "Выбрать логотип" else "Изменить") }
                    if (logoUri != null) OutlinedButton(onClick = onClearLogo, shape = RoundedCornerShape(14.dp)) { Text("Сбросить") }
                    if (logoUri != null) AsyncImage(model = logoUri, contentDescription = "Логотип", modifier = Modifier.size(46.dp).clip(RoundedCornerShape(14.dp)), contentScale = androidx.compose.ui.layout.ContentScale.Crop)
                }
            }
        }
        item {
            SettingsSection("Фон", "Добавь своё изображение") {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(onClick = onChooseBackground, shape = RoundedCornerShape(14.dp)) { Text(if (backgroundUri == null) "Выбрать фото" else "Изменить фото") }
                    if (backgroundUri != null) OutlinedButton(onClick = onClearBackground, shape = RoundedCornerShape(14.dp)) { Text("Убрать") }
                }
                if (backgroundUri != null) AsyncImage(model = backgroundUri, contentDescription = "Выбранный фон", modifier = Modifier.fillMaxWidth().height(100.dp).clip(RoundedCornerShape(14.dp)), contentScale = androidx.compose.ui.layout.ContentScale.Crop)
            }
        }
        item {
            Surface(shape = RoundedCornerShape(18.dp), color = theme.primary.copy(alpha = .09f), modifier = Modifier.fillMaxWidth()) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) { TLogo(theme, 40); Spacer(Modifier.width(12.dp)); Column { Text("TBrowser", fontWeight = FontWeight.Bold); Text("Твой браузер, твои правила", fontSize = 12.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = .6f)) } }
            }
        }
    }
}

@Composable
private fun SettingsSection(title: String, subtitle: String, content: @Composable ColumnScope.() -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Column { Text(title, fontSize = 17.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground); Text(subtitle, fontSize = 12.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = .55f)) }
        Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) { Column(Modifier.padding(13.dp), content = content) }
    }
}

@Composable
private fun ThemeChoice(option: BrowserTheme, selected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Column(modifier.clip(RoundedCornerShape(16.dp)).background(MaterialTheme.colorScheme.surface).clickable(onClick = onClick).padding(9.dp)) {
        Row(
            Modifier.fillMaxWidth().height(48.dp).clip(RoundedCornerShape(11.dp))
                .background(Brush.horizontalGradient(listOf(option.gradientStart, option.gradientEnd))).padding(horizontal = 7.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ClubBadge(option, 30)
            Spacer(Modifier.width(7.dp))
            Text(option.name, modifier = Modifier.weight(1f), fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White, maxLines = 1, overflow = TextOverflow.Ellipsis)
            if (selected) Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(17.dp))
        }
        Spacer(Modifier.height(7.dp))
        Text(option.description, fontSize = 9.sp, maxLines = 1, overflow = TextOverflow.Ellipsis, color = MaterialTheme.colorScheme.onSurface.copy(alpha = .6f))
    }
}

@Composable
private fun BookmarkDialog(initialTitle: String = "", initialUrl: String = "", initialFolderId: Long? = null, folders: List<Folder>, onDismiss: () -> Unit, onSave: (String, String, Long?) -> Unit) {
    var title by remember { mutableStateOf(initialTitle) }
    var url by remember { mutableStateOf(initialUrl) }
    var folderId by remember { mutableStateOf(initialFolderId) }
    var folderMenu by remember { mutableStateOf(false) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initialUrl.isEmpty()) "Новая закладка" else "Изменить закладку") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(title, { title = it }, label = { Text("Название") }, singleLine = true)
                OutlinedTextField(url, { url = it }, label = { Text("Адрес сайта") }, singleLine = true, placeholder = { Text("https://example.com") })
                Box {
                    OutlinedButton(onClick = { folderMenu = true }, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.Folder, null); Spacer(Modifier.width(8.dp)); Text(folders.firstOrNull { it.id == folderId }?.name ?: "Без папки") }
                    DropdownMenu(expanded = folderMenu, onDismissRequest = { folderMenu = false }) {
                        DropdownMenuItem(text = { Text("Без папки") }, onClick = { folderId = null; folderMenu = false })
                        folders.forEach { folder -> DropdownMenuItem(text = { Text(folder.name) }, onClick = { folderId = folder.id; folderMenu = false }) }
                    }
                }
            }
        },
        confirmButton = { TextButton(enabled = url.isNotBlank(), onClick = { onSave(title.ifBlank { url }, url, folderId) }) { Text("Сохранить") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Отмена") } }
    )
}

@Composable
private fun FolderDialog(onDismiss: () -> Unit, onSave: (String) -> Unit) {
    var name by remember { mutableStateOf("") }
    AlertDialog(onDismissRequest = onDismiss, title = { Text("Новая папка") }, text = { OutlinedTextField(name, { name = it }, label = { Text("Название папки") }, singleLine = true) }, confirmButton = { TextButton(enabled = name.isNotBlank(), onClick = { onSave(name.trim()) }) { Text("Создать") } }, dismissButton = { TextButton(onClick = onDismiss) { Text("Отмена") } })
}

@Composable
private fun FolderEditDialog(
    folder: Folder,
    onDismiss: () -> Unit,
    onRename: (String) -> Unit,
    onDelete: () -> Unit
) {
    var name by remember(folder.id) { mutableStateOf(folder.name) }
    var confirmDelete by remember { mutableStateOf(false) }
    val errorColor = MaterialTheme.colorScheme.error
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Папка «${folder.name}»") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(name, { name = it }, label = { Text("Название папки") }, singleLine = true)
                TextButton(
                    onClick = { confirmDelete = true },
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Icon(Icons.Default.Delete, null, tint = errorColor, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Удалить папку", color = errorColor)
                }
                Text(
                    "Закладки из папки не пропадут: они перейдут в «Без папки».",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = .6f)
                )
            }
        },
        confirmButton = {
            TextButton(enabled = name.isNotBlank(), onClick = { onRename(name.trim()) }) { Text("Сохранить") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Отмена") } }
    )
    if (confirmDelete) {
        AlertDialog(
            onDismissRequest = { confirmDelete = false },
            title = { Text("Удалить папку?") },
            text = { Text("Папка «${folder.name}» будет удалена. Закладки из неё останутся и перейдут в «Без папки».") },
            confirmButton = {
                TextButton(onClick = { confirmDelete = false; onDelete() }) { Text("Удалить", color = errorColor) }
            },
            dismissButton = { TextButton(onClick = { confirmDelete = false }) { Text("Отмена") } }
        )
    }
}
