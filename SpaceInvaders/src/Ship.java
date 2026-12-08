import java.awt.Image;
import objectdraw.*;

public class Ship extends ActiveObject implements Shootable {
	
	private VisibleImage ship;
	private boolean alive = true;
	private DrawingCanvas canvas;
	private Shot shot;
	
	
	public Ship(Image i, double width, double height, DrawingCanvas canvas) {
		
		this.canvas = canvas;
		ship = new VisibleImage(i, canvas.getWidth()/2, canvas.getHeight()-100, width, height, canvas);
		start();
	
	}
	
	public Location move(double x) {
		if(alive) {
			if(ship.getX() + x < 0) {
				ship.move(-ship.getX(), 0);
			} else if(ship.getX() + x > canvas.getWidth()) {
				ship.move(canvas.getWidth()-ship.getX()-ship.getWidth(), 0);
			} else {
				ship.move(x, 0);
			}
		}
		return ship.getLocation();
	}
	
	public Location getLocation() {
		return ship.getLocation();
	}
	
	public void getHit() {
		alive = false;
	}
	
	public boolean checkAlive() {
		return alive;
	}
	
	public void shoot() {
		/* finish 
		 * 
		 */
	}
	
	public void run() {
		while(alive) {
			
		}
	}
}
