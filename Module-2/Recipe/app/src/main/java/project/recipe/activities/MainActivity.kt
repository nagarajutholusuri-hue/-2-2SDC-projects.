package project.recipe.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import project.recipe.R
import project.recipe.adapters.RecipeAdapter
import project.recipe.model.Recipe

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var recipeAdapter: RecipeAdapter
    private val recipeList = mutableListOf<Recipe>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recipeRecycler)
        recyclerView.layoutManager = LinearLayoutManager(this)

        loadRecipes()

        recipeAdapter = RecipeAdapter(recipeList)
        recyclerView.adapter = recipeAdapter
    }

    private fun loadRecipes() {
        recipeList.add(
            Recipe(
                id = 1,
                title = "Chicken Biryani",
                description = "Delicious spicy biryani",
                image = "biryani",
                prepTime = "20 min",
                cookTime = "40 min",
                serves = "4",
                ingredients = emptyList(),
                steps = emptyList()
            )
        )
    }
}