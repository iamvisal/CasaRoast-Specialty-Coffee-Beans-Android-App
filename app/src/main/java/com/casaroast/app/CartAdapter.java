package com.casaroast.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    private final List<CartManager.CartItem> cartItemList;
    private final OnCartActionListener listener;

    public interface OnCartActionListener {
        void onQuantityChanged();
    }

    public CartAdapter(List<CartManager.CartItem> cartItemList, OnCartActionListener listener) {
        this.cartItemList = cartItemList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cart, parent, false);
        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        CartManager.CartItem item = cartItemList.get(position);
        CoffeeProduct p = item.getProduct();

        holder.txtCartItemName.setText(p.getName());
        holder.txtCartItemVariant.setText(item.getGrind() + " • " + item.getWeight());
        holder.txtCartItemPrice.setText(String.format("$%.2f", item.getTotalPrice()));
        holder.txtCartQuantity.setText(String.valueOf(item.getQuantity()));
        holder.imgCartItem.setImageResource(p.getImageResId());

        holder.btnCartPlus.setOnClickListener(v -> {
            CartManager.getInstance().updateQuantity(position, item.getQuantity() + 1);
            notifyItemChanged(position);
            if (listener != null) listener.onQuantityChanged();
        });

        holder.btnCartMinus.setOnClickListener(v -> {
            int newQty = item.getQuantity() - 1;
            if (newQty <= 0) {
                CartManager.getInstance().removeItem(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, cartItemList.size());
            } else {
                CartManager.getInstance().updateQuantity(position, newQty);
                notifyItemChanged(position);
            }
            if (listener != null) listener.onQuantityChanged();
        });

        holder.btnRemoveItem.setOnClickListener(v -> {
            CartManager.getInstance().removeItem(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, cartItemList.size());
            if (listener != null) listener.onQuantityChanged();
        });
    }

    @Override
    public int getItemCount() {
        return cartItemList.size();
    }

    static class CartViewHolder extends RecyclerView.ViewHolder {
        TextView txtCartItemName, txtCartItemVariant, txtCartItemPrice, txtCartQuantity, btnCartPlus, btnCartMinus;
        ImageView imgCartItem, btnRemoveItem;

        public CartViewHolder(@NonNull View itemView) {
            super(itemView);
            txtCartItemName = itemView.findViewById(R.id.txtCartItemName);
            txtCartItemVariant = itemView.findViewById(R.id.txtCartItemVariant);
            txtCartItemPrice = itemView.findViewById(R.id.txtCartItemPrice);
            txtCartQuantity = itemView.findViewById(R.id.txtCartQuantity);
            btnCartPlus = itemView.findViewById(R.id.btnCartPlus);
            btnCartMinus = itemView.findViewById(R.id.btnCartMinus);
            imgCartItem = itemView.findViewById(R.id.imgCartItem);
            btnRemoveItem = itemView.findViewById(R.id.btnRemoveItem);
        }
    }
}