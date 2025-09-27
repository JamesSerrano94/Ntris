/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author James Serrano
 */
import java.util.*;
import java.lang.*;


import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.Timer;               // Swing timer (not java.util.Timer)
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ntris{

    public static final int WIDTH = 400, HEIGHT = 650;

    public Board board;
    public JFrame window;

    public ntris(FixedPolyominoeArray polyominos, int n){
      window = new JFrame("Ntris");
      window.setSize(WIDTH, HEIGHT);
      window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      window.setLocationRelativeTo(null);
      window.setResizable(false);
      board = new Board(polyominos, n);
      window.addKeyListener(board);
      window.add(board);
      window.setVisible(true);
    }

    public static void main(String[] args) {

		    int polyLength = Integer.parseInt(args[0]);
        
        //Creates array in chunks to not overload the system with permutations
        FixedPolyominoeArray totalList = new FixedPolyominoeArray(1, polyLength, polyLength);

        for (int i = 1; 2 * i < polyLength; i++){
            FixedPolyominoeArray subList = new FixedPolyominoeArray(1 + i, polyLength - i, polyLength);
            for (int j = 0; j < subList.size; j++) {
                    totalList.add(subList.data[j]);}
            }

        //totalList.printArray();
        new ntris(totalList, polyLength);
        }
}
