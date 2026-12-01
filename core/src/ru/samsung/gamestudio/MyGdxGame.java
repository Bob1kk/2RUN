package ru.samsung.gamestudio;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import ru.samsung.gamestudio.screens.ScreenGame;
import ru.samsung.gamestudio.screens.ScreenRestart;
import ru.samsung.gamestudio.screens.Menu;

public class MyGdxGame extends Game {

    public Preferences prefs;
    public int highScore;
    public SpriteBatch batch;
    public OrthographicCamera camera;

    public static final int SCR_WIDTH = 1280;
    public static final int SCR_HEIGHT = 720;

    public ScreenGame screenGame;
    public ScreenRestart screenRestart;

    @Override
    public void create() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, SCR_WIDTH, SCR_HEIGHT);

        prefs = Gdx.app.getPreferences("myGameSave");
        highScore = prefs.getInteger("highscore", 0);

        screenGame = new ScreenGame(this);
        screenRestart = new ScreenRestart(this);
        setScreen(new Menu(this));
    }


    @Override
    public void dispose() {
        batch.dispose();
    }
}
