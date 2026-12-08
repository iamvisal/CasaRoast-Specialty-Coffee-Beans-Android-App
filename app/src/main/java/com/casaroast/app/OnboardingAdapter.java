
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

        // Set illustration size
        ViewGroup.LayoutParams params =
                holder.imgIllustration.getLayoutParams();

        if (position == 0 || position == 1) {

            // Onboarding 1 and 2: Smaller images
            params.width = dpToPx(holder.itemView, 230);
            params.height = dpToPx(holder.itemView, 220);

        } else {

            // Onboarding 3: Larger image
            params.width = ViewGroup.LayoutParams.MATCH_PARENT;
            params.height = dpToPx(holder.itemView, 250);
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
