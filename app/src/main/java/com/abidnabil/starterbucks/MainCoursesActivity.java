package com.abidnabil.starterbucks;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;


public class MainCoursesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_courses);

        ListView mainCourseList = findViewById(R.id.list_view_mains);

        Dish[] mainCourses = {
                new Dish("Chicken Fry", "This is fried chicken", 799),
                new Dish("Fried Rice", "This is delicious", 600),
                new Dish("Butter Chicken", "This is so tasty", 1499),
                new Dish("Dal Butter Fry", "This is tasty", 1299),
                new Dish("Cashew nut Salad", "This is good salad", 499),
                new Dish("Chicken Manchurian", "This is chicken", 899),
        };

        ArrayAdapter<Dish> dishesAdapter = new ArrayAdapter<Dish>(this, android.R.layout.simple_list_item_1, mainCourses);


        mainCourseList.setAdapter(dishesAdapter);
    }
}