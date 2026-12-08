package com.casaroast.app;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private static final String KEY_SELECTED_TAB = "selected_tab";

    private BottomNavigationView bottomNavigationView;
    private EditText etSearch;
    private RecyclerView rvCategories;
    private RecyclerView rvProducts;
    private View btnOrderBanner;

    private int selectedTabId = R.id.nav_home;
    private List<Product> productList;
    private ProductAdapter productAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_home);

        // Hide ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Window system bar appearance using WindowInsetsControllerCompat
        getWindow().setStatusBarColor(Color.WHITE);
        getWindow().setNavigationBarColor(Color.WHITE);
        WindowInsetsControllerCompat controller = new WindowInsetsControllerCompat(
                getWindow(), getWindow().getDecorView()
        );
        controller.setAppearanceLightStatusBars(true);
        controller.setAppearanceLightNavigationBars(true);

        // Views
        View root = findViewById(R.id.homeRoot);
        View topBar = findViewById(R.id.topBar);
        bottomNavigationView = findViewById(R.id.bottomNavigationView);
        etSearch = findViewById(R.id.etSearch);
        rvCategories = findViewById(R.id.rvCategories);
        rvProducts = findViewById(R.id.rvProducts);
        btnOrderBanner = findViewById(R.id.btnOrderBanner);

        // Window Insets handling for Edge-to-Edge responsiveness
        if (root != null) {
            ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
                Insets systemBars = insets.getInsets(
                        WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout()
                );

                if (topBar != null) {
                    topBar.setPadding(
                            topBar.getPaddingLeft(),
                            systemBars.top + dpToPx(12),
                            topBar.getPaddingRight(),
                            dpToPx(12)
                    );
                }

                if (bottomNavigationView != null) {
                    bottomNavigationView.setPadding(
                            bottomNavigationView.getPaddingLeft(),
                            bottomNavigationView.getPaddingTop(),
                            bottomNavigationView.getPaddingRight(),
                            systemBars.bottom
                    );
                }

                return insets;
            });
        }

        // Setup Categories RecyclerView
        setupCategories();

        // Setup Products RecyclerView (Grid 2 columns)
        setupProducts();

        // Setup Search filtering
        if (etSearch != null) {
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    filterProducts(s.toString());
                }

                @Override
                public void afterTextChanged(Editable s) {}
            });
        }

        // Promotional Banner Order Now Button
        if (btnOrderBanner != null) {
            btnOrderBanner.setOnClickListener(v ->
                    Toast.makeText(HomeActivity.this, "Special 70% OFF Offer Applied!", Toast.LENGTH_SHORT).show()
            );
        }

        // Restore tab selection state if saved
        if (savedInstanceState != null) {
            selectedTabId = savedInstanceState.getInt(KEY_SELECTED_TAB, R.id.nav_home);
        }

        // Setup Bottom Navigation View
        if (bottomNavigationView != null) {
            bottomNavigationView.setSelectedItemId(selectedTabId);

            bottomNavigationView.setOnItemSelectedListener(item -> {
                selectedTabId = item.getItemId();
                if (selectedTabId == R.id.nav_shop) {
                    Intent intent = new Intent(HomeActivity.this, ShopActivity.class);
                    startActivity(intent);
                    finish();
                    return true;
                } else if (selectedTabId == R.id.nav_home) {
                    return true;
                } else if (selectedTabId == R.id.nav_brew) {
                    Intent intent = new Intent(HomeActivity.this, BrewGuideActivity.class);
                    startActivity(intent);
                    finish();
                    return true;
                } else if (selectedTabId == R.id.nav_favorites) {
                    Intent intent = new Intent(HomeActivity.this, FavoritesActivity.class);
                    startActivity(intent);
                    finish();
                    return true;
                } else if (selectedTabId == R.id.nav_profile) {
                    Toast.makeText(this, "Profile tab selected", Toast.LENGTH_SHORT).show();
                    return true;
                }
                return false;
            });
        }
    }

    private void setupCategories() {
        if (rvCategories == null) return;

        List<String> categories = new ArrayList<>();
        categories.add("All");
        categories.add("Hot Coffee");
        categories.add("Cold Coffee");
        categories.add("Milk Coffee");
        categories.add("Coffee Beans");

        CategoryAdapter categoryAdapter = new CategoryAdapter(categories, category -> {
            Toast.makeText(HomeActivity.this, "Selected category: " + category, Toast.LENGTH_SHORT).show();
            filterByCategory(category);
        });

        rvCategories.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        rvCategories.setAdapter(categoryAdapter);
    }

    private void setupProducts() {
        if (rvProducts == null) return;

        productList = new ArrayList<>();
        productList.add(new Product("Cappuccino", "Hot Coffee", "$4.00", R.drawable.onboarding_1, true));
        productList.add(new Product("Americano", "Hot Coffee", "$3.50", R.drawable.onboarding_2, false));
        productList.add(new Product("Caffe Latte", "Milk Coffee", "$4.50", R.drawable.onboarding_3, true));
        productList.add(new Product("Mocha", "Hot Coffee", "$4.75", R.drawable.logo_casaroast, false));
        productList.add(new Product("Cold Brew", "Cold Coffee", "$4.25", R.drawable.onboarding_1, false));
        productList.add(new Product("Espresso Beans", "Coffee Beans", "$16.00", R.drawable.onboarding_2, true));

        productAdapter = new ProductAdapter(productList);
        rvProducts.setLayoutManager(new GridLayoutManager(this, 2));
        rvProducts.setAdapter(productAdapter);
    }

    private void filterProducts(String query) {
        List<Product> filteredList = new ArrayList<>();
        for (Product p : productList) {
            if (p.getName().toLowerCase().contains(query.toLowerCase()) ||
                    p.getSubtitle().toLowerCase().contains(query.toLowerCase())) {
                filteredList.add(p);
            }
        }
        rvProducts.setAdapter(new ProductAdapter(filteredList));
    }

    private void filterByCategory(String category) {
        if (category.equals("All")) {
            rvProducts.setAdapter(new ProductAdapter(productList));
            return;
        }
        List<Product> filteredList = new ArrayList<>();
        for (Product p : productList) {
            if (p.getSubtitle().equalsIgnoreCase(category)) {
                filteredList.add(p);
            }
        }
        rvProducts.setAdapter(new ProductAdapter(filteredList));
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_SELECTED_TAB, selectedTabId);
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }
}