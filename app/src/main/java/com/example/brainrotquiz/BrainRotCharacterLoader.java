package com.example.brainrotquiz;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.stream.Collectors;


public class BrainRotCharacterLoader {
    private ArrayList<BrainRotCharacter> rotCharacterArrayList = new ArrayList<>();
    private Gson gson= new Gson();
    private final Context context;
    private String json;
    public BrainRotCharacterLoader(Context context){
        this.context=context;
        json=readRawResourceFile(R.raw.data_quiz);
        if(json!=null) {
            Type arrayListType = new TypeToken<ArrayList<BrainRotCharacter>>(){}.getType();
            rotCharacterArrayList.addAll(gson.fromJson(json,arrayListType));
        }
    }
    public String readRawResourceFile(int resourceId){
        InputStream inputStream = context.getResources().openRawResource(resourceId);
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            return reader.lines().collect(Collectors.joining("\n"));
        }
        catch (Exception e) {
            return null;
        }
    }
    public ArrayList<BrainRotCharacter> getRotCharacterArrayList() {
        return rotCharacterArrayList;
    }
    //ham tra ve vi tri cua anh cho id

    //ham tra ve sound cua anh cho id
    public int rotSoundFromChar(BrainRotCharacter rotCharacter) {
        String rotID = rotCharacter.getId();
        return context.getResources().getIdentifier(rotID,"raw",context.getPackageName());
    }
    public BrainRotCharacter getRotCharacterFromID(String rotID) {
        for(int i=0;i<rotCharacterArrayList.size();i++)
        {
            if(rotCharacterArrayList.get(i).getId().equals(rotID)) {
                return rotCharacterArrayList.get(i);
            }
        }
        return null;
    }
}
