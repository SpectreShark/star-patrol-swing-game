package job6;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyListener;

import javax.swing.*;

public class monstr {

	public Image imgMonstr;
	public int x_pos, y_pos;
	public Boolean act;
	Timer timerMove;
	int speed;

	public monstr(Image imgFile) {
		timerMove = new Timer(50, new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				move();
			}
		});

		this.imgMonstr = imgFile;
		act = false;
		speed = (int) (1 + Math.random() * 10);
	}

	public void goMonstr() {
		timerMove.start();
		y_pos = (int) (Math.random() * 100);
		x_pos = (int) (Math.random() * 700);
		act = true;
	}

	public void move() {
		if (act == true) {
			y_pos += speed;
		}
		if (y_pos >= 470) {
			timerMove.stop();
			act = false;
		}
	}

	public void drawMonstr(Graphics gr) {
		if (act == true) {
			gr.drawImage(imgMonstr, x_pos, y_pos, 80, 80, null);
		}
	}
}
