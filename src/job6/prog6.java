package job6;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.*;

import javax.imageio.ImageIO;
import javax.swing.*;

public class prog6 {

	public static void main(String[] args) {

		myFrame okno = new myFrame();

	}

}

class myFrame extends JFrame {
	private myPanel pan;
	private JLabel label;
	public int x = 360, y = 450;
	public int actWeap = 0;
	public int typeWeap = 1;
	private myMouse1 mntm1=new myMouse1();
	private myMouse2 mntm2=new myMouse2();

	public boolean checkCoord(int s1_x, int s2_x, int s1_y, int s2_y) {

		if ((s2_x + 80 > s1_x) && (s2_x < s1_x + 150) && (s2_y + 80 > s1_y) && (s2_y < s1_y + 75)) {
			return true;
		} else {
			return false;
		}

	}

	public boolean checkHit(int s1_x, int s2_x, int s1_y, int s2_y) {

		if ((s1_x > s2_x + 10) && (s1_x < s2_x + 150 - 10) && (s1_y < s2_y - 10) && (s1_y > s2_y - 75 + 10)) {
			return true;
		} else {
			return false;
		}

	}

	public myFrame() {
		myPanel pan = new myPanel();
		Container cont = getContentPane();
		cont.add(pan);

		setBounds(0, 0, 800, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
		setTitle("Звездный патруль");
		setFocusable(true);
		addMouseListener(mntm1);
		addMouseMotionListener(mntm2);
		addKeyListener(new myKey());
		setFocusable(true);

		ImageIcon ii = new ImageIcon(this.getClass().getResource("space2.gif"));
		ImageIcon ii1 = new ImageIcon(ii.getImage().getScaledInstance(150, 75, Image.SCALE_DEFAULT));

		label = new JLabel();

		Timer ntG = new Timer(25, new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				label.setBounds(x, y, 150, 75);
				label.setIcon(ii1);
				pan.add(label);
			}
		});
		ntG.start();

		Timer checkerCrash = new Timer(50, new ActionListener() {

			public void actionPerformed(ActionEvent arg0) {
				if (pan.imgWeap.sum == 0) {
					JOptionPane.showMessageDialog(null, "Вы проиграли", "Результат игры",
							JOptionPane.INFORMATION_MESSAGE, new ImageIcon("icon.png"));
					System.exit(0);
				}

				if(pan.myDestroy.myDestroy>=8){
					JOptionPane.showMessageDialog(null, "Вы выйграли", "Результат игры",
							JOptionPane.INFORMATION_MESSAGE, new ImageIcon("res/icon.png"));
					System.exit(0);
				}
				
				if (pan.spaceWeapon.act == false)
					try {
						pan.spaceWeapon.chgPict(ImageIO.read(new File("res/" + "weapon" + (typeWeap - 1) + ".png")));
					}catch(IOException e) {
						e.printStackTrace();
					}
				for (int i = 0; i < pan.num; i++) {
					if (checkCoord(x, pan.spaceMonsters[i].x_pos, y, pan.spaceMonsters[i].y_pos)) {
						pan.spaceMonsters[i].act = false;
						pan.myDestroy.myDestroy ++;
						System.out.println(pan.myDestroy.myDestroy);
						pan.spaceExpl.x_pos = pan.spaceMonsters[i].x_pos - 80;
						pan.spaceExpl.y_pos = pan.spaceMonsters[i].y_pos - 80;

						pan.spaceExpl.Activate();

						pan.myHeart.lifes -= 1;

						if (pan.myHeart.lifes == 0) {

							JOptionPane.showMessageDialog(null, "Вы проиграли", "Результат игры",
									JOptionPane.INFORMATION_MESSAGE, new ImageIcon("res/icon.png"));
							System.exit(0);
						}

					}
					if(checkHit(pan.spaceWeapon.x_pos, pan.spaceMonsters[i].x_pos, pan.spaceWeapon.y_pos, pan.spaceMonsters[i].y_pos))
					{
						pan.spaceMonsters[i].act = false;
						pan.myDestroy.myDestroy ++;
						pan.spaceWeapon.act = false;
						
					}
					
					if((actWeap == 1) && (pan.imgWeap.amount[typeWeap - 1]>0)) {
						pan.spaceWeapon.goWeapon(x + 55, y);
						pan.imgWeap.sum--;
						System.out.println(pan.imgWeap.sum);
						pan.imgWeap.amount[typeWeap - 1]-=1;
						actWeap = 0;
						pan.imgWeap.typeWeap=typeWeap;
					}
					else
						actWeap = 0;

				}
			}});
		checkerCrash.start();

	}
