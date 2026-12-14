import java.awt.Color;

import objectdraw.*;
//qwergwerger
public class Shot extends ActiveObject {
	private FilledRect s;
	private boolean fromShip;
	
	public Shot(double x, double y,
			double width, double height,
			boolean fromShip,
			DrawingCanvas canvas) {
		this.fromShip = fromShip;
		s = new FilledRect(x,y,width,height,canvas);
		if(fromShip) {
			s.setColor(Color.WHITE);
		} else s.setColor(Color.YELLOW);
		start();
	}
	
	public Location getLocation() {
		return s.getLocation();
	}
	
	public double getWidth() {
		return s.getWidth();
	}
	
	public double getHeight() {
		return s.getHeight();
	}
	
	public void run() {
		while(true) {
			if(fromShip) {
				s.move(0,-20);
			} else s.move(0, 20);
			pause(50);
		}
	}
}