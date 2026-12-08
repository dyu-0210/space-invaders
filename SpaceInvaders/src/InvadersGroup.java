import java.awt.Image;
import objectdraw.*;

public class InvadersGroup extends ActiveObject {
	
	private DrawingCanvas canvas;
	
	public InvadersGroup(Image i, int rows, int cols, DrawingCanvas canvas) {
		this.canvas = canvas;
		Invader[][] invaders = new Invader[rows][cols];
		for(int e = 0; e<rows; e++) {
			for(int j = 0; j<cols; j++) {
				int choice = (int) (Math.random() * 7 + 0.5);
				String imageName = "invader" + choice + ".png";
				invaders[e][j] = new Invader(i,50*e,50*j,50,50,canvas);
			}
		}
	}
	
}
