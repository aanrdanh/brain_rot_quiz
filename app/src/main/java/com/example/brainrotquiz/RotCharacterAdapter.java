package com.example.brainrotquiz;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.drawable.Drawable;
import android.media.Image;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

public class RotCharacterAdapter extends RecyclerView.Adapter<RotCharacterAdapter.ViewHolder> {
    private final String TAG = "RotCharacterAdapter";
    private ArrayList<BrainRotCharacter> characters = new ArrayList<>();
    public static class ViewHolder extends RecyclerView.ViewHolder {
        private ImageView rotPic;
        private ImageView rotTick;
        private View rotLayout;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            rotPic= (ImageView) itemView.findViewById(R.id.rot_layout_picture);
            rotTick= (ImageView) itemView.findViewById(R.id.rot_layout_character_chosen);
            rotLayout= itemView.findViewById(R.id.rot_layout);
        }
    }
    public RotCharacterAdapter(ArrayList<BrainRotCharacter> characters) {
        this.characters.addAll(characters);
    }
    public interface OnItemClickListener {
        public boolean onItemClick (BrainRotCharacter brainRotCharacter, boolean isChosen);
        public AssetManager getAssets();
    }
    private OnItemClickListener listener;

    public void setOnItemClickListener (OnItemClickListener listener) {
        this.listener=listener;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rotView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.rot_layout,parent,false);
        return new ViewHolder(rotView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        BrainRotCharacter rotCharacter = characters.get(position);
        //set character pic to correct pic
        try {
            AssetManager assets = listener.getAssets();
            InputStream ims = assets.open(rotCharacter.rotPicFromChar());
            Drawable d = Drawable.createFromStream(ims, null);
            holder.rotPic.setImageDrawable(d);
            ims.close();
        }
        catch (IOException e) {
            Log.i(TAG, "onBindViewHolder: cannot set character "+rotCharacter.getName()+" pic");
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(holder.rotTick.getVisibility()==GONE && listener.onItemClick(rotCharacter, false)){
                    holder.rotTick.setVisibility(VISIBLE);
                    holder.rotLayout.setBackgroundResource(R.color.character_chosen_frame);
                }
                else {
                    holder.rotTick.setVisibility(GONE);
                    holder.rotLayout.setBackgroundResource(R.color.transparent);
                    listener.onItemClick(rotCharacter,true);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return characters.size();
    }




}
