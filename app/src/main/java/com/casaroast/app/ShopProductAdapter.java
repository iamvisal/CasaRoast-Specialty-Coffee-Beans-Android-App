package com.casaroast.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ShopProductAdapter extends RecyclerView.Adapter<ShopProductAdapter.ShopViewHolder> {

    private final List<CoffeeProduct> productList;
    private final FavoriteManager favoriteManager;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(CoffeeProduct product);
    }

    public ShopProductAdapter(List<CoffeeProduct> productList, FavoriteManager favoriteManager,
                              OnItemClickListener listener) {
        this.productList = productList;
        this.favoriteManager = favoriteManager;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ShopViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_shop_product, parent, false);
        return new ShopViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ShopViewHolder holder, int position) {
        CoffeeProduct product = productList.get(position);
        holder.txtProductName.setText(product.getName());
        holder.txtProductOrigin.setText(product.getOrigin() + " • " + product.getRoastLevel() + " Roast");
        holder.txtRating.setText("★ " + product.getRating() + " (" + product.getReviewCount() + ")");
        holder.txtRoastLevel.setText(product.getRoastLevel());
        holder.txtProductPrice.setText(product.getPrice());
        if (product.getImageResId() != 0) {
            holder.imgProduct.setImageResource(product.getImageResId());
        } else {
            holder.imgProduct.setImageResource(R.drawable.ic_empty_coffee);
        }

        updateHeart(holder.btnShopFavorite,
                favoriteManager != null && favoriteManager.isProductFavorite(product.getId()));

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(product);
            }
        });

        holder.btnShopFavorite.setOnClickListener(v -> {
            if (favoriteManager == null) return;
            boolean nowFavorite = favoriteManager.toggleProductFavorite(product.getId());
            updateHeart(holder.btnShopFavorite, nowFavorite);
            Toast.makeText(v.getContext(),
                    nowFavorite ? "Saved to favorites" : "Removed from favorites",
                    Toast.LENGTH_SHORT).show();
        });
    }

    private void updateHeart(ImageView heart, boolean isFavorite) {
        heart.setImageResource(isFavorite ? R.drawable.ic_heart : R.drawable.ic_heart_outline);
        heart.setContentDescription(isFavorite ? "Remove from favorites" : "Add to favorites");
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    static class ShopViewHolder extends RecyclerView.ViewHolder {
        TextView txtProductName, txtProductOrigin, txtRating, txtRoastLevel, txtProductPrice;
        ImageView imgProduct, btnShopFavorite;

        public ShopViewHolder(@NonNull View itemView) {
            super(itemView);
            txtProductName = itemView.findViewById(R.id.txtProductName);
            txtProductOrigin = itemView.findViewById(R.id.txtProductOrigin);
            txtRating = itemView.findViewById(R.id.txtRating);
            txtRoastLevel = itemView.findViewById(R.id.txtRoastLevel);
            txtProductPrice = itemView.findViewById(R.id.txtProductPrice);
            imgProduct = itemView.findViewById(R.id.imgProduct);
            btnShopFavorite = itemView.findViewById(R.id.btnShopFavorite);
        }
    }
}
