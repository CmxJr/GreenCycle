package com.example.greencycle;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.MediaController;
import android.widget.VideoView;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class reduce_your_waste extends AppCompatActivity {

    VideoView videoView;
    ImageButton imageButtonReducePlasticUsageJ,imageButtonCompostingatHomeJ;
    BottomNavigationView bottomNavigation;

    private boolean wasPlaying = false;
    private int videoPosition = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reduce_your_waste);

        imageButtonReducePlasticUsageJ = findViewById(R.id.imageButtonReducePlasticUsage);
        imageButtonReducePlasticUsageJ.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(reduce_your_waste.this, Reduce_Plastic_Usage.class));
            }
        });

        imageButtonCompostingatHomeJ = findViewById(R.id.imageButtonCompostingatHome);
        imageButtonCompostingatHomeJ.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(reduce_your_waste.this, CompostingAtHome.class));

            }
        });


        videoView = findViewById(R.id.videoView2);
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);
        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.why_reduce_co2_is_important);
        videoView.setVideoURI(videoUri);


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
    @Override
    protected void onPause() {
        super.onPause();
        if (videoView != null) {
            // Sempre salva a posição, mesmo se estiver pausado
            videoPosition = videoView.getCurrentPosition();
            // Salva se ele estava tocando antes
            wasPlaying = videoView.isPlaying();
            // Pausa por segurança
            videoView.pause();
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        if (videoView != null) {
            // Volta para a posição salva
            videoView.seekTo(videoPosition);

            // Só dá play de novo se ele estava tocando antes do onPause
            if (wasPlaying) {
                videoView.start();
            }
        }
    }
}
