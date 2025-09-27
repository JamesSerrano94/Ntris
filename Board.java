// Author James Serrano
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.Timer;               // Swing timer (not java.util.Timer)
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;
import java.awt.Color;
import java.util.Random;

public class Board extends JPanel implements KeyListener{
    
    private Timer looper;
    private FixedPolyominoeArray polyominos;
    private int[][] boardArray;
    private int[][] currentPiece;
    private Random rand;
    private int x1, x2, y1, y2, score, width, n;
    private double tick;
    private JLabel scoreLabel;


    public Board(FixedPolyominoeArray polyominos, int n) {

        this.n = n;
        this.polyominos = polyominos;
        this.boardArray = new int[4 * n + 4][2 * n + 2];
        this.width = 300 /(2 * n + 2);
        this.currentPiece = null;
        this.rand = new Random();
        this.tick = 1000.0;
        this.score = 0;
        this.scoreLabel = new JLabel("Score: \n0");

        scoreLabel.setText("Score: \n" + this.score);

        this.looper = new Timer((int)(this.tick), new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                moveDown();
                repaint();
            }
        });
        this.looper.start();
    }



    public void drawBoard(int[][] boardArray, Graphics g){
        for (int i = 0; i < boardArray.length; i++){
            for (int j = 0; j < boardArray[0].length; j++){
                if (boardArray[i][j] <= 0){
                    g.setColor(Color.WHITE);}
                if (boardArray[i][j] == 1){
                    g.setColor(Color.RED);}
                if (boardArray[i][j] >= 2){
                    g.setColor(Color.BLUE);}
                g.fillRect(j * this.width, i * this.width, this.width, this.width);
                g.setColor(Color.BLACK);
                g.drawRect(j * this.width, i * this.width, this.width, this.width);

            }

        }
    }

    public void eraseCurrentPiece(){

        for (int i = this.y1; i < this.y2; i++){
            for (int j = this.x1; j < this.x2; j++){
                this.boardArray[i][j] -= this.currentPiece[i - this.y1][j - this.x1];}
        }

        return;        
    }

    public void paintCurrentPiece(){

        for (int i = this.y1; i < this.y2; i++){
            for (int j = this.x1; j < this.x2; j++){
                this.boardArray[i][j] += this.currentPiece[i - this.y1][j - this.x1];}
        }

        return;        
    }

    public Boolean isValidMoveDown(){

        if (this.y2 == (4 * this.n + 4)){
            return false;}

        for (int i = this.y1; i < this.y2; i++){
            for (int j = this.x1; j < this.x2; j++){
                if ((this.currentPiece[i - this.y1][j - this.x1] == 1) && (this.boardArray[i + 1][j] == 2)){
                    return false;}
            }
        }

        return true;        
    }

    public Boolean isRowFull(int[] row){

        for (int i = 0; i < row.length; i++){
            if (row[i] != 2){
                return false;}
        }

        return true;
    }

    public void removeRow(int index){

        for (int i = index; i > 0; i--){
            this.boardArray[i] = this.boardArray[i - 1];}

        this.boardArray[0] = new int[this.boardArray[0].length];
    }

    public void removeRows(){

        int level = 0;

        for (int i = 0; i < this.boardArray.length; i++){
            if (isRowFull(this.boardArray[i]) == true){
                removeRow(i);
                this.score += 1;
                scoreLabel.setText("Score: \n" + this.score);
                level = (int)(this.score / 10);
                this.tick = 1000.0 * Math.pow(0.9, (double)(level));
                this.looper = new Timer((int)(this.tick), new ActionListener(){
                    @Override
                    public void actionPerformed(ActionEvent e){
                        moveDown();
                        repaint();}
                });
                this.looper.start();
            }
        }

        return;
    }

    public void plantPiece(){

        for (int i = this.y1; i < this.y2; i++){
            for (int j = this.x1; j < this.x2; j++){
                this.boardArray[i][j] += this.currentPiece[i - this.y1][j - this.x1];}
        }

        this.currentPiece = null;

        removeRows();

        return;
    }

    public Boolean isValidRotate(){

        int height = this.y2 - this.y1;
        int width = this.x2 - this.x1;

        if ((this.x1 + height) > (this.n * 2 + 2) || (this.y1 + width) > (this.n * 4 + 4)){
            return false;}

        for (int i = 0; i < height; i++){
            for (int j = 0; j < width; j++){
                if ((this.currentPiece[i][j] == 1) && (this.boardArray[this.y1 + j][this.x1 + height - i - 1] == 2)){
                    return false;}
            }
        }

        return true;        
    }

    public int[][] rotatePiece(int[][] currentPiece){

        int[][] newPiece = new int[this.x2 - this.x1][this.y2 - this.y1];
        for (int i = this.y1; i < this.y2; i++){
            for (int j = this.x1; j < this.x2; j++){
                newPiece[this.x2 - j - 1][i - this.y1] = currentPiece[i - this.y1][j - this.x1];
            }
        }

        return newPiece;
    }

    public void rotate(){

        if (isValidRotate() == false){
            return;
        }

        eraseCurrentPiece();
        this.currentPiece = rotatePiece(this.currentPiece);
        this.x2 = this.x1 + this.currentPiece[0].length;
        this.y2 = this.y1 + this.currentPiece.length;
        paintCurrentPiece();

        return;
    }

    public Boolean isValidMoveRight(){

        if (this.x2 >= (this.n * 2 + 2)){
            return false;}

        for (int i = this.y1; i < this.y2; i++){
            for (int j = this.x1; j < this.x2; j++){
                if ((this.currentPiece[i - this.y1][j - this.x1] == 1) && (this.boardArray[i][j + 1] == 2)){
                    return false;}
            }
        }

        return true;        
    }

    public void moveRight(){

        if (isValidMoveRight() == false){
            return;
        }

        eraseCurrentPiece();
        this.x1 += 1;
        this.x2 += 1;
        paintCurrentPiece();

        return;
    }

    public Boolean isValidMoveLeft(){

        if (this.x1 == 0){
            return false;}

        for (int i = this.y1; i < this.y2; i++){
            for (int j = this.x1; j < this.x2; j++){
                if ((this.currentPiece[i - this.y1][j - this.x1] == 1) && (this.boardArray[i][j - 1] == 2)){
                    return false;}
            }
        }

        return true;        
    }

    public void moveLeft(){

        if (isValidMoveLeft() == false){
            return;
        }
        
        eraseCurrentPiece();
        this.x1 -= 1;
        this.x2 -= 1;
        paintCurrentPiece();
        

        return;
    }

    public void moveDown(){

        if (this.currentPiece == null){
            return;
        }

        if (isValidMoveDown() == false){
            plantPiece();
            return;
        }

        eraseCurrentPiece();
        this.y1 += 1;
        this.y2 += 1;
        paintCurrentPiece();

        return;
    }

    public void checkValidNewPiece(){

        for (int i = this.y1; i < this.y2; i++){
            for (int j = this.x1; j < this.x2; j++){
                if (this.boardArray[i][j] > 2){
                    System.exit(0);}
            }
        }

        return;
    }

    public void createNewPiece(){

        int index = this.rand.nextInt(this.polyominos.size);
        this.currentPiece = this.polyominos.data[index];
        this.x1 = this.n + 1 - (this.currentPiece[0].length / 2);
        this.x2 = this.x1 + this.currentPiece[0].length;
        this.y1 = 0;
        this.y2 = this.currentPiece.length;

        for (int i = this.y1; i < this.y2; i++){
            for (int j = this.x1; j < this.x2; j++){
                this.boardArray[i][j] += this.currentPiece[i - y1][j - x1];}
        }

        checkValidNewPiece();

        return;
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        if (currentPiece == null){
            createNewPiece();}
        drawBoard(this.boardArray, g);
        g.drawString("Score: \n" + this.score, 300, 300);
    }
    @Override public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        switch (code){
            case KeyEvent.VK_DOWN:
                moveDown();
                repaint();
                break;
            case KeyEvent.VK_LEFT:
                moveLeft();
                repaint();
                break;
            case KeyEvent.VK_RIGHT:
                moveRight();
                repaint();
                break;
            case KeyEvent.VK_SPACE:
                rotate();
                repaint();
                break;
            
        }
    }
    @Override public void keyReleased(KeyEvent e) { /* no-op for now */ }
    @Override public void keyTyped(KeyEvent e) {}
}