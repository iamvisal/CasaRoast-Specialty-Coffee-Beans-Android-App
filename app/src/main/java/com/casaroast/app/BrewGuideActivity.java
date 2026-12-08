package com.casaroast.app;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.List;

public class BrewGuideActivity extends AppCompatActivity {

    private static final String STATE_SELECTED_METHOD_ID = "state_selected_method_id";
    private static final String STATE_COFFEE_GRAMS = "state_coffee_grams";

    private BottomNavigationView bottomNavigationView;
    private RecyclerView rvBrewMethods;
    private TextView txtRatioBadge, txtCoffeeGrams, txtWaterLabel, txtWaterGrams;
    private TextView txtParamTemp, txtParamGrind, txtParamTime, txtInstructionBadge;
    private LinearLayout layoutStepsContainer;
    private TextView btnMinus, btnPlus;
    private Button btnSaveFavorite;

    private BrewMethod selectedMethod;
    private int coffeeGrams = 20;
    private BrewFavoriteManager favoriteManager;
    private boolean isFavorite = false;
    private String requestedMethodId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_brew_guide);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        getWindow().setStatusBarColor(Color.WHITE);
        getWindow().setNavigationBarColor(Color.WHITE);
        WindowInsetsControllerCompat controller = new WindowInsetsControllerCompat(
                getWindow(), getWindow().getDecorView()
        );
        controller.setAppearanceLightStatusBars(true);
        controller.setAppearanceLightNavigationBars(true);

        View root = findViewById(R.id.brewRoot);
        bottomNavigationView = findViewById(R.id.bottomNavigationView);

        if (root != null) {
            ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
                Insets systemBars = insets.getInsets(
                        WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout()
                );
                View topBar = findViewById(R.id.topBar);
                if (topBar != null) {
                    topBar.setPadding(topBar.getPaddingLeft(), systemBars.top + dpToPx(12), topBar.getPaddingRight(), dpToPx(12));
                }
                if (bottomNavigationView != null) {
                    bottomNavigationView.setPadding(bottomNavigationView.getPaddingLeft(), bottomNavigationView.getPaddingTop(), bottomNavigationView.getPaddingRight(), systemBars.bottom);
                }
                return insets;
            });
        }

        favoriteManager = new BrewFavoriteManager(this);

        requestedMethodId = getIntent().getStringExtra(BrewCatalog.EXTRA_BREW_METHOD_ID);
        if (savedInstanceState != null) {
            String restoredMethodId = savedInstanceState.getString(STATE_SELECTED_METHOD_ID);
            if (restoredMethodId != null && !restoredMethodId.isEmpty()) {
                requestedMethodId = restoredMethodId;
            }
            coffeeGrams = savedInstanceState.getInt(STATE_COFFEE_GRAMS, coffeeGrams);
        }

        initViews();
        setupBrewMethods();
        setupCalculator();
    }

    private void initViews() {
        rvBrewMethods = findViewById(R.id.rvBrewMethods);
        txtRatioBadge = findViewById(R.id.txtRatioBadge);
        txtCoffeeGrams = findViewById(R.id.txtCoffeeGrams);
        txtWaterLabel = findViewById(R.id.txtWaterLabel);
        txtWaterGrams = findViewById(R.id.txtWaterGrams);
        txtParamTemp = findViewById(R.id.txtParamTemp);
        txtParamGrind = findViewById(R.id.txtParamGrind);
        txtParamTime = findViewById(R.id.txtParamTime);
        txtInstructionBadge = findViewById(R.id.txtInstructionBadge);
        layoutStepsContainer = findViewById(R.id.layoutStepsContainer);
        btnMinus = findViewById(R.id.btnMinus);
        btnPlus = findViewById(R.id.btnPlus);
        btnSaveFavorite = findViewById(R.id.btnSaveFavorite);
        if (txtCoffeeGrams != null) {
            txtCoffeeGrams.setText(String.valueOf(coffeeGrams));
        }

        if (bottomNavigationView != null) {
            bottomNavigationView.setSelectedItemId(R.id.nav_brew);
            bottomNavigationView.setOnItemSelectedListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    startActivity(new Intent(BrewGuideActivity.this, HomeActivity.class));
                    finish();
                    return true;
                } else if (itemId == R.id.nav_shop) {
                    startActivity(new Intent(BrewGuideActivity.this, ShopActivity.class));
                    finish();
                    return true;
                } else if (itemId == R.id.nav_brew) {
                    return true;
                } else if (itemId == R.id.nav_favorites) {
                    startActivity(new Intent(BrewGuideActivity.this, FavoritesActivity.class));
                    finish();
                    return true;
                } else if (itemId == R.id.nav_profile) {
                    Toast.makeText(this, "Profile tab selected", Toast.LENGTH_SHORT).show();
                    return true;
                }
                return false;
            });
        }
    }

    private void setupBrewMethods() {
        List<BrewMethod> methodList = BrewCatalog.getInstance().getMethods();
        if (methodList.isEmpty()) return;

        selectedMethod = BrewCatalog.getInstance().findById(requestedMethodId);
        if (selectedMethod == null) {
            selectedMethod = methodList.get(0);
        }

        BrewMethodAdapter adapter = new BrewMethodAdapter(methodList, selectedMethod.getId(), method -> {
            selectedMethod = method;
            updateBrewDetails();
        });

        rvBrewMethods.setLayoutManager(new GridLayoutManager(this, 2));
        rvBrewMethods.setAdapter(adapter);

        updateBrewDetails();
    }

    private void setupCalculator() {
        btnMinus.setOnClickListener(v -> {
            if (coffeeGrams > 5) {
                coffeeGrams -= 5;
                txtCoffeeGrams.setText(String.valueOf(coffeeGrams));
                updateWaterCalculation();
            }
        });

        btnPlus.setOnClickListener(v -> {
            coffeeGrams += 5;
            txtCoffeeGrams.setText(String.valueOf(coffeeGrams));
            updateWaterCalculation();
        });

        btnSaveFavorite.setOnClickListener(v -> {
            if (selectedMethod != null) {
                isFavorite = !isFavorite;
                favoriteManager.setFavorite(selectedMethod.getId(), isFavorite);
                updateFavoriteButtonState();
                Toast.makeText(this, isFavorite ? "Saved to favorite guides!" : "Removed from favorite guides.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateBrewDetails() {
        if (selectedMethod == null) return;

        txtRatioBadge.setText(selectedMethod.getRatioText());
        txtParamTemp.setText(selectedMethod.getWaterTemp());
        txtParamGrind.setText(selectedMethod.getGrindSize());
        txtParamTime.setText(selectedMethod.getBrewingTime());
        txtInstructionBadge.setText(selectedMethod.getBrewingTime());

        if (selectedMethod.getId().equals("espresso")) {
            txtWaterLabel.setText("Espresso Yield (g)");
        } else {
            txtWaterLabel.setText("Hot water (g)");
        }

        updateWaterCalculation();

        // Populate steps
        layoutStepsContainer.removeAllViews();
        List<BrewMethod.Step> steps = selectedMethod.getSteps();
        for (int idx = 0; idx < steps.size(); idx++) {
            BrewMethod.Step step = steps.get(idx);
            View stepView = getLayoutInflater().inflate(R.layout.item_brew_instruction, layoutStepsContainer, false);

            TextView txtStepNum = stepView.findViewById(R.id.txtStepNum);
            TextView txtStepTitle = stepView.findViewById(R.id.txtStepTitle);
            TextView txtStepDesc = stepView.findViewById(R.id.txtStepDesc);

            txtStepNum.setText(String.valueOf(idx + 1));
            txtStepTitle.setText(step.getTitle());
            txtStepDesc.setText(step.getDescription());

            layoutStepsContainer.addView(stepView);
        }

        // Load favorite state
        isFavorite = favoriteManager.isFavorite(selectedMethod.getId());
        updateFavoriteButtonState();
    }

    private void updateWaterCalculation() {
        if (selectedMethod == null) return;
        double water = coffeeGrams * selectedMethod.getRatio();
        txtWaterGrams.setText(Math.round(water) + "g");
    }

    private void updateFavoriteButtonState() {
        if (isFavorite) {
            btnSaveFavorite.setText("♥ Saved Favorite Guide");
        } else {
            btnSaveFavorite.setText("♡ Save Favorite Guide");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (selectedMethod != null) {
            isFavorite = favoriteManager.isFavorite(selectedMethod.getId());
            updateFavoriteButtonState();
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        if (selectedMethod != null) {
            outState.putString(STATE_SELECTED_METHOD_ID, selectedMethod.getId());
        }
        outState.putInt(STATE_COFFEE_GRAMS, coffeeGrams);
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }
}