import java.awt.Image;
import objectdraw.*;

public class InvadersGroup extends ActiveObject {
	
	private DrawingCanvas canvas;
	private int rows;
	private int cols;
	private int size = 40;
	private int count = 1;

	Invader[][] invaders;
	
	public InvadersGroup(Image i, int rows, int cols, DrawingCanvas canvas) {
		this.canvas = canvas;
		this.rows = rows;
		this.cols = cols;
		invaders = new Invader[rows][cols];
		
		for(int e = 0; e<rows; e++) {
			for(int j = 0; j<cols; j++) {
				int choice = (int) (Math.random() * 7 + 0.5);
				String imageName = "invader" + choice + ".png";
				invaders[e][j] = new Invader(i,(size+5)*e,(size+5)*j,size,size,canvas);
			}
		}
		
		start();
	}
	
	public void moveInvader(Invader i) {
		i.move(size+4, count);
		
	}
	
	public void run() {
		while(true) {
			for(int i = 0; i < rows; i ++) {
				for(int j = 0; j < cols; j++) {
					moveInvader(invaders[i][j]);
				}
			}
			count++;
			pause(750);
		}
	}
	
}
