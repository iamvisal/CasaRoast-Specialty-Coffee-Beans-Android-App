
package com.casaroast.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class OnboardingAdapter
        extends RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder> {

    private final int[] images = {
            R.drawable.onboarding_1,
            R.drawable.onboarding_2,
            R.drawable.onboarding_3
    };

    private final String[] titles = {
            "Your Coffee Journey\nStarts Here.",
            "Good Coffee. Better\nLife.",
            "Coffee Tastes Better\nTogether"
    };

    private final String[] descriptions = {
            "Discover premium coffee beans, explore unique flavors, and enjoy your perfect cup every day.",
            "Welcome to Casa Roast! Explore freshly roasted coffee, discover your favorite flavors.",
            "Share meaningful moments, enjoy delicious coffee, and connect with friends."
    };

    @NonNull
    @Override
    public OnboardingViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_onboarding, parent, false);

        return new OnboardingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull OnboardingViewHolder holder, int position) {

        holder.imgIllustration.setImageResource(images[position]);
        holder.txtTitle.setText(titles[position]);
        holder.txtDescription.setText(descriptions[position]);

        // Set illustration size responsively based on screen height
        ViewGroup.LayoutParams params =
                holder.imgIllustration.getLayoutParams();

        int screenHeightDp = (int) (holder.itemView.getResources().getDisplayMetrics().heightPixels
                / holder.itemView.getResources().getDisplayMetrics().density);

        int baseHeight = (position == 0 || position == 1) ? 220 : 250;
        if (screenHeightDp < 650) {
            baseHeight = (position == 0 || position == 1) ? 170 : 190;
        } else if (screenHeightDp < 750) {
            baseHeight = (position == 0 || position == 1) ? 195 : 220;
        }

        if (position == 0 || position == 1) {
            params.width = dpToPx(holder.itemView, Math.min(230, (int) (baseHeight * 1.05)));
            params.height = dpToPx(holder.itemView, baseHeight);
        } else {
            params.width = ViewGroup.LayoutParams.MATCH_PARENT;
            params.height = dpToPx(holder.itemView, baseHeight);
        }

        holder.imgIllustration.setLayoutParams(params);
    }

    private int dpToPx(View view, int dp) {
        return (int) (dp * view.getResources()
                .getDisplayMetrics().density);
    }

    @Override
    public int getItemCount() {
        return titles.length;
    }

    static class OnboardingViewHolder
            extends RecyclerView.ViewHolder {

        ImageView imgIllustration;
        TextView txtTitle;
        TextView txtDescription;

        OnboardingViewHolder(@NonNull View itemView) {
            super(itemView);

            imgIllustration =
                    itemView.findViewById(R.id.imgIllustration);

            txtTitle =
                    itemView.findViewById(R.id.txtTitle);

            txtDescription =
                    itemView.findViewById(R.id.txtDescription);
        }
    }
}
