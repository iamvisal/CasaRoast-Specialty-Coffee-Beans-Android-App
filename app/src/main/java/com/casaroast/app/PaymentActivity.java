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

public class PaymentActivity extends AppCompatActivity {

    private ImageView btnBack;
    private LinearLayout cardAba, cardCod;
    private LinearLayout layoutAbaPanel, layoutCodPanel;
    private TextView txtOrderId, txtAmountToPay;
    private Button btnConfirmPayment;

    private String selectedPaymentMethod = "ABA PayWay";
    private double totalAmount = 14.50;
    private String deliveryMethod = "Delivery";
    private String addressOrPickup = "No. 56, Street 294, Phnom Penh.";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_payment);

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

        View root = findViewById(R.id.paymentRoot);
        if (root != null) {
            ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
                Insets systemBars = insets.getInsets(
                        WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout()
                );
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        totalAmount = getIntent().getDoubleExtra("total", 14.50);
        deliveryMethod = getIntent().getStringExtra("deliveryMethod");
        if (deliveryMethod == null) deliveryMethod = "Delivery";
        addressOrPickup = getIntent().getStringExtra("addressOrPickup");
        if (addressOrPickup == null) addressOrPickup = "No. 56, Street 294, Phnom Penh.";

        initViews();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        cardAba = findViewById(R.id.cardAba);
        cardCod = findViewById(R.id.cardCod);
        layoutAbaPanel = findViewById(R.id.layoutAbaPanel);
        layoutCodPanel = findViewById(R.id.layoutCodPanel);
        txtOrderId = findViewById(R.id.txtOrderId);
        txtAmountToPay = findViewById(R.id.txtAmountToPay);
        btnConfirmPayment = findViewById(R.id.btnConfirmPayment);

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        txtAmountToPay.setText(String.format(java.util.Locale.getDefault(), "$%.2f", totalAmount));
        txtOrderId.setText("Order ID: OD-2040");

        // ABA PayWay Selection
        cardAba.setOnClickListener(v -> {
            selectedPaymentMethod = "ABA PayWay";
            cardAba.setBackgroundResource(R.drawable.bg_chip_selected);
            ((TextView) cardAba.getChildAt(0)).setTextColor(Color.WHITE);

            cardCod.setBackgroundResource(R.drawable.bg_chip_unselected);
            ((TextView) cardCod.getChildAt(0)).setTextColor(Color.parseColor("#231815"));

            layoutAbaPanel.setVisibility(View.VISIBLE);
            layoutCodPanel.setVisibility(View.GONE);
        });

        // COD Selection
        cardCod.setOnClickListener(v -> {
            selectedPaymentMethod = "Cash on Delivery (COD)";
            cardCod.setBackgroundResource(R.drawable.bg_chip_selected);
            ((TextView) cardCod.getChildAt(0)).setTextColor(Color.WHITE);

            cardAba.setBackgroundResource(R.drawable.bg_chip_unselected);
            ((TextView) cardAba.getChildAt(0)).setTextColor(Color.parseColor("#231815"));

            layoutCodPanel.setVisibility(View.VISIBLE);
            layoutAbaPanel.setVisibility(View.GONE);
        });

        if (btnConfirmPayment != null) {
            btnConfirmPayment.setOnClickListener(v -> {
                OrderManager.getInstance().createOrder(
                        CartManager.getInstance().getCartItems(),
                        selectedPaymentMethod,
                        deliveryMethod,
                        addressOrPickup,
                        totalAmount - 2.00,
                        deliveryMethod.equals("Delivery") ? 2.00 : 0.00
                );

                Toast.makeText(this, "Order placed successfully via " + selectedPaymentMethod + "!", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(PaymentActivity.this, OrderConfirmationActivity.class);
                startActivity(intent);
                finish();
            });
        }
    }
}