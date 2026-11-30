package com.example.usernavigation;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class BaseCategoryFragment extends Fragment implements FootballAdapter.OnItemClickListener {

    public static boolean gridMode = false;
    public static boolean favoritesOnly = false;
    public static String query = "";
    public static int sortMode = FootballAdapter.SORT_NAME_ASC;

    private static final String ARG_POSITION = "arg_position";
    private int position;

    private RecyclerView recyclerView;
    private FootballAdapter adapter;

    public static BaseCategoryFragment newInstance(int position) {
        BaseCategoryFragment fragment = new BaseCategoryFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_POSITION, position);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            position = getArguments().getInt(ARG_POSITION);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_category, container, false);
        recyclerView = view.findViewById(R.id.recycler_view);
        setupLayoutManager();

        adapter = new FootballAdapter(getFilteredAndSortedItems(), this);
        recyclerView.setAdapter(adapter);

        return view;
    }

    private void setupLayoutManager() {
        if (gridMode) {
            recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        } else {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        }
    }

    private List<FootballItem> getFilteredAndSortedItems() {
        List<FootballItem> source = FootballRepository.getItems(position);
        List<FootballItem> result = new ArrayList<>();

        for (FootballItem item : source) {
            boolean matchesQuery = query == null || query.isEmpty() ||
                    item.getName().toLowerCase().contains(query.toLowerCase()) ||
                    item.getDescription().toLowerCase().contains(query.toLowerCase());
            boolean matchesFavorites = !favoritesOnly || item.isFavorite();

            if (matchesQuery && matchesFavorites) {
                result.add(item);
            }
        }

        // Sorting
        result.sort((a, b) -> {
            switch (sortMode) {
                case FootballAdapter.SORT_NAME_DESC:
                    return b.getName().compareTo(a.getName());
                case FootballAdapter.SORT_YEAR_ASC:
                    return Integer.compare(a.getYear(), b.getYear());
                case FootballAdapter.SORT_YEAR_DESC:
                    return Integer.compare(b.getYear(), a.getYear());
                case FootballAdapter.SORT_NAME_ASC:
                default:
                    return a.getName().compareTo(b.getName());
            }
        });

        return result;
    }

    public void applyState() {
        setupLayoutManager();
        if (adapter != null) {
            adapter.updateItems(getFilteredAndSortedItems());
        }
    }

    @Override
    public void onFavoriteClick(FootballItem item) {
        FootballRepository.toggleFavorite(item.getId());
        applyState();
        Toast.makeText(requireContext(), item.isFavorite() ? "Dodano med priljubljene" : "Odstranjeno iz priljubljenih", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onItemClick(FootballItem item) {
        Intent intent = new Intent(requireContext(), DetailActivity.class);
        intent.putExtra("item_id", item.getId());
        intent.putExtra("item_name", item.getName());
        intent.putExtra("item_desc", item.getDescription());
        intent.putExtra("item_year", item.getYear());
        intent.putExtra("item_category", item.getCategory());
        startActivity(intent);
    }
}
