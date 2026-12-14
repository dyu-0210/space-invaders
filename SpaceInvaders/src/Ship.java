import java.awt.Image;
import objectdraw.*;

public class Ship extends ActiveObject implements Shootable {
	
	private VisibleImage ship;
	private boolean alive = true;
	private DrawingCanvas canvas;
	private Shot shot;
	
	private double dir;
	
	
	public Ship(Image i, double width, double height, DrawingCanvas canvas) {
		
		this.canvas = canvas;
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
	}
	
	public boolean checkAlive() {
		return alive;
	}
	
	public void shoot() {
		shot = new Shot(ship.getX() + 0.5 * ship.getWidth(), ship.getY(), 3, 17, true, canvas);
	}
	
	public void run() {
		while(alive) {
			move(dir);
			ship.sendToFront();
			pause(10);
		}
	}
}
