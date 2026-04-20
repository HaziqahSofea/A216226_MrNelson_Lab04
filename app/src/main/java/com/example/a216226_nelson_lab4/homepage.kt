package com.example.a216226_nelson_lab4


import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.a216226_nelson_lab4.ui.theme.BiodiversityTheme

// ───── DATA CLASS ─────
data class CategoryItem(
    val title: String,
    val subtitle: String,
    val description: String,
    val gradientColors: List<Color>,
    val emoji: String
)

// ───── SEARCH BAR ─────  (moved to top-level)
@Composable
fun SearchBar(query: String, onQuery: (String) -> Unit) {
    OutlinedTextField(
        value         = query,
        onValueChange = onQuery,
        placeholder   = {
            Text("Search categories…", color = Color(0xFF81C784))
        },
        leadingIcon   = {
            Icon(Icons.Default.Search, contentDescription = null, tint = Color(0xFF81C784))
        },
        trailingIcon  = {
            if (query.isNotEmpty()) {
                IconButton(onClick = { onQuery("") }) {
                    Icon(Icons.Default.Clear, contentDescription = "Clear", tint = Color(0xFF81C784))
                }
            }
        },
        singleLine = true,
        shape      = RoundedCornerShape(16.dp),
        colors     = OutlinedTextFieldDefaults.colors(
            focusedBorderColor      = Color(0xFF4CAF50),
            unfocusedBorderColor    = Color(0xFF2D5E45),
            focusedContainerColor   = Color(0xFF1B3A2D),
            unfocusedContainerColor = Color(0xFF1B3A2D),
            focusedTextColor        = Color.White,
            unfocusedTextColor      = Color.White,
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    )
}

// ───── HOMEPAGE ─────
@Composable
fun HomepageScreen(navController: NavController, viewModel: EventViewModel) {

    val data by viewModel.eventData
    val name = data.name.ifEmpty { "Explorer" }

    var searchQuery by remember { mutableStateOf("") }
    var showBanner by remember { mutableStateOf(true) }
    var liked by remember { mutableStateOf(setOf<String>()) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF1B3A2D), Color(0xFF2D5E45))
                )
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {

            // ───── HEADER ─────
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF243D2F))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "Hello, $name 🌿",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFE8F5E9)
                        )
                        Text("Explore Biodiversity", color = Color(0xFF81C784))
                    }

                    Icon(
                        Icons.Default.Person,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(40.dp)
                    )
                }
            }

            // ───── SEARCH BAR ─────
            SearchBar(query = searchQuery, onQuery = { searchQuery = it })

            // ───── VIEWMODEL DATA ─────
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1F3A2E))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    Text(
                        "Your Submission",
                        color = Color(0xFF81C784),
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Name: ${data.name}", color = Color.White)
                    Text("Theme: ${data.biodiversity}", color = Color.White)
                    Text(
                        "Example: ${data.example}",
                        color = Color.White.copy(alpha = 0.7f)
                    )
                }
            }

            // ───── CATEGORY GRID ─────
            CategoryGrid(
                searchQuery = searchQuery,
                likedCategories = liked,
                onLikeToggle = { category ->
                    liked = if (liked.contains(category))
                        liked - category
                    else
                        liked + category
                }
            )

            // ───── BUTTON ─────
            Button(
                onClick = { navController.navigate("form") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
            ) {
                Text("Register New Entry", color = Color.White)
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

// ───── CATEGORY GRID ─────
@Composable
fun CategoryGrid(
    modifier        : Modifier = Modifier,
    searchQuery     : String,
    likedCategories : Set<String>,
    onLikeToggle    : (String) -> Unit
) {
    val allCategories = listOf(
        CategoryItem(
            title          = "Animal",
            subtitle       = "Fauna & Wildlife",
            description    = "Animals make up the kingdom Animalia. From insects to mammals, wildlife biodiversity is critical to healthy ecosystems. SDG 15 aims to protect terrestrial species from extinction.",
            gradientColors = listOf(Color(0xFFFF6B6B), Color(0xFFFF8E53)),
            emoji          = "🐾"
        ),
        CategoryItem(
            title          = "Plant",
            subtitle       = "Flora & Botany",
            description    = "Plants form the foundation of most food webs and produce the oxygen we breathe. There are over 390,000 known plant species, many still undiscovered.",
            gradientColors = listOf(Color(0xFF56AB2F), Color(0xFFA8E063)),
            emoji          = "🌿"
        ),
        CategoryItem(
            title          = "Fungus",
            subtitle       = "Fungi & Spores",
            description    = "Fungi are nature's decomposers, breaking down dead matter and cycling nutrients. The mycelium network connects entire forests underground.",
            gradientColors = listOf(Color(0xFF7B4FBF), Color(0xFFAD83E8)),
            emoji          = "🍄"
        ),
        CategoryItem(
            title          = "Microorganism",
            subtitle       = "Micro & Cellular",
            description    = "Bacteria, archaea, and protists are invisible to the naked eye but drive the planet's biogeochemical cycles. They make up the vast majority of Earth's biodiversity.",
            gradientColors = listOf(Color(0xFF0099FF), Color(0xFF00C6FF)),
            emoji          = "🔬"
        ),
        CategoryItem(
            title          = "More",
            subtitle       = "Explore More",
            description    = "Dive deeper into conservation efforts, endangered species databases, and global biodiversity hotspots aligned with UN SDG 15.",
            gradientColors = listOf(Color(0xFFFF9800), Color(0xFFFFCC02)),
            emoji          = "✨"
        )
    )

    val filtered = if (searchQuery.isBlank()) allCategories
    else allCategories.filter {
        it.title.contains(searchQuery, ignoreCase = true) ||
                it.subtitle.contains(searchQuery, ignoreCase = true)
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text          = "CATEGORIES",
            style         = MaterialTheme.typography.labelSmall,
            color         = Color(0xFF81C784),
            letterSpacing = 2.sp,
            modifier      = Modifier.padding(bottom = 4.dp)
        )

        if (filtered.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape    = RoundedCornerShape(16.dp),
                colors   = CardDefaults.cardColors(
                    containerColor = Color(0xFF243D2F)
                )
            ) {
                Box(
                    modifier         = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "No results for \"$searchQuery\"",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF81C784)
                    )
                }
            }
        } else {
            val pairs = filtered.chunked(2)
            pairs.forEachIndexed { index, pair ->
                val isLastAndOdd = (index == pairs.lastIndex) && (pair.size == 1)

                if (isLastAndOdd) {
                    CategoryCard(
                        item         = pair[0],
                        modifier     = Modifier.fillMaxWidth(),
                        isWide       = true,
                        isLiked      = pair[0].title in likedCategories,
                        onLikeToggle = { onLikeToggle(pair[0].title) }
                    )
                } else {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier              = Modifier
                            .fillMaxWidth()
                            .height(IntrinsicSize.Max)
                    ) {
                        pair.forEach { item ->
                            CategoryCard(
                                item         = item,
                                modifier     = Modifier.weight(1f),
                                isLiked      = item.title in likedCategories,
                                onLikeToggle = { onLikeToggle(item.title) }
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

// ───── CATEGORY CARD ─────
@Composable
fun CategoryCard(
    item         : CategoryItem,   // Fixed: was referencing lab3 package
    modifier     : Modifier = Modifier,
    isWide       : Boolean  = false,
    isLiked      : Boolean  = false,
    onLikeToggle : () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    val heartColor by animateColorAsState(
        targetValue   = if (isLiked) Color(0xFFFF6B6B) else Color.White.copy(alpha = 0.6f),
        animationSpec = tween(300),
        label         = "heartColor"
    )

    val chevronRotation by animateFloatAsState(
        targetValue   = if (expanded) 180f else 0f,
        animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing),
        label         = "chevronRotation"
    )

    val cardElevation by animateDpAsState(
        targetValue   = if (expanded) 10.dp else 3.dp,
        animationSpec = tween(300),
        label         = "cardElevation"
    )

    Card(
        modifier  = modifier
            .fillMaxHeight()
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness    = Spring.StiffnessMedium
                )
            )
            .clickable { expanded = !expanded },
        shape     = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = cardElevation),
        colors    = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.linearGradient(item.gradientColors))
        ) {
            Column(
                modifier = Modifier.padding(
                    start  = 14.dp,
                    end    = 14.dp,
                    top    = 14.dp,
                    bottom = if (expanded) 16.dp else 14.dp
                )
            ) {
                Row(
                    modifier              = Modifier.fillMaxWidth(),
                    verticalAlignment     = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier          = Modifier.weight(1f)
                    ) {
                        Text(text = item.emoji, fontSize = 22.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                item.title,
                                fontSize   = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color      = Color.White
                            )
                            if (!isWide) {
                                Text(
                                    item.subtitle,
                                    fontSize = 12.sp,
                                    color    = Color.White.copy(alpha = 0.78f)
                                )
                            }
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick  = onLikeToggle,
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector        = if (isLiked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = "Like",
                                tint               = heartColor,
                                modifier           = Modifier.size(18.dp)
                            )
                        }
                        Icon(
                            imageVector        = Icons.Default.KeyboardArrowDown,
                            contentDescription = if (expanded) "Collapse" else "Expand",
                            tint               = Color.White.copy(alpha = 0.85f),
                            modifier           = Modifier
                                .size(22.dp)
                                .graphicsLayer { rotationZ = chevronRotation }
                        )
                    }
                }

                if (isWide) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        item.subtitle,
                        fontSize = 13.sp,
                        color    = Color.White.copy(alpha = 0.78f)
                    )
                }

                AnimatedVisibility(
                    visible = expanded,
                    enter   = fadeIn(animationSpec = tween(200)) +
                            expandVertically(animationSpec = tween(300)),
                    exit    = fadeOut(animationSpec = tween(150)) +
                            shrinkVertically(animationSpec = tween(250))
                ) {
                    Column {
                        Spacer(modifier = Modifier.height(10.dp))
                        HorizontalDivider(
                            color     = Color.White.copy(alpha = 0.30f),
                            thickness = 0.8.dp
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text       = item.description,
                            fontSize   = 13.sp,
                            color      = Color.White.copy(alpha = 0.90f),
                            lineHeight = 19.sp
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = Color.White.copy(alpha = 0.20f)
                        ) {
                            Row(
                                modifier          = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    "Learn more",
                                    fontSize   = 12.sp,
                                    color      = Color.White,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    Icons.Default.ArrowForward,
                                    contentDescription = null,
                                    tint               = Color.White,
                                    modifier           = Modifier.size(12.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// ───── PREVIEW ─────
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomepageScreenPreview() {   // Fixed: renamed to avoid clash with HomepageScreen()
    BiodiversityTheme {
    }
}