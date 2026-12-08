package com.casaroast.app;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Locale;

public class CartActivity extends AppCompatActivity {

    private ImageView btnBack;
    private RecyclerView rvCartItems;
    private LinearLayout layoutEmptyCart;
    private Button btnExploreCoffee;
    private TextView txtSubtotal, txtDiscount, txtTotal;
    private EditText etPromoCode;
    private Button btnApplyPromo, btnContinuePayment;
    private LinearLayout layoutDiscount;

    private CartAdapter cartAdapter;
    private boolean isDiscountApplied = false;
    private double discountRate = 0.10; // 10% for CASAROAST10

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_cart);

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

        View root = findViewById(R.id.cartRoot);
        if (root != null) {
            ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
                Insets systemBars = insets.getInsets(
                        WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout()
                );
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        initViews();
        setupCartList();
        updateTotals();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        rvCartItems = findViewById(R.id.rvCartItems);
        layoutEmptyCart = findViewById(R.id.layoutEmptyCart);
        btnExploreCoffee = findViewById(R.id.btnExploreCoffee);
        txtSubtotal = findViewById(R.id.txtSubtotal);
        txtDiscount = findViewById(R.id.txtDiscount);
        txtTotal = findViewById(R.id.txtTotal);
        etPromoCode = findViewById(R.id.etPromoCode);
        btnApplyPromo = findViewById(R.id.btnApplyPromo);
        btnContinuePayment = findViewById(R.id.btnContinuePayment);
        layoutDiscount = findViewById(R.id.layoutDiscount);

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        if (btnExploreCoffee != null) {
            btnExploreCoffee.setOnClickListener(v -> {
                Intent intent = new Intent(CartActivity.this, ShopActivity.class);
                startActivity(intent);
                finish();
            });
        }

        if (btnApplyPromo != null) {
            btnApplyPromo.setOnClickListener(v -> {
                String code = etPromoCode != null ? etPromoCode.getText().toString().trim() : "";
                if (code.equalsIgnoreCase("CASAROAST10")) {
                    isDiscountApplied = true;
                    discountRate = 0.10;
                    layoutDiscount.setVisibility(View.VISIBLE);
                    Toast.makeText(this, "Promo code CASAROAST10 applied (10% OFF)!", Toast.LENGTH_SHORT).show();
                    updateTotals();
                } else if (code.equalsIgnoreCase("CASA70")) {
                    isDiscountApplied = true;
                    discountRate = 0.70;
                    layoutDiscount.setVisibility(View.VISIBLE);
                    Toast.makeText(this, "Promo code CASA70 applied (70% OFF)!", Toast.LENGTH_SHORT).show();
                    updateTotals();
                } else {
                    Toast.makeText(this, "Invalid promo code (Try CASAROAST10)", Toast.LENGTH_SHORT).show();
                }
            });
        }

        if (btnContinuePayment != null) {
            btnContinuePayment.setOnClickListener(v -> {
                if (CartManager.getInstance().getCartItems().isEmpty()) {
                    Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show();
                } else {
                    Intent intent = new Intent(CartActivity.this, CheckoutActivity.class);
                    startActivity(intent);
                }
            });
        }
    }

    private void setupCartList() {
        List<CartManager.CartItem> items = CartManager.getInstance().getCartItems();
        updateCartVisibility(items);

        cartAdapter = new CartAdapter(items, this::updateTotals);
        rvCartItems.setLayoutManager(new LinearLayoutManager(this));
        rvCartItems.setAdapter(cartAdapter);
    }

    private void updateCartVisibility(List<CartManager.CartItem> items) {
        if (items.isEmpty()) {
            layoutEmptyCart.setVisibility(View.VISIBLE);
            rvCartItems.setVisibility(View.GONE);
            if (btnContinuePayment != null) {
                btnContinuePayment.setEnabled(false);
                btnContinuePayment.setAlpha(0.5f);
            }
        } else {
            layoutEmptyCart.setVisibility(View.GONE);
            rvCartItems.setVisibility(View.VISIBLE);
            if (btnContinuePayment != null) {
                btnContinuePayment.setEnabled(true);
                btnContinuePayment.setAlpha(1.0f);
            }
        }
    }

    private void updateTotals() {
        List<CartManager.CartItem> items = CartManager.getInstance().getCartItems();
        updateCartVisibility(items);

        double subtotal = CartManager.getInstance().getSubtotal();
        txtSubtotal.setText(String.format(Locale.getDefault(), "$%.2f", subtotal));

        double total = subtotal;
        if (isDiscountApplied) {
            double discount = subtotal * discountRate;
            txtDiscount.setText(String.format(Locale.getDefault(), "-$%.2f", discount));
            total = subtotal - discount;
        }

        txtTotal.setText(String.format(Locale.getDefault(), "$%.2f", total));
    }
}