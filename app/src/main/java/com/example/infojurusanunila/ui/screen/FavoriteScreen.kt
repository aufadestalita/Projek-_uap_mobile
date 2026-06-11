package com.example.infojurusanunila.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.infojurusanunila.ui.viewmodel.FakultasViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoriteScreen(
    viewModel: FakultasViewModel,
    onFakultasClick: (Int) -> Unit,
    onBack: () -> Unit
) {
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Fakultas", "Program Studi")
    
    val favoriteFakultas = viewModel.getFavoriteFakultas()
    val favoriteJurusan = viewModel.getFavoriteJurusan()
    val favoriteFakultasIds by viewModel.favoriteFakultasIds.collectAsState()
    val favoriteJurusanIds by viewModel.favoriteJurusanIds.collectAsState()

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = { Text("Favorit Saya", fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFF448AFF),
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White
                    )
                )
                TabRow(
                    selectedTabIndex = selectedTabIndex,
                    containerColor = Color(0xFF448AFF),
                    contentColor = Color.White,
                    indicator = { tabPositions ->
                        TabRowDefaults.SecondaryIndicator(
                            Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                            color = Color.White
                        )
                    }
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTabIndex == index,
                            onClick = { selectedTabIndex = index },
                            text = { Text(text = title, color = Color.White) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFF5F5F5))
        ) {
            when (selectedTabIndex) {
                0 -> {
                    if (favoriteFakultas.isEmpty()) {
                        EmptyState("Belum ada fakultas favorit")
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            items(favoriteFakultas) { fakultas ->
                                FakultasCard(
                                    fakultas = fakultas,
                                    isFavorite = favoriteFakultasIds.contains(fakultas.id),
                                    onFavoriteToggle = { viewModel.toggleFavoriteFakultas(fakultas.id) },
                                    onClick = { onFakultasClick(fakultas.id) }
                                )
                            }
                        }
                    }
                }
                1 -> {
                    if (favoriteJurusan.isEmpty()) {
                        EmptyState("Belum ada prodi favorit")
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            items(favoriteJurusan) { (jurusan, _) ->
                                JurusanCard(
                                    jurusan = jurusan,
                                    isFavorite = favoriteJurusanIds.contains(jurusan.id),
                                    onFavoriteToggle = { viewModel.toggleFavoriteJurusan(jurusan.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EmptyState(message: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = message, color = Color.Gray)
    }
}
