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

public class FavoriteBrewGuideAdapter extends RecyclerView.Adapter<FavoriteBrewGuideAdapter.FavoriteBrewViewHolder> {

    public interface OnBrewGuideActionListener {
        void onViewGuide(BrewMethod method);
        void onToggleFavorite(BrewMethod method);
    }

    private final List<BrewMethod> methods = new ArrayList<>();
    private final BrewFavoriteManager favoriteManager;
    private final OnBrewGuideActionListener listener;

    public FavoriteBrewGuideAdapter(BrewFavoriteManager favoriteManager,
                                    OnBrewGuideActionListener listener) {
        this.favoriteManager = favoriteManager;
        this.listener = listener;
    }

    public void setMethods(List<BrewMethod> updatedMethods) {
        methods.clear();
        if (updatedMethods != null) {
            methods.addAll(updatedMethods);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public FavoriteBrewViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_favorite_brew_guide, parent, false);
        return new FavoriteBrewViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FavoriteBrewViewHolder holder, int position) {
        BrewMethod method = methods.get(position);

        holder.txtName.setText(method.getName());
        holder.txtTime.setText(method.getBrewingTime());
        holder.txtParamTime.setText(method.getBrewingTime());
        holder.txtParamRatio.setText(method.getRatioText());
        holder.txtParamGrind.setText(method.getGrindSize());
        holder.txtParamTemp.setText(method.getWaterTemp());

        if (method.getIconResId() != 0) {
            holder.imgIcon.setImageResource(method.getIconResId());
        } else {
            holder.imgIcon.setImageResource(R.drawable.ic_brew_pour);
        }

        updateHeart(holder.btnHeart, favoriteManager != null
                && favoriteManager.isFavorite(method.getId()));

        holder.btnViewGuide.setOnClickListener(v -> {
            if (listener != null) listener.onViewGuide(method);
        });
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onViewGuide(method);
        });
        holder.btnHeart.setOnClickListener(v -> {
            if (listener != null) listener.onToggleFavorite(method);
        });
    }

    private void updateHeart(ImageView heart, boolean isFavorite) {
        heart.setImageResource(isFavorite ? R.drawable.ic_heart : R.drawable.ic_heart_outline);
        heart.setContentDescription(isFavorite ? "Remove from favorites" : "Add to favorites");
    }

    @Override
    public int getItemCount() {
        return methods.size();
    }

    static class FavoriteBrewViewHolder extends RecyclerView.ViewHolder {
        final ImageView imgIcon;
        final ImageView btnHeart;
        final TextView txtName;
        final TextView txtTime;
        final TextView txtParamTime;
        final TextView txtParamRatio;
        final TextView txtParamGrind;
        final TextView txtParamTemp;
        final TextView btnViewGuide;

        FavoriteBrewViewHolder(@NonNull View itemView) {
            super(itemView);
            imgIcon = itemView.findViewById(R.id.imgFavBrewIcon);
            btnHeart = itemView.findViewById(R.id.btnFavBrewHeart);
            txtName = itemView.findViewById(R.id.txtFavBrewName);
            txtTime = itemView.findViewById(R.id.txtFavBrewTime);
            txtParamTime = itemView.findViewById(R.id.txtFavBrewParamTime);
            txtParamRatio = itemView.findViewById(R.id.txtFavBrewParamRatio);
            txtParamGrind = itemView.findViewById(R.id.txtFavBrewParamGrind);
            txtParamTemp = itemView.findViewById(R.id.txtFavBrewParamTemp);
            btnViewGuide = itemView.findViewById(R.id.btnViewGuide);
        }
    }
}
