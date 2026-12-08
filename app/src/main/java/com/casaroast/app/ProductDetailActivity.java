package com.casaroast.app;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

public class ProductDetailActivity extends AppCompatActivity {

    private CoffeeProduct product;
    private FavoriteManager favoriteManager;
    private ImageView btnBack, btnFavoriteDetail, imgProductDetail;
    private TextView txtProductName, txtProductPrice, txtProductOrigin;
    private TextView txtAltitude, txtProcess, txtRatingDetail, txtTastingNotes;
    private TextView chipWhole, chipEspresso, chipMoka, chipPour, chipFrench, chipAero;
    private TextView chip250g, chip500g, chip1kg;
    private TextView btnMinus, btnPlus, txtQuantity;
    private Button btnAddToCart;

    private String selectedGrind = "Whole Bean";
    private String selectedWeight = "250g";
    private int quantity = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_product_detail);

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

        View root = findViewById(R.id.detailRoot);
        if (root != null) {
            ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
                Insets systemBars = insets.getInsets(
                        WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout()
                );
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        product = (CoffeeProduct) getIntent().getSerializableExtra("product");
        if (product == null) {
            product = ProductCatalog.getInstance().findById("yirgacheffe_kochere");
        }
        if (product == null) {
            product = ProductCatalog.getInstance().getProducts().get(0);
        }

        favoriteManager = FavoriteManager.getInstance(this);

        initViews();
        populateData();
        setupSelectors();
        updateFavoriteIcon();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        btnFavoriteDetail = findViewById(R.id.btnFavoriteDetail);
        imgProductDetail = findViewById(R.id.imgProductDetail);
        txtProductName = findViewById(R.id.txtProductName);
        txtProductPrice = findViewById(R.id.txtProductPrice);
        txtProductOrigin = findViewById(R.id.txtProductOrigin);
        txtAltitude = findViewById(R.id.txtAltitude);
        txtProcess = findViewById(R.id.txtProcess);
        txtRatingDetail = findViewById(R.id.txtRatingDetail);
        txtTastingNotes = findViewById(R.id.txtTastingNotes);

        chipWhole = findViewById(R.id.chipWhole);
        chipEspresso = findViewById(R.id.chipEspresso);
        chipMoka = findViewById(R.id.chipMoka);
        chipPour = findViewById(R.id.chipPour);
        chipFrench = findViewById(R.id.chipFrench);
        chipAero = findViewById(R.id.chipAero);

        chip250g = findViewById(R.id.chip250g);
        chip500g = findViewById(R.id.chip500g);
        chip1kg = findViewById(R.id.chip1kg);

        btnMinus = findViewById(R.id.btnMinus);
        btnPlus = findViewById(R.id.btnPlus);
        txtQuantity = findViewById(R.id.txtQuantity);
        btnAddToCart = findViewById(R.id.btnAddToCart);

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        if (btnFavoriteDetail != null) {
            btnFavoriteDetail.setOnClickListener(v -> {
                if (product == null) return;
                boolean nowFavorite = favoriteManager.toggleProductFavorite(product.getId());
                updateFavoriteIcon();
                Toast.makeText(this,
                        nowFavorite ? "Saved to favorites" : "Removed from favorites",
                        Toast.LENGTH_SHORT).show();
            });
        }
    }

    private void updateFavoriteIcon() {
        if (btnFavoriteDetail == null || product == null) return;
        boolean isFavorite = favoriteManager != null
                && favoriteManager.isProductFavorite(product.getId());
        btnFavoriteDetail.setImageResource(isFavorite
                ? R.drawable.ic_heart
                : R.drawable.ic_heart_outline);
        btnFavoriteDetail.setContentDescription(isFavorite
                ? "Remove from favorites"
                : "Add to favorites");
    }

    private void populateData() {
        txtProductName.setText(product.getName());
        txtProductPrice.setText(product.getPrice());
        txtProductOrigin.setText(product.getOrigin() + " • " + product.getRoastLevel() + " Roast");
        txtAltitude.setText(product.getAltitude());
        txtProcess.setText(product.getProcessingMethod());
        txtRatingDetail.setText("★ " + product.getRating() + " (" + product.getReviewCount() + ")");
        txtTastingNotes.setText(product.getTastingNotes());
        imgProductDetail.setImageResource(product.getImageResId());
    }

    private void setupSelectors() {
        TextView[] grindChips = {chipWhole, chipEspresso, chipMoka, chipPour, chipFrench, chipAero};
        for (TextView chip : grindChips) {
            chip.setOnClickListener(v -> {
                for (TextView c : grindChips) {
                    c.setBackgroundResource(R.drawable.bg_chip_unselected);
                    c.setTextColor(0xFF231815);
                }
                chip.setBackgroundResource(R.drawable.bg_chip_selected);
                chip.setTextColor(0xFFFFFFFF);
                selectedGrind = chip.getText().toString();
            });
        }
        chipWhole.setBackgroundResource(R.drawable.bg_chip_selected);
        chipWhole.setTextColor(0xFFFFFFFF);

        TextView[] weightChips = {chip250g, chip500g, chip1kg};
        for (TextView chip : weightChips) {
            chip.setOnClickListener(v -> {
                for (TextView c : weightChips) {
                    c.setBackgroundResource(R.drawable.bg_chip_unselected);
                    c.setTextColor(0xFF231815);
                }
                chip.setBackgroundResource(R.drawable.bg_chip_selected);
                chip.setTextColor(0xFFFFFFFF);
                selectedWeight = chip.getText().toString();
            });
        }
        chip250g.setBackgroundResource(R.drawable.bg_chip_selected);
        chip250g.setTextColor(0xFFFFFFFF);

        btnMinus.setOnClickListener(v -> {
            if (quantity > 1) {
                quantity--;
                txtQuantity.setText(String.valueOf(quantity));
            }
        });

        btnPlus.setOnClickListener(v -> {
            quantity++;
            txtQuantity.setText(String.valueOf(quantity));
        });

        btnAddToCart.setOnClickListener(v -> {
            CartManager.getInstance().addItem(product, selectedGrind, selectedWeight, quantity);
            Toast.makeText(this, "Added " + quantity + "x " + product.getName() + " to cart!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateFavoriteIcon();
    }
}