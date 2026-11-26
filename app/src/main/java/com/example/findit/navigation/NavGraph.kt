package com.example.findit.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.findit.ui.screens.ClaimedScreen
import com.example.findit.ui.screens.HomeScreen
import com.example.findit.ui.screens.ItemDetailScreen
import com.example.findit.ui.screens.LoginScreen
import com.example.findit.ui.screens.MatchesScreen
import com.example.findit.ui.screens.ProfileScreen
import com.example.findit.ui.screens.RegisterScreen
import com.example.findit.ui.screens.ReportItemScreen
import com.example.findit.ui.viewmodel.AuthViewModel
import com.example.findit.ui.viewmodel.ItemViewModel
import kotlinx.coroutines.launch

sealed class Screen(val route: String, val title: String, val icon: ImageVector? = null) {
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Matches : Screen("matches", "Matches", Icons.Default.AutoAwesome)
    object Claimed : Screen("claimed", "Claimed", Icons.Default.Verified)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
    object Report : Screen("report", "Report Item")
    object Detail : Screen("detail", "Item Details")
    object Login : Screen("login", "Login")
    object Register : Screen("register", "Register")
}

@Composable
fun NavGraph(
    authViewModel: AuthViewModel,
    itemViewModel: ItemViewModel
) {
    val navController = rememberNavController()
    val authState by authViewModel.uiState.collectAsState()
    val selectedItem by itemViewModel.selectedItem.collectAsState()

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()

    if (!authState.isInitialized) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
        return
    }

    val startDestination = if (authState.isLoggedIn) Screen.Home.route else Screen.Register.route

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomBarScreens = listOf(
        Screen.Home,
        Screen.Matches,
        Screen.Claimed,
        Screen.Profile
    )

    val showBottomBar = authState.isLoggedIn && currentRoute in bottomBarScreens.map { it.route }

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = authState.isLoggedIn,
        drawerContent = {
            if (authState.isLoggedIn) {
                ModalDrawerSheet(
                    drawerContainerColor = MaterialTheme.colorScheme.surface,
                    drawerContentColor = MaterialTheme.colorScheme.onSurface
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.primaryContainer)
                            .padding(20.dp)
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.primary),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = authState.currentUser?.name?.take(1)?.uppercase() ?: "F",
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 22.sp
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = authState.currentUser?.name ?: "FindIt UNIMA",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                    Text(
                                        text = authState.currentUser?.email ?: "",
                                        fontSize = 12.sp,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                                    )
                                    Text(
                                        text = "UNIMA ${authState.currentUser?.role ?: "Student"}",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }

                    HorizontalDivider()

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "SIDE BAR NAVIGATION",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )

                    NavigationDrawerItem(
                        icon = { Icon(Icons.Default.Home, contentDescription = null) },
                        label = { Text("Home & Feed") },
                        selected = currentRoute == Screen.Home.route,
                        onClick = {
                            coroutineScope.launch { drawerState.close() }
                            navController.navigate(Screen.Home.route) {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 2.dp)
                    )

                    NavigationDrawerItem(
                        icon = { Icon(Icons.Default.AddCircle, contentDescription = null) },
                        label = { Text("Post Lost / Found Item") },
                        selected = currentRoute == Screen.Report.route,
                        onClick = {
                            coroutineScope.launch { drawerState.close() }
                            navController.navigate(Screen.Report.route)
                        },
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 2.dp)
                    )

                    NavigationDrawerItem(
                        icon = { Icon(Icons.Default.AutoAwesome, contentDescription = null) },
                        label = { Text("Smart Matching Engine") },
                        selected = currentRoute == Screen.Matches.route,
                        onClick = {
                            coroutineScope.launch { drawerState.close() }
                            navController.navigate(Screen.Matches.route) {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 2.dp)
                    )

                    NavigationDrawerItem(
                        icon = { Icon(Icons.Default.Verified, contentDescription = null) },
                        label = { Text("Claimed Archive") },
                        selected = currentRoute == Screen.Claimed.route,
                        onClick = {
                            coroutineScope.launch { drawerState.close() }
                            navController.navigate(Screen.Claimed.route) {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 2.dp)
                    )

                    NavigationDrawerItem(
                        icon = { Icon(Icons.Default.Person, contentDescription = null) },
                        label = { Text("My Profile & Posts") },
                        selected = currentRoute == Screen.Profile.route,
                        onClick = {
                            coroutineScope.launch { drawerState.close() }
                            navController.navigate(Screen.Profile.route) {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 2.dp)
                    )

                    Spacer(modifier = Modifier.weight(1f))
                    HorizontalDivider()

                    NavigationDrawerItem(
                        icon = { Icon(Icons.Default.ExitToApp, contentDescription = null) },
                        label = { Text("Sign Out") },
                        selected = false,
                        onClick = {
                            coroutineScope.launch { drawerState.close() }
                            authViewModel.logout()
                            navController.navigate(Screen.Register.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        },
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }
    ) {
        Scaffold(
            bottomBar = {
                if (showBottomBar) {
                    NavigationBar {
                        bottomBarScreens.forEach { screen ->
                            NavigationBarItem(
                                icon = { Icon(screen.icon!!, contentDescription = screen.title) },
                                label = { Text(screen.title) },
                                selected = currentRoute == screen.route,
                                onClick = {
                                    navController.navigate(screen.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = startDestination,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(Screen.Register.route) {
                    RegisterScreen(
                        authViewModel = authViewModel,
                        onBackClick = {
                            if (authState.isLoggedIn) navController.popBackStack()
                        },
                        onLoginClick = { navController.navigate(Screen.Login.route) },
                        onRegisterSuccess = {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Register.route) { inclusive = true }
                            }
                        }
                    )
                }

                composable(Screen.Login.route) {
                    LoginScreen(
                        authViewModel = authViewModel,
                        onBackClick = { navController.popBackStack() },
                        onRegisterClick = { navController.navigate(Screen.Register.route) },
                        onLoginSuccess = {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Login.route) { inclusive = true }
                                popUpTo(Screen.Register.route) { inclusive = true }
                            }
                        }
                    )
                }

                composable(Screen.Home.route) {
                    HomeScreen(
                        currentUser = authState.currentUser,
                        viewModel = itemViewModel,
                        onMenuClick = {
                            coroutineScope.launch { drawerState.open() }
                        },
                        onProfileClick = {
                            navController.navigate(Screen.Profile.route)
                        },
                        onItemClick = { item ->
                            itemViewModel.selectItem(item)
                            navController.navigate(Screen.Detail.route)
                        },
                        onAddClick = {
                            navController.navigate(Screen.Report.route)
                        }
                    )
                }

                composable(Screen.Matches.route) {
                    MatchesScreen(
                        viewModel = itemViewModel,
                        onItemClick = { item ->
                            itemViewModel.selectItem(item)
                            navController.navigate(Screen.Detail.route)
                        }
                    )
                }

                composable(Screen.Claimed.route) {
                    ClaimedScreen(
                        viewModel = itemViewModel,
                        onItemClick = { item ->
                            itemViewModel.selectItem(item)
                            navController.navigate(Screen.Detail.route)
                        }
                    )
                }

                composable(Screen.Profile.route) {
                    ProfileScreen(
                        authViewModel = authViewModel,
                        itemViewModel = itemViewModel,
                        onBackClick = { navController.popBackStack() },
                        onLoginClick = { navController.navigate(Screen.Login.route) },
                        onLogoutSuccess = {
                            navController.navigate(Screen.Register.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        },
                        onItemClick = { item ->
                            itemViewModel.selectItem(item)
                            navController.navigate(Screen.Detail.route)
                        }
                    )
                }

                composable(Screen.Report.route) {
                    ReportItemScreen(
                        currentUser = authState.currentUser,
                        viewModel = itemViewModel,
                        onBackClick = { navController.popBackStack() },
                        onPostSuccess = { navController.popBackStack() }
                    )
                }

                composable(Screen.Detail.route) {
                    selectedItem?.let { item ->
                        ItemDetailScreen(
                            item = item,
                            currentUser = authState.currentUser,
                            viewModel = itemViewModel,
                            onBackClick = { navController.popBackStack() }
                        )
                    } ?: run {
                        navController.popBackStack()
                    }
                }
            }
        }
    }
}
