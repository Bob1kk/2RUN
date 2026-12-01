package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter;
import com.badlogic.gdx.utils.ScreenUtils;
import ru.samsung.gamestudio.MyGdxGame;
public class Menu extends ScreenAdapter{
    MyGdxGame game;
    Texture backgroundTexture;
    BitmapFont font;
    GlyphLayout layout;

    public Menu (MyGdxGame game) {
        this.game = game;
        backgroundTexture = new Texture("backgrounds/menu_bg.jpg");
        layout = new GlyphLayout();
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("21028.ttf"));
        FreeTypeFontParameter parameter = new FreeTypeFontParameter();
        parameter.size = 13;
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
        ScreenUtils.clear(0.1f, 0.1f, 0.2f, 0.1f);
        game.camera.update();
        game.batch.setProjectionMatrix(game.camera.combined);

        game.batch.begin();

        game.batch.draw(backgroundTexture, 0, 0, MyGdxGame.SCR_WIDTH, MyGdxGame.SCR_HEIGHT);
        layout.setText(font, "Flappy Bird");
        float titleWidth = layout.width;
        font.draw(game.batch, layout, 440, 500);
        layout.setText(font, "Best: " + game.highScore);
        font.draw(game.batch, layout, 440 + (titleWidth - layout.width) / 2, 620);
        font.draw(game.batch, "Нажмите Пробел или Правую кнопку", 150, 200);
        game.batch.end();

        if (Gdx.input.justTouched() || Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            game.setScreen(new ScreenGame(game));
            dispose();
        }
    }

    @Override

    public void dispose() {
        backgroundTexture.dispose();
        font.dispose();
    }
}
