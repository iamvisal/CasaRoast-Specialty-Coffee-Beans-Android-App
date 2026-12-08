package com.casaroast.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Locale;

public class CheckoutOrderAdapter extends RecyclerView.Adapter<CheckoutOrderAdapter.CheckoutViewHolder> {

    private final List<CartManager.CartItem> cartItemList;

    public CheckoutOrderAdapter(List<CartManager.CartItem> cartItemList) {
        this.cartItemList = cartItemList;
    }

    @NonNull
    @Override
    public CheckoutViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_checkout_order, parent, false);
        return new CheckoutViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CheckoutViewHolder holder, int position) {
        CartManager.CartItem item = cartItemList.get(position);
        CoffeeProduct p = item.getProduct();

        holder.txtCheckoutItemName.setText(p.getName());
        holder.txtCheckoutItemVariant.setText(item.getGrind() + " • " + item.getWeight());
        holder.txtCheckoutItemQty.setText("Qty: " + item.getQuantity());
        holder.txtCheckoutItemPrice.setText(String.format(Locale.getDefault(), "$%.2f", item.getTotalPrice()));
        holder.imgCheckoutItem.setImageResource(p.getImageResId());
    }

    @Override
    public int getItemCount() {
        return cartItemList.size();
    }

    static class CheckoutViewHolder extends RecyclerView.ViewHolder {
        TextView txtCheckoutItemName, txtCheckoutItemVariant, txtCheckoutItemQty, txtCheckoutItemPrice;
        ImageView imgCheckoutItem;

        public CheckoutViewHolder(@NonNull View itemView) {
            super(itemView);
            txtCheckoutItemName = itemView.findViewById(R.id.txtCheckoutItemName);
            txtCheckoutItemVariant = itemView.findViewById(R.id.txtCheckoutItemVariant);
            txtCheckoutItemQty = itemView.findViewById(R.id.txtCheckoutItemQty);
            txtCheckoutItemPrice = itemView.findViewById(R.id.txtCheckoutItemPrice);
            imgCheckoutItem = itemView.findViewById(R.id.imgCheckoutItem);
        }
    }
}