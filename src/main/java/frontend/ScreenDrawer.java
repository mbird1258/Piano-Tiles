package frontend;

import java.util.ArrayList;
import java.util.List;

import com.badlogic.gdx.graphics.Texture;

import backend.FrameState;
import backend.song.Beatmap;
import backend.song.note.LongNote;
import backend.song.note.Note;
import backend.song.note.ShortNote;
import backend.utils.Settings;

public class ScreenDrawer {
    private final Layout layout;
    private final Assets assets;

    public ScreenDrawer(Layout layout, Assets assets) {
        this.layout = layout;
        this.assets = assets;
    }

    public List<DrawObject> draw(FrameState state, Beatmap beatmap, double time) {
        List<DrawObject> out = new ArrayList<>();

        // order determines layering
        out.add(drawBackground());
        out.addAll(drawNotes(beatmap, time));
        out.addAll(drawLaneLines());
        out.addAll(drawHealthBar(state.health()));
        out.add(drawScore(state.score()));

        return List.copyOf(out);
    }

    private DrawObject drawBackground() {
        return new DrawObject.Sprite(assets.getBackgroundTexture(), 0, 0);
    }

    private DrawObject drawScore(double score) {
        String text = String.format("%.0f", score);

        return new DrawObject.Text(assets.getFont(), text, Settings.scoreX(), Settings.scoreY(),
                Settings.scoreCenterX(),
                Settings.scoreCenterY());
    }

    private List<DrawObject> drawHealthBar(double health) {
        double xFill = health * Settings.aspectX();
        double y = Settings.aspectY() - Settings.healthBarHeight();

        return List.of(
                new DrawObject.Sprite(assets.getHealthBarBackTexture(), 0, y, Settings.aspectX(),
                        Settings.healthBarHeight()),
                new DrawObject.Sprite(assets.getHealthBarFillTexture(), 0, y, xFill, Settings.healthBarHeight()));
    }

    private List<DrawObject> drawNotes(Beatmap song, double time) {
        List<List<Note>> beatmap = song.beatmap();
        List<DrawObject> out = new ArrayList<>();

        for (int lane = 0; lane < beatmap.size(); lane++) {
            List<Note> noteLane = beatmap.get(lane);

            // first n notes are not visible, then the next n notes are, then the rest are
            // not.
            int note = 0;

            while (note < noteLane.size() && !isVisible(noteLane.get(note), time)) {
                note++;
            }

            while (note < noteLane.size() && isVisible(noteLane.get(note), time)) {
                out.add(drawNote(noteLane.get(note), lane, time));
                note++;
            }
        }

        return out;
    }

    private boolean isVisible(Note note, double time) {
        double y1 = layout.initialY(note.getStartTime()) + layout.yOffset(time);
        double y2 = layout.initialY(note.getEndTime()) + layout.yOffset(time);

        return layout.isVisible(y1, y2);
    }

    private DrawObject drawNote(Note note, int lane, double time) {
        Texture texture = switch (note) {
            case ShortNote _ -> assets.getShortNoteTexture();
            case LongNote _ -> assets.getLongNoteTexture();
        };

        double x1 = layout.laneXLeft(lane, true);
        double x2 = layout.laneXRight(lane, true);
        double y1 = layout.initialY(note.getStartTime()) + layout.yOffset(time);
        double y2 = layout.initialY(note.getEndTime()) + layout.yOffset(time);

        return new DrawObject.Sprite(texture, x1, y1, x2 - x1, y2 - y1);
    }

    private List<DrawObject> drawLaneLines() {
        List<DrawObject> out = new ArrayList<>();

        for (int lane = 0; lane < layout.getLanes() - 1; lane++) {
            out.add(new DrawObject.Sprite(assets.getVertLineTexture(), layout.laneXRight(lane, false), 0, true, false));
        }

        return out;
    }
}
