package com.example.greencycle;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class what_happens_to_my_waste extends AppCompatActivity {

    VideoView videoView;
    private int videoPosition = 0;
    private boolean wasPlaying = false;
    BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_what_happens_to_my_waste2);

        videoView = findViewById(R.id.videoViewPlastic);

        MediaController mediaController = new MediaController(this);
        videoView.setMediaController(mediaController);

        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.videoplastic);
        videoView.setVideoURI(videoUri);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bottomNavigation = findViewById(R.id.bottom);
        bottomNavigation.setSelectedItemId(R.id.nav_home);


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

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (videoView != null) {
            videoView.stopPlayback();
        }
    }
}
