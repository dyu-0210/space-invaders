import java.awt.Image;
import objectdraw.*;

public class InvadersGroup extends ActiveObject {
	
	private DrawingCanvas canvas;
	private int rows;
	private int cols;
	private int size = 40;
	private int count = 1;
	private int shotWidth = 3;
	private int shotHeight = 17;

	Invader[][] invaders;
	private Ship ship;
	
	public InvadersGroup(Image[] images, int rows, int cols, DrawingCanvas canvas) {
		this.canvas = canvas;
		this.rows = rows;
		this.cols = cols;
		invaders = new Invader[rows][cols]; 
		
		for(int i = 0; i<rows; i++) {
			for(int j = 0; j<cols; j++) {
				invaders[i][j] = new Invader(images[i],(size+5)*j,(size+5)*i,size,size,canvas);
			}
		}
		start();
	}
	
	public void moveInvader(Invader i) {
		i.move(size+4, count);
	}
	
	public Invader overlaps(Shot shot) {
		for(int i = 0; i<rows; i++) {
			for(int j = 0; j<cols; j++) {
				if(invaders[i][j].checkAlive()) {
					double x = invaders[i][j].getLocation().getX();
					double y = invaders[i][j].getLocation().getY();
					double shotX = shot.getX();
					double shotY = shot.getY();
					
					if(x + size >= shotX && x<= shotX + shotWidth && y + size >= shotY && y<= shotY + shotHeight) {
						return invaders[i][j];
					}
				}
			}
		}
		return null;
	}
	public int getNumInvaders() {
		return rows*cols;
	}

	public int getNumAlive() {
		int alive = 0;
		for(int i = 0; i < rows; i++) {
			for(int j = 0; j < cols; j++) {
				if(invaders[i][j].checkAlive()) { alive++; }
			}
		}
		return alive;
	}
	public void provideShip(Ship ship) {
		this.ship = ship;
	}
	public void shoot(Invader i) {
		if(ship != null) {
			Shot shot = new Shot(i.getLocation().getX() + 0.5 * size, i.getLocation().getY(), shotWidth, shotHeight, false, this, ship, canvas);
		}
	}
	
	public boolean checkCol(int row, int col) {
		if(!invaders[row][col].checkAlive()) return false;
		if(row == rows) return true; //last row originally
		for(int i = row + 1; i<invaders.length; i++) { //not last row originally
			if(invaders[i][col].checkAlive()) return false;
		}
		return true;
	}
	
	public void run() {
		while(true) {
			for(int i = 0; i < rows; i ++) {	
				for(int j = 0; j < cols; j++) {
					moveInvader(invaders[i][j]);
					double chance = Math.random();
					if(chance>0.925 && checkCol(i,j)) {
						shoot(invaders[i][j]);
					}
				}
			}
			count++;
			pause(750-5*count); //invaders get faster as they move downwards
		}
	}
	
}
