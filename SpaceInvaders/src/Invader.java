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
	
	public void hide() {
		invader.hide();
	}
	
	public void show() {
		invader.show();
	}
	public Location move(double x, int y) {
		if(alive) {
			if(y%10 != 0) {
				if((y/10)%2 == 0) {
					invader.move(x, 0);
				} else {
					invader.move(-x, 0);
				}
			} else {
				invader.move(0, x);
			}
		}
		return invader.getLocation();
	}
	
	public void setDir(double dir) {
		this.dir = dir;
	}
	
	public void getHit() { //temporarily hide, wipe all invaders at gameOver()
		alive = false;
		invader.hide();
	}
	
	public Location getLocation() {
		return invader.getLocation();
	}
	
	public void removeFromCanvas() {
		try{
			invader.removeFromCanvas(); //sometimes did not work during testing
		} catch(IllegalStateException e) {
			
		}
	}
	
	public boolean checkAlive() {
		return alive;
	}

}