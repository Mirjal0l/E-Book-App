package com.example.ebookapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity2 extends AppCompatActivity {
    private RecyclerView list;
    private Adapter adapter;
    private ArrayList<String> rejalar = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        list = findViewById(R.id.recycler);
        list.setLayoutManager(new LinearLayoutManager(this));

        rejalar.add("Muqaddima");
        rejalar.add("Birinchi qism");
        rejalar.add("Ikkinchi qism");
        rejalar.add("Xotima");

        adapter = new Adapter(rejalar, position -> {
            String itemClicked = rejalar.get(position);
            Toast.makeText(this, "Maroqli mutoalaa!", Toast.LENGTH_SHORT).show();
            Intent intent1 = new Intent(MainActivity2.this, MainActivity3.class);
            Bundle bundle = new Bundle();
            bundle.putInt("pos", position);
            bundle.putString("item", itemClicked);
            intent1.putExtras(bundle);
            startActivity(intent1);
        });
        list.setAdapter(adapter);
    }
}