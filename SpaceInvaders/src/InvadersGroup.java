import java.awt.Image;
import objectdraw.*;

public class InvadersGroup extends ActiveObject {
	
	private DrawingCanvas canvas;
	private int rows;
	private int cols;
	private int size = 40;
	private int count = 1;
	
	Invader[][] invaders;
	
	public InvadersGroup(Image[] i, int rows, int cols, DrawingCanvas canvas) {
		this.canvas = canvas;
		this.rows = rows;
		this.cols = cols;
		invaders = new Invader[rows][cols];
		
		for(int e = 0; e<rows; e++) {
			for(int j = 0; j<cols; j++) {
				invaders[e][j] = new Invader(i[j],(size+5)*e,(size+5)*j,size,size,canvas);
			}
		}
		start();
	}
	
	public void moveInvader(Invader i) {
		i.move(size+4, count);
		
	}
	
	public void shoot(Invader i, int row, int col) {
		Shot shot = new Shot(i.getLocation().getX() + 0.5 * size, i.getLocation().getY(), 3, 17, false, canvas);
	}
	
	public boolean checkCol(int row, int col) {
		if(col == invaders.length) return true; //last row originally
		for(int j = col + 1; j<invaders[row].length; j++) { //not last row originally
			if(invaders[row][j].checkAlive()) return false;
		}
		return true;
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
	
	public void run() {
		while(true) {
			for(int i = 0; i < rows; i ++) {
				for(int j = 0; j < cols; j++) {
					moveInvader(invaders[i][j]);
					double chance = Math.random();
					if(chance>0.925 && checkCol(i,j)) {
						shoot(invaders[i][j], i, j);
					}
				}
			}
			count++;
			pause(750-5*count); //invaders get faster as they move downwards
		}
	}
	
}
