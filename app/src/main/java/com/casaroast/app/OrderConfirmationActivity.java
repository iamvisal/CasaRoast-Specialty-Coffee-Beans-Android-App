package com.casaroast.app;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import java.util.Locale;

public class OrderConfirmationActivity extends AppCompatActivity {

    private TextView txtConfirmationMessage, txtDetailOrderId, txtDetailPayment, txtDetailDelivery, txtDetailTotal;
    private Button btnBackToHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_order_confirmation);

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

        View root = findViewById(R.id.confirmationRoot);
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
        loadOrderData();
    }

    private void initViews() {
        txtConfirmationMessage = findViewById(R.id.txtConfirmationMessage);
        txtDetailOrderId = findViewById(R.id.txtDetailOrderId);
        txtDetailPayment = findViewById(R.id.txtDetailPayment);
        txtDetailDelivery = findViewById(R.id.txtDetailDelivery);
        txtDetailTotal = findViewById(R.id.txtDetailTotal);
        btnBackToHome = findViewById(R.id.btnBackToHome);

        if (btnBackToHome != null) {
            btnBackToHome.setOnClickListener(v -> {
                CartManager.getInstance().getCartItems().clear();
                Intent intent = new Intent(OrderConfirmationActivity.this, HomeActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            });
        }
    }

    private void loadOrderData() {
        Order order = OrderManager.getInstance().getCurrentOrder();
        if (order != null) {
            txtDetailOrderId.setText(order.getOrderId());
            txtDetailPayment.setText(order.getPaymentMethod());
            txtDetailDelivery.setText(order.getDeliveryMethod());
            txtDetailTotal.setText(String.format(Locale.getDefault(), "$%.2f", order.getTotal()));

            if (order.getPaymentMethod().contains("ABA")) {
                txtConfirmationMessage.setText("Your order " + order.getOrderId() + " has been confirmed.\nYour payment has been successfully confirmed.");
            } else if (order.getDeliveryMethod().contains("Pickup")) {
                txtConfirmationMessage.setText("Your order " + order.getOrderId() + " has been confirmed.\nPlease visit the selected store for pickup.");
            } else {
                txtConfirmationMessage.setText("Your order " + order.getOrderId() + " has been confirmed.\nPlease prepare cash payment upon delivery.");
            }
        }
    }
}