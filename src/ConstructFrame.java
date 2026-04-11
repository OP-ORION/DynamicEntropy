import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.IOException;

public class ConstructFrame extends JFrame {
    // not implemented in menu (boring settings)
    private static final int SettingsPanelWidth = 250;
    private static final Color Background = new Color(0, 0, 0, 255);
    private static final Color Foreground = new Color(49, 255, 0, 255);
    House house;
    final static float dash1[] = {10.0f};
    public DoublePoint cameraPosition = new DoublePoint();
    final static BasicStroke dashed =
            new BasicStroke(1.0f,
                    BasicStroke.CAP_BUTT,
                    BasicStroke.JOIN_MITER,
                    10.0f, dash1, 0.0f);
    public ConstructFrame(int w, int h) throws IOException {
        // deco/looks
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(w, h));
        setVisible(true);

        house = new House(getWidth(),getHeight());

        // add panels for settings and main marching panel
        addPanel();
        pack();

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                switch (e.getKeyChar()){
                    case 'w' : break;
                    case 'a' : break;
                    case 's' : break;
                    case 'd' : break;
                    case ' ' : break;
                }
            }
        });
        requestFocus();
    }

    private void addPanel(){
        add(new JPanel() {
            {
                new Timer(30, new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent ae) {
                        repaint();
                    }
                }).start();
                new Timer(30, new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent ae) {
                        house.update();
                    }
                }).start();
                setBackground(Background);
            }
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);



                Graphics2D g2 = (Graphics2D)g;
                g2.setBackground(Background);

                g.setColor(Foreground);
                for (int x = -getWidth(); x <getWidth()*2; x+=50) {
                    g.drawLine((int) (x-cameraPosition.x%getWidth()),0, (int) (x-cameraPosition.x%getWidth()),getHeight());
                }
                for (int y =  - getHeight(); y < getHeight()*2; y+=50) {
                    g.drawLine( 0, (int) (y-cameraPosition.y%getHeight()),getWidth(), (int) (y-cameraPosition.y%getHeight()));
                }
                g2.setStroke(dashed);



                Point mousePosition = getMousePosition();
                if (mousePosition!=null) {

                    g.drawOval((int) (mousePosition.x-RoomSettings.TARGET_MAX_RANGE/2), (int) (mousePosition.y-RoomSettings.TARGET_MAX_RANGE/2), (int) RoomSettings.TARGET_MAX_RANGE, (int) RoomSettings.TARGET_MAX_RANGE);
                    House.setWhiteRabbit(new DoublePoint(mousePosition.x+cameraPosition.x - (double) this.getWidth() /2,mousePosition.y+cameraPosition.y - (double) this.getHeight() /2));
                }else{
                    House.setWhiteRabbit(null);
                }

                DoublePoint avgPos = new DoublePoint();
                for (Room room:house.rooms){
                    avgPos = avgPos.translate(room.position);
                    room.draw(g2,cameraPosition,new Dimension(this.getWidth(),this.getHeight()));
                }
                avgPos.x /= house.rooms.size();
                avgPos.y /= house.rooms.size();
                cameraPosition = avgPos;


            }
        });

    }

}