package com.example.brainrotquiz;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;

import java.io.InputStream;

public class BrainRotCharacter {
    private String id;
    private String name;
    private boolean popular;
    private String emoji;

    public void setId(String id) {
        this.id = id;
    }
    public void setEmoji(String emoji) {
        this.emoji = emoji;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setPopular(boolean popular) {
        this.popular = popular;
    }
    public String getEmoji() {
        return emoji;
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public boolean isPopular() {
        return popular;
    }
    public String rotPicFromChar() {
        return (this.name+".webp");
    }
    public Drawable rotDrawableFromChar(Context context) {
        InputStream ims;
        Drawable drawable;
        try
        {
            ims = context.getAssets().open(this.rotPicFromChar());
            drawable = Drawable.createFromStream(ims, null);
            ims.close();
            return drawable;
        } catch (Exception e) {
            Log.i("BrainRotCharacter", "rotDrawableFromChar: failed");
            return null;
        }
    }

}
