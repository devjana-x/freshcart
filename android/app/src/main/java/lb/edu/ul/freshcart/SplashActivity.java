package lb.edu.ul.freshcart;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;

public class SplashActivity extends AppCompatActivity {

    private static final long LOGO_TIME = 2000;    // first screen (logo)
    private static final long PICTURE_TIME = 3000; // second screen (picture)

    private final Handler handler = new Handler(Looper.getMainLooper());

    private final Runnable openMain = () -> {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen splashScreen = SplashScreen.installSplashScreen(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        long start = SystemClock.elapsedRealtime();
        splashScreen.setKeepOnScreenCondition(
                () -> SystemClock.elapsedRealtime() - start < LOGO_TIME);

        ProgressBar loadingBar = findViewById(R.id.loadingBar);
        ObjectAnimator animator = ObjectAnimator.ofInt(loadingBar, "progress", 0, 1000);
        animator.setStartDelay(LOGO_TIME);
        animator.setDuration(PICTURE_TIME);
        animator.start();

        handler.postDelayed(openMain, LOGO_TIME + PICTURE_TIME);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(openMain);
        super.onDestroy();
    }
}