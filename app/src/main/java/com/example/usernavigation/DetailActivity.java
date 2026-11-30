package com.example.usernavigation;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        MaterialToolbar toolbar = findViewById(R.id.detail_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        String name = getIntent().getStringExtra("item_name");
        String desc = getIntent().getStringExtra("item_desc");
        int year = getIntent().getIntExtra("item_year", 2000);
        int category = getIntent().getIntExtra("item_category", 0);

        String catName = "Klub";
        if (category == 1) catName = "Igralec";
        else if (category == 2) catName = "Stadion";

        TextView titleView = findViewById(R.id.detail_title);
        TextView categoryView = findViewById(R.id.detail_category);
        TextView yearView = findViewById(R.id.detail_year);
        TextView descView = findViewById(R.id.detail_description);

        titleView.setText(name);
        categoryView.setText("Kategorija: " + catName);
        yearView.setText("Leto / Ustanovitev: " + year);
        descView.setText(desc);
    }
}
