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

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private final List<Product> productList;

    public ProductAdapter(List<Product> productList) {
        this.productList = productList;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product_card, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = productList.get(position);
        holder.txtProductName.setText(product.getName());
        holder.txtProductSubtitle.setText(product.getSubtitle());
        holder.txtProductPrice.setText(product.getPrice());
        holder.imgProduct.setImageResource(product.getImageResId());

        updateFavoriteIcon(holder.imgFavorite, product.isFavorite());

        holder.imgFavorite.setOnClickListener(v -> {
            product.setFavorite(!product.isFavorite());
            updateFavoriteIcon(holder.imgFavorite, product.isFavorite());
            Toast.makeText(v.getContext(), product.isFavorite() ? "Added to favorites" : "Removed from favorites", Toast.LENGTH_SHORT).show();
        });

        holder.btnAddCart.setOnClickListener(v -> {
            Toast.makeText(v.getContext(), "Added " + product.getName() + " to cart", Toast.LENGTH_SHORT).show();
        });
    }

    private void updateFavoriteIcon(ImageView imgFavorite, boolean isFavorite) {
        if (isFavorite) {
            imgFavorite.setImageResource(R.drawable.ic_heart);
            imgFavorite.setAlpha(1.0f);
        } else {
            imgFavorite.setImageResource(R.drawable.ic_heart);
            imgFavorite.setAlpha(0.4f);
        }
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView txtProductName, txtProductSubtitle, txtProductPrice;
        ImageView imgProduct, imgFavorite, btnAddCart;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            txtProductName = itemView.findViewById(R.id.txtProductName);
            txtProductSubtitle = itemView.findViewById(R.id.txtProductSubtitle);
            txtProductPrice = itemView.findViewById(R.id.txtProductPrice);
            imgProduct = itemView.findViewById(R.id.imgProduct);
            imgFavorite = itemView.findViewById(R.id.imgFavorite);
            btnAddCart = itemView.findViewById(R.id.btnAddCart);
        }
    }
}