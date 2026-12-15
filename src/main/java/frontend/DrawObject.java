package frontend;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;

public sealed interface DrawObject permits DrawObject.Sprite, DrawObject.Text {
    record Sprite(Texture texture, double x, double y, double width, double height) implements DrawObject {
        public Sprite(Texture texture, double x, double y) {
            this(texture, x, y, texture.getWidth(), texture.getHeight());
        }

        public Sprite(Texture texture, double x, double y, boolean centerX, boolean centerY) {
            if (centerX) {
                x -= (double) texture.getWidth() / 2;
            }

            if (centerY) {
                y -= (double) texture.getHeight() / 2;
            }

            this(texture, x, y, texture.getWidth(), texture.getHeight());
        }
    }

    record Text(BitmapFont font, String text, double x, double y) implements DrawObject {
        // Text records origin as top left for some reason (others use bottom left)

        public Text(BitmapFont font, String text, double x, double y, boolean centerX, boolean centerY) {
            GlyphLayout textLayout = new GlyphLayout(font, text);

            if (centerX) {
                x -= textLayout.width / 2;
            }

            if (centerY) {
                y += textLayout.height / 2;
            }

            this(font, text, x, y);
        }
    }
}
