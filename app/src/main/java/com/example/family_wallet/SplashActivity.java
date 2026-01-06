package com.example.family_wallet;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_TIME_OUT = 3000;

    private ImageView logoImage;
    private TextView appNameText, taglineText, versionText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. Setup Theme and Fullscreen
        setTheme(R.style.SplashTheme);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);

        // 2. IMPORTANT FIX: Use the splash layout, not activity_main
        setContentView(R.layout.activity_splash);

        // 3. Initialize Views
        logoImage = findViewById(R.id.logo_image);
        appNameText = findViewById(R.id.app_name_text);
        taglineText = findViewById(R.id.tagline_text);
        versionText = findViewById(R.id.version_text);

        // 4. Start Animations
        startAnimations();

        // 5. Check Firebase Auth
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

        // 6. Transition Logic
        new Handler().postDelayed(() -> {
            if (user != null) {
                // User logged in
                startActivity(new Intent(SplashActivity.this, MainActivity.class));
            } else {
                // Not logged in
                startActivity(new Intent(SplashActivity.this, LoginActivity.class));
            }
            finish();
        }, SPLASH_TIME_OUT);
    }

    private void startAnimations() {
        // Double check: if layout wasn't set right, these would be null
        if (logoImage == null || appNameText == null || taglineText == null) return;

        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);
        Animation slideUp = AnimationUtils.loadAnimation(this, R.anim.slide_up);
        Animation bounce = AnimationUtils.loadAnimation(this, R.anim.bounce);

        logoImage.startAnimation(fadeIn);
        appNameText.startAnimation(slideUp);

        // Delay tagline animation
        new Handler().postDelayed(() -> {
            if (taglineText != null) taglineText.startAnimation(fadeIn);
        }, 500);

        // Delay bounce animation
        new Handler().postDelayed(() -> {
            if (logoImage != null) logoImage.startAnimation(bounce);
        }, 1000);
    }
}