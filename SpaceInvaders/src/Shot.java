import java.awt.Color;

import objectdraw.*;

public class Shot extends ActiveObject {
	private double height;
	private double width;
	private FilledRect s;
	private boolean fromShip;
	private InvadersGroup invaders;
	private double x;
	private double y;
	
	private Ship ship;
	
	public Shot(double x, double y,
			double width, double height,
			boolean fromShip, InvadersGroup invaders, Ship ship,
			DrawingCanvas canvas) {
		this.height = height;
		this.width = width;
		this.invaders = invaders;
		this.fromShip = fromShip;
		this.ship = ship;
		this.x = x;
		this.y = y;
		this.ship = ship;
		s = new FilledRect(x,y,width,height,canvas);
		if(fromShip) {
			s.setColor(Color.WHITE);
		} else s.setColor(Color.YELLOW);
		start();
	}
	
	public double getX() {
		return x;
	}
	public double getY() {
		return y;
	}
	
	public void run() {
		while(true) {
			if(fromShip) {
				s.move(0,-10);
				y -= 10;
				if (s.getY() + height < 0) {
					s.removeFromCanvas();
					break;
				}
				Invader i = invaders.overlaps(this);
				if(i!=null) {
					i.getHit();
					s.removeFromCanvas();
					break;
				}
			} else {
				s.move(0, 10);
				y += 10;
				
				if(ship != null && ship.overlaps(this)) {
					ship.getHit();
					s.removeFromCanvas();
				}
				
				//to-do: make the alien shots able to hit the ship
			}
			
			pause(50);
		}
	}
}