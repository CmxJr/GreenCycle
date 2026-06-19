package com.example.greencycle;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class Reduce_Plastic_Usage extends AppCompatActivity {

    BottomNavigationView bottomNavigation;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reduce_plastic_usage);

        WebView view = (WebView)this.findViewById(R.id.ReducePlasticUsage);
        view.setWebViewClient(new WebViewClient());
        view.loadUrl("https://www.wwf.org.uk/updates/top-tips-reduce-your-plastic-footprint");
        view.getSettings().setJavaScriptEnabled(true);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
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
    }
}