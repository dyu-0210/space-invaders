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
			if(ship.getX() + x + ship.getWidth() > 0) {
				System.out.print("a");
				ship.move(-ship.getX(), 0);
			} else if(ship.getX() + x -ship.getWidth() < canvas.getWidth()) {
				ship.move(canvas.getWidth()-ship.getX()-ship.getWidth(), 0);
			}
			if((ship.getX() + x >= 0) && (ship.getX() + x <= canvas.getWidth()-ship.getWidth())) {
				
				System.out.println(ship.getX()+x);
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
		/* finish 
		 * 
		 */
	}
	
	public void run() {
		while(alive) {
			move(dir);
			ship.sendToFront();
			pause(2);
		}
	}
}
