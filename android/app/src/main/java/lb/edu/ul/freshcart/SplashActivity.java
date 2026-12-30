package lb.edu.ul.freshcart;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.animation.ObjectAnimator;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;

public class SplashActivity extends AppCompatActivity {

    private final Handler handler = new Handler(Looper.getMainLooper());

    private final Runnable openMain = () -> {
        startActivity(new Intent(this, MainActivity.class));
        finish(); // Back won't return to the splash
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen.installSplashScreen(this); // must come before super.onCreate
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        ProgressBar loadingBar = findViewById(R.id.loadingBar);
        ObjectAnimator.ofInt(loadingBar, "progress", 0, 1000)
                .setDuration(3000)
                .start();
        handler.postDelayed(openMain, 3000);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(openMain); // avoids a second launch after rotation or exit
        super.onDestroy();
    }
}