package com.example.insagram;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FeedAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_STORY = 0;
    private static final int TYPE_POST = 1;

    Context context;
    List<String> stories;
    List<String> posts;
    Set<Integer> likedPostPositions = new HashSet<>();

    public FeedAdapter(Context context, List<String> stories, List<String> posts) {
        this.context = context;
        this.stories = stories;
        this.posts = posts;
    }

    @Override
    public int getItemCount() {
        return posts.size() + 1; // +1 vì có header story
    }

    @Override
    public int getItemViewType(int position) {
        if (position == 0) return TYPE_STORY;
        return TYPE_POST;
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        if (viewType == TYPE_STORY) {
            View view = LayoutInflater.from(context)
                    .inflate(R.layout.feed_header_story, parent, false);
            return new StoryHolder(view);
        }

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_post, parent, false);
        return new PostHolder(view);
    }

    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {

        if (getItemViewType(position) == TYPE_STORY) {

            StoryHolder storyHolder = (StoryHolder) holder;

            storyHolder.storyRecycler.setLayoutManager(
                    new LinearLayoutManager(context,
                            LinearLayoutManager.HORIZONTAL,
                            false)
            );

            StoryAdapter storyAdapter = new StoryAdapter(stories);
            storyHolder.storyRecycler.setAdapter(storyAdapter);

        } else {

            PostHolder postHolder = (PostHolder) holder;
            int postIndex = position - 1;

            postHolder.username.setText(posts.get(postIndex));
            bindLikeColor(postHolder, postIndex);
            postHolder.likeButton.setOnClickListener(v -> {
                if (likedPostPositions.contains(postIndex)) {
                    likedPostPositions.remove(postIndex);
                } else {
                    likedPostPositions.add(postIndex);
                }
                bindLikeColor(postHolder, postIndex);
            });
        }
    }

    private void bindLikeColor(PostHolder postHolder, int postIndex) {
        if (likedPostPositions.contains(postIndex)) {
            postHolder.likeButton.setImageResource(R.drawable.ic_favorite_filled_24);
            postHolder.likeButton.setColorFilter(Color.RED);
        } else {
            postHolder.likeButton.setImageResource(R.drawable.favorite_24dp_1f1f1f_fill0_wght400_grad0_opsz24);
            postHolder.likeButton.setColorFilter(Color.parseColor("#888888"));
        }
    }


}

