import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Platform extends JPanel
{	
	int width;
	int height;
	int x;
	int y;
	
	Platform(int w, int h, int lx, int ly, String texture )
	{
		w *= 64;
		h *= 64;
		lx *= 64;
		ly *= 64;
		
		this.setSize(w,h);
		this.setLayout(new BorderLayout());
		this.add(new JLabel(new ImageIcon("src\\Textures\\"+texture)),BorderLayout.NORTH);
		this.setBackground(new Color(0,0,0,0));
		this.setLocation(lx,ly);
		width = w;
		height = h;
		x = lx;
		y = ly;
		GameFrame.addToPlatformArray(this);
	}
}