import java.awt.Image;
import objectdraw.*;

public class Ship extends ActiveObject {
	
	private VisibleImage ship;
	private boolean alive = true;
	private DrawingCanvas canvas;
	private Shot shot;
	private InvadersGroup invaders;
	private double dir;
	private int shotWidth = 4;
	private int shotHeight = 15;
	private double shipWidth;
	private double shipHeight;
	private SpaceInvaders game;
	
	public Ship(Image i, double width, double height, InvadersGroup invaders, SpaceInvaders game, DrawingCanvas canvas) {
		this.invaders = invaders;
		this.canvas = canvas;
		this.game = game;
		this.shipWidth = width;
		this.shipHeight = height;
		ship = new VisibleImage(i, canvas.getWidth()/2, canvas.getHeight()-100, width, height, canvas);
		start();
	}
	
	public Location move(double x) {
		if(alive) {
			if((ship.getX() + x >= 0) && (ship.getX() + x <= canvas.getWidth()-ship.getWidth())) {
				

				ship.move(x,0);
				
			}
		}
		return ship.getLocation();
	}
	
	public void setDir(double dir) {
		this.dir = dir;
	}
	
	public Location getLocation() {
		return ship.getLocation();
	}
	
	public void getHit() {
		alive = false;
		try {
	        ship.removeFromCanvas();
	    } catch(IllegalStateException e) { //in earlier versions removeFromCanvas() was not working. Kept in to be safe
	    }
	}
	
	public boolean checkAlive() {
		return alive;
	}
	
	public boolean overlaps(Shot shot) { //check if a shot overlaps a ship
		if(this.checkAlive()) {
			double x = ship.getX();
			double y = ship.getY();
			double shotX = shot.getX();
			double shotY = shot.getY();
			if(x + shipWidth >= shotX && x <= shotX + shotWidth && y + shipHeight >= shotY && y <= shotY + shotHeight) {
				return true;
			}
		}
		return false;
	}
	
	public void shoot() {
		if(game.isRunning()) {
			shot = new Shot(ship.getX() + 0.5 * ship.getWidth(), ship.getY(), shotWidth, shotHeight, true, invaders, this, canvas);
		}
	}
	
	public void hide() {
		ship.hide();
	}
	
	public void show() {
		ship.show();
	}
	
	public void run() {
		while(game.isRunning()) {
			if(alive) {
				move(dir);
				ship.sendToFront();
				pause(4);
			} else {
				game.gameOver(); //game over if the ship is dead
			}
		}
	}
}