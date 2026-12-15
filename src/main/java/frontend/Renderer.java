package frontend;

import java.util.List;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.Viewport;

public class Renderer {
    private final SpriteBatch batch;
    private final Viewport viewport;

    public Renderer(Viewport viewport) {
        this.batch = new SpriteBatch();
        this.viewport = viewport;
    }

    public void render(List<DrawObject> drawObjects) {
        ScreenUtils.clear(Color.BLACK);

        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);

        batch.begin();
        for (DrawObject drawObject : drawObjects) {
            switch (drawObject) {
                case DrawObject.Sprite s ->
                    batch.draw(s.texture(), (float) s.x(), (float) s.y(), (float) s.width(), (float) s.height());
                case DrawObject.Text t ->
                    t.font().draw(batch, t.text(), (float) t.x(), (float) t.y());
            }
        }
        batch.end();
    }

    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    public void unload() {
        batch.dispose();
    }
}
