package com.example.project;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Welcome name with gradient
        String username = getIntent().getStringExtra("username");
        if (username == null || username.isEmpty()) {
            username = "Username";
        }

        TextView tvWelcomeName = findViewById(R.id.tvWelcomeName);
        if (tvWelcomeName != null) {
            String greetingText = username + " 👋";
            tvWelcomeName.setText(greetingText);

            tvWelcomeName.post(() -> {
                float textWidth = tvWelcomeName.getPaint().measureText(greetingText);
                float textHeight = tvWelcomeName.getTextSize();
                if (textWidth > 0) {
                    Shader textShader = new LinearGradient(
                        0, 0, textWidth, textHeight,
                        new int[]{Color.parseColor("#FFFFFF"), Color.parseColor("#C273E3")},
                        null, Shader.TileMode.CLAMP
                    );
                    tvWelcomeName.getPaint().setShader(textShader);
                    tvWelcomeName.invalidate();
                }
            });
        }

        // History / Analytics switch
        TextView tabAnalytics = findViewById(R.id.tabAnalytics);

        if (tabAnalytics != null) {
            tabAnalytics.setOnClickListener(v -> {
                startActivity(new Intent(this, AnalyticsActivity.class));
            });
        }
    }
}
