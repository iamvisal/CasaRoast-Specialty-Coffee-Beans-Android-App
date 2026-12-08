package com.casaroast.app;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class ShopActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;
    private EditText etSearch;
    private RecyclerView rvShopCategories;
    private RecyclerView rvShopProducts;
    private FrameLayout btnCartContainer;

    private List<CoffeeProduct> productList;
    private ShopProductAdapter shopProductAdapter;
    private FavoriteManager favoriteManager;
    private String currentCategory = "All";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_shop);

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

        View root = findViewById(R.id.shopRoot);
        View topBar = findViewById(R.id.topBar);
        bottomNavigationView = findViewById(R.id.bottomNavigationView);
        etSearch = findViewById(R.id.etSearch);
        rvShopCategories = findViewById(R.id.rvShopCategories);
        rvShopProducts = findViewById(R.id.rvShopProducts);
        btnCartContainer = findViewById(R.id.btnCartContainer);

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

        // Cart button click -> CartActivity
        if (btnCartContainer != null) {
            btnCartContainer.setOnClickListener(v -> {
                Intent intent = new Intent(ShopActivity.this, CartActivity.class);
                startActivity(intent);
            });
        }

        favoriteManager = FavoriteManager.getInstance(this);
        setupSampleProducts();
        setupCategories();
        setupProductsList(productList);

        if (etSearch != null) {
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    filterAndSearch(s.toString(), currentCategory);
                }

                @Override
                public void afterTextChanged(Editable s) {}
            });
        }

        // Setup Bottom Navigation
        if (bottomNavigationView != null) {
            bottomNavigationView.setSelectedItemId(R.id.nav_shop);
            bottomNavigationView.setOnItemSelectedListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    Intent intent = new Intent(ShopActivity.this, HomeActivity.class);
                    startActivity(intent);
                    finish();
                    return true;
                } else if (itemId == R.id.nav_shop) {
                    return true;
                } else if (itemId == R.id.nav_brew) {
                    Intent intent = new Intent(ShopActivity.this, BrewGuideActivity.class);
                    startActivity(intent);
                    finish();
                    return true;
                } else if (itemId == R.id.nav_favorites) {
                    Intent intent = new Intent(ShopActivity.this, FavoritesActivity.class);
                    startActivity(intent);
                    finish();
                    return true;
                } else if (itemId == R.id.nav_profile) {
                    return true;
                }
                return false;
            });
        }
    }

    private void setupSampleProducts() {
        productList = new ArrayList<>(ProductCatalog.getInstance().getProducts());
    }

    private void setupCategories() {
        if (rvShopCategories == null) return;

        List<String> categories = new ArrayList<>();
        categories.add("All");
        categories.add("Light Roast");
        categories.add("Medium Roast");
        categories.add("Dark Roast");
        categories.add("Coffee Beans");

        CategoryAdapter categoryAdapter = new CategoryAdapter(categories, category -> {
            currentCategory = category;
            String query = etSearch != null ? etSearch.getText().toString() : "";
            filterAndSearch(query, currentCategory);
        });

        rvShopCategories.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        rvShopCategories.setAdapter(categoryAdapter);
    }

    private void setupProductsList(List<CoffeeProduct> list) {
        if (rvShopProducts == null) return;
        shopProductAdapter = new ShopProductAdapter(list, favoriteManager, product -> {
            Intent intent = new Intent(ShopActivity.this, ProductDetailActivity.class);
            intent.putExtra("product", product);
            startActivity(intent);
        });
        rvShopProducts.setLayoutManager(new LinearLayoutManager(this));
        rvShopProducts.setAdapter(shopProductAdapter);
    }

    private void filterAndSearch(String query, String category) {
        List<CoffeeProduct> filtered = new ArrayList<>();
        for (CoffeeProduct p : productList) {
            boolean matchesQuery = p.getName().toLowerCase().contains(query.toLowerCase()) ||
                    p.getOrigin().toLowerCase().contains(query.toLowerCase());

            boolean matchesCategory = true;
            if (!category.equals("All")) {
                if (category.contains("Roast")) {
                    matchesCategory = p.getRoastLevel().equalsIgnoreCase(category.replace(" Roast", ""));
                } else if (category.equals("Coffee Beans")) {
                    matchesCategory = true;
                }
            }

            if (matchesQuery && matchesCategory) {
                filtered.add(p);
            }
        }
        setupProductsList(filtered);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (shopProductAdapter != null) {
            shopProductAdapter.notifyDataSetChanged();
        }
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }
}