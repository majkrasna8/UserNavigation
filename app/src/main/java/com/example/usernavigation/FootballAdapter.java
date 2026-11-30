package com.example.usernavigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class FootballAdapter extends RecyclerView.Adapter<FootballAdapter.ViewHolder> {

    public static final int SORT_NAME_ASC = 0;
    public static final int SORT_NAME_DESC = 1;
    public static final int SORT_YEAR_ASC = 2;
    public static final int SORT_YEAR_DESC = 3;

    private List<FootballItem> items;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onFavoriteClick(FootballItem item);
        void onItemClick(FootballItem item);
    }

    public FootballAdapter(List<FootballItem> items, OnItemClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    public void updateItems(List<FootballItem> newItems) {
        this.items = newItems;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_football, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FootballItem item = items.get(position);
        holder.title.setText(item.getName());
        holder.subtitle.setText(item.getDescription() + " (" + item.getYear() + ")");
        holder.favoriteIcon.setImageResource(item.isFavorite() ? android.R.drawable.btn_star_big_on : android.R.drawable.btn_star_big_off);

        holder.favoriteIcon.setOnClickListener(v -> {
            if (listener != null) listener.onFavoriteClick(item);
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(item);
        });
    }

    @Override
    public int getItemCount() {
        return items != null ? items.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, subtitle;
        ImageView favoriteIcon, itemIcon;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.item_title);
            subtitle = itemView.findViewById(R.id.item_subtitle);
            favoriteIcon = itemView.findViewById(R.id.item_favorite);
            itemIcon = itemView.findViewById(R.id.item_icon);
        }
    }
}
