import java.awt.Image;
import objectdraw.*;

public class Ship extends ActiveObject implements Shootable {
	
	private VisibleImage ship;
	private boolean alive = true;
	private DrawingCanvas canvas;
	private Shot shot;
	private InvadersGroup invaders;
	private double dir;
	private int shotWidth = 3;
	private int shotHeight = 17;
	private double shipWidth;
	private double shipHeight;
	
	
	public Ship(Image i, double width, double height, InvadersGroup invaders, DrawingCanvas canvas) {
		this.invaders = invaders;
		this.canvas = canvas;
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
		ship.removeFromCanvas();
	}
	
	public boolean checkAlive() {
		return alive;
	}
	
	public boolean overlaps(Shot shot) {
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
		shot = new Shot(ship.getX() + 0.5 * ship.getWidth(), ship.getY(), shotWidth, shotHeight, true, invaders, this, canvas);
	}
	
	public void run() {
		while(alive) {
			move(dir);
			ship.sendToFront();
			pause(10);
		}
	}
}
