package com.example.russianfay;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MusicAdapter extends RecyclerView.Adapter<MusicAdapter.MusicViewHolger> {

    private LayoutInflater layoutInflater;
    private ArrayList<Music> musicArrayList;
    private Context context;
    OnItemClick onItemClick;

    public MusicAdapter(ArrayList<Music> musicArrayList, Context context,OnItemClick onItemClick) {
        this.musicArrayList = musicArrayList;
        this.context = context;
        this.layoutInflater = LayoutInflater.from(context);
        this.onItemClick = onItemClick;
    }

    public interface OnItemClick{
         void onMusicClick(int position);
    }

    public static class MusicViewHolger extends RecyclerView.ViewHolder{

        TextView tvNameMusic,tvArtist,tvDuration;
        ConstraintLayout clItemMusic;

        public MusicViewHolger(@NonNull View itemView) {
            super(itemView);
            tvNameMusic = itemView.findViewById(R.id.tv_name_music);
            tvArtist = itemView.findViewById(R.id.tv_artist);
            tvDuration = itemView.findViewById(R.id.tv_duration);
            clItemMusic = itemView.findViewById(R.id.cl_item_music);
        }
    }

    @NonNull
    @Override
    public MusicViewHolger onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = layoutInflater.inflate(R.layout.item_musics,parent,false);
        return new MusicViewHolger(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MusicViewHolger holder, int position) {
        Music music = musicArrayList.get(position);
        holder.tvNameMusic.setText(music.getNameMusic());
        holder.tvArtist.setText(music.getArtist());
        holder.tvDuration.setText(music.getDurationMusic());

        holder.clItemMusic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onItemClick.onMusicClick(holder.getAdapterPosition());
            }
        });


    }

    @Override
    public int getItemCount() {
        return musicArrayList.size();
    }


}
