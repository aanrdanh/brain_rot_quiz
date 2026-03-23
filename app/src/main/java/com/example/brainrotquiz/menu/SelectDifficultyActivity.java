package com.example.brainrotquiz.menu;

import static android.view.View.VISIBLE;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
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
import com.example.brainrotquiz.quiz.QuizFrameActivity;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Random;

public class SelectDifficultyActivity extends AppCompatActivity {
    //load 4 random characters as background
    //get mode -> change the foreground
    //change color as button are pressed + save difficulty
    //save player name on start button pressed as a static field
    //auto select diff as easy
    //back button function
    private final String TAG="SelectDifficultyActivity";
    private final ArrayList<BrainRotCharacter> rotCharacters=new ArrayList<>();
    private BrainRotCharacterLoader brainRotCharacterLoader;
    private static int difficulty;
    private static StringBuffer playerName=new StringBuffer();
    int mode = getIntent().getIntExtra("quiz_mode",0);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_select_difficulty);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        brainRotCharacterLoader = new BrainRotCharacterLoader(this);
        loadBackGround();
        loadForeGround();
        //setting default difficulty as easy
        selectDifficulty(1);
        //setting difficulty button
        findViewById(R.id.select_difficulty_easy).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectDifficulty(1);
            }
        });
        findViewById(R.id.select_difficulty_medium).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectDifficulty(2);
            }
        });
        findViewById(R.id.select_difficulty_hard).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectDifficulty(3);
            }
        });
        //setting up back button
        findViewById(R.id.select_difficulty_back_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                returnToMainMenu();
            }
        });
        //setting up starting button
        findViewById(R.id.select_difficulty_start_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startQuiz(mode,difficulty);
            }
        });
    }

    private void loadBackGround() {
        //setting up the background set
        int i;
        for(i=0;i<5;i++) {
            Random rand = new Random();
            int randomNum;
            boolean selected=false;
            do {
                selected=false;
                randomNum = rand.nextInt(brainRotCharacterLoader.getRotCharacterArrayList().size());
                for (int j = 0; j < rotCharacters.size(); j++) {
                    if (brainRotCharacterLoader.getRotCharacterArrayList().get(randomNum).getId().equals(rotCharacters.get(j).getId())) {
                        selected=true;
                        Log.i(TAG, "loadBackGround: selected "+rotCharacters.get(j));
                    }
                }
            } while (selected);
            rotCharacters.add(rotCharacters.size(),brainRotCharacterLoader.getRotCharacterArrayList().get(randomNum));
        }
        ImageView imageView;
        InputStream ims;
        Drawable drawable;
        //drawing backgrounds
        try
        {
            imageView = findViewById(R.id.select_difficulty_preview_background_1);
            imageView.setImageDrawable(rotCharacters.get(1).rotDrawableFromChar(this));
            imageView = findViewById(R.id.select_difficulty_preview_background_2);
            imageView.setImageDrawable(rotCharacters.get(2).rotDrawableFromChar(this));
            imageView = findViewById(R.id.select_difficulty_preview_background_3);
            imageView.setImageDrawable(rotCharacters.get(3).rotDrawableFromChar(this));
            imageView = findViewById(R.id.select_difficulty_preview_background_4);
            imageView.setImageDrawable(rotCharacters.get(4).rotDrawableFromChar(this));
        } catch (Exception e) {
            Log.i(TAG, "loadBackGround: failed");
        }
    }
    private void loadForeGround() {
        try {
            ImageView imageView;
            InputStream ims;
            Drawable drawable;
            switch (mode) {
                case 1:
                    findViewById(R.id.select_difficulty_preview_sound).setVisibility(VISIBLE);
                    break;
                case 2:
                    findViewById(R.id.select_difficulty_preview_img_back).setVisibility(VISIBLE);
                    findViewById(R.id.select_difficulty_preview_image_back).setVisibility(VISIBLE);
                    findViewById(R.id.select_difficulty_preview_image_front).setVisibility(VISIBLE);
                    imageView = findViewById(R.id.select_difficulty_preview_image_front);
                    imageView.setImageDrawable(rotCharacters.get(0).rotDrawableFromChar(this));
                    break;
                case 3:
                    TextView emoji = findViewById(R.id.select_difficulty_preview_emoji);
                    emoji.setVisibility(VISIBLE);
                    emoji.setText(rotCharacters.get(1).getEmoji());
                    break;
                case 4:
                    findViewById(R.id.select_difficulty_preview_img_back).setVisibility(VISIBLE);
                    findViewById(R.id.select_difficulty_preview_who_back).setVisibility(VISIBLE);
                    findViewById(R.id.select_difficulty_preview_who_front).setVisibility(VISIBLE);
                    imageView=findViewById(R.id.select_difficulty_preview_who_front);
                    imageView.setImageDrawable(rotCharacters.get(0).rotDrawableFromChar(this));
                    imageView=findViewById(R.id.select_difficulty_preview_who_back);
                    ims=getAssets().open("who_background.jpg");
                    drawable = Drawable.createFromStream(ims, null);
                    imageView.setImageDrawable(drawable);
                    ims.close();
                    break;
                case 5:
                    TextView name = findViewById(R.id.select_difficulty_preview_name);
                    name.setVisibility(VISIBLE);
                    name.setText(rotCharacters.get(1).getName());
                    break;
                default:
                    Log.i(TAG, "loadForeGround: can't load quiz mode");
                    break;

            }
        } catch (Exception e) {
            Log.i(TAG, "loadForeGround: failed IOE");
        }

    }
    private void selectDifficulty(int diff) {
        ImageView imageView;
        switch (diff) {
            case 1:
                imageView=findViewById(R.id.select_difficulty_easy_back);
                imageView.setImageResource(R.color.easy_button_chosen);
                imageView=findViewById(R.id.select_difficulty_medium_back);
                imageView.setImageResource(R.color.difficult_button_unchecked);
                imageView=findViewById(R.id.select_difficulty_hard_back);
                imageView.setImageResource(R.color.difficult_button_unchecked);
                difficulty=1;
                break;
            case 2:
                imageView=findViewById(R.id.select_difficulty_easy_back);
                imageView.setImageResource(R.color.difficult_button_unchecked);
                imageView=findViewById(R.id.select_difficulty_medium_back);
                imageView.setImageResource(R.color.medium_button_chosen);
                imageView=findViewById(R.id.select_difficulty_hard_back);
                imageView.setImageResource(R.color.difficult_button_unchecked);
                difficulty=2;
                break;
            case 3:
                imageView=findViewById(R.id.select_difficulty_easy_back);
                imageView.setImageResource(R.color.difficult_button_unchecked);
                imageView=findViewById(R.id.select_difficulty_medium_back);
                imageView.setImageResource(R.color.difficult_button_unchecked);
                imageView=findViewById(R.id.select_difficulty_hard_back);
                imageView.setImageResource(R.color.hard_button_chosen);
                difficulty=3;
                break;
            default:
                break;
        }
    }
    private void returnToMainMenu() {
        finish();
    }
    private void startQuiz(int mode, int difficulty) {
        EditText playerEditName = findViewById(R.id.select_difficulty_user_name);
        playerName.delete(0,playerName.length()-1);
        playerName.append(playerEditName.getText().toString());
        Intent intent = new Intent(SelectDifficultyActivity.this, QuizFrameActivity.class);
        intent.putExtra("quiz_mode",mode);
        intent.putExtra("quiz_difficulty",difficulty);
        startActivity(intent);
        finish();
    }
}