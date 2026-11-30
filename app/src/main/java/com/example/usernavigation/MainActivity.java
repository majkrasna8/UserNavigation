package com.example.usernavigation;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawer;
    private NavigationView navView;
    private ViewPager2 viewPager;
    private TabLayout tabLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawer = findViewById(R.id.drawer_layout);
        navView = findViewById(R.id.nav_view);

        // Hamburger ikona + odpiranje s potegom od levega roba
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawer, toolbar,
                R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        navView.setNavigationItemSelectedListener(this::onDrawerItemSelected);
        navView.setCheckedItem(R.id.nav_home);

        setupTabs();
        setupBackNavigation();
    }

    // ================= ZAVIHKI =================

    private void setupTabs() {
        viewPager = findViewById(R.id.view_pager);
        tabLayout = findViewById(R.id.tab_layout);

        viewPager.setAdapter(new TabsPagerAdapter(this));
        viewPager.setOffscreenPageLimit(2);

        // Lateral Navigation – klik + swipe, brez vnosov v Back Stack
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            tab.setText(TabsPagerAdapter.TITLES[position]);
            tab.setIcon(TabsPagerAdapter.ICONS[position]);
        }).attach();

        // Ko uporabnik zamenja zavihek, označi ustrezno možnost v predalu
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                if (BaseCategoryFragment.favoritesOnly) return;
                if (position == TabsPagerAdapter.TAB_CLUBS)        navView.setCheckedItem(R.id.nav_clubs);
                else if (position == TabsPagerAdapter.TAB_PLAYERS) navView.setCheckedItem(R.id.nav_players);
                else                                               navView.setCheckedItem(R.id.nav_stadiums);
            }
        });
    }

    public void openTab(int position) {
        viewPager.setCurrentItem(position, true);
    }

    private void refreshAllTabs() {
        for (int i = 0; i < TabsPagerAdapter.TITLES.length; i++) {
            Fragment f = getSupportFragmentManager().findFragmentByTag("f" + i);
            if (f instanceof BaseCategoryFragment) ((BaseCategoryFragment) f).applyState();
        }
    }

    // ================= NAVIGACIJSKI PREDAL =================

    private boolean onDrawerItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.nav_home) {
            BaseCategoryFragment.favoritesOnly = false;
            BaseCategoryFragment.query = "";
            refreshAllTabs();
            invalidateOptionsMenu();
            openTab(TabsPagerAdapter.TAB_HOME);
            setTitle(R.string.app_name);
        } else if (id == R.id.nav_clubs) {
            showCategory(TabsPagerAdapter.TAB_CLUBS);
        } else if (id == R.id.nav_players) {
            showCategory(TabsPagerAdapter.TAB_PLAYERS);
        } else if (id == R.id.nav_stadiums) {
            showCategory(TabsPagerAdapter.TAB_STADIUMS);
        } else if (id == R.id.nav_favorites) {
            BaseCategoryFragment.favoritesOnly = true;
            refreshAllTabs();
            invalidateOptionsMenu();
            setTitle(R.string.title_favorites);
        } else if (id == R.id.nav_settings) {
            // TODO: ko narediš SettingsActivity:
            // startActivity(new Intent(this, SettingsActivity.class));
            Toast.makeText(this, R.string.title_settings, Toast.LENGTH_SHORT).show();
        } else if (id == R.id.nav_share_app) {
            shareApp();
        } else if (id == R.id.nav_about) {
            showAboutDialog();
        }

        drawer.closeDrawer(GravityCompat.START);
        return true;
    }

    private void showCategory(int tab) {
        BaseCategoryFragment.favoritesOnly = false;
        refreshAllTabs();
        invalidateOptionsMenu();
        setTitle(R.string.app_name);
        openTab(tab);
    }

    private void shareApp() {
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.app_name));
        send.putExtra(Intent.EXTRA_TEXT, getString(R.string.share_app_text));
        startActivity(Intent.createChooser(send, getString(R.string.share_via)));
    }

    private void showAboutDialog() {
        String version = "1.0";
        try {
            PackageInfo info = getPackageManager().getPackageInfo(getPackageName(), 0);
            version = info.versionName;
        } catch (Exception ignored) { }

        String message = getString(R.string.app_description)
                + "\n\nRazličica: " + version
                + "\nAvtor: Maj"
                + "\nRazvoj mobilnih aplikacij – Naloga 8";

        new AlertDialog.Builder(this)
                .setTitle(R.string.title_about)
                .setIcon(R.drawable.ic_football)
                .setMessage(message)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }

    // ================= BACK NAVIGATION =================

    private void setupBackNavigation() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawer.isDrawerOpen(GravityCompat.START)) {
                    drawer.closeDrawer(GravityCompat.START);   // najprej zapri predal
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed(); // privzeto: zapri aktivnost
                    setEnabled(true);
                }
            }
        });
    }

    // ================= MENI Z MOŽNOSTMI =================

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);

        MenuItem toggle = menu.findItem(R.id.action_toggle_view);
        toggle.setIcon(BaseCategoryFragment.gridMode ? R.drawable.ic_list : R.drawable.ic_grid);
        toggle.setTitle(BaseCategoryFragment.gridMode ? R.string.action_list_view : R.string.action_grid_view);

        menu.findItem(R.id.filter_favorites_only).setChecked(BaseCategoryFragment.favoritesOnly);

        SearchView searchView = (SearchView) menu.findItem(R.id.action_search).getActionView();
        searchView.setQueryHint(getString(R.string.search_hint));
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String text) {
                searchView.clearFocus();
                return true;
            }

            @Override
            public boolean onQueryTextChange(String text) {
                BaseCategoryFragment.query = text;
                refreshAllTabs();
                return true;
            }
        });
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_add) {
            // TODO: ko narediš AddEditActivity:
            // startActivity(new Intent(this, AddEditActivity.class));
            Toast.makeText(this, R.string.title_add, Toast.LENGTH_SHORT).show();
            return true;
        }

        if (id == R.id.action_toggle_view) {
            BaseCategoryFragment.gridMode = !BaseCategoryFragment.gridMode;
            invalidateOptionsMenu();
            refreshAllTabs();
            return true;
        }

        if (id == R.id.sort_name_asc || id == R.id.sort_name_desc
                || id == R.id.sort_year_asc || id == R.id.sort_year_desc) {
            item.setChecked(true);
            if (id == R.id.sort_name_asc)       BaseCategoryFragment.sortMode = FootballAdapter.SORT_NAME_ASC;
            else if (id == R.id.sort_name_desc) BaseCategoryFragment.sortMode = FootballAdapter.SORT_NAME_DESC;
            else if (id == R.id.sort_year_asc)  BaseCategoryFragment.sortMode = FootballAdapter.SORT_YEAR_ASC;
            else                                BaseCategoryFragment.sortMode = FootballAdapter.SORT_YEAR_DESC;
            refreshAllTabs();
            return true;
        }

        if (id == R.id.filter_all || id == R.id.filter_clubs) {
            item.setChecked(true);
            openTab(TabsPagerAdapter.TAB_HOME);
            return true;
        } else if (id == R.id.filter_players) {
            item.setChecked(true);
            openTab(TabsPagerAdapter.TAB_PLAYERS);
            return true;
        } else if (id == R.id.filter_stadiums) {
            item.setChecked(true);
            openTab(TabsPagerAdapter.TAB_STADIUMS);
            return true;
        }

        if (id == R.id.filter_favorites_only) {
            item.setChecked(!item.isChecked());
            BaseCategoryFragment.favoritesOnly = item.isChecked();
            setTitle(item.isChecked() ? R.string.title_favorites : R.string.app_name);
            refreshAllTabs();
            return true;
        }

        if (id == R.id.action_settings) {
            // startActivity(new Intent(this, SettingsActivity.class));
            Toast.makeText(this, R.string.title_settings, Toast.LENGTH_SHORT).show();
            return true;
        }

        if (id == R.id.action_about) {
            showAboutDialog();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}