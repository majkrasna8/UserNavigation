package com.example.usernavigation;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class TabsPagerAdapter extends FragmentStateAdapter {

    public static final int TAB_HOME = 0;
    public static final int TAB_CLUBS = 1;
    public static final int TAB_PLAYERS = 2;
    public static final int TAB_STADIUMS = 3;

    public static final String[] TITLES = {"Domov", "Klubi", "Igralci", "Stadioni"};
    public static final int[] ICONS = {
        R.drawable.ic_home,
        R.drawable.ic_club,
        R.drawable.ic_player,
        R.drawable.ic_stadium
    };

    public TabsPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == TAB_HOME) {
            return new HomeFragment();
        } else {
            return BaseCategoryFragment.newInstance(position - 1);
        }
    }

    @Override
    public int getItemCount() {
        return 4;
    }
}
