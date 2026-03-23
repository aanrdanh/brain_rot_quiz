package com.example.brainrotquiz.welcome.favorite;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.brainrotquiz.BrainRotCharacter;
import com.example.brainrotquiz.BrainRotCharacterLoader;
import com.example.brainrotquiz.R;
import com.example.brainrotquiz.RotCharacterAdapter;
import com.example.brainrotquiz.menu.MainMenuActivity;
import com.google.gson.Gson;

import java.util.ArrayList;

public class PickFavoriteActivity extends AppCompatActivity implements RotCharacterAdapter.OnItemClickListener{
    private final String TAG = "PickFavoriteActivity";
    private ArrayList<BrainRotCharacter> rotCharacters=new ArrayList<>();
    public static ArrayList<BrainRotCharacter> chosenRotCharacters = new ArrayList<>();
    private RecyclerView recyclerRot;
    private RotCharacterAdapter rotCharacterAdapter;
    private BrainRotCharacterLoader rotCharacterLoader;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pick_favorite);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        rotCharacterLoader=new BrainRotCharacterLoader(this);
        rotCharacters.addAll(rotCharacterLoader.getRotCharacterArrayList());
        rotCharacterAdapter=new RotCharacterAdapter(rotCharacters);
        recyclerRot=findViewById(R.id.pick_fav_recyclerRot);
        recyclerRot.setAdapter(rotCharacterAdapter);
        recyclerRot.setLayoutManager(new GridLayoutManager(this,3));
        rotCharacterAdapter.setOnItemClickListener(this);
        findViewById(R.id.pick_fav_start_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(chosenRotCharacters.size()==3) {
                    Intent intent = new Intent(PickFavoriteActivity.this, MainMenuActivity.class);
                    startActivity(intent);
                    finish();
                }
            }
        });
    }


    @Override
    public boolean onItemClick(BrainRotCharacter brainRotCharacter, boolean isChosen) {
        if(isChosen) {
            for(int i=0;i<chosenRotCharacters.size();i++) {
                if(chosenRotCharacters.get(i).getId().equals(brainRotCharacter.getId())) {
                    chosenRotCharacters.remove(i);
                    checkStartRequirement();
                    return true;
                }
            }
        }
        else if (chosenRotCharacters.size()<3){
            chosenRotCharacters.add(brainRotCharacter);
            checkStartRequirement();
            return true;
        }
        return false;
    }
    public boolean checkStartRequirement() {
        ImageView startBackground = (ImageView) findViewById(R.id.pick_fav_start_button_background);
        TextView startTitle = findViewById(R.id.pick_fav_start_button_title);
        if (chosenRotCharacters.size()==3) {
            startBackground.setImageResource(R.color.start_button_ready);
            startTitle.setTextColor(Color.parseColor("#FFFFFFFF"));
            Log.i(TAG, "checkStartRequirement: ready");
            return true;
        }
        else {
            startBackground.setImageResource(R.color.start_button_unready);
            startTitle.setTextColor(Color.parseColor("#FFFFFFFF"));
            return false;
        }
    }
}