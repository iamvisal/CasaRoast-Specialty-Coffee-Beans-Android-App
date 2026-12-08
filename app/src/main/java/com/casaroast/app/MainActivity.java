package com.casaroast.app;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.viewpager2.widget.ViewPager2;

public class MainActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private Button btnNext;

    private View indicator1;
    private View indicator2;
    private View indicator3;

    private static final int TOTAL_PAGES = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_main);

        // Hide ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // System Bars
        getWindow().setStatusBarColor(Color.WHITE);
        getWindow().setNavigationBarColor(Color.WHITE);
        WindowInsetsControllerCompat controller = new WindowInsetsControllerCompat(
                getWindow(), getWindow().getDecorView()
        );
        controller.setAppearanceLightStatusBars(true);
        controller.setAppearanceLightNavigationBars(true);

        // Window Insets handling for Edge-to-Edge responsiveness
        View root = findViewById(R.id.mainRoot);
        if (root != null) {
            ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
                Insets systemBars = insets.getInsets(
                        WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout()
                );
                v.setPadding(
                        systemBars.left + dpToPx(24),
                        systemBars.top + dpToPx(12),
                        systemBars.right + dpToPx(24),
                        systemBars.bottom + dpToPx(20)
                );
                return insets;
            });
        }

        // Initialize Views
        viewPager = findViewById(R.id.viewPagerOnboarding);
        btnNext = findViewById(R.id.btnNext);

        if (btnNext != null) {
            btnNext.setVisibility(View.VISIBLE);
        }

        indicator1 = findViewById(R.id.indicator1);
        indicator2 = findViewById(R.id.indicator2);
        indicator3 = findViewById(R.id.indicator3);

        // Setup Onboarding Adapter
        OnboardingAdapter adapter = new OnboardingAdapter();
        viewPager.setAdapter(adapter);

        // Initial UI
        updateOnboardingUI(0);

        // Detect Swipe
        viewPager.registerOnPageChangeCallback(
                new ViewPager2.OnPageChangeCallback() {

                    @Override
                    public void onPageSelected(int position) {
                        updateOnboardingUI(position);
                    }
                }
        );

        // Next / Get Started Button
        btnNext.setOnClickListener(v -> {

            int currentPage = viewPager.getCurrentItem();

            if (currentPage < TOTAL_PAGES - 1) {

                // Go to next onboarding screen
                viewPager.setCurrentItem(currentPage + 1, true);

            } else {

                // Final onboarding screen
                Toast.makeText(
                        MainActivity.this,
                        "Welcome to CasaRoast!",
                        Toast.LENGTH_SHORT
                ).show();

                // Navigate to Login Activity
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    // Update Page Indicators and Button Text
    private void updateOnboardingUI(int position) {

        // Indicator 1
        indicator1.setBackgroundResource(
                position == 0
                        ? R.drawable.bg_indicator_active
                        : R.drawable.bg_indicator_inactive
        );

        // Indicator 2
        indicator2.setBackgroundResource(
                position == 1
                        ? R.drawable.bg_indicator_active
                        : R.drawable.bg_indicator_inactive
        );

        // Indicator 3
        indicator3.setBackgroundResource(
                position == 2
                        ? R.drawable.bg_indicator_active
                        : R.drawable.bg_indicator_inactive
        );

        // Update Button Text
        if (position == TOTAL_PAGES - 1) {
            btnNext.setText("Get Started");
        } else {
            btnNext.setText("Next");
        }
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }
}