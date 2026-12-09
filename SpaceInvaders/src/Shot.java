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
	
	public void run() {
		while(true) {
			if(fromShip) {
				s.move(0,-10);
			} else s.move(0, 10);
			pause(50);
		}
	}
}