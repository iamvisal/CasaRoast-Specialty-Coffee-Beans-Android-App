package com.casaroast.app;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class BrewMethodAdapter extends RecyclerView.Adapter<BrewMethodAdapter.BrewMethodViewHolder> {

    private final List<BrewMethod> methodList;
    private String selectedMethodId;
    private final OnMethodSelectedListener listener;

    public interface OnMethodSelectedListener {
        void onMethodSelected(BrewMethod method);
    }

    public BrewMethodAdapter(List<BrewMethod> methodList, OnMethodSelectedListener listener) {
        this(methodList, null, listener);
    }

    public BrewMethodAdapter(List<BrewMethod> methodList, String initialMethodId,
                             OnMethodSelectedListener listener) {
        this.methodList = methodList;
        this.listener = listener;
        if (initialMethodId != null) {
            this.selectedMethodId = initialMethodId;
        } else if (methodList != null && !methodList.isEmpty()) {
            this.selectedMethodId = methodList.get(0).getId();
        }
    }

    public String getSelectedMethodId() {
        return selectedMethodId;
    }

    public void setSelectedMethodId(String methodId) {
        if (methodId == null || methodId.equals(selectedMethodId)) {
            return;
        }
        selectedMethodId = methodId;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public BrewMethodViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_brew_method, parent, false);
        return new BrewMethodViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BrewMethodViewHolder holder, int position) {
        BrewMethod method = methodList.get(position);
        holder.txtBrewName.setText(method.getName());
        holder.txtBrewTime.setText(method.getBrewingTime());
        holder.imgBrewIcon.setImageResource(method.getIconResId());

        boolean selected = method.getId().equals(selectedMethodId);
        if (selected) {
            holder.cardBrewMethod.setBackgroundResource(R.drawable.bg_button_primary);
            holder.txtBrewName.setTextColor(Color.WHITE);
            holder.txtBrewTime.setTextColor(Color.parseColor("#E5BD91")); // Light Crema
            holder.imgBrewIcon.setColorFilter(Color.WHITE);
            holder.imgCheck.setVisibility(View.VISIBLE);
            holder.imgCheck.setColorFilter(Color.WHITE);
        } else {
            holder.cardBrewMethod.setBackgroundResource(R.drawable.bg_chip_unselected);
            holder.txtBrewName.setTextColor(Color.parseColor("#231815"));
            holder.txtBrewTime.setTextColor(Color.parseColor("#8B684B"));
            holder.imgBrewIcon.clearColorFilter();
            holder.imgCheck.setVisibility(View.GONE);
        }

        holder.itemView.setOnClickListener(v -> {
            int adapterPosition = holder.getBindingAdapterPosition();
            if (adapterPosition == RecyclerView.NO_POSITION) return;

            selectedMethodId = method.getId();
            notifyDataSetChanged();

            if (listener != null) {
                listener.onMethodSelected(method);
            }
        });
    }

    @Override
    public int getItemCount() {
        return methodList.size();
    }

    static class BrewMethodViewHolder extends RecyclerView.ViewHolder {
        LinearLayout cardBrewMethod;
        ImageView imgBrewIcon, imgCheck;
        TextView txtBrewName, txtBrewTime;

        public BrewMethodViewHolder(@NonNull View itemView) {
            super(itemView);
            cardBrewMethod = itemView.findViewById(R.id.cardBrewMethod);
            imgBrewIcon = itemView.findViewById(R.id.imgBrewIcon);
            imgCheck = itemView.findViewById(R.id.imgCheck);
            txtBrewName = itemView.findViewById(R.id.txtBrewName);
            txtBrewTime = itemView.findViewById(R.id.txtBrewTime);
        }
    }
}
