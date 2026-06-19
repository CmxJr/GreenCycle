package com.example.greencycle;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class reciclyng_locations extends AppCompatActivity {

    BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reciclyng_locations);

        // WebView
        WebView webView = findViewById(R.id.webViewLocations);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);  // necessário para o site funcionar
        settings.setDomStorageEnabled(true);

        // Interceptação de intent:// (directions Google Maps)
        webView.setWebViewClient(new WebViewClient() {

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {

                // Se o site tentar abrir Google Maps via intent://
                if (url.startsWith("intent://")) {
                    try {
                        Intent intent = Intent.parseUri(url, Intent.URI_INTENT_SCHEME);

                        if (intent != null) {
                            // Tenta abrir no Google Maps
                            startActivity(intent);
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return true; // WebView NÃO deve carregar isso
                }

                // Se for link HTTP/HTTPS, WebView abre normalmente
                if (url.startsWith("http://") || url.startsWith("https://")) {
                    view.loadUrl(url);
                    return true;
                }

                // outros esquemas são ignorados
                return true;
            }
        });

        // Carrega o site oficial MyWaste
        webView.loadUrl("https://mywaste.ie/dispose-waste/at-home/where-you-can-take-your-recycling-waste/");

        // EdgeToEdge layout
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bottomNavigation = findViewById(R.id.bottom);
        bottomNavigation.setSelectedItemId(R.id.webViewLocations);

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
