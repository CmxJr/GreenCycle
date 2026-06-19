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

public class MainActivity extends AppCompatActivity {

    ImageButton imageButtonwhathappensJ, imageButtonreciclynglocationsJ,
            imageButtonreduceyourwasteJ, imageButtonwasteguideJ, imageButtoncalculatorJ;
    BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Botão 1
        imageButtonwhathappensJ = findViewById(R.id.imageButtonwhathappens);
        imageButtonwhathappensJ.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, what_happens_to_my_waste.class));
        });

        // Botão 2
        imageButtonreciclynglocationsJ = findViewById(R.id.imageButtonreciclynglocations);
        imageButtonreciclynglocationsJ.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, reciclyng_locations.class));
        });

        // Botão 3
        imageButtonreduceyourwasteJ = findViewById(R.id.imageButtonreduceyourwaste);
        imageButtonreduceyourwasteJ.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, reduce_your_waste.class));
        });

        // Botão 4
        imageButtonwasteguideJ = findViewById(R.id.imageButtonwasteguide);
        imageButtonwasteguideJ.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, waste_guide.class));
        });

        // Botão 5
        imageButtoncalculatorJ = findViewById(R.id.imageButtoncalculator);
        imageButtoncalculatorJ.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, calculator.class));
        });
        bottomNavigation = findViewById(R.id.bottom);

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




        // Ajuste para status/navigation bars (EdgeToEdge)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }



}

