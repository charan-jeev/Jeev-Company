/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

/**
 *
 * @author charanjeevcharlie
 */
public class GamePanel extends JPanel implements Runnable{
    
    //Screen Settings
    
    final int originalTileSize =16; //16x16 tiles
    final int scale = 3;
    final int tileSize = originalTileSize * scale; // 48x48 tile
    final int maxScreenCol = 12;
    final int maxScreenRow = 16;
    final int screenWidth = tileSize* maxScreenCol;  // 576 pixels
    final int screenHeight = tileSize * maxScreenRow; // 768 pixels
    
    //FPS
    int FPS = 60;
    
    KeyHandler keyH = new KeyHandler();
    
    Thread gameThread;
    
    //set players default position
    int playerX=100;
    int playerY=100;
    int playerSpeed = 4;
    
    public GamePanel(){
        
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }
    
    public void startGameThread(){
        
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        
        double drawInterval = 1000000000/FPS;
        double nextDrawTime = System.nanoTime() +drawInterval;
        
        
        while(gameThread != null){
            
           update();
           
           repaint();
           
           
           
            try {
                double remainingTime = nextDrawTime - System.nanoTime();
                remainingTime= remainingTime/1000000;
                
                if(remainingTime < 0){
                    remainingTime = 0;
                }
                
                
                Thread.sleep((long) remainingTime);
                
                nextDrawTime += drawInterval;
                
            } catch (InterruptedException ex) {
                System.getLogger(GamePanel.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }
    
    public void update(){
        
        if(keyH.upPressed == true){
            playerY -= playerSpeed;
            
        }
        else if(keyH.downPressed == true){
            playerY += playerSpeed; 
        }
        else if(keyH.leftPressed == true){
            playerX -= playerSpeed; 
        }
        else if(keyH.rightPressed == true){
            playerX += playerSpeed; 
        }
    }
    public void paintComponent(Graphics g){
        
        super.paintComponent(g);
        
        Graphics2D g2 = (Graphics2D)g;
        
        g2.setColor(Color.white);
        
        g2.fillRect(playerX, playerY, tileSize, tileSize);
        
        g2.dispose();
    }
    
}
