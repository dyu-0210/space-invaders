import java.awt.Color;

import objectdraw.*;
import java.util.*;

public class Shot extends ActiveObject {
	private double height;
	private double width;
	private FilledRect s;
	private boolean fromShip;
	private InvadersGroup invaders;
	private double x;
	private double y;
	private static ArrayList<Shot> shots = new ArrayList<>(); //keep track of all the shots
	private boolean active = true;
	private Ship ship;
	
	public Shot(double x, double y,
			double width, double height,
			boolean fromShip, InvadersGroup invaders, Ship ship,
			DrawingCanvas canvas) {
		this.height = height;
		this.width = width;
		this.invaders = invaders;
		this.fromShip = fromShip; //whether from ship or from invaders: affects how the shot behaves
		this.ship = ship;
		this.x = x;
		this.y = y;
		s = new FilledRect(x,y,width,height,canvas);
		if(fromShip) {
			s.setColor(Color.WHITE);
		} else s.setColor(Color.YELLOW);
		shots.add(this);
		start();
	}
	
	public double getX() {
		return x;
	}
	public double getY() {
		return y;
	}
	public double getWidth() {
		return width;
	}
	public double getHeight() {
		return height;
	}
	public boolean getActive() {
		return active;
	}
	public boolean getFromShip() {
		return fromShip;
	}
	
	public void remove() {
		active = false;
		s.hide();
	}

	public Shot collideShot() { //if shots collide, return the other one (not "this") involved in the collision/to be removed
		for (int i = 0; i < shots.size(); i++) {
			Shot one = shots.get(i);
			if (one != this && one.getActive() && one.getFromShip() != fromShip) {
				if (x - 4 <= one.getX() + one.getWidth() && x + width + 4 >= one.getX()
						&& y <= one.getY() + one.getHeight() && y + height >= one.getY()) {
					return one;
				}
			}
		}
		return null;
	}
	
	public void run() {
		while(active) {
			if(fromShip) { //fired by ship
				s.move(0,-10);
				y -= 10;
				if (s.getY() + height < 0) { //leaves the screen
					break;
				}
				Invader i = invaders.overlaps(this); //hits an invader
				if(i != null) {
					i.getHit();
					break;
				}
			} else { //fired by invader
				s.move(0, 10);
				y += 10;
				if(ship != null && ship.overlaps(this)) { //hits a ship
					ship.getHit();
					break;
				}
			}
			Shot one = collideShot(); //shots cancel
			if(one != null) {
				one.remove();
				break;
			}
			pause(30);
		}
		remove();
	}
}