package com.casaroast.app;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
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

import java.util.List;

public class FavoritesActivity extends AppCompatActivity {

    private static final String STATE_SHOW_PRODUCTS = "show_products";

    private FavoriteManager favoriteManager;
    private BrewFavoriteManager brewFavoriteManager;
    private ProductCatalog productCatalog;
    private BrewCatalog brewCatalog;

    private RecyclerView rvFavoriteProducts;
    private RecyclerView rvFavoriteBrewGuides;
    private LinearLayout tabCoffee;
    private LinearLayout tabBrew;
    private TextView txtTabCoffeeLabel;
    private TextView txtTabCoffeeCount;
    private TextView txtTabBrewLabel;
    private TextView txtTabBrewCount;
    private TextView txtSavedCount;
    private TextView txtClearAll;
    private LinearLayout emptyState;
    private ImageView imgEmptyIcon;
    private TextView txtEmptyTitle;
    private TextView txtEmptyDesc;
    private Button btnEmptyAction;
    private BottomNavigationView bottomNavigationView;

    private FavoriteProductAdapter productAdapter;
    private FavoriteBrewGuideAdapter brewGuideAdapter;

    private boolean showProducts = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_favorites);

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

        View root = findViewById(R.id.favoritesRoot);
        View topBar = findViewById(R.id.topBar);
        bottomNavigationView = findViewById(R.id.bottomNavigationView);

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

        if (savedInstanceState != null) {
            showProducts = savedInstanceState.getBoolean(STATE_SHOW_PRODUCTS, true);
        }

        favoriteManager = FavoriteManager.getInstance(this);
        brewFavoriteManager = new BrewFavoriteManager(this);
        productCatalog = ProductCatalog.getInstance();
        brewCatalog = BrewCatalog.getInstance();

        initViews();
        setupRecyclerViews();
        setupTabs();
        setupEmptyAction();
        setupClearAll();
        setupBottomNavigation();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshFavorites();
    }

    private void initViews() {
        rvFavoriteProducts = findViewById(R.id.rvFavoriteProducts);
        rvFavoriteBrewGuides = findViewById(R.id.rvFavoriteBrewGuides);
        tabCoffee = findViewById(R.id.tabCoffee);
        tabBrew = findViewById(R.id.tabBrew);
        txtTabCoffeeLabel = findViewById(R.id.txtTabCoffeeLabel);
        txtTabCoffeeCount = findViewById(R.id.txtTabCoffeeCount);
        txtTabBrewLabel = findViewById(R.id.txtTabBrewLabel);
        txtTabBrewCount = findViewById(R.id.txtTabBrewCount);
        txtSavedCount = findViewById(R.id.txtSavedCount);
        txtClearAll = findViewById(R.id.txtClearAll);
        emptyState = findViewById(R.id.emptyState);
        imgEmptyIcon = findViewById(R.id.imgEmptyIcon);
        txtEmptyTitle = findViewById(R.id.txtEmptyTitle);
        txtEmptyDesc = findViewById(R.id.txtEmptyDesc);
        btnEmptyAction = findViewById(R.id.btnEmptyAction);
    }

    private void setupRecyclerViews() {
        productAdapter = new FavoriteProductAdapter(favoriteManager,
                new FavoriteProductAdapter.OnProductActionListener() {
                    @Override
                    public void onViewDetails(CoffeeProduct product) {
                        Intent intent = new Intent(FavoritesActivity.this, ProductDetailActivity.class);
                        intent.putExtra("product", product);
                        startActivity(intent);
                    }

                    @Override
                    public void onAddToCart(CoffeeProduct product) {
                        CartManager.getInstance().addItem(product, "Whole Bean", "250g", 1);
                        Toast.makeText(FavoritesActivity.this,
                                product.getName() + " added to cart",
                                Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onToggleFavorite(CoffeeProduct product) {
                        boolean nowFavorite = favoriteManager.toggleProductFavorite(product.getId());
                        refreshFavorites();
                        Toast.makeText(FavoritesActivity.this,
                                nowFavorite ? "Saved to favorites" : "Removed from favorites",
                                Toast.LENGTH_SHORT).show();
                    }
                });

        brewGuideAdapter = new FavoriteBrewGuideAdapter(brewFavoriteManager,
                new FavoriteBrewGuideAdapter.OnBrewGuideActionListener() {
                    @Override
                    public void onViewGuide(BrewMethod method) {
                        Intent intent = new Intent(FavoritesActivity.this, BrewGuideActivity.class);
                        intent.putExtra(BrewCatalog.EXTRA_BREW_METHOD_ID, method.getId());
                        startActivity(intent);
                    }

                    @Override
                    public void onToggleFavorite(BrewMethod method) {
                        boolean wasFavorite = brewFavoriteManager.isFavorite(method.getId());
                        brewFavoriteManager.setFavorite(method.getId(), !wasFavorite);
                        refreshFavorites();
                        Toast.makeText(FavoritesActivity.this,
                                wasFavorite ? "Removed from favorite guides" : "Saved to favorite guides",
                                Toast.LENGTH_SHORT).show();
                    }
                });

        int spanCount = calculateGridSpanCount();
        if (rvFavoriteProducts != null) {
            rvFavoriteProducts.setLayoutManager(new GridLayoutManager(this, spanCount));
            rvFavoriteProducts.setAdapter(productAdapter);
        }
        if (rvFavoriteBrewGuides != null) {
            rvFavoriteBrewGuides.setLayoutManager(new LinearLayoutManager(this));
            rvFavoriteBrewGuides.setAdapter(brewGuideAdapter);
        }
    }

    private int calculateGridSpanCount() {
        int widthDp = getResources().getConfiguration().screenWidthDp;
        if (widthDp >= 720) return 4;
        if (widthDp >= 600) return 3;
        return 2;
    }

    private void setupTabs() {
        if (tabCoffee != null) {
            tabCoffee.setOnClickListener(v -> {
                showProducts = true;
                updateCategoryUi();
            });
        }
        if (tabBrew != null) {
            tabBrew.setOnClickListener(v -> {
                showProducts = false;
                updateCategoryUi();
            });
        }
    }

    private void setupEmptyAction() {
        if (btnEmptyAction == null) return;
        btnEmptyAction.setOnClickListener(v -> {
            if (showProducts) {
                startActivity(new Intent(FavoritesActivity.this, ShopActivity.class));
            } else {
                startActivity(new Intent(FavoritesActivity.this, BrewGuideActivity.class));
            }
        });
    }

    private void setupClearAll() {
        if (txtClearAll == null) return;
        txtClearAll.setOnClickListener(v -> {
            if (favoriteManager.getFavoriteProductCount() == 0
                    && brewFavoriteManager.getFavoriteCount() == 0) {
                return;
            }
            new AlertDialog.Builder(this)
                    .setTitle("Clear all favorites?")
                    .setMessage("This removes every saved coffee product and brew guide.")
                    .setNegativeButton("Cancel", null)
                    .setPositiveButton("Clear all", (dialog, which) -> {
                        favoriteManager.clearAllProductFavorites();
                        brewFavoriteManager.clearAllFavorites();
                        refreshFavorites();
                        Toast.makeText(FavoritesActivity.this,
                                "All favorites cleared", Toast.LENGTH_SHORT).show();
                    })
                    .show();
        });
    }

    private void setupBottomNavigation() {
        if (bottomNavigationView == null) return;

        bottomNavigationView.setSelectedItemId(R.id.nav_favorites);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                startActivity(new Intent(FavoritesActivity.this, HomeActivity.class));
                finish();
                return true;
            } else if (itemId == R.id.nav_shop) {
                startActivity(new Intent(FavoritesActivity.this, ShopActivity.class));
                finish();
                return true;
            } else if (itemId == R.id.nav_brew) {
                startActivity(new Intent(FavoritesActivity.this, BrewGuideActivity.class));
                finish();
                return true;
            } else if (itemId == R.id.nav_favorites) {
                return true;
            } else if (itemId == R.id.nav_profile) {
                Toast.makeText(this, "Profile coming soon", Toast.LENGTH_SHORT).show();
                return false;
            }
            return false;
        });
    }

    private void refreshFavorites() {
        if (productAdapter == null || brewGuideAdapter == null) return;

        List<CoffeeProduct> favoriteProducts = productCatalog.getFavoriteProducts(favoriteManager);
        List<BrewMethod> favoriteMethods = brewCatalog.getFavoriteMethods(brewFavoriteManager);

        productAdapter.setProducts(favoriteProducts);
        brewGuideAdapter.setMethods(favoriteMethods);

        if (txtTabCoffeeCount != null) {
            txtTabCoffeeCount.setText(String.valueOf(favoriteProducts.size()));
        }
        if (txtTabBrewCount != null) {
            txtTabBrewCount.setText(String.valueOf(favoriteMethods.size()));
        }
        updateCategoryUi();
    }

    private void updateCategoryUi() {
        boolean productsSelected = showProducts;
        int productCount = productAdapter != null ? productAdapter.getItemCount() : 0;
        int brewCount = brewGuideAdapter != null ? brewGuideAdapter.getItemCount() : 0;
        int currentCount = productsSelected ? productCount : brewCount;
        int totalCount = productCount + brewCount;

        applyTabStyle(tabCoffee, txtTabCoffeeLabel, txtTabCoffeeCount, productsSelected);
        applyTabStyle(tabBrew, txtTabBrewLabel, txtTabBrewCount, !productsSelected);

        if (rvFavoriteProducts != null) {
            rvFavoriteProducts.setVisibility(productsSelected && currentCount > 0
                    ? View.VISIBLE : View.GONE);
        }
        if (rvFavoriteBrewGuides != null) {
            rvFavoriteBrewGuides.setVisibility(!productsSelected && currentCount > 0
                    ? View.VISIBLE : View.GONE);
        }
        if (emptyState != null) {
            emptyState.setVisibility(currentCount == 0 ? View.VISIBLE : View.GONE);
        }

        if (txtSavedCount != null) {
            String label = productsSelected
                    ? (currentCount == 1 ? "coffee product" : "coffee products")
                    : (currentCount == 1 ? "brew guide" : "brew guides");
            txtSavedCount.setText(currentCount + " saved " + label);
        }
        if (txtClearAll != null) {
            txtClearAll.setVisibility(totalCount > 0 ? View.VISIBLE : View.GONE);
        }

        if (currentCount == 0 && emptyState != null) {
            if (productsSelected) {
                imgEmptyIcon.setImageResource(R.drawable.ic_empty_coffee);
                txtEmptyTitle.setText("No Favorite Coffee Yet");
                txtEmptyDesc.setText("Save your favorite specialty coffee and find it here anytime.");
                btnEmptyAction.setText("Explore Coffee");
            } else {
                imgEmptyIcon.setImageResource(R.drawable.ic_empty_brew);
                txtEmptyTitle.setText("No Favorite Brew Guides");
                txtEmptyDesc.setText("Save your favorite brewing methods to access them quickly.");
                btnEmptyAction.setText("Explore Brew Guides");
            }
        }
    }

    private void applyTabStyle(LinearLayout tab, TextView label, TextView count, boolean selected) {
        if (tab != null) {
            tab.setBackgroundResource(selected
                    ? R.drawable.bg_segment_selected
                    : R.drawable.bg_segment_unselected);
        }
        if (label != null) {
            label.setTextColor(getColor(selected ? R.color.white : R.color.espresso_brown));
        }
        if (count != null) {
            count.setTextColor(getColor(selected ? R.color.espresso_brown : R.color.muted_brown));
            count.setBackgroundResource(selected
                    ? R.drawable.bg_count_selected
                    : R.drawable.bg_count_unselected);
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean(STATE_SHOW_PRODUCTS, showProducts);
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }
}
