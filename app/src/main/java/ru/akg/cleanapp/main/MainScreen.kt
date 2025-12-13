package ru.akg.cleanapp.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import ru.akg.cleanapp.main.vm.MainState
import ru.akg.cleanapp.ui.theme.CleanAppTheme
import ru.akg.domain.entity.ListElementEntity

// MainScreen теперь "глупый" - не знает о ViewModel
@Composable
fun MainScreen(
    state: MainState,
    playerState: ru.akg.cleanapp.main.vm.PlayerState, // Данные из Плеера
    onPlayPauseClick: (String) -> Unit, // Клик по кнопке Play
    onElementClick: (String) -> Unit,
    onToggleLike: (String) -> Unit // Клик по кнопке Лайк
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when (state) {
            is MainState.Content -> ContentState(
                list = state.list,
                currentTrackIndex = playerState.currentTrackIndex,
                isPlaying = playerState.isPlaying,
                onPlayPauseClick = onPlayPauseClick,
                onElementClick = onElementClick,
                onToggleLike = onToggleLike
            )
            is MainState.Error -> ErrorState(message = state.message)
            MainState.Loading -> LoadingState()
        }
    }
}

@Composable
fun LoadingState() {
    CircularProgressIndicator()
}

@Composable
fun ErrorState(message: String) {
    Text(text = message, color = Color.Red)
}

// ContentState получает лямбду onElementClick
@Composable
fun ContentState(
    list: List<ListElementEntity>,
    currentTrackIndex: Int,
    isPlaying: Boolean,
    onPlayPauseClick: (String) -> Unit,
    onElementClick: (String) -> Unit,
    onToggleLike: (String) -> Unit // TICKET-001
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp)
    ) {
        // Используем itemsIndexed, чтобы сопоставить индекс списка с индексом плеера
        itemsIndexed(list) { index, element ->
            // Логика отображения: так как треков всего 2, мы используем остаток от деления.
            // Элементы 0, 2, 4... управляют треком 1 (индекс 0)
            // Элементы 1, 3, 5... управляют треком 2 (индекс 1)
            val isLinkedToCurrentTrack = (index % 2 == currentTrackIndex)
            val showPauseIcon = isLinkedToCurrentTrack && isPlaying

            ElementRow(
                element = element,
                showPauseIcon = showPauseIcon,
                onPlayClick = { onPlayPauseClick(element.id) },
                onItemClick = { onElementClick(element.id) },
                onToggleLike = { onToggleLike(element.id) }, // TICKET-001
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun ElementRow(
    element: ListElementEntity,
    showPauseIcon: Boolean,
    onPlayClick: () -> Unit,
    onItemClick: () -> Unit,
    onToggleLike: () -> Unit, // TICKET-001
    modifier: Modifier = Modifier
) {
    androidx.compose.material3.Card(
        modifier = modifier,
        elevation = androidx.compose.material3.CardDefaults.cardElevation(4.dp),
        onClick = onItemClick // Клик по карточке ведет к навигации
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Отдельная кнопка Play/Pause
            androidx.compose.material3.IconButton(
                onClick = onPlayClick, // Клик по кнопке управляет музыкой
                modifier = Modifier.size(48.dp)
            ) {
                androidx.compose.material3.Icon(
                    painter = androidx.compose.ui.res.painterResource(
                        id = if (showPauseIcon) ru.akg.cleanapp.R.drawable.ic_pause 
                        else ru.akg.cleanapp.R.drawable.ic_play_arrow
                    ),
                    contentDescription = "Play/Pause",
                    tint = androidx.compose.material3.MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            // Текст и картинка
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = element.title,
                    style = androidx.compose.material3.MaterialTheme.typography.titleMedium
                )
                // AsyncImage можно добавить сюда же, как в прошлых лабах
            }
            // TICKET-001: Кнопка Лайк
            androidx.compose.material3.IconButton(
                onClick = onToggleLike,
                modifier = Modifier.size(48.dp)
            ) {
                androidx.compose.material3.Icon(
                    imageVector = if (element.like) 
                        androidx.compose.material.icons.Icons.Default.Favorite 
                    else 
                        androidx.compose.material.icons.Icons.Default.FavoriteBorder,
                    contentDescription = "Toggle Favorite",
                    tint = if (element.like) 
                        androidx.compose.ui.graphics.Color.Red 
                    else 
                        androidx.compose.material3.MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

// --- ИНСТРУМЕНТЫ ДЛЯ ПРЕВЬЮ ---
private val sampleDataForPreview = listOf(
    ListElementEntity("1", "Cool Cat", "https://cataas.com/cat/says/hello", true),
    ListElementEntity("2", "Serious Cat", "https://cataas.com/cat", false),
    ListElementEntity("3", "Cute Cat", "https://cataas.com/cat/cute", true)
)

@Preview(showBackground = true)
@Composable
fun ContentStatePreview() {
    CleanAppTheme {
        ContentState(
            list = sampleDataForPreview,
            currentTrackIndex = 0,
            isPlaying = true,
            onPlayPauseClick = {},
            onElementClick = {},
            onToggleLike = {} // TICKET-001
        )
    }
}

@Preview(name = "Loading State", showBackground = true)
@Composable
fun LoadingStatePreview() {
    CleanAppTheme {
        Surface(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                LoadingState()
            }
        }
    }
}

@Preview(name = "Error State", showBackground = true)
@Composable
fun ErrorStatePreview() {
    CleanAppTheme {
        Surface(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                ErrorState(message = "Something went wrong!")
            }
        }
    }
}
