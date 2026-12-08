import java.awt.Image;
import objectdraw.*;

public class Invader {
	
	private VisibleImage invader;
	private boolean alive = true;
	private DrawingCanvas canvas;
	private double dir;
	
	
	public Invader(Image i, double x, double y, double width, double height, DrawingCanvas canvas) {
		
		this.canvas = canvas;
		invader = new VisibleImage(i, x, y, width, height, canvas);
		
	}
	
	public Location move(double x) {
		if(alive) {
			if((invader.getX() + x >= 0) && (invader.getX() + x <= canvas.getWidth()-invader.getWidth())) {
		
				invader.move(x,0);
				
			} else {
				
				// NEED TO FIX WHEN THE INVADERS HIT THE WALL
				
				invader.move(-x, 0);
			}
		}
		return invader.getLocation();
	}
	
	public void setDir(double dir) {
		this.dir = dir;
	}
	
	public void getHit() {
		alive = false;
		invader.removeFromCanvas();
	}
	
	public Location getLocation() {
		return invader.getLocation();
	}
	
	public boolean checkAlive() {
		return alive;
	}

}
