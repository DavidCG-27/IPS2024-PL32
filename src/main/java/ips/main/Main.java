/**
 * 
 */
package ips.main;

import java.awt.EventQueue;

import ips.demo.util.SwingMain;

/**
 * @author IPS Eq2
 *
 */
public class Main {

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() { 
			public void run() {
				try {
					SwingMain window = new SwingMain();
					window.getFrame().setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});

	}

}
