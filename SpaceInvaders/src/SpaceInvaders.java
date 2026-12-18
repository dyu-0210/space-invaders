import objectdraw.*;
import java.awt.*;
import java.awt.event.*;

/*
 * 1. Why do you think SpaceInvaders was such a successful video game?
 * 
It was a very straightforward game with simple arrow key-based controls. There is also
 a very straightforward build-up, with invaders increasing both the speed at which they 
 move and the frequency of their shots. The player has to think about not shooting as many 
 shots as possible, but also dodging the shots from the invaders. This made the game easy 
 to learn but challenging to master. 
 
2. In the original version of SpaceInvaders, there were 3 bases that separated the invaders
 from the player’s ship. These bases would slowly get consumed when they took fire from 
 either direction (see https://www.youtube.com/watch?v=UZlEXl9xgR8) 
 How would you extend your program to include these bases?
 
Create a Base class made up of multiple FilledRects. Store those FilledRects in an ArrayList. 
During the run() loop in the Shot class, check if a Shot (either from an Invader or from a player)
touches one of those FilledRects using a method b.overlaps(Shot s), where b is a Base. If it does,
remove that FilledRect from the canvas, and remove the Shot from the canvas too (the while loop 
breaks after it hits a base). 

3. The original version of SpaceInvaders also included UFOs that appeared periodically at the top 
of the screen. These enemies made a single pass across the screen before disappearing, and they never
shot at the user (again, see the YouTube video linked above). If one of these UFOs made it across 
the screen successfully, the protective bases mentioned in the previous question were immediately 
destroyed. How might you implement this feature?
 
In the Base class, construct a method called destroy() that completely removes a base from the canvas.
Create a method called destroyBase() in the SpaceInvaders (WindowController) class that removes all bases
from the canvas by calling destroy() on all three bases.
Construct a UFO class that is similar to the Invader class but extends ActiveObject. It appears 
randomly at the top corner of the screen. The UFO class also takes the SpaceInvaders class in as a parameter called game. 
In the run() method, the UFO moves horizontally across the top of the screen and checks its position each step. 
If its x position exceeds the canvas width, it calls game.destroyBase() and stops. 
Otherwise, if it gets hit by a Shot (from the player), it calls getHit() and is removed from the canvas.
 */

public class SpaceInvaders extends WindowController implements KeyListener {


	// Constants for the window
	private static final int HEIGHT=800;
	private static final int WIDTH = 800;
	

	private static final int SHIP_WIDTH = 50;
	private static final int SHIP_HEIGHT = 50;
	
	private static final int shotCooldown = 300;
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
		
		canvas.clear(); //might be redundant
		FilledRect background = new FilledRect(0,0,WIDTH, HEIGHT, canvas);
		background.setColor(Color.BLACK);
		
		
		caption = new Text("Click to start game:", 150, 300+50, canvas);
		caption.setColor(Color.WHITE);
		caption.setFontSize(50);
		
		
		requestFocus();
		addKeyListener(this);
		canvas.addKeyListener(this);
		

		
	}
	

	
	public void onMouseClick(Location l) {
		if(!running) { //click to (re)start
			canvas.clear();
			running = true; //ship and invaders start moving
			FilledRect background = new FilledRect(0,0,WIDTH, HEIGHT, canvas);
			background.setColor(Color.BLACK); //have to remake background and caption (doesnt have to be here but it is now)
			
			black = new FilledRect(0,0,WIDTH, HEIGHT, canvas);
			black.setColor(Color.BLACK);
			black.hide();
			
			
			Image[] invaderImage1 = {getImage("invader1.png"),getImage("invader2.png"),getImage("invader3.png"),getImage("invader4.png"),getImage("invader5.png"),getImage("invader6.png"),getImage("invader7.png")};
			invaders = new InvadersGroup(invaderImage1,7,9,this, canvas);
			
			Image shipImage = getImage("ship.png");
			ship = new Ship(shipImage, SHIP_WIDTH, SHIP_HEIGHT, invaders, this, canvas);
			
			invaders.provideShip(ship);
			
			t = new Text("", 100,300,canvas); //either game over or you won
			t.setFontSize(50);
			t.setColor(Color.RED);
			t.hide();
			
			caption = new Text("Click to start game:", 150, 300+50, canvas);
			caption.setColor(Color.WHITE);
			caption.setFontSize(50);
			caption.hide();
			
		}
	}
	
	
	// Handle the arrow keys by telling the ship to go in the direction of the arrow.
	public void keyTyped(KeyEvent e)
	{
		if(ship != null && ship.checkAlive()) {
			if ( e.getKeyCode() == KeyEvent.VK_SPACE ||e.getKeyCode() == KeyEvent.VK_UP ) {
				long now = System.currentTimeMillis();
				if(now - lastShotTime > shotCooldown) {
					ship.shoot();
					lastShotTime = now; //limit fire rate
				}
			
				    // insert code to handle press of up arrow or space bar
				}
			else if (e.getKeyCode() == KeyEvent.VK_LEFT ) {
				
				ship.setDir(-2);

			    // insert code to handle press of left arrow

			} else if ( e.getKeyCode() == KeyEvent.VK_RIGHT ) {
				
				ship.setDir(2);
				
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
	
	public void gameOver() { //freeze/hide all unused objects, calculate/display score, kill invaders to avoid issues with replaying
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
			caption.setText("Click to restart");
			caption.move(-50, 100);
			
			t.show();
			t.sendToFront();
			caption.show();
			caption.sendToFront();
			invaders.kill();
		}
	}
	
	public boolean isRunning() {
		return running;
	}
	
    public static void main(String[] args) {
        new SpaceInvaders().startController(WIDTH, HEIGHT);
	}
	
}