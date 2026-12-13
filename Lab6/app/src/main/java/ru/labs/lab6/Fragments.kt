package ru.labs.lab6

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController

abstract class ScreenFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, state: Bundle?) =
        ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF4246AD),
                    surface = Color.White, onSurface = Color(0xFF182039))) {
                    Surface(Modifier.fillMaxSize(), color = Color(0xFFF3F4FC)) {
                        Column(Modifier.safeDrawingPadding().imePadding().padding(horizontal = 16.dp)) {
                            ScreenBody()
                        }
                    }
                }
            }
        }

    @Composable abstract fun ScreenBody()

    fun back() { findNavController().popBackStack() }

    fun open(key: String, sprite: String? = null) {
        findNavController().navigate(R.id.details, bundleOf("key" to key, "sprite" to sprite))
    }

    fun favorites() {
        val nav = findNavController()
        if (nav.previousBackStackEntry?.destination?.id == R.id.favorites) nav.popBackStack()
        else nav.navigate(R.id.favorites)
    }
}

class ListFragment : ScreenFragment() {
    private val model by viewModels<ListViewModel>()

    @Composable override fun ScreenBody() {
        ListScreen(model, { open(it) }, ::favorites)
    }
}

class DetailFragment : ScreenFragment() {
    private val model by viewModels<DetailViewModel>()

    @Composable override fun ScreenBody() {
        DetailScreen(model, ::back, ::favorites)
    }
}

class FavoriteFragment : ScreenFragment() {
    private val model by viewModels<FavoriteViewModel>()

    @Composable override fun ScreenBody() {
        FavoriteScreen(model, ::back) { open(it.name, it.spriteUrl) }
    }
}
