package com.casaroast.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class FavoriteProductAdapter extends RecyclerView.Adapter<FavoriteProductAdapter.FavoriteProductViewHolder> {

    public interface OnProductActionListener {
        void onViewDetails(CoffeeProduct product);
        void onAddToCart(CoffeeProduct product);
        void onToggleFavorite(CoffeeProduct product);
    }

    private final List<CoffeeProduct> products = new ArrayList<>();
    private final FavoriteManager favoriteManager;
    private final OnProductActionListener listener;

    public FavoriteProductAdapter(FavoriteManager favoriteManager, OnProductActionListener listener) {
        this.favoriteManager = favoriteManager;
        this.listener = listener;
    }

    public void setProducts(List<CoffeeProduct> updatedProducts) {
        products.clear();
        if (updatedProducts != null) {
            products.addAll(updatedProducts);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public FavoriteProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_favorite_product, parent, false);
        return new FavoriteProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FavoriteProductViewHolder holder, int position) {
        CoffeeProduct product = products.get(position);

        holder.txtName.setText(product.getName());
        holder.txtOrigin.setText(product.getOrigin() + " • " + product.getRoastLevel() + " Roast");
        holder.txtRating.setText("★ " + product.getRating());
        holder.txtWeight.setText("250g");
        holder.txtPrice.setText(product.getPrice());
        holder.txtRoastBadge.setText(product.getRoastLevel() + " Roast");

        if (product.getImageResId() != 0) {
            holder.imgProduct.setImageResource(product.getImageResId());
        } else {
            holder.imgProduct.setImageResource(R.drawable.ic_empty_coffee);
        }

        updateHeart(holder.btnHeart, favoriteManager != null
                && favoriteManager.isProductFavorite(product.getId()));

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onViewDetails(product);
        });
        holder.btnViewDetails.setOnClickListener(v -> {
            if (listener != null) listener.onViewDetails(product);
        });
        holder.btnAddToCart.setOnClickListener(v -> {
            if (listener != null) listener.onAddToCart(product);
        });
        holder.btnHeart.setOnClickListener(v -> {
            if (listener != null) listener.onToggleFavorite(product);
        });
    }

    private void updateHeart(ImageView heart, boolean isFavorite) {
        heart.setImageResource(isFavorite ? R.drawable.ic_heart : R.drawable.ic_heart_outline);
        heart.setContentDescription(isFavorite ? "Remove from favorites" : "Add to favorites");
    }

    @Override
    public int getItemCount() {
        return products.size();
    }

    static class FavoriteProductViewHolder extends RecyclerView.ViewHolder {
        final ImageView imgProduct;
        final ImageView btnHeart;
        final TextView txtName;
        final TextView txtOrigin;
        final TextView txtRating;
        final TextView txtWeight;
        final TextView txtPrice;
        final TextView txtRoastBadge;
        final TextView btnViewDetails;
        final TextView btnAddToCart;

        FavoriteProductViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProduct = itemView.findViewById(R.id.imgFavProduct);
            btnHeart = itemView.findViewById(R.id.btnFavHeart);
            txtName = itemView.findViewById(R.id.txtFavProductName);
            txtOrigin = itemView.findViewById(R.id.txtFavProductOrigin);
            txtRating = itemView.findViewById(R.id.txtFavRating);
            txtWeight = itemView.findViewById(R.id.txtFavWeight);
            txtPrice = itemView.findViewById(R.id.txtFavProductPrice);
            txtRoastBadge = itemView.findViewById(R.id.txtFavRoastBadge);
            btnViewDetails = itemView.findViewById(R.id.btnViewDetails);
            btnAddToCart = itemView.findViewById(R.id.btnAddToCart);
        }
    }
}