private class myMouse1 implements MouseListener{
	public int tx=1, ty=1;
	public void mouseClicked(MouseEvent e) {}
	public void mousePressed(MouseEvent e) {
		actWeap=1;
	}
	public void mouseReleased(MouseEvent e) {}

	public void mouseExited(MouseEvent e) {}
	@Override
	public void mouseEntered(MouseEvent e) {
		
		
	}
	
}
private class myMouse2 implements MouseMotionListener{
	public int mX, mY;
	public void mouseDragged(MouseEvent e) {
		
	}
	public void mouseMoved(MouseEvent e) {
		x=e.getX()-75;
		y=e.getY()-32;
	}
}
	public class myKey implements KeyListener {
		public void keyPressed(KeyEvent e) {
			int key_ = e.getKeyCode();

			if (key_ == 37) {

				x -= 10;
			}

			if (key_ == 39) {

				x += 10;
			}

			if (key_ == 38) {

				y -= 10;
			}
			if (key_ == 40) {

				y += 10;
			}
			if (key_ == 32) {
				actWeap = 1;
			}
			
			if (key_ == 49) {
				typeWeap = 1;
			}
			if (key_ == 50) {
				typeWeap = 2;
			}
			if (key_ == 51) {
				typeWeap = 3;
			}
			if (key_ == 52) {
				typeWeap = 4;
			}
			if (key_ == 53) {
				typeWeap = 5;
			}
			if (key_ == 54) {
				typeWeap = 6;
			}
			if (key_ == 55) {
				typeWeap = 7;
			}
			if (key_ == 56) {
				typeWeap = 8;
			}
			if (key_ == 57) {
				typeWeap = 9;
			}
			if (key_ == 48) {
				typeWeap = 10;
			}
		}

		public void keyReleased(KeyEvent e) {

		}

		public void keyTyped(KeyEvent e) {
		}
	}
}

class myPanel extends JPanel {
	private Image imgF;

	int num = 2;
	int numWeap = 10;

	public monstr[] spaceMonsters = new monstr[num];

	public weapon spaceWeapon;
	public explosion spaceExpl;
	public heart myHeart;
	public pictWeap imgWeap;
	public monstrdestroy myDestroy;

	public int typeWeap = 0;

	public myPanel() {

		try {
			imgF = ImageIO.read(new File("res/kosmos.jpg"));
		} catch (IOException e) {
			JOptionPane.showMessageDialog(null, "Файл фона kosmos.jpg отсутствует");
		}
			try {
				spaceWeapon = new weapon(ImageIO.read(new File("res/weapon0.png")));
			}catch(IOException e) {
				JOptionPane.showMessageDialog(null, "Нет картинок оружия №");
			}

		for (int i = 0; i < num; i++) {
			try {
				spaceMonsters[i] = new monstr(ImageIO.read(new File("res/monstr" + i + ".png")));
			} catch (IOException e) {
				JOptionPane.showMessageDialog(null, "Нет картинки монстра №" + i);
			}

		}

		Timer MonstrStart = new Timer(50, new ActionListener() {

			public void actionPerformed(ActionEvent arg0) {

				repaint();

				for (int i = 0; i < num; i++)
					if (!(spaceMonsters[i].act))
						spaceMonsters[i].goMonstr();

			}
		});

		MonstrStart.start();

		try {
			myHeart = new heart(ImageIO.read(new File("res/heart1.png")));
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		imgWeap = new pictWeap();
		
		try {
			myDestroy = new monstrdestroy(ImageIO.read(new File("res/monstrdestroy.png")));
		} catch (Exception e) {
			// TODO: handle exception
		}

		try {
			spaceExpl = new explosion(ImageIO.read(new File("res/exploison.png")));
		} catch (Exception e) {

		}

	}

	@Override
	protected void paintComponent(Graphics gr) {

		gr.drawImage(imgF, 0, 0, 800, 600, null);

		for (int i = 0; i < num; i++)
			spaceMonsters[i].drawMonstr(gr);

		spaceWeapon.drawWeapon(gr);
		myHeart.drawHeart(gr);
		imgWeap.drawWeap(gr);
		myDestroy.drawDestroy(gr);

		spaceExpl.drawExpl(gr);

	}

}
class monstrdestroy{
	public Image imgDestroy;
	public int x_pos, y_pos;
	public int myDestroy;
	
