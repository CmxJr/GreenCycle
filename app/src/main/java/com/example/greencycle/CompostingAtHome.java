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

public class CompostingAtHome extends AppCompatActivity {

    BottomNavigationView bottomNavigation;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_composting_at_home);

        WebView view = (WebView)this.findViewById(R.id.WVCompostingAtHome);
        view.setWebViewClient(new WebViewClient());
        view.loadUrl("https://www.quickcrop.ie/blog/a-guide-to-making-homemade-compost/?gad_source=1&gad_campaignid=21189034992&gbraid=0AAAAAD0S45cwdiO8Cq3sPISskgtmOGtub&gclid=CjwKCAiA55rJBhByEiwAFkY1QJmoVEF_Ld0theWSk3LNf8IG7LH39GO1iptJ8Y3j69f7gEpssJqmRBoCXZkQAvD_BwE");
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