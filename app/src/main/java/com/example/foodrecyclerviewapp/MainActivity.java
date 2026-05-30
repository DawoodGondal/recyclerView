package com.example.foodrecyclerviewapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import adapters.FoodAdapter;
import models.FoodModel;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<FoodModel> arrlist;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);

        // Create ArrayList
        arrlist = new ArrayList<>();

        // Add food items (image, name)
        // Add food items with CORRECT image names
        arrlist.add(new FoodModel(R.drawable.burger, "Cheese Burger"));
        arrlist.add(new FoodModel(R.drawable.chicken, "Chicken Burger"));
        arrlist.add(new FoodModel(R.drawable.chicken_biryani, "Chicken Biryani"));
        arrlist.add(new FoodModel(R.drawable.beef_mutton, "Beef Mutton"));
        arrlist.add(new FoodModel(R.drawable.fish, "Fish Fry"));
        arrlist.add(new FoodModel(R.drawable.fries, "French Fries"));
        arrlist.add(new FoodModel(R.drawable.momos, "Steam Momos"));
        arrlist.add(new FoodModel(R.drawable.sandwich, "Club Sandwich"));
        arrlist.add(new FoodModel(R.drawable.noodles, "Stir-Fried Noodles"));
        arrlist.add(new FoodModel(R.drawable.wings, "Chicken Wings"));
        // Add more items as needed

        // Set Layout Manager (Vertical Scroll)
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);

        // Set Adapter
        FoodAdapter adapter = new FoodAdapter(arrlist, this);
        recyclerView.setAdapter(adapter);
    }
}