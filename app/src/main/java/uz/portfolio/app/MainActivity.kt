package uz.portfolio.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Launch
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF101827)
private val Muted = Color(0xFF64748B)
private val Accent = Color(0xFF6D5DFB)
private val SurfaceSoft = Color(0xFFF4F5FB)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PortfolioApp() }
    }
}

@Composable
fun PortfolioApp() {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Accent,
            background = Color(0xFFF9FAFE),
            surface = Color.White,
            onSurface = Ink
        )
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(Color(0xFFF9FAFE)),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            item { TopBar() }
            item { HeroSection() }
            item { SectionTitle("Men haqimda", "Qisqacha tanishuv") }
            item { AboutSection() }
            item { SectionTitle("Ko‘nikmalar", "Ishlatadigan texnologiyalarim") }
            item { SkillsSection() }
            item { SectionTitle("Loyihalar", "Tanlangan ishlarim") }
            item { ProjectsSection() }
            item { SectionTitle("Aloqa", "Birgalikda loyiha qilamizmi?") }
            item { ContactSection() }
            item {
                Text(
                    "© 2026 Ismingiz. Barcha huquqlar himoyalangan.",
                    modifier = Modifier.fillMaxWidth().padding(top = 28.dp),
                    color = Muted, fontSize = 12.sp, textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun TopBar() {
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 22.dp, vertical = 18.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("PORTFOLIO.", color = Ink, fontWeight = FontWeight.Black, fontSize = 19.sp)
        Surface(color = Color(0xFFECEAFF), shape = RoundedCornerShape(50)) {
            Text("AVAILABLE FOR WORK", modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                color = Accent, fontSize = 9.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun HeroSection() {
    Column(
        Modifier.fillMaxWidth().padding(horizontal = 18.dp)
            .background(Brush.linearGradient(listOf(Color(0xFF171D35), Color(0xFF34306C))), RoundedCornerShape(28.dp))
            .padding(horizontal = 24.dp, vertical = 30.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Box(Modifier.size(76.dp).background(Color(0xFF514A91), CircleShape), contentAlignment = Alignment.Center) {
            Icon(Icons.Default.Person, contentDescription = null, tint = Color.White, modifier = Modifier.size(42.dp))
        }
        Spacer(Modifier.height(22.dp))
        Text("SALOM, MEN", color = Color(0xFFBDB8FF), fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
        Text("Ismingiz Familiyangiz", color = Color.White, fontSize = 30.sp, lineHeight = 36.sp, fontWeight = FontWeight.ExtraBold)
        Spacer(Modifier.height(10.dp))
        Text("Android Developer • Kotlin & Jetpack Compose",
            color = Color(0xFFE0E1F4), fontSize = 15.sp, lineHeight = 22.sp)
        Spacer(Modifier.height(22.dp))
        Surface(color = Accent, shape = RoundedCornerShape(14.dp)) {
            Row(Modifier.padding(horizontal = 16.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("Loyihalarimni ko‘rish", color = Color.White, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.width(8.dp))
                Icon(Icons.Default.Launch, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
            }
        }
    }
}

@Composable
private fun SectionTitle(title: String, subtitle: String) {
    Column(Modifier.padding(start = 24.dp, end = 24.dp, top = 30.dp, bottom = 14.dp)) {
        Text(title, color = Ink, fontSize = 23.sp, fontWeight = FontWeight.ExtraBold)
        Text(subtitle, color = Muted, fontSize = 13.sp)
    }
}

@Composable
private fun AboutSection() {
    CardBlock {
        Text("Men zamonaviy va qulay mobil ilovalar yaratishga qiziqadigan Android dasturchiman. Kotlin va Jetpack Compose yordamida g‘oyalarni chiroyli, tezkor va foydalanish oson ilovalarga aylantiraman.",
            color = Muted, fontSize = 14.sp, lineHeight = 23.sp)
        Spacer(Modifier.height(16.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            InfoStat("02+", "Yillik tajriba")
            InfoStat("12+", "Loyihalar")
            InfoStat("08", "Texnologiya")
        }
    }
}

@Composable
private fun InfoStat(value: String, label: String) {
    Column {
        Text(value, color = Accent, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
        Text(label, color = Muted, fontSize = 10.sp)
    }
}

@Composable
private fun SkillsSection() {
    CardBlock {
        val skills = listOf("Kotlin", "Jetpack Compose", "Android SDK", "MVVM", "Room Database", "Retrofit", "Git", "Firebase")
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            skills.chunked(2).forEach { pair ->
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    pair.forEach { skill ->
                        Surface(
                            modifier = Modifier.weight(1f),
                            color = SurfaceSoft,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(skill, modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                color = Ink, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                    if (pair.size == 1) Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun ProjectsSection() {
    Column(Modifier.padding(horizontal = 18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        ProjectCard("01", "Task Manager", "Vazifalarni boshqarish uchun qulay mobil ilova.", "Kotlin  •  Compose  •  Room")
        ProjectCard("02", "Weather App", "Ob-havo ma’lumotlarini real vaqtda ko‘rsatuvchi ilova.", "Kotlin  •  Retrofit  •  API")
        ProjectCard("03", "Online Shop", "Mahsulotlar katalogi va savatchaga ega e-commerce ilova.", "Compose  •  MVVM  •  Firebase")
    }
}

@Composable
private fun ProjectCard(number: String, name: String, description: String, tags: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(Modifier.padding(18.dp), verticalAlignment = Alignment.Top) {
            Box(Modifier.size(42.dp).background(Color(0xFFECEAFF), RoundedCornerShape(13.dp)), contentAlignment = Alignment.Center) {
                Text(number, color = Accent, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(name, color = Ink, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(5.dp))
                Text(description, color = Muted, fontSize = 12.sp, lineHeight = 18.sp)
                Spacer(Modifier.height(10.dp))
                Text(tags, color = Accent, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun ContactSection() {
    CardBlock {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Email, contentDescription = null, tint = Accent)
            Spacer(Modifier.width(10.dp))
            Column {
                Text("Email", color = Muted, fontSize = 11.sp)
                Text("your.email@example.com", color = Ink, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            }
        }
        HorizontalDivider(Modifier.padding(vertical = 14.dp), color = SurfaceSoft)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Work, contentDescription = null, tint = Accent)
            Spacer(Modifier.width(10.dp))
            Column {
                Text("Telegram / GitHub", color = Muted, fontSize = 11.sp)
                Text("@username  •  github.com/username", color = Ink, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun CardBlock(content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(Modifier.padding(20.dp), content = content)
    }
}
