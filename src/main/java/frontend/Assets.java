package frontend;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

import backend.utils.Settings;

public class Assets {
    private final Texture backgroundTexture;
    private final Texture vertLineTexture;
    private final Texture shortNoteTexture;
    private final Texture longNoteTexture;
    private final BitmapFont font;
    private final Texture healthBarFillTexture;
    private final Texture healthBarBackTexture;

    private Assets(String folder) {
        backgroundTexture = new Texture(folder + "Background.jpg");
        vertLineTexture = new Texture(folder + "VertLine.png");
        shortNoteTexture = new Texture(folder + "ShortNote.png");
        longNoteTexture = new Texture(folder + "LongNote.png");
        font = new BitmapFont();

        healthBarFillTexture = solid(Color.valueOf(Settings.healthBarFillHex()));
        healthBarBackTexture = solid(Color.valueOf(Settings.healthBarBackHex()));
    }

    public static Assets load(String folder) {
        if (!folder.endsWith("/")) {
            folder += "/";
        }

        return new Assets(folder);
    }

    private static Texture solid(Color color) {
        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pixmap.setColor(color);
        pixmap.fill();
        Texture texture = new Texture(pixmap);
        pixmap.dispose();

        return texture;
    }

    public Texture getBackgroundTexture() {
        return backgroundTexture;
    }

    public Texture getVertLineTexture() {
        return vertLineTexture;
    }

    public Texture getShortNoteTexture() {
        return shortNoteTexture;
    }

    public Texture getLongNoteTexture() {
        return longNoteTexture;
    }

    public BitmapFont getFont() {
        return font;
    }

    public Texture getHealthBarFillTexture() {
        return healthBarFillTexture;
    }

    public Texture getHealthBarBackTexture() {
        return healthBarBackTexture;
    }

    public void unload() {
        backgroundTexture.dispose();
        vertLineTexture.dispose();
        shortNoteTexture.dispose();
        longNoteTexture.dispose();
        font.dispose();
        healthBarFillTexture.dispose();
        healthBarBackTexture.dispose();
    }
}
