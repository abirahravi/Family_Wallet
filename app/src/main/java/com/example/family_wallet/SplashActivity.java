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

        setTheme(R.style.SplashTheme);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);

        setContentView(R.layout.activity_main); // splash layout

        logoImage = findViewById(R.id.logo_image);
        appNameText = findViewById(R.id.app_name_text);
        taglineText = findViewById(R.id.tagline_text);
        versionText = findViewById(R.id.version_text);

        startAnimations();

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

        new Handler().postDelayed(() -> {

            if (user != null) {
                // ✅ User already logged in
                startActivity(new Intent(this, MainActivity.class));
            } else {
                // ❌ Not logged in
                startActivity(new Intent(this, LoginActivity.class));
            }

            finish();

        }, SPLASH_TIME_OUT);
    }

    private void startAnimations() {
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);
        Animation slideUp = AnimationUtils.loadAnimation(this, R.anim.slide_up);
        Animation bounce = AnimationUtils.loadAnimation(this, R.anim.bounce);

        logoImage.startAnimation(fadeIn);
        appNameText.startAnimation(slideUp);

        new Handler().postDelayed(() ->
                taglineText.startAnimation(fadeIn), 500);

        new Handler().postDelayed(() ->
                logoImage.startAnimation(bounce), 1000);
    }
}
