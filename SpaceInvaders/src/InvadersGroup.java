import java.awt.Image;
import objectdraw.*;

public class InvadersGroup extends ActiveObject {
	
	private DrawingCanvas canvas;
	
	public InvadersGroup(int rows, int cols, DrawingCanvas canvas) {
		this.canvas = canvas;
		Invader[][] invaders = new Invader[rows][cols];
	}
	
}
