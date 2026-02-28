package com.abidnabil.starterbucks;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;


public class StartersActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_starters);

        ListView startersList = findViewById(R.id.list_view_starters);


        Dish[] dishes={
                new Dish("Bruschetta", "It is a great dish", 999),
                new Dish("Pasta", "It is a great pasta", 899),
                new Dish("Soup", "It is a great soup", 1199),
                new Dish("Wonton", "It is a great wonton", 699),
                new Dish("Spring Roll", "It is a great roll", 699),
                new Dish("Egg Omelet", "It is a great omelet", 499),
                new Dish("Sandwich", "It is a great sandwich", 799),
                new Dish("Lasagna", "It is a great lasagna", 499),
                new Dish("Tandoori", "It is a great tandoori", 699),
                new Dish("Veg Salad", "It is a great salad", 599),
                new Dish("Egg Fry", "It is a great egg", 299),
                new Dish("Broccoli Boil", "It is a great boil", 399)
        };

        ArrayAdapter<Dish> dishesAdapter= new ArrayAdapter<Dish>(this, android.R.layout.simple_list_item_1,dishes);

        startersList.setAdapter(dishesAdapter);



    }
}