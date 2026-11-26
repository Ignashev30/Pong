package com.alex.pong;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {

    private ShapeRenderer shape;
    // BALL
    private float ballX = 1;
    private float ballY = 1;
    private final int BALL_SIZE = 15;

    // PADDLE
    private final int PADDLE_WIDTH = 70;
    private float paddleX = 1;
    private float paddleY = 31;


    // SCORE
    private static String SCORE = "Score: ";
    private int scoreNum = 0;
    private int lifes = 0;

    private BitmapFont font;
    private SpriteBatch batch;
    private float dx = 200;
    private float dy = 200;
    private final double SCALE_FACTOR = 1.1;
    private boolean gameOver = false;
    private int level = 1;

    //OBSTACLES
    private Array<Rectangle> obstacles = new Array<>();


    private final String GAME_OVER = "GAME OVER";
    private final String PRESS_SPACE = "Press space to continue";


    @Override
    public void create() {
        shape = new ShapeRenderer();
        font = new BitmapFont();
        batch = new SpriteBatch();
        paddleX = (Gdx.graphics.getWidth() - PADDLE_WIDTH) / 2f;

    }



    @Override
    public void render() {
        if(gameOver){
            gameOverScreen();
            return;
        }


        Gdx.gl.glClearColor(0.133f, 0.153f, 0.2f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);


        int w = Gdx.graphics.getWidth();
        int h = Gdx.graphics.getHeight();

        float dt = Gdx.graphics.getDeltaTime();
        ballX += dx * dt;
        ballY += dy * dt;


        // ball
        shape.begin(ShapeRenderer.ShapeType.Filled);
        shape.setColor(0.85f, 0.85f, 0.85f, 1);
        shape.rect(ballX,ballY,BALL_SIZE,BALL_SIZE);
        shape.end();
        // ball behaviour
        if (ballY <= 0) {
            lifes--;
            if (lifes > 0){
                resetGame();
            } else {
                gameOver = true;
            }
        }
        if (ballY + BALL_SIZE >= h) {
            ballY = h - BALL_SIZE;
            dy = -Math.abs(dy);
        }
        if (ballX <= 0) {
            ballX = 0;
            dx = Math.abs(dx);
        }
        if (ballX + BALL_SIZE >= w) {
            ballX = w - BALL_SIZE;
            dx = -Math.abs(dx);
        }
        if (ballX + BALL_SIZE > paddleX && ballX <  paddleX + PADDLE_WIDTH
            && ballY < paddleY + BALL_SIZE && ballY > paddleY){
            dy = Math.abs(dy);
            dy *= SCALE_FACTOR;
            dx *= SCALE_FACTOR;
            scoreNum++;
        }
        // paddle
        shape.begin(ShapeRenderer.ShapeType.Filled);
        shape.setColor(0.85f, 0.85f, 0.85f, 0.3f);
        shape.rect(paddleX, paddleY, PADDLE_WIDTH, BALL_SIZE);
        shape.end();
        // paddle behaviour
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)){
            if (paddleX > 0){
                paddleX -= 500 * dt;
            }
        }
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)){
            if(paddleX < w - PADDLE_WIDTH){
                paddleX += 500 * dt;
            }
        }

        // scoreNum
        batch.begin();
        font.draw(batch, SCORE + scoreNum, 20, h - 20 );
        batch.end();

        // end game








    }

    private void resetGame(){
        dx = 200;
        dy = 200;
        paddleX = 200;
        paddleY = 31;
        ballX = 1;
        ballY = 1;
    }


    private void gameOverScreen(){
        batch.begin();
        GlyphLayout layout = new GlyphLayout();
        layout.setText(font, PRESS_SPACE);
        float textWidth = layout.width;

        font.draw(batch, GAME_OVER, Gdx.graphics.getWidth()*0.4f, Gdx.graphics.getHeight()/2f);
        font.draw(batch, PRESS_SPACE, (Gdx.graphics.getWidth()/2) - (textWidth/2), Gdx.graphics.getHeight()*0.15f);
        batch.end();
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            lifes = 3;
            scoreNum = 0;
            resetGame();
            gameOver = false;
        }
    }

    @Override
    public void dispose() {
        shape.dispose();
    }
}


