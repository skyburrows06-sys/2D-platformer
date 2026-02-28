import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class FakeWall extends JPanel
{
	int width;
	int height;
	int x;
	int y;
	
	FakeWall(int w, int h, int lx, int ly, String texture)
	{
		w *= 64;
		h *= 64;
		lx *= 64;
		ly *= 64;
		 
		this.setSize(w,h);
		this.setLayout(new BorderLayout(1,1));
		this.add(new JLabel(new ImageIcon("src\\Textures\\"+texture)),BorderLayout.NORTH);
		this.setBackground(Color.BLACK);
		this.setLocation(lx,ly);
		width = w;
		height = h;
		x = lx;
		y = ly;
		GameFrame.addToFakeWallArray(this);
	}
}