import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class GameFrame extends JFrame implements KeyListener
{
	public static int x = 600;
	public static int y = 128;
	final static int square = 63;
	final static double gravity = 1.28;
	final static double XAcceleration = 1.4;
	static double YVelocity = 0;
	static double XVelocity = 2.5;
	static boolean isOnPlatform = false;
	int i = 0;
	int j = 0;
	static int floor = 576;
	static int ceiling = 64;
	static boolean leftMoveable = false;
	static boolean rightMoveable = false;
	static int secretsClaimed = 0;
	
	static JPanel star1;
	static JPanel star2;
	static JPanel star3;
	static JPanel finished;
	
	static JPanel character;
	static JPanel background;
	static ArrayList<Platform> platformListTemp = new ArrayList<>();
	static ArrayList<Platform> platformList = new ArrayList<>();
	static ArrayList<FakeWall> fakeWallList = new ArrayList<>();
	static ArrayList<DeathBlock> deathBlockList = new ArrayList<>();
	static ArrayList<Secret> secretList = new ArrayList<>();
	
	boolean jump,left,right;
	public GameFrame()
	{
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setSize(1536,816);
		this.setLayout(null);
		this.addKeyListener(this);
        this.setResizable(false);
		
		star1 = new JPanel();
		star1.setBounds(4,4,56,56);
		star1.setLayout(new BorderLayout());
		star1.add(new JLabel(new ImageIcon("src\\Textures\\coin.png")),BorderLayout.NORTH);
		star1.setBackground(new Color(0,0,0,0));
		star1.setVisible(false);
		
		star2 = new JPanel();
		star2.setBounds(68,4,56,56);
		star2.setLayout(new BorderLayout());
		star2.add(new JLabel(new ImageIcon("src\\Textures\\coin.png")),BorderLayout.NORTH);
		star2.setBackground(new Color(0,0,0,0));
		star2.setVisible(false);
		
		star3 = new JPanel();
		star3.setBounds(132,4,56,56);
		star3.setLayout(new BorderLayout());
		star3.add(new JLabel(new ImageIcon("src\\Textures\\coin.png")),BorderLayout.NORTH);
		star3.setBackground(new Color(0,0,0,0));
		star3.setVisible(false);
		
		JLabel finishedLabel = new JLabel();
		finishedLabel.setText("Finished!");
		finishedLabel.setForeground(Color.WHITE);
		finishedLabel.setFont(new Font("Serif", Font.PLAIN, 300));
		
		finished = new JPanel();
		finished.setBounds(12000,100,400,200);
		finished.setLayout(new BorderLayout());
		finished.add(new JLabel(new ImageIcon("src\\Textures\\fin.png")),BorderLayout.NORTH);
		finished.setBackground(new Color(0,0,0,0));
		finished.setVisible(false);
		
		character = new JPanel();
		character.setBounds(x,y,56,56);
		character.setBackground(new Color(0,0,0,0));
		character.setLayout(new BorderLayout());
		character.add(new JLabel(new ImageIcon("src\\Textures\\character.png")),BorderLayout.NORTH);
		
		background = new JPanel();
		background.setBounds(-1920,0,8000,900);
		background.setBackground(Color.WHITE);
		background.setLayout(new BorderLayout());
		background.add(new JLabel(new ImageIcon("src\\Textures\\background.png")),BorderLayout.NORTH);
		
		Secret secret1 = new Secret(6,9,-20,1);
		Secret secret2 = new Secret(1,1,47,11);
		Secret secret3 = new Secret(6,4,90,1);
		
	
		FakeWall leftWall = new FakeWall(10,9,-14,1,"bricks_texture_10.png");
		FakeWall secretArea1 = new FakeWall(8,2,41,10,"bricks_texture_10.png");
		FakeWall secretArea2 = new FakeWall(8,4,90,1,"bricks_texture_10.png");
		
		Platform ceiling1 = new Platform(225,1,-30,0,"ceiling.png");
		Platform bottom = new Platform(300,1,-20,30,"bricks_texture_10.png");//COMMENT FOR TESTING
		Platform floor1_0 = new Platform(10,3,-20,10,"bricks_texture_10.png");
		Platform floor1_1 = new Platform(10,3,-10,10,"bricks_texture_10.png");
		Platform floor1_2 = new Platform(10,3,0,10,"bricks_texture_10.png");
		Platform floor1_3 = new Platform(2,3,10,10,"bricks_texture_10.png");
		Platform floor2 = new Platform(10,3,27,10,"bricks_texture_10.png");
		Platform floor2_0 = new Platform(3,3,37,10,"bricks_texture_10.png");
		Platform floor3 = new Platform(7,1,42,10,"bricks_texture_7.png");//
		Platform floor4 = new Platform(8,1,41,12,"bricks_texture_10.png");
		Platform floor5 = new Platform(4,1,54,8,"platform_4.png");
		Platform floor6 = new Platform(1,6,88,8,"bricks_texture_5.png");
		Platform floor7 = new Platform(1,5,89,9,"bricks_texture_5.png");
		Platform floor8 = new Platform(10,4,90,10,"bricks_texture_10.png");
		Platform floor8_0 = new Platform(10,4,98,10,"bricks_texture_10.png");
		Platform floor8_1 = new Platform(2,4,111,10,"bricks_texture_5.png");
		Platform floor8_2 = new Platform(5,4,116,10,"bricks_texture_10.png");
		Platform floor9 = new Platform(6,3,167,10,"bricks_texture_10.png");
		Platform floor20_1 = new Platform(10,3,178,10,"bricks_texture_10.png");
		Platform floor20_2 = new Platform(7,3,188,10,"bricks_texture_7.png");
		Platform floor20_3 = new Platform(10,3,195,10,"bricks_texture_10.png");
		Platform floor20_4 = new Platform(5,3,205,10,"bricks_texture_5.png");
		
		Platform ceiling2_1 = new Platform(5,1,90,5,"bricks_texture_5.png");
		Platform ceiling2_2 = new Platform(10,1,95,5,"bricks_texture_10.png");
		Platform ceiling2_3 = new Platform(10,1,105,5,"bricks_texture_10.png");
		Platform ceiling2_4 = new Platform(5,1,115,5,"bricks_texture_5.png");
		
		Platform wall1 = new Platform(10,13,-30,1,"bricks_texture_10.png");
		Platform wall2 = new Platform(1,1,30,5,"platform_1.png");
		Platform wall3 = new Platform(1,9,40,4,"bricks_texture_1.png");
		Platform wall4 = new Platform(1,5,29,1,"bricks_texture_1.png");
		Platform wall5 = new Platform(1,1,48,11,"bricks_texture_1.png");
		Platform wall6 = new Platform(1,3,89,1,"bricks_texture_1.png");
		Platform wall7 = new Platform(1,1,88,1,"bricks_texture_1.png");
		Platform wall8_1 = new Platform(10,4,96,1,"bricks_texture_10.png");
		Platform wall8_2 = new Platform(10,4,106,1,"bricks_texture_10.png");
		Platform wall8_3 = new Platform(5,4,116,1,"bricks_texture_5.png");
		Platform wall9_1 = new Platform(10,10,195,0,"bricks_texture_10.png");
		Platform wall9_2_1 = new Platform(10,10,205,0,"bricks_texture_10.png");
		Platform wall9_2_2 = new Platform(3,7,210,10,"bricks_texture_10.png");
		
		Platform platform1 = new Platform(3,1,2,8,"platform_3.png"); //(size x, size y, pos x, pos y)
		Platform platform2 = new Platform(3,1,7,7,"platform_3.png"); //(size x, size y, pos x, pos y)
		Platform platform3 = new Platform(3,1,12,6,"platform_3.png"); //(size x, size y, pos x, pos y)
		Platform platform4 = new Platform(3,1,17,5,"platform_3.png"); //(size x, size y, pos x, pos y)
		Platform platfrom5 = new Platform(1,1,31,7,"platform_1.png");
		Platform platfrom7 = new Platform(1,1,37,8,"platform_1.png");
		Platform platfrom8 = new Platform(7,1,33,4,"platform_7.png");
		Platform platfrom9 = new Platform(4,1,63,8,"platform_4.png");
		Platform platfrom10 = new Platform(3,1,72,8,"platform_3.png");
		Platform platfrom11 = new Platform(3,1,80,8,"platform_3.png");
		Platform platfrom12 = new Platform(1,1,127,9,"platform_1.png");
		Platform platfrom13 = new Platform(1,1,133,8,"platform_1.png");
		Platform platfrom14 = new Platform(1,1,139,7,"platform_1.png");
		Platform platfrom15 = new Platform(1,1,145,6,"platform_1.png");
		Platform platfrom16 = new Platform(8,8,151,5,"bricks_texture_10.png");
		Platform platfrom17 = new Platform(2,5,173,8,"bricks_texture_10.png");
		Platform platfrom18 = new Platform(2,7,175,6,"bricks_texture_10.png");
		Platform platfrom19 = new Platform(1,5,177,8,"bricks_texture_1.png");
		Platform platfrom20_1 = new Platform(10,3,178,10,"bricks_texture_10.png");
		Platform platfrom20_2 = new Platform(7,3,188,10,"bricks_texture_7.png");
		
		
		DeathBlock deathBlock1 = new DeathBlock(10,3,12,11,"death_block_texture_10.png");
		DeathBlock deathBlock2 = new DeathBlock(5,3,22,11,"death_block_texture_5.png");
		DeathBlock deathBlock3 = new DeathBlock(1,3,27,11,"death_block_texture_1.png");
		DeathBlock deathBlock4 = new DeathBlock(3,1,33,7,"death_block_texture_3.png");
		DeathBlock deathBlock5 = new DeathBlock(10,2,49,11,"death_block_texture_10.png");
		DeathBlock deathBlock6 = new DeathBlock(10,2,58,11,"death_block_texture_10.png");
		DeathBlock deathBlock6_1 = new DeathBlock(10,2,68,11,"death_block_texture_10.png");
		DeathBlock deathBlock6_2 = new DeathBlock(10,2,78,11,"death_block_texture_10.png");
		DeathBlock deathBlock7 = new DeathBlock(1,1,90,6,"death_block_texture_1.png");
		DeathBlock deathBlock8 = new DeathBlock(1,2,93,8,"death_block_texture_1.png");
		DeathBlock deathBlock9 = new DeathBlock(1,2,96,6,"death_block_texture_1.png");
		DeathBlock deathBlock10 = new DeathBlock(1,1,97,6,"death_block_texture_1.png");
		DeathBlock deathBlock11 = new DeathBlock(3,1,99,9,"death_block_texture_3.png");
		DeathBlock deathBlock12 = new DeathBlock(1,1,100,8,"death_block_texture_1.png");
		DeathBlock deathBlock13 = new DeathBlock(5,1,103,6,"death_block_texture_5.png");
		DeathBlock deathBlock14 = new DeathBlock(2,1,111,6,"death_block_texture_5.png");
		DeathBlock deathBlock15 = new DeathBlock(3,2,108,11,"death_block_texture_5.png");
		DeathBlock deathBlock16 = new DeathBlock(2,1,116,6,"death_block_texture_5.png");
		DeathBlock deathBlock17 = new DeathBlock(3,2,113,11,"death_block_texture_5.png");
		DeathBlock deathBlock18_1 = new DeathBlock(10,2,121,11,"death_block_texture_10.png");
		DeathBlock deathBlock18_2 = new DeathBlock(10,2,131,11,"death_block_texture_10.png");
		DeathBlock deathBlock18_3 = new DeathBlock(10,2,141,11,"death_block_texture_10.png");
		DeathBlock deathBlock19 = new DeathBlock(1,1,125,9,"death_block_texture_1.png");
		DeathBlock deathBlock20 = new DeathBlock(1,1,131,8,"death_block_texture_1.png");
		DeathBlock deathBlock21 = new DeathBlock(1,1,137,7,"death_block_texture_1.png");
		DeathBlock deathBlock22 = new DeathBlock(1,1,143,6,"death_block_texture_1.png");
		DeathBlock deathBlock23 = new DeathBlock(6,8,159,5,"death_block_texture_10.png");
		DeathBlock deathBlock24 = new DeathBlock(1,5,165,8,"death_block_texture_1.png");
		DeathBlock deathBlock25 = new DeathBlock(1,3,166,10,"death_block_texture_1.png");
		DeathBlock deathBlock26 = new DeathBlock(1,2,172,8,"death_block_texture_1.png");
		DeathBlock deathBlock27 = new DeathBlock(1,2,174,6,"death_block_texture_1.png");
		
		this.add(character);
		
		this.add(finished);
		
		this.add(star1);
		this.add(star2);
		this.add(star3);
		
		platformList.add(platformListTemp.get(1));
		for (int i = 12; i >= 0; i--)
		{
			for (int j = 0; j < platformListTemp.size(); j++)
			{
				if (platformListTemp.get(j).y / 64 == i && platformListTemp.get(j).y / 64 != 30)
				{
					platformList.add(platformListTemp.get(j));
				}
			}
		}
		
		for (int i = 0; i < secretList.size(); i++)
		{
			this.add(secretList.get(i));
		}
		
		for (int i = 0; i < platformList.size(); i++)
		{
			this.add(platformList.get(i));
		}
		
		for (int i = 0; i < fakeWallList.size(); i++)
		{
			this.add(fakeWallList.get(i));
		}
		
		for (int i = 0; i < deathBlockList.size(); i++)
		{
			this.add(deathBlockList.get(i));
		}
		
		this.add(background);	
		
		this.setVisible(true);
		while (true)
		{	
			Draw();
			try
			{
				Thread.sleep(7);
			} 
			catch (InterruptedException e)
			{
				e.printStackTrace();
			}
			j++;
		}
	}
	
	
	public static void setFloor(int floorPassed)
	{
		floor = floorPassed;
	}
	
	public static void addToSecretArray(Secret secret)
	{
		secretList.add(secret);
	}
	public static void addToPlatformArray(Platform panel)
	{	
		platformListTemp.add(panel);
	}
	public static void addToFakeWallArray(FakeWall wall)
	{	
		fakeWallList.add(wall);
	}
	public static void addToDeathBlockArray(DeathBlock block)
	{
		deathBlockList.add(block);
	}
	public static void Respawn()
	{
		x = 700;
		y = 250;
		YVelocity = 0;
		XVelocity = 1.5;
		floor = 576;
	}
	
	public void Draw()
	{
		//check for platforms
		for (int i = 0; i < platformList.size(); i++)
		{
			//check for below
			if (platformList.get(i).x - character.getWidth() + x <= character.getX() && (platformList.get(i).x + platformList.get(i).width + x) >= character.getX())
			{
				if (platformList.get(i).y - character.getHeight() > y)
				{
					floor = platformList.get(i).y - character.getHeight()-1;
				}
			}
			
			//check for walls
			
			if (600 > (platformList.get(i).x + platformList.get(i).width + x) && 600 < (platformList.get(i).x + platformList.get(i).width + 7 + x) &&
					y < platformList.get(i).y + platformList.get(i).height && y > (platformList.get(i).y - character.getHeight()))
			{
				if (XVelocity >0)
				{
					x = 599 - platformList.get(i).width - platformList.get(i).x;
					XVelocity = 0;
				}
				leftMoveable = false;
			}
			else if (600 + character.getWidth() < platformList.get(i).x + x && 600 + character.getWidth() > platformList.get(i).x + x - 7 &&
					y < platformList.get(i).y + platformList.get(i).height && y > (platformList.get(i).y - character.getHeight()))
			{
				if(XVelocity < 0)
				{
					x = -platformList.get(i).x + 601 + character.getWidth();
					XVelocity = 0;
				}
				rightMoveable = false;
			}
		}
		
		//check for death blocks
		for (int i = 0; i < deathBlockList.size(); i++)
		{
			if (deathBlockList.get(i).x - character.getWidth() + x < character.getX() && (deathBlockList.get(i).x + deathBlockList.get(i).width + x) > character.getX() &&
					deathBlockList.get(i).y < y + character.getHeight() && deathBlockList.get(i).getY() + deathBlockList.get(i).getHeight() > y)
			{
				Respawn();
			}
		}//COMMENT FOR TESTING
		
		//check for secret areas
		for (int i = 0; i < secretList.size(); i++)
		{
			if (secretList.get(i).x - character.getWidth() + x < character.getX() && (secretList.get(i).x + secretList.get(i).width + x) > character.getX() &&
					secretList.get(i).y < y + character.getHeight() && secretList.get(i).getY() + secretList.get(i).getHeight() > y)
			{
				if(!secretList.get(i).claimed)
				{
					secretList.get(i).claimed = true;
					secretsClaimed++;
					switch(secretsClaimed)
					{
					case 1:
						star1.setVisible(true);
						break;
					case 2:
						star2.setVisible(true);
						break;
					case 3:
						star3.setVisible(true);
						break;
					}
				}
			}
		}
		
		//check for end
		if (x < -11000)
		{
			finished.setVisible(true);
		}
		else
		{
			finished.setVisible(false);
		}

		if (y > this.getHeight())
		{
			Respawn();
		}
		
		//x axis
		if (left && !right && leftMoveable)
		{
			if (j % 6 == 0 && XVelocity <= 4)
			{
				XVelocity += XAcceleration;
			}
		}
		else if (right && !left && rightMoveable)
		{
			if (j % 6 == 0 && XVelocity >= -4)
			{
				XVelocity -= XAcceleration;
			}
		}
		else
		{
			if (j % 5 == 0)
			{
				XVelocity *= 0.7;
				if (XVelocity <= 0.5 && XVelocity >= -0.5)
				{
					XVelocity = 0;
				}
			}
		}
		x += XVelocity;
		
		//y axis
		if (jump == true && YVelocity == 0.0)
		{
			YVelocity = -7;
		}
		if (jump == true || y < floor)
		{
			y += YVelocity;
			if (i % 9 == 0)
			{
				YVelocity += gravity;
			}
			i++;
		}
		if (y > floor)
		{
			YVelocity = 0;
			y = floor;
		}
		
		//set location
		character.setLocation(600,y);
		for (int i = 0; i < platformList.size(); i++)
		{
			platformList.get(i).setLocation(platformList.get(i).x + x, platformList.get(i).y);
		}
		for (int i = 0; i < fakeWallList.size(); i++)
		{
			fakeWallList.get(i).setLocation(fakeWallList.get(i).x + x, fakeWallList.get(i).y);
		}
		for (int i = 0; i < deathBlockList.size(); i++)
		{
			deathBlockList.get(i).setLocation(deathBlockList.get(i).x + x, deathBlockList.get(i).y);
		}
		for (int i = 0; i < secretList.size(); i++)
		{
			secretList.get(i).setLocation(secretList.get(i).x + x, secretList.get(i).y);
		}
		background.setLocation((x/3 - 1500),0);
		finished.setLocation(12000+x, 200);
		
		//reset
		leftMoveable = true;
		rightMoveable = true;
	}
	
	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
	}
	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
		switch(e.getKeyChar())
		{
			case 'a':
				left = true;
				break;
			case 'd':
				right = true;
				break;
			case 'w':
				jump = true;
				break;
			case 'A':
				left = true;
				break;
			case 'D':
				right = true;
				break;
			case 'W':
				jump = true;
				break;
		}
	}
	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		switch(e.getKeyChar())
		{
		case 'a':
			left = false;
			break;
		case 'd':
			right = false;
			break;	
		case 'w':
			jump = false;
			break;
		case 'A':
			left = false;
			break;
		case 'D':
			right = false;
			break;
		case 'W':
			jump = false;
			break;
		}
	}
}
