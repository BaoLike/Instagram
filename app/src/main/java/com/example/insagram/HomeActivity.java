package com.example.insagram;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.Arrays;
import java.util.List;

public class HomeActivity extends AppCompatActivity {
    RecyclerView feedRecycler;
    BottomNavigationView bottomNavigationView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.home);
        feedRecycler = findViewById(R.id.feedRecycler);
        feedRecycler.setLayoutManager(new LinearLayoutManager(this));
        List<String> posts = Arrays.asList("haribobo", "kaniee", "amir");
        PostAdapter adapter = new PostAdapter(posts);
        feedRecycler.setAdapter(adapter);

        bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setOnApplyWindowInsetsListener((view, insets) -> {
            return insets.consumeSystemWindowInsets();
        });
        setupFeed();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private void setupFeed() {
        feedRecycler = findViewById(R.id.feedRecycler);
        feedRecycler.setLayoutManager(new LinearLayoutManager(this));

        List<String> stories = Arrays.asList(
                "Tin của bạn",
                "haribobo",
                "kaniee",
                "amir"
        );

        List<String> posts = Arrays.asList(
                "Post 1",
                "Post 2",
                "Post 3"
        );

        FeedAdapter adapter = new FeedAdapter(this, stories, posts);

        feedRecycler.setAdapter(adapter);

        bottomNavigationView.setSelectedItemId(R.id.home);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.home) {
                return true;
            }
            if (itemId == R.id.reels) {
                startActivity(new Intent(this, ReelsActivity.class));
                overridePendingTransition(0, 0);
                return true;
            }
            return false;
        });
    }
}