package frontend;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.utils.viewport.FitViewport;

import backend.FrameState;
import backend.GameEngine;
import backend.utils.Settings;

public class FrontendEngine extends Game {
    private final GameEngine game;
    private final String assetFolder;
    private Assets assets;
    private Renderer renderer;
    private ScreenDrawer screenDrawer;
    private InputManager inputManager;

    public FrontendEngine(GameEngine game, String assetFolder) {
        this.game = game;
        this.assetFolder = assetFolder;
    }

    public static void instantiate(GameEngine game, String assetFolder) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setTitle("Piano Tiles");
        config.useVsync(true);
        config.setForegroundFPS(Lwjgl3ApplicationConfiguration.getDisplayMode().refreshRate + 1);
        config.setWindowedMode(Settings.windowWidth(), Settings.windowHeight());

        new Lwjgl3Application(new FrontendEngine(game, assetFolder), config);
    }

    @Override
    public void create() {
        assets = Assets.load(assetFolder);

        FitViewport viewport = new FitViewport(Settings.aspectX(), Settings.aspectY());
        renderer = new Renderer(viewport);

        Layout layout = new Layout(game.getBeatmap().beatmap().size(), Settings.lanePadding(),
                game.getBeatmap().fallSpeed() * Settings.fallSpeedModifier());
        screenDrawer = new ScreenDrawer(layout, assets);

        inputManager = new InputManager(game::getTime);
        Gdx.input.setInputProcessor(inputManager);

        game.start();
    }

    @Override
    public void render() {
        game.update(inputManager.getEvents());
        FrameState state = game.getState();

        if (state.dead() || state.finished()) {
            Gdx.app.exit();
            return;
        }

        renderer.render(screenDrawer.draw(state, game.getBeatmap(), game.getTime()));
    }

    @Override
    public void resize(int width, int height) {
        renderer.resize(width, height);
    }

    @Override
    public void dispose() {
        renderer.unload();
        assets.unload();
    }
}
