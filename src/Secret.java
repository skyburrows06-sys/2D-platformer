import java.awt.Color;
import javax.swing.JPanel;
import Textures.*;

public class Secret extends JPanel
{
	int width;
	int height;
	int x;
	int y;
	boolean claimed = false;
	
	Secret(int w, int h, int lx, int ly)
	{
		w *= 64;
		h *= 64;
		lx *= 64;
		ly *= 64;
		 
		this.setSize(w,h);
		this.setBackground(new Color(0,0,0,0));
		this.setLocation(lx,ly);
		width = w;
		height = h;
		x = lx;
		y = ly;
		GameFrame.addToSecretArray(this);
	}
}