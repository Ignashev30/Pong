package com.alex.pong;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {

    private ShapeRenderer shape;
    private float x = 1;
    private float y = 1;
    private float speedX = 200;
    private float speedY = 200;
    private int BALL_SIZE = 15;
    private float timer = 0;

    @Override
    public void create() {
        shape = new ShapeRenderer();
    }
    @Override
    public void render() {
        Gdx.gl.glClearColor(0.133f, 0.153f, 0.2f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        float dt = Gdx.graphics.getDeltaTime();
        x += speedX * dt;
        y += speedY * dt;

        shape.begin(ShapeRenderer.ShapeType.Filled);
        shape.setColor(0.85f, 0.85f, 0.85f, 1);
        shape.rect(x,y,BALL_SIZE,BALL_SIZE);
        shape.end();

        shape.begin(ShapeRenderer.ShapeType.Filled);
        shape.setColor(0.85f, 0.85f, 0.85f, 0.3f);
        shape.rect(1, 1,70,15);
        shape.end();
        timer += Gdx.graphics.getDeltaTime();

        if (timer >= 1f) {
            System.out.println(
                "FPS: " + Gdx.graphics.getFramesPerSecond()
            );
            timer = 0;
        }

        if (y + BALL_SIZE >= Gdx.graphics.getHeight()){
            speedY = -Math.abs(speedY);
        }
        if (y <= 0){
            speedY = Math.abs(speedY);
        }
        if (x + BALL_SIZE >= Gdx.graphics.getWidth()){
            speedX = -Math.abs(speedX);
        }
        if (x <= 0){
            speedX = Math.abs(speedX);
        }


    }

    @Override
    public void dispose() {
        shape.dispose();
    }
}
