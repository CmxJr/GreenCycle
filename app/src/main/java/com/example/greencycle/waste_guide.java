package com.example.greencycle;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;


public class waste_guide extends AppCompatActivity {

    ImageButton imageButtonLearnMoreRecyclingJ, imageButtonLearnMoreCompostableJ, imageButtonLearnMoreGeneralJ;
    BottomNavigationView bottomNavigation;



    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_waste_guide);

        // Botão 1
        imageButtonLearnMoreGeneralJ = findViewById(R.id.imageButtonLearnMoreGeneral);
        imageButtonLearnMoreGeneralJ.setOnClickListener(v -> {
            startActivity(new Intent(waste_guide.this, LearnMoreGeneral.class));
        });

        // Botão 2
        imageButtonLearnMoreRecyclingJ = findViewById(R.id.imageButtonLearnMoreRecycling);
        imageButtonLearnMoreRecyclingJ.setOnClickListener(v -> {
            startActivity(new Intent(waste_guide.this, LearnMoreRecycling.class));
        });

        // Botão 3
        imageButtonLearnMoreCompostableJ = findViewById(R.id.imageButtonLearnMoreCompostable);
        imageButtonLearnMoreCompostableJ.setOnClickListener(v -> {
            startActivity(new Intent(waste_guide.this, LearnMoreCompostable.class));
        });




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bottomNavigation = findViewById(R.id.bottom);
        bottomNavigation.setSelectedItemId(R.id.waste_guide);

        bottomNavigation.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                startActivity(new Intent(this, MainActivity.class));
                return true;

            } else if (itemId == R.id.waste_guide) {
                startActivity(new Intent(this, waste_guide.class));
                return true;

            } else if (itemId == R.id.webViewLocations) {
                startActivity(new Intent(this, reciclyng_locations.class));
                return true;

            } else if (itemId == R.id.calculator) {
                startActivity(new Intent(this, calculator.class));
                return true;
            }

            return false;
        });
    }
}