import java.awt.Image;
import objectdraw.*;

public class InvadersGroup extends ActiveObject {
	
	private DrawingCanvas canvas;
	private int rows;
	private int cols;
	private int size = 40;
	private int count = 1;
	private int shotWidth = 4;
	private int shotHeight = 15;
	private SpaceInvaders game;

	Invader[][] invaders;
	private Ship ship;
	
	public InvadersGroup(Image[] images, int rows, int cols, SpaceInvaders game, DrawingCanvas canvas) {
		this.canvas = canvas;
		this.game = game;
		this.rows = rows;
		this.cols = cols;
		invaders = new Invader[rows][cols];
		
		for(int i = 0; i<rows; i++) {
			for(int j = 0; j<cols; j++) {
				invaders[i][j] = new Invader(images[i],(size+9)*j,(size+10)*i,size,size,canvas);
			}
		}
		start();
	}
	
	public void hide() {
		for(int i = 0; i<rows; i++) {
			for(int j = 0; j<cols; j++) {
				invaders[i][j].hide();
			}
		}
	}
	
	public void show() {
		for(int i = 0; i<rows; i++) {
			for(int j = 0; j<cols; j++) {
				invaders[i][j].show();
			}
		}
	}
	public void moveInvader(Invader i) {
		i.move(size, count);
	}
	
	public Invader overlaps(Shot shot) { //check that shot overlaps an invader, returns which invader that is (if any)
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
	public int getNumInvaders() { //used in calculating score
		return rows*cols;
	}

	public int getNumAlive() { //used in calculating score
		int alive = 0;
		for(int i = 0; i < rows; i++) {
			for(int j = 0; j < cols; j++) {
				if(invaders[i][j].checkAlive()) alive++; 
			}
		}
		return alive;
	}
	public void provideShip(Ship ship) { //feed the ship into the invaders later in begin() since the invaders are made first
		this.ship = ship;
	}
	public void shoot(Invader i) {
		if(i.checkAlive() && ship != null && ship.checkAlive() && game.isRunning()) {
			Shot shot = new Shot(i.getLocation().getX() + 0.5 * size, i.getLocation().getY(), shotWidth, shotHeight, false, this, ship, canvas);
		}
	}
	
	public boolean checkCol(int row, int col) { //ensure that the invaders only shoot if there is not another invader diorectly in front
		if(!invaders[row][col].checkAlive()) return false;
		for(int i = row + 1; i<invaders.length; i++) { //not last row originally
			if(invaders[i][col].checkAlive()) return false;
		}
		return true;
	}
	
	public void kill() {
		for(int i = 0; i < rows; i ++) {	
			for(int j = 0; j < cols; j++) {
				invaders[i][j].getHit();
				invaders[i][j].removeFromCanvas();
					
			}
		}
	}
	public void run() {
		while(game.isRunning()) {
			boolean pastBottom = false;
			for(int i = 0; i < rows; i ++) {	
				for(int j = 0; j < cols; j++) {
					moveInvader(invaders[i][j]);
					if(ship!=null && invaders[i][j].getLocation().getY() >= ship.getLocation().getY()) {
						pastBottom = true; //check if invaders make it to the "bottom"
					}
					double chance = Math.random();
					if(chance>0.925 && checkCol(i,j)) { //shoots sometimes
						shoot(invaders[i][j]);
					}
				}
			}
			count++;
		
			pause(Math.max(750-5*count, 200)); //invaders get faster as they move downwards
			
			if(getNumAlive() <= 0 || pastBottom) { //game over if invaders make it to bottom or they all die
				game.gameOver();
				break;
			}
		}
	}
	
}