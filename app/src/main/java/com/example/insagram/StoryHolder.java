package com.example.insagram;

import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

class StoryHolder extends RecyclerView.ViewHolder {

    RecyclerView storyRecycler;

    StoryHolder(View itemView) {
        super(itemView);
        storyRecycler = itemView.findViewById(R.id.storyRecycler);
    }
}

class PostHolder extends RecyclerView.ViewHolder {

    TextView username;
    ImageButton likeButton;

    PostHolder(View itemView) {
        super(itemView);
        username = itemView.findViewById(R.id.postUser);
        likeButton = itemView.findViewById(R.id.like);
    }
}


