package com.example.brainrotquiz.menu;

import android.content.Intent;
import android.graphics.drawable.Drawable;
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

import com.example.brainrotquiz.BrainRotCharacter;
import com.example.brainrotquiz.BrainRotCharacterLoader;
import com.example.brainrotquiz.R;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

public class MainMenuActivity extends AppCompatActivity {
    private final String TAG = "MainMenuActivity";
    private ArrayList<BrainRotCharacter> rotCharacters=new ArrayList<>();
    private BrainRotCharacterLoader brainRotCharacterLoader;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_menu);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Log.i(TAG, "onCreate: created");
        setImageStart();
        brainRotCharacterLoader=new BrainRotCharacterLoader(this);
        rotCharacters.addAll(brainRotCharacterLoader.getRotCharacterArrayList());
        setTextStart();
        View modeSound = findViewById(R.id.main_menu_mode_sound);
        View modeImage = findViewById(R.id.main_menu_mode_image);
        View modeEmoji = findViewById(R.id.main_menu_mode_emoji);
        View modeWho = findViewById(R.id.main_menu_mode_who);
        View modeName = findViewById(R.id.main_menu_mode_name);
        View wiki = findViewById(R.id.main_menu_wiki);
        modeSound.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startQuiz(1);
            }
        });
        modeImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startQuiz(2);
            }
        });
        modeEmoji.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startQuiz(3);
            }
        });
        modeWho.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startQuiz(4);
            }
        });
        modeName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startQuiz(5);
            }
        });
        //write activity for wiki + waking wiki function
    }
    private void setImageStart() {
        try
        {
            ImageView imageView;
            InputStream ims;
            Drawable drawable;
            //soundMode
            imageView=findViewById(R.id.main_menu_mode_sound_pic_front);
            ims = getAssets().open("Tung Tung Tung Tung Tung Tung Tung Tung Tung Sahur.webp");
            drawable = Drawable.createFromStream(ims, null);
            imageView.setImageDrawable(drawable);
            ims.close();
            //imageMode
            imageView=findViewById(R.id.main_menu_mode_image_pic_front);
            ims = getAssets().open("Trulimero Trulichina.webp");
            drawable = Drawable.createFromStream(ims, null);
            imageView.setImageDrawable(drawable);
            ims.close();
            //emoji
            imageView=findViewById(R.id.main_menu_mode_emoji_pic_front);
            ims = getAssets().open("Los Timates Dicen Que No.webp");
            drawable = Drawable.createFromStream(ims, null);
            imageView.setImageDrawable(drawable);
            ims.close();
            //name
            imageView=findViewById(R.id.main_menu_mode_name_pic_front);
            ims = getAssets().open("U Din Din Din Din Dun Ma Din Din Din Dun.webp");
            drawable = Drawable.createFromStream(ims, null);
            imageView.setImageDrawable(drawable);
            ims.close();
            //wiki
            imageView=findViewById(R.id.main_menu_wiki_pic_front);
            ims = getAssets().open("Tralalero Tralala.webp");
            drawable = Drawable.createFromStream(ims, null);
            imageView.setImageDrawable(drawable);
            ims.close();
            //who
            imageView=findViewById(R.id.main_menu_mode_who_pic_front);
            ims = getAssets().open("NoBackground/Bobrini Cocococini.webp");
            drawable = Drawable.createFromStream(ims, null);
            imageView.setImageDrawable(drawable);
            ims.close();
            imageView=findViewById(R.id.main_menu_mode_who_pic_back);
            ims=getAssets().open("who_background.jpg");
            drawable = Drawable.createFromStream(ims, null);
            imageView.setImageDrawable(drawable);
            ims.close();
            //sound
            imageView=findViewById(R.id.main_menu_mode_sound_description);
            ims = getAssets().open("megaphone.png");
            drawable = Drawable.createFromStream(ims, null);
            imageView.setImageDrawable(drawable);
            ims.close();
            //wiki
            imageView=findViewById(R.id.main_menu_wiki_description);
            ims = getAssets().open("wiki.png");
            drawable = Drawable.createFromStream(ims, null);
            imageView.setImageDrawable(drawable);
            ims.close();
        }
        catch(IOException ex)
        {
            return;
        }

    }
    private void setTextStart() {
        TextView textView;
        textView=findViewById(R.id.main_menu_mode_emoji_title);
        textView.setText(findCharacterByName("Los Timates Dicen Que No").getEmoji());
        textView=findViewById(R.id.main_menu_mode_name_title);
        textView.setText(R.string.udindin);
    }
    private BrainRotCharacter findCharacterByName(String name) {
        for(BrainRotCharacter i: rotCharacters) {
            if(i.getName().equals(name)){
                return i;
            }
        }
        return null;
    }
    private void startQuiz(int mode) {
        Intent intent = new Intent(MainMenuActivity.this, SelectDifficultyActivity.class);
        intent.putExtra("quiz_mode",mode);
        startActivity(intent);
    }
}