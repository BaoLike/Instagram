package com.example.insagram;

import android.graphics.Color;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ReelAdapter extends RecyclerView.Adapter<ReelAdapter.ReelViewHolder> {

    private final List<ReelItem> reels;
    private final Set<Integer> likedPositions = new HashSet<>();

    public ReelAdapter(List<ReelItem> reels) {
        this.reels = reels;
    }

    @NonNull
    @Override
    public ReelViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_reel, parent, false);
        return new ReelViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReelViewHolder holder, int position) {
        holder.bind(reels.get(position));
        bindLike(holder, position);
        holder.likeBtn.setOnClickListener(v -> {
            if (likedPositions.contains(position)) {
                likedPositions.remove(position);
            } else {
                likedPositions.add(position);
            }
            bindLike(holder, position);
        });
    }

    private void bindLike(ReelViewHolder holder, int position) {
        if (likedPositions.contains(position)) {
            holder.likeBtn.setImageResource(R.drawable.ic_favorite_filled_24);
            holder.likeBtn.setColorFilter(Color.RED);
        } else {
            holder.likeBtn.setImageResource(R.drawable.favorite_24dp_1f1f1f_fill0_wght400_grad0_opsz24);
            holder.likeBtn.setColorFilter(Color.WHITE);
        }
    }

    @Override
    public void onViewRecycled(@NonNull ReelViewHolder holder) {
        super.onViewRecycled(holder);
        holder.stopVideo();
    }

    @Override
    public int getItemCount() {
        return reels.size();
    }

    static class ReelViewHolder extends RecyclerView.ViewHolder {

        private final VideoView videoView;
        private final TextView username;
        private final TextView caption;
        private final TextView likeCount;
        private final TextView commentCount;
        private final TextView repostCount;
        private final ImageButton likeBtn;

        ReelViewHolder(@NonNull View itemView) {
            super(itemView);
            videoView    = itemView.findViewById(R.id.reelVideoView);
            username     = itemView.findViewById(R.id.reelUsername);
            caption      = itemView.findViewById(R.id.reelCaption);
            likeCount    = itemView.findViewById(R.id.reelLikeCount);
            commentCount = itemView.findViewById(R.id.reelCommentCount);
            repostCount  = itemView.findViewById(R.id.reelRepostCount);
            likeBtn      = itemView.findViewById(R.id.reelLike);
        }

        void bind(ReelItem item) {
            username.setText(item.getUsername());
            caption.setText(item.getCaption());
            likeCount.setText(item.getLikeCount());
            commentCount.setText(item.getCommentCount());
            repostCount.setText(item.getRepostCount());

            videoView.setVideoURI(Uri.parse(item.getVideoUrl()));
            videoView.setOnPreparedListener((MediaPlayer mp) -> {
                mp.setLooping(true);
                videoView.start();
            });
        }

        void stopVideo() {
            if (videoView.isPlaying()) {
                videoView.stopPlayback();
            }
        }
    }
}
