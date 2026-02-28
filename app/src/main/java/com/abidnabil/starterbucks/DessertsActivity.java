package com.abidnabil.starterbucks;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DessertsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_desserts);
        ListView dessertsList = findViewById(R.id.list_view_desserts);

        Dish[] dessertDishes = {
                new Dish("Baklava", "This is tasty", 299),
                new Dish("Tiramisu", "This is tasty tiramisu", 499),
                new Dish("Cheesecake", "Creamy New York cheesecake", 399),
                new Dish("Chocolate Brownie", "Rich chocolate brownie", 249),
                new Dish("Ice Cream Sundae", "Vanilla ice cream with toppings", 199),
                new Dish("Apple Pie", "Classic apple pie with cinnamon", 279),
                new Dish("Pancakes", "Fluffy pancakes with syrup", 229),
                new Dish("Creme Brulee", "Caramelized creamy dessert", 349),
                new Dish("Red Velvet Cake", "Soft red velvet cake slice", 319),
                new Dish("Donuts", "Sweet glazed donuts", 149),
                new Dish("Cupcakes", "Chocolate cupcakes with frosting", 189),
                new Dish("Mousse", "Light chocolate mousse", 259)
        };

        ArrayAdapter<Dish> dessertsArrayAdapter = new ArrayAdapter<Dish>(this, android.R.layout.simple_list_item_1, dessertDishes);

        dessertsList.setAdapter(dessertsArrayAdapter);
    }
}