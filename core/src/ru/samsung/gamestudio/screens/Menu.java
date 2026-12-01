package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter;
import com.badlogic.gdx.utils.ScreenUtils;
import ru.samsung.gamestudio.MyGdxGame;
public class Menu extends ScreenAdapter{
    MyGdxGame game;
    Texture backgroundTexture;
    BitmapFont font;

    public Menu (MyGdxGame game) {
        this.game = game;
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("21028.ttf"));
        FreeTypeFontParameter parameter = new FreeTypeFontParameter();
        parameter.size = 15;
        parameter.color = Color.WHITE;
        parameter.borderWidth = 3f;
        parameter.shadowOffsetX = 3;
        parameter.shadowOffsetY = 3;
        parameter.shadowColor = new Color(0, 0, 0, 0.5f);
        parameter.borderColor = Color.BLACK;
        parameter.characters = FreeTypeFontGenerator.DEFAULT_CHARS + "йцукенгшщзхъфывапролджэячсмитьбюЙЦУКЕНГШЩЗХЪФЫВАПРОЛДЖЭЯЧСМИТЬБЮ";
        font = generator.generateFont(parameter);
        font.setColor(Color.WHITE);
        font.getData().setScale(3f);
    }

    @Override

    public void show() {

    }

    @Override

    public void render(float delta) {
        backgroundTexture = new Texture("backgrounds/menu_bg.jpg");

        ScreenUtils.clear(0.1f, 0.1f, 0.2f, 0.1f);
        game.camera.update();
        game.batch.setProjectionMatrix(game.camera.combined);

        game.batch.begin();

        game.batch.draw(backgroundTexture, 0, 0, MyGdxGame.SCR_WIDTH, MyGdxGame.SCR_HEIGHT);
        font.draw(game.batch, "Flappy Bird", 500, 500);
        font.draw(game.batch, "Нажимайте Пробел или Правую кнопку мышки", 100, 350);
        font.draw(game.batch, "для игры", 521, 280);
        game.batch.end();

        if (Gdx.input.justTouched()) {
            game.setScreen(new ScreenGame(game));
            dispose();
        }
    }

    @Override

    public void dispose() {
        font.dispose();
    }
}
