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

public class CheckoutActivity extends AppCompatActivity {

    private ImageView btnBack;
    private LinearLayout cardDelivery, cardPickup;
    private TextView txtLocationTitle, txtLocationName, txtLocationDetails, btnEditLocation;
    private RecyclerView rvCheckoutItems;
    private TextView txtCheckoutSubtotal, txtCheckoutDeliveryFee, txtCheckoutTotal;
    private Button btnContinuePayment;

    private boolean isDelivery = true;
    private double deliveryFee = 2.00;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_checkout);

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

        View root = findViewById(R.id.checkoutRoot);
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
        setupOrderList();
        updateTotals();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        cardDelivery = findViewById(R.id.cardDelivery);
        cardPickup = findViewById(R.id.cardPickup);
        txtLocationTitle = findViewById(R.id.txtLocationTitle);
        txtLocationName = findViewById(R.id.txtLocationName);
        txtLocationDetails = findViewById(R.id.txtLocationDetails);
        btnEditLocation = findViewById(R.id.btnEditLocation);
        rvCheckoutItems = findViewById(R.id.rvCheckoutItems);
        txtCheckoutSubtotal = findViewById(R.id.txtCheckoutSubtotal);
        txtCheckoutDeliveryFee = findViewById(R.id.txtCheckoutDeliveryFee);
        txtCheckoutTotal = findViewById(R.id.txtCheckoutTotal);
        btnContinuePayment = findViewById(R.id.btnContinuePayment);

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // Delivery Mode Selector
        cardDelivery.setOnClickListener(v -> {
            isDelivery = true;
            cardDelivery.setBackgroundResource(R.drawable.bg_chip_selected);
            ((TextView) cardDelivery.getChildAt(1)).setTextColor(Color.WHITE);

            cardPickup.setBackgroundResource(R.drawable.bg_chip_unselected);
            ((TextView) cardPickup.getChildAt(1)).setTextColor(Color.parseColor("#231815"));

            txtLocationTitle.setText("Delivery Address");
            txtLocationName.setText("Sor Visal • 0973921153");
            txtLocationDetails.setText("No. 56, Street 294, Sangkat ToeKLa, Khan Sen Sok, Phnom Penh.");
            btnEditLocation.setText("Select address >");

            deliveryFee = 2.00;
            updateTotals();
        });

        // Store Pickup Mode Selector
        cardPickup.setOnClickListener(v -> {
            isDelivery = false;
            cardPickup.setBackgroundResource(R.drawable.bg_chip_selected);
            ((TextView) cardPickup.getChildAt(1)).setTextColor(Color.WHITE);

            cardDelivery.setBackgroundResource(R.drawable.bg_chip_unselected);
            ((TextView) cardDelivery.getChildAt(1)).setTextColor(Color.parseColor("#231815"));

            txtLocationTitle.setText("Pickup Location");
            txtLocationName.setText("Casa Roast Coffee (Main Branch)");
            txtLocationDetails.setText("No. 56, Street 294, Khan Sen Sok, Phnom Penh.");
            btnEditLocation.setText("View map >");

            deliveryFee = 0.00;
            updateTotals();
        });

        btnEditLocation.setOnClickListener(v -> {
            if (isDelivery) {
                Toast.makeText(this, "Address selection dialog opened.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Store map opened.", Toast.LENGTH_SHORT).show();
            }
        });

        if (btnContinuePayment != null) {
            btnContinuePayment.setOnClickListener(v -> {
                if (CartManager.getInstance().getCartItems().isEmpty()) {
                    Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show();
                } else {
                    double subtotal = CartManager.getInstance().getSubtotal();
                    double total = subtotal + deliveryFee;

                    Intent intent = new Intent(CheckoutActivity.this, PaymentActivity.class);
                    intent.putExtra("total", total);
                    intent.putExtra("deliveryMethod", isDelivery ? "Delivery" : "Store Pickup");
                    intent.putExtra("addressOrPickup", txtLocationDetails.getText().toString());
                    startActivity(intent);
                }
            });
        }
    }

    private void setupOrderList() {
        List<CartManager.CartItem> items = CartManager.getInstance().getCartItems();
        CheckoutOrderAdapter adapter = new CheckoutOrderAdapter(items);
        rvCheckoutItems.setLayoutManager(new LinearLayoutManager(this));
        rvCheckoutItems.setAdapter(adapter);
    }

    private void updateTotals() {
        double subtotal = CartManager.getInstance().getSubtotal();
        txtCheckoutSubtotal.setText(String.format(Locale.getDefault(), "$%.2f", subtotal));
        txtCheckoutDeliveryFee.setText(String.format(Locale.getDefault(), "$%.2f", deliveryFee));

        double total = subtotal + deliveryFee;
        txtCheckoutTotal.setText(String.format(Locale.getDefault(), "$%.2f", total));
    }
}