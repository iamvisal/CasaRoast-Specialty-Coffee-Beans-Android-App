
package com.casaroast.app;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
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
        setContentView(R.layout.activity_main);

        // Hide ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // System Bars
        getWindow().setStatusBarColor(Color.WHITE);
        getWindow().setNavigationBarColor(Color.BLACK);

        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        );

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

                // TODO: Navigate to Customer Login / Register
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
}
