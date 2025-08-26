package com.example.newsapp

import NewsAdapter
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var newsAdapter: NewsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val newsList = listOf(
            News(
                title = "New AI model revolutionizes the industry",
                description = "A groundbreaking AI model is set to change industries worldwide.",
                author = "John Doe",
                date = "2025-08-12",
                imageUrl = "https://stockcake.com/i/champions-celebrate-victory_746008_1070728"
            ),
            News(
                title = "Team wins championship after intense match",
                description = "An incredible finale saw the underdogs take home the trophy.",
                author = "Jane Smith",
                date = "2025-08-11",
                imageUrl = "https://upload.wikimedia.org/wikipedia/commons/3/3f/Football_match_in_Europe.jpg"
            ),
            News(
                title = "Leaders gather for climate summit",
                description = "World leaders meet to discuss urgent climate action.",
                author = "Michael Lee",
                date = "2025-08-10",
                imageUrl = "https://upload.wikimedia.org/wikipedia/commons/7/7a/Climate_Summit_2019.jpg"
            ),
            News(
                title = "Blockbuster movie breaks box office records",
                description = "The latest blockbuster has broken multiple box office records.",
                author = "Sarah Kim",
                date = "2025-08-09",
                imageUrl = "https://upload.wikimedia.org/wikipedia/commons/f/f0/Cinema_inside.jpg"
            ),
            News(
                title = "New research shows benefits of plant-based diet",
                description = "Researchers highlight the health and environmental benefits of plant-based diets.",
                author = "David Wong",
                date = "2025-08-08",
                imageUrl = "https://upload.wikimedia.org/wikipedia/commons/5/53/Assorted_vegan_foods.jpg"
            ),
            News(
                title = "Space probe sends back images from distant planet",
                description = "Stunning images reveal details of a newly discovered planet.",
                author = "Emma Wilson",
                date = "2025-08-07",
                imageUrl = "https://upload.wikimedia.org/wikipedia/commons/c/c3/Jupiter_New_Horizons.jpg"
            ),
            News(
                title = "Stock market hits all-time high",
                description = "Markets soar to record levels following strong economic data.",
                author = "Robert Johnson",
                date = "2025-08-06",
                imageUrl = "https://upload.wikimedia.org/wikipedia/commons/5/50/Stock_market_board.jpg"
            )
        )

        newsAdapter = NewsAdapter(newsList)
        recyclerView.adapter = newsAdapter
    }
}