	public monstrdestroy(Image imgDestroy) {
		myDestroy = 0;
		this.imgDestroy = imgDestroy;
		x_pos = 700;
		y_pos = 80;
	}
	public void drawDestroy(Graphics gr) {

		gr.drawImage(imgDestroy, x_pos, y_pos, 80, 80, null);
		gr.setColor(Color.GREEN);
		Font myFont = new Font("Courier New", 1, 17);
		gr.setFont(myFont);
		gr.drawString("" + myDestroy, 735, 130);
}
}
class heart {

	public Image imgHeart;
	public int x_pos, y_pos;
	public int lifes;

	public heart(Image imgHeart) {

		lifes = 4;

		this.imgHeart = imgHeart;
		x_pos = 700;
		y_pos = 20;

	}

	public void drawHeart(Graphics gr) {

		gr.drawImage(imgHeart, x_pos, y_pos, 80, 80, null);
		gr.setColor(Color.GREEN);
		Font myFont = new Font("Courier New", 1, 17);
		gr.setFont(myFont);
		gr.drawString("" + lifes, 735, 65);
	}
}

class explosion {
	public Image imgExpl;
	public int x_pos, y_pos;
	public boolean act;
	public int size = 0;
	Timer timerActivate;

	public explosion(Image imgExpl) {

		this.imgExpl = imgExpl;
		act = false;

		timerActivate = new Timer(40, new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				size -= 0.01;
				x_pos += 42;
				y_pos += 50;
			}
		});
	}

	public void Activate() {
		size = 4;
		act = true;
		timerActivate.start();
	}

	public void drawExpl(Graphics gr) {
		if (act = true) {
			gr.drawImage(imgExpl, x_pos, y_pos, 80 * size, 80 * size, null);
		}

		if (size < 0.3) {
			timerActivate.stop();
			act = false;
		}
	}
}
class weapon{
 public Image imgWeapon;
 public int x_pos, y_pos;
 public Boolean act;
 int speed;
 Timer timerMove;
 
 public weapon(Image imgFile) {
	 timerMove = new Timer(25,new ActionListener() {
		 public void actionPerformed(ActionEvent e) {
			 move();
		 }});
	 this.imgWeapon = imgFile;
	 act= false;
	 speed = 20;
 }
 public void chgPict(Image imgFile) {
	 this.imgWeapon = imgFile;
 }
 public void goWeapon(int x_pos, int y_pos) {
	 timerMove.start();
	 this.x_pos = x_pos;
	 this.y_pos = y_pos;
	 act = true;
 }
 public void move() {
	 if(act == true) {
		 y_pos -= speed;
	 }
	 if(y_pos < 0) {
		 timerMove.stop();
		 act = false;
	 }
 }
 public void drawWeapon(Graphics gr) {
	 if (act == true) {
		 gr.drawImage(imgWeapon, x_pos, y_pos, 40, 40, null);
	 }
 }
}
class pictWeap{
	public Image[] imgWeap = new Image[10];
	public int[] amount = new int[10];
	public int typeWeap;
	public int sum = 100;
	
	public pictWeap() {
		typeWeap = 1;

		for(int i = 0; i < 10; i++)
			try {
				imgWeap[i] = ImageIO.read(new File("res/weapon" + i + ".png"));
				amount[i]=10;
			}catch(IOException e) {
				JOptionPane.showMessageDialog(null, "Нет картинок оружия №" + i);
			}
	}
	public void drawWeap(Graphics gr) {
		for (int i=0; i<10;i++) {
			gr.setColor(new Color(0, 215, 215));
			gr.fillRect(65, (i+1)*45+20, 40*amount[i]/10,5);
			gr.drawImage(imgWeap[i], 20, (i+1)*45, 40, 40, null);
		}
		gr.setColor(new Color(255,255,0));
		gr.drawRect(18, typeWeap*45-2, 42, 42);
	}
}