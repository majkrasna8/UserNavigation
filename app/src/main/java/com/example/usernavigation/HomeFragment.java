package com.example.usernavigation;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        Button btnClubs = view.findViewById(R.id.btn_goto_clubs);
        Button btnPlayers = view.findViewById(R.id.btn_goto_players);
        Button btnStadiums = view.findViewById(R.id.btn_goto_stadiums);

        btnClubs.setOnClickListener(v -> {
            if (requireActivity() instanceof MainActivity) {
                ((MainActivity) requireActivity()).openTab(TabsPagerAdapter.TAB_CLUBS);
            }
        });

        btnPlayers.setOnClickListener(v -> {
            if (requireActivity() instanceof MainActivity) {
                ((MainActivity) requireActivity()).openTab(TabsPagerAdapter.TAB_PLAYERS);
            }
        });

        btnStadiums.setOnClickListener(v -> {
            if (requireActivity() instanceof MainActivity) {
                ((MainActivity) requireActivity()).openTab(TabsPagerAdapter.TAB_STADIUMS);
            }
        });

        RecyclerView carouselRecycler = view.findViewById(R.id.carousel_recycler);
        carouselRecycler.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));

        List<FootballItem> featuredItems = FootballRepository.getAllItems().subList(0, Math.min(5, FootballRepository.getAllItems().size()));
        CarouselAdapter carouselAdapter = new CarouselAdapter(featuredItems, item -> {
            Intent intent = new Intent(requireContext(), DetailActivity.class);
            intent.putExtra("item_id", item.getId());
            intent.putExtra("item_name", item.getName());
            intent.putExtra("item_desc", item.getDescription());
            intent.putExtra("item_year", item.getYear());
            intent.putExtra("item_category", item.getCategory());
            startActivity(intent);
        });
        carouselRecycler.setAdapter(carouselAdapter);

        return view;
    }
}
