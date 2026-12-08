import java.awt.Image;
import objectdraw.*;

public class Invader {
	
	private VisibleImage invader;
	private boolean alive = true;
	private DrawingCanvas canvas;
	
	
	public Invader(Image i, double x, double y, double width, double height, DrawingCanvas canvas) {
		
		this.canvas = canvas;
		invader = new VisibleImage(i, x, y, width, height, canvas);
		
	}
	
	public Location move(double x) {
		invader.move(x, 0);
		return invader.getLocation();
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
