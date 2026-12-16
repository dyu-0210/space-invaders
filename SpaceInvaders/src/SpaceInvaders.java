import objectdraw.*;
import java.awt.*;
import java.awt.event.*;

public class SpaceInvaders extends WindowController implements KeyListener {


	// Constants for the window
	private static final int HEIGHT=800;
	private static final int WIDTH = 800;
	

	private static final int SHIP_WIDTH = 50;
	private static final int SHIP_HEIGHT = 50;
	
	private static final int shotCooldown = 0;
	private long lastShotTime = 0;
	
	private boolean running;
	
	private InvadersGroup invaders;
	
	private Ship ship;
	private Text t;
	private Text caption;
	private FilledRect black;
	

	// remember whether a key is currently depressed
	private boolean keyDown;
	
	public void begin() {
		
		/* This code will make it so the window cannot be resized */
		/*
		Container c = this;
		while(! (c instanceof Frame)) {
			c = c.getParent();
		}
		((Frame)c).setResizable(false);
		*/
		FilledRect background = new FilledRect(0,0,WIDTH, HEIGHT, canvas);
		background.setColor(Color.BLACK);
		
		black = new FilledRect(0,0,WIDTH, HEIGHT, canvas);
		black.setColor(Color.BLACK);
		black.hide();
		
		
		Image[] invaderImage1 = {getImage("invader1.png"),getImage("invader2.png"),getImage("invader3.png"),getImage("invader4.png"),getImage("invader5.png"),getImage("invader6.png"),getImage("invader7.png")};
		invaders = new InvadersGroup(invaderImage1,7,9,this, canvas);
		running = true;
		
		Image shipImage = getImage("ship.png");
		ship = new Ship(shipImage, SHIP_WIDTH, SHIP_HEIGHT, invaders, this, canvas);
		invaders.provideShip(ship);
		t = new Text("", 100,300,canvas); //either game over or you won
		t.setFontSize(50);
		
		
		caption = new Text("click to start game", 300, 300+50, canvas);
		caption.setColor(Color.WHITE);
		caption.setFontSize(30);
		caption.hide();
		
		t.setColor(Color.RED);
		t.hide();
		caption.setColor(Color.BLACK);
		
		requestFocus();
		addKeyListener(this);
		canvas.addKeyListener(this);
		

		
	}
	

	
	public void onMouseClick(Location l) {
		if(!running) {
			canvas.clear();
			begin();
		}
	}
	
	
	// Handle the arrow keys by telling the ship to go in the direction of the arrow.
	public void keyTyped(KeyEvent e)
	{
		if(ship.checkAlive()) {
			if ( e.getKeyCode() == KeyEvent.VK_SPACE ||e.getKeyCode() == KeyEvent.VK_UP ) {
				long now = System.currentTimeMillis();
				if(now - lastShotTime > shotCooldown) ship.shoot();
				lastShotTime = now;
				    // insert code to handle press of up arrow or space bar
				}
			else if (e.getKeyCode() == KeyEvent.VK_LEFT ) {
				
				ship.setDir(-5);

			    // insert code to handle press of left arrow

			} else if ( e.getKeyCode() == KeyEvent.VK_RIGHT ) {
				
				ship.setDir(5);
				
				// insert code to handle press of right arrow			
	        }
		}
	}

	// Remember that the key is no longer down.
	public void keyReleased(KeyEvent e)
	{
		keyDown = false;
		if (e.getKeyCode() == KeyEvent.VK_LEFT ||
                    e.getKeyCode() == KeyEvent.VK_RIGHT ) {
			ship.setDir(0);
		    // insert code to handle key release (optional stopping of base)
		}
	}

	// Handle the pressing of the key the same as typing.
	public void keyPressed(KeyEvent e)
	{
		/*if(running && invaders.getNumAlive() == 0) {
			gameOver();
			return;
		}*/
		if (!keyDown)
		{
			keyTyped(e);
		}

		keyDown = true;
	}
	
	public void gameOver() {
		if(running) {
			running = false;
			ship.hide();
			black.show();
			black.sendToFront();
			
			if(invaders.getNumAlive() > 0) {
				int score = invaders.getNumInvaders() - invaders.getNumAlive();
				t.setText("YOU LOST. score: " + score + "/" + invaders.getNumInvaders());
			} else {
				t.setText("YOU WON.");
			}
			caption.setText("click to restart");
			
			t.show();
			t.sendToFront();
			caption.show();
			caption.sendToFront();
		}
	}
	
	public boolean isRunning() {
		return running;
	}
	
    public static void main(String[] args) {
        new SpaceInvaders().startController(WIDTH, HEIGHT);
	}
	
}