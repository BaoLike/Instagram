package com.example.insagram;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.Arrays;
import java.util.List;

public class ReelsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.reels);

        setupReels();
        setupBottomNav();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.reelsRoot), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void setupReels() {
        List<ReelItem> reelList = Arrays.asList(
            new ReelItem(
                "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4",
                "@quirkyyyz", "When I finally get the opportunity to show her my skills :",
                "27,8K", "177", "936"
            ),
            new ReelItem(
                "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4",
                "@elephantdream", "The open movie project - Elephants Dream",
                "14,2K", "312", "508"
            ),
            new ReelItem(
                "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4",
                "@blazing", "For Bigger Blazes - amazing fire reel",
                "9,5K", "88", "241"
            )
        );

        RecyclerView recycler = findViewById(R.id.reelsRecycler);
        recycler.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        recycler.setAdapter(new ReelAdapter(reelList));

        // Snap mỗi reel full màn hình khi vuốt
        new PagerSnapHelper().attachToRecyclerView(recycler);
    }

    private void setupBottomNav() {
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigationView);
        bottomNav.setOnApplyWindowInsetsListener((view, insets) -> {
            return insets.consumeSystemWindowInsets();
        });
        bottomNav.setSelectedItemId(R.id.reels);
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.reels) {
                return true;
            }
            if (itemId == R.id.home) {
                startActivity(new Intent(this, HomeActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            }
            return false;
        });
    }
}
