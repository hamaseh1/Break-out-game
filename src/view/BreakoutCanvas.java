package view;
import acm.graphics.GCanvas;
import acm.graphics.GOval;
import acm.graphics.GRect;
import acm.graphics.GRoundRect;
import acm.graphics.GLabel;
import model.GameModel;
import model.Paddle;
import model.Ball;
import model.Brick;
import java.awt.Color;

public class BreakoutCanvas extends GCanvas {
    private GameModel gameModel;
    private GRoundRect paddleShape;
    private GOval ballShape;
    private GRoundRect[][] brickShape;
    private GRect rect;
    private GLabel livesLabel;
    private GLabel gameOverLabel;
    private GLabel scoresLabel;
    private GLabel finalScoreLabel;
    private GLabel highScoreLabel;
    private GLabel pausedLabel;
    private GLabel winLabel;
    private GLabel restartLabel;
    private int highScore;
    public BreakoutCanvas(GameModel model){
        this.gameModel = model;
        setBackground(Color.decode("#25243A"));
        Paddle paddle = gameModel.getPaddle();
        Ball ball = gameModel.getBall();
        Brick[][] bricks = gameModel.getBricks();
        brickShape = new GRoundRect[5][8];
        paddleShape = new GRoundRect(paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight(), 20, 20);
        paddleShape.setColor(Color.decode("#E9A5C8"));
        paddleShape.setFilled(true);
        ballShape = new GOval(ball.getX(), ball.getY(), ball.getSize(), ball.getSize());
        ballShape.setColor(Color.decode("#E9C78D"));
        ballShape.setFilled(true);
        rect = new GRect(0, 0, 800, 35);
        rect.setColor(Color.decode("#45415E"));
        rect.setFilled(true);
        livesLabel = new GLabel("lives : "  + gameModel.getLives(), 20, 25);
        scoresLabel = new GLabel("Score : " + gameModel.getScore(), 180, 25);
        livesLabel.setColor(Color.decode("#E9A5C8"));
        scoresLabel.setColor(Color.decode("#E9C78D"));
        scoresLabel.setFont("Monospaced-bold-18");
        livesLabel.setFont("Monospaced-bold-18");
        add(paddleShape);
        add(ballShape);
        add(rect);
        add(livesLabel);
        add(scoresLabel);
        updateLivesLabel();
        for( int r = 0; r < 5; r ++){
            for(int c = 0; c < 8; c ++){
                if(bricks[r][c].isActive() == true){
                    brickShape[r][c] = new GRoundRect(bricks[r][c].getX(), bricks[r][c].getY(), bricks[r][c].getWidth(), bricks[r][c].getHeight() ,5, 5);
                    if(bricks[r][c].getHitPoints() == 2){
                        if (r == 0){
                            brickShape[r][c].setColor(Color.decode("#A84D7D"));
                        }
                        else if (r == 1) {
                        brickShape[r][c].setColor(Color.decode("#5750A5"));
                        }
                        else if (r == 2) {
                            brickShape[r][c].setColor(Color.decode("#344FA8"));
                        }
                        else if (r == 3) {
                            brickShape[r][c].setColor(Color.decode("#27847F"));
                        }
                        else if (r == 4) {
                            brickShape[r][c].setColor(Color.decode("#A77C32"));
                        }

                    }
                    else {
                        if (r == 0) {
                            brickShape[r][c].setColor(Color.decode("#E9A5C8"));
                        }
                        else if (r == 1) {
                            brickShape[r][c].setColor(Color.decode("#A9A4E8"));
                        }
                        else if (r == 2) {
                            brickShape[r][c].setColor(Color.decode("#8298E8"));
                        }
                        else if (r == 3) {
                            brickShape[r][c].setColor(Color.decode("#82D6D0"));
                        }
                        else if (r == 4) {
                            brickShape[r][c].setColor(Color.decode("#E9C78D"));
                        }
                    }
                    brickShape[r][c].setFilled(true);
                    add(brickShape[r][c]);  
                }

            }
        }
    }
    public void updatePaddle(){
        paddleShape.setLocation(gameModel.getPaddle().getX(),gameModel.getPaddle().getY());
    }
    public void updateBall(){
        ballShape.setLocation(gameModel.getBall().getX(), gameModel.getBall().getY());
    }
    public void removeBrick(int r, int c){
        remove(brickShape[r][c]);
        
    }
    public void damageBrick(int r, int c){
        if (r == 0) {
            brickShape[r][c].setColor(Color.decode("#E9A5C8"));
        }
        else if (r == 1) {
            brickShape[r][c].setColor(Color.decode("#A9A4E8"));
        }
        else if (r == 2) {
            brickShape[r][c].setColor(Color.decode("#8298E8"));
        }
        else if (r == 3) {
            brickShape[r][c].setColor(Color.decode("#82D6D0"));
        }
        else if (r == 4) {
            brickShape[r][c].setColor(Color.decode("#E9C78D"));
        }

    }
    public void updateLivesLabel(){
        if(gameModel.getLives() == 3){
            livesLabel.setColor(Color.decode("#82D6D0"));
        }
        else if(gameModel.getLives() == 2){
            livesLabel.setColor(Color.decode("#F4D35E"));
        }
        else if(gameModel.getLives() == 1){
            livesLabel.setColor(Color.decode("#F05B65"));
        }
        else {
            livesLabel.setColor(Color.decode("#77718F"));
        }
        livesLabel.setLabel("lives ❤️ : " + gameModel.getLives());
    }
    public void showGameOver(){
        gameOverLabel = new GLabel("GAME OVER", 0, 300);
        gameOverLabel.setColor(Color.decode("#E9A5C8"));
        gameOverLabel.setFont("Monospaced-bold-48");
        gameOverLabel.setLocation((800 - gameOverLabel.getWidth()) / 2, 300);
        add(gameOverLabel);
        restartLabel = new GLabel("Press R to restart", 0, 0);
        restartLabel.setColor(Color.decode("#A9A4E8"));
        restartLabel.setFont("Monospaced-bold-18");
        restartLabel.setLocation((800 - restartLabel.getWidth()) / 2, 390);
        add(restartLabel);
    }
    public void showScores(){
        scoresLabel.setLabel("Score : " + gameModel.getScore());
    }
    public void finalScore(){
        finalScoreLabel = new GLabel("Final Score : " + gameModel.getScore(), 0, 330);
        finalScoreLabel.setFont("Monospaced-bold-20");
        finalScoreLabel.setColor(Color.decode("#E9C78D"));
        finalScoreLabel.setLocation((800 - finalScoreLabel.getWidth()) / 2, 340);
        add(finalScoreLabel);
    }
    public void showPaused(){
        pausedLabel = new GLabel("PAUSED", 0, 300);
        pausedLabel.setFont("Monospaced-bold-36");
        pausedLabel.setColor(Color.decode("#A9A4E8"));
        pausedLabel.setLocation((800 - pausedLabel.getWidth()) / 2, 300);
        add(pausedLabel);
    }
    public void removePaused(){
        remove(pausedLabel);
    }
    public void highScore(int highscore){
        this.highScore = highscore;
        highScoreLabel = new GLabel("High Score : " + highscore, 0, 0);
        highScoreLabel.setColor(Color.decode("#E9C78D"));
        highScoreLabel.setFont("Monospaced-bold-18");
        highScoreLabel.setLocation(800 - highScoreLabel.getWidth() - 20, 25);
        add(highScoreLabel);
    }
    public void showHighScore(int highscore){
        this.highScore = highscore;
        highScoreLabel.setLabel("High Score : " + highscore);
        highScoreLabel.setLocation(800 - highScoreLabel.getWidth() - 20, 25);
    }
    public void showWin(){
        winLabel = new GLabel("VICTORY!", 0, 300);
        winLabel.setFont("Monospaced-bold-36");
        winLabel.setColor(Color.decode("#82D6D0"));
        winLabel.setLocation((800 - winLabel.getWidth()) / 2, 300);
        add(winLabel);
        restartLabel = new GLabel("Press R to restart", 0, 0);
        restartLabel.setColor(Color.decode("#A9A4E8"));
        restartLabel.setFont("Monospaced-bold-18");
        restartLabel.setLocation((800 - restartLabel.getWidth()) / 2, 390);
        add(restartLabel);
    }
    public void resetCanvas(){
        removeAll();
        Paddle paddle = gameModel.getPaddle();
        Ball ball = gameModel.getBall();
        Brick[][] bricks = gameModel.getBricks();
        brickShape = new GRoundRect[5][8];
        paddleShape = new GRoundRect(paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight(), 20, 20);
        paddleShape.setColor(Color.decode("#E9A5C8"));
        paddleShape.setFilled(true);
        ballShape = new GOval(ball.getX(), ball.getY(), ball.getSize(), ball.getSize());
        ballShape.setColor(Color.decode("#E9C78D"));
        ballShape.setFilled(true);
        rect = new GRect(0, 0, 800, 35);
        rect.setColor(Color.decode("#45415E"));
        rect.setFilled(true);
        livesLabel = new GLabel("lives : "  + gameModel.getLives(), 20, 25);
        scoresLabel = new GLabel("Score : " + gameModel.getScore(), 180, 25);
        livesLabel.setColor(Color.decode("#E9A5C8"));
        scoresLabel.setColor(Color.decode("#E9C78D"));
        scoresLabel.setFont("Monospaced-bold-18");
        livesLabel.setFont("Monospaced-bold-18");
        add(paddleShape);
        add(ballShape);
        add(rect);
        add(livesLabel);
        add(scoresLabel);
        updateLivesLabel();
        for( int r = 0; r < 5; r ++){
            for(int c = 0; c < 8; c ++){
                if(bricks[r][c].isActive() == true){
                    brickShape[r][c] = new GRoundRect(bricks[r][c].getX(), bricks[r][c].getY(), bricks[r][c].getWidth(), bricks[r][c].getHeight(), 5, 5);
                    if(bricks[r][c].getHitPoints() == 2){
                        if (r == 0){
                            brickShape[r][c].setColor(Color.decode("#C96F9F"));
                        }
                        else if (r == 1) {
                        brickShape[r][c].setColor(Color.decode("#7770C5"));
                        }
                        else if (r == 2) {
                            brickShape[r][c].setColor(Color.decode("#526FCB"));
                        }
                        else if (r == 3) {
                            brickShape[r][c].setColor(Color.decode("#43AAA5"));
                        }
                        else if (r == 4) {
                            brickShape[r][c].setColor(Color.decode("#C49B52"));
                        }

                    }
                    else {
                        if (r == 0) {
                            brickShape[r][c].setColor(Color.decode("#E9A5C8"));
                        }
                        else if (r == 1) {
                            brickShape[r][c].setColor(Color.decode("#A9A4E8"));
                        }
                        else if (r == 2) {
                            brickShape[r][c].setColor(Color.decode("#8298E8"));
                        }
                        else if (r == 3) {
                            brickShape[r][c].setColor(Color.decode("#82D6D0"));
                        }
                        else if (r == 4) {
                            brickShape[r][c].setColor(Color.decode("#E9C78D"));
                        }
                    }
                    brickShape[r][c].setFilled(true);
                    add(brickShape[r][c]);
                }

            }
        }
        highScoreLabel = new GLabel("High Score : " + this.highScore, 0, 0);
        highScoreLabel.setColor(Color.decode("#E9C78D"));
        highScoreLabel.setFont("Monospaced-bold-18");
        highScoreLabel.setLocation(800 - highScoreLabel.getWidth() - 20, 25);
        add(highScoreLabel);
    }


}
