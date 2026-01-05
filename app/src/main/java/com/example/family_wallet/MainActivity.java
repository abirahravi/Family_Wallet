package com.example.family_wallet;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    // Splash screen timer
    private static final int SPLASH_TIME_OUT = 3000; // 3 seconds

    // Animation duration
    private static final int ANIMATION_DURATION = 1500;

    // UI Components
    private ImageView logoImage;
    private TextView appNameText;
    private TextView taglineText;
    private TextView versionText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Set splash theme
        setTheme(R.style.SplashTheme);

        // Make activity full screen
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);

        setContentView(R.layout.activity_main);

        // Initialize views
        initializeViews();

        // Start animations
        startAnimations();

        // Start next activity after delay
        navigateToNextScreen();
    }

    private void initializeViews() {
        logoImage = findViewById(R.id.logo_image);
        appNameText = findViewById(R.id.app_name_text);
        taglineText = findViewById(R.id.tagline_text);
        versionText = findViewById(R.id.version_text);
    }

    private void startAnimations() {
        // Load animations
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);
        Animation slideUp = AnimationUtils.loadAnimation(this, R.anim.slide_up);
        Animation bounce = AnimationUtils.loadAnimation(this, R.anim.bounce);

        // Set animation durations
        fadeIn.setDuration(ANIMATION_DURATION);
        slideUp.setDuration(ANIMATION_DURATION);
        bounce.setDuration(1000);

        // Apply animations with delays
        logoImage.startAnimation(fadeIn);

        appNameText.startAnimation(slideUp);
        appNameText.setAnimation(slideUp);

        // Start tagline animation after delay
        new Handler().postDelayed(() -> {
            taglineText.startAnimation(fadeIn);
        }, 500);

        // Add bounce animation to logo
        new Handler().postDelayed(() -> {
            logoImage.startAnimation(bounce);
        }, 1000);
    }

    private void navigateToNextScreen() {
        new Handler().postDelayed(() -> {
            // Check if user is already logged in
            // For now, navigate to LoginActivity
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);

            // Add transition animations
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);

            startActivity(intent);
            finish(); // Close splash activity
        }, SPLASH_TIME_OUT);
    }


}