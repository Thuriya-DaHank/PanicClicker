package sm.thuriya.panicclicker;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

import sm.thuriya.panicclicker.databinding.ActivityClickBinding;

public class ClickActivity extends AppCompatActivity {
    private ActivityClickBinding binding;
    private CountDownTimer timer;
    private float orPositionX;
    private float orPositionY;
    private boolean isHomeSaved = false;
    private MediaPlayer mp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityClickBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initAction();

    }

    private void hideSystemBars() {
        WindowInsetsControllerCompat windowInsetsController =
                ViewCompat.getWindowInsetsController(getWindow().getDecorView());
        if (windowInsetsController != null) {
            // Configure the behavior of the hidden bars
            windowInsetsController.setSystemBarsBehavior(
                    WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            );
            // Hide both the status bar (top) and navigation bar (bottom)
            windowInsetsController.hide(WindowInsetsCompat.Type.systemBars());
        }
    }
    private void initTimer() {
        if (timer != null) {
            timer.cancel();
        }
        int cd = ThreadLocalRandom.current().nextInt(800, 1500);
        timer = new CountDownTimer(cd,10) {
            @Override
            public void onFinish() {
                binding.gameover.setText("GAME OVER!");

                binding.butt.setX(orPositionX);
                binding.butt.setY(orPositionY);
                binding.butt.setText("Restart");
                isHomeSaved = false;
                String[] score = binding.score.getText().toString().split(" ");
                binding.scoreView.setText(binding.score.getText());
                binding.score.setText(score[0]+" "+score[1]+" "+0);

                Toast.makeText(ClickActivity.this, "NOOB! You got only " + score[2] + " .", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onTick(long millisUntilFinished) {
                binding.butt.setText("" + (millisUntilFinished / 1000.0));
                binding.timer.setText("Timer : " + (millisUntilFinished / 1000.0));
            }
        }.start();
    }


    private void initAction() {
        binding.butt.setOnClickListener(v -> {
            binding.gameover.setText("");
            binding.scoreView.setText("");


            if (!isHomeSaved) {
                orPositionX = binding.butt.getX();
                orPositionY = binding.butt.getY();
                isHomeSaved = true;
            }
            int screenWidth = binding.main.getWidth();
            int screenHeight = binding.main.getHeight();
            float randomX = new Random().nextInt(screenWidth - binding.butt.getWidth());
            float randomY = new Random().nextInt(screenHeight - binding.butt.getHeight());
            binding.butt.setX(randomX);
            binding.butt.setY(randomY);
            hideSystemBars();
            initTimer();
            initScore();
        });
    }

    private void initScore() {
        String[] quad0 = binding.score.getText().toString().split(" ");
        int score = Integer.parseInt(quad0[2]) + 1;
        binding.score.setText(quad0[0] + " " + quad0[1] + " " +score);
    }
}