package br.com.tiktokarvore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Forest = Color(0xFF123B2A)
private val Leaf = Color(0xFF70D69A)
private val SurfaceDark = Color(0xFF1C2B24)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { TikTokArvoreApp() }
    }
}

@Composable
fun TikTokArvoreApp() {
    var selected by remember { mutableStateOf("Início") }
    var followers by remember { mutableStateOf("0") }
    var goal by remember { mutableStateOf("1000") }
    var idea by remember { mutableStateOf("") }
    val tabs = listOf("Início", "Ideias", "Hashtags", "Metas")

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Leaf,
        background = Forest,
        surface = SurfaceDark
    )) {
        Scaffold(containerColor = Forest, bottomBar = {
            NavigationBar(containerColor = SurfaceDark) {
                tabs.forEach { tab ->
                    NavigationBarItem(
                        selected = selected == tab,
                        onClick = { selected = tab },
                        icon = { Text(when(tab) {
                            "Início" -> "🌳"
                            "Ideias" -> "💡"
                            "Hashtags" -> "#"
                            else -> "🎯"
                        }) },
                        label = { Text(tab) }
                    )
                }
            }
        }) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_tree_logo),
                            contentDescription = "Logo TikTok Árvore",
                            modifier = Modifier.size(64.dp)
                        )
                        Spacer(Modifier.width(14.dp))
                        Column {
                            Text("TikTok Árvore", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            Text("Cultive suas ideias. Acompanhe seu crescimento.", color = Leaf)
                        }
                    }
                }
                when (selected) {
                    "Início" -> {
                        item {
                            Card(colors = CardDefaults.cardColors(containerColor = SurfaceDark)) {
                                Column(Modifier.padding(18.dp)) {
                                    Text("🌱 Seu crescimento começa aqui", color = Leaf, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                    Spacer(Modifier.height(12.dp))
                                    OutlinedTextField(value = followers, onValueChange = { followers = it.filter(Char::isDigit) }, label = { Text("Seguidores atuais") })
                                    OutlinedTextField(value = goal, onValueChange = { goal = it.filter(Char::isDigit) }, label = { Text("Meta de seguidores") })
                                    val current = followers.toIntOrNull() ?: 0
                                    val target = (goal.toIntOrNull() ?: 0).coerceAtLeast(1)
                                    Spacer(Modifier.height(10.dp))
                                    LinearProgressIndicator(progress = { (current.toFloat() / target).coerceIn(0f, 1f) }, modifier = Modifier.fillMaxWidth())
                                    Text("$current de $target seguidores", color = Color.White)
                                }
                            }
                        }
                        item { InfoCard("🌿 Dica de hoje", "Publique com consistência e observe quais vídeos geram conversas reais.") }
                    }
                    "Ideias" -> {
                        item {
                            Text("Banco de ideias", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            OutlinedTextField(value = idea, onValueChange = { idea = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Sua próxima ideia de vídeo") })
                            Button(onClick = { idea = "" }, enabled = idea.isNotBlank()) { Text("Anotar ideia") }
                            Text("Dica: mantenha suas ideias registradas aqui para desenvolver depois.", color = Leaf)
                        }
                    }
                    "Hashtags" -> {
                        item {
                            Text("Hashtags para organizar", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            InfoCard("#criatividade  #paravoce  #dicas", "Use hashtags relevantes ao assunto do vídeo. Não existe hashtag que garanta alcance.")
                            InfoCard("#conteudo  #aprendizado  #ideias", "Escolha poucas hashtags que descrevam de verdade o conteúdo.")
                        }
                    }
                    else -> item {
                        InfoCard("🎯 Meta da semana", "Defina uma meta realista de publicações e acompanhe seu progresso.")
                        InfoCard("📈 Crescimento consciente", "Os números são preenchidos manualmente nesta primeira versão.")
                    }
                }
            }
        }
    }
}

@Composable
private fun InfoCard(title: String, body: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceDark)
    ) {
        Column(Modifier.padding(18.dp)) {
            Text(title, color = Leaf, fontWeight = FontWeight.Bold, fontSize = 17.sp)
            Spacer(Modifier.height(6.dp))
            Text(body, color = Color.White)
        }
    }
}
