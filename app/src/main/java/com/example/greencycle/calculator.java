package com.example.greencycle;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.Locale;

public class calculator extends AppCompatActivity {

    private EditText editCarKm;
    private EditText editElectricityKwh;
    private EditText editFlightsPerYear;
    private TextView txtResult;
    private TextView txtTips;
    private VideoView videoView3;
    private boolean wasPlaying = false;
    private int videoPosition = 0;

    BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        editCarKm = findViewById(R.id.editCarKm);
        editElectricityKwh = findViewById(R.id.editElectricityKwh);
        editFlightsPerYear = findViewById(R.id.editFlightsPerYear);
        txtResult = findViewById(R.id.txtResult);
        txtTips = findViewById(R.id.txtTips);
        Button btnCalculate = findViewById(R.id.btnCalculate);

        // ---------- VIDEO VIEW CONFIG ----------
        videoView3 = findViewById(R.id.videoView3);

        // Controlador de mídia (play, pause, barra de progresso)
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(videoView3);

        // Carregar vídeo do res/raw
        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.why_reduce_co2_is_important);
        videoView3.setVideoURI(videoUri);
        videoView3.setMediaController(mediaController);

        // Opcional: iniciar automaticamente
        // videoView3.start();

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateCO2();
            }
        });

        bottomNavigation = findViewById(R.id.bottom);
        bottomNavigation.setSelectedItemId(R.id.calculator);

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

    private void calculateCO2() {
        double carKmPerWeek = getDoubleFromEditText(editCarKm);
        double electricityPerMonth = getDoubleFromEditText(editElectricityKwh);
        double flightsPerYear = getDoubleFromEditText(editFlightsPerYear);

        // Fatores aproximados
        double carEmissionPerMonth = carKmPerWeek * 0.192 * 4.0;
        double electricityEmissionPerMonth = electricityPerMonth * 0.233;
        double flightsEmissionPerMonth = (flightsPerYear * 250.0) / 12.0;

        double totalPerMonth = carEmissionPerMonth
                + electricityEmissionPerMonth
                + flightsEmissionPerMonth;

        String resultText = String.format(
                Locale.getDefault(),
                "Estimated emissions: %.1f kg CO₂ / month",
                totalPerMonth
        );
        txtResult.setText(resultText);

        double maxSource = Math.max(carEmissionPerMonth,
                Math.max(electricityEmissionPerMonth, flightsEmissionPerMonth));

        StringBuilder tips = new StringBuilder();
        tips.append("How you could reduce your CO₂:\n");

        if (carEmissionPerMonth > 0) {
            tips.append("- Use your car less: try walking, cycling or public transport when possible.\n");
        }
        if (electricityEmissionPerMonth > 0) {
            tips.append("- Save electricity: turn off lights and devices, use efficient bulbs and appliances.\n");
        }
        if (flightsEmissionPerMonth > 0) {
            tips.append("- Fly less: when possible, prefer trains or buses for short trips.\n");
        }

        tips.append("\nMain opportunity: ");
        if (maxSource == carEmissionPerMonth && maxSource > 0) {
            tips.append("reduce car use.");
        } else if (maxSource == electricityEmissionPerMonth && maxSource > 0) {
            tips.append("improve electricity efficiency at home.");
        } else if (maxSource == flightsEmissionPerMonth && maxSource > 0) {
            tips.append("reduce the number of flights you take.");
        } else {
            tips.append("keep your current habits — your emissions are low.");
        }

        txtTips.setText(tips.toString());
    }

    private double getDoubleFromEditText(EditText editText) {
        String text = editText.getText().toString().trim();
        if (TextUtils.isEmpty(text)) {
            return 0.0;
        }
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
    // OnPause
    @Override
    protected void onPause() {
        super.onPause();
        if (videoView3 != null) {
            // Sempre salva a posição, mesmo se estiver pausado
            videoPosition = videoView3.getCurrentPosition();
            // Salva se ele estava tocando antes
            wasPlaying = videoView3.isPlaying();
            // Pausa por segurança
            videoView3.pause();
        }
    }
    // onResume
    @Override
    protected void onResume() {
        super.onResume();
        if (videoView3 != null) {
            // Volta para a posição salva
            videoView3.seekTo(videoPosition);

            // Só dá play de novo se ele estava tocando antes do onPause
            if (wasPlaying) {
                videoView3.start();
            }
        }
    }
    // Activity Destroyed
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (videoView3 != null) {
            videoView3.stopPlayback();
        }
    }
}
