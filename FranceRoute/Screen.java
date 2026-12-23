import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.net.*;
import javax.imageio.ImageIO;
import java.io.*;
import java.util.*;
import java.util.concurrent.*;
import java.awt.image.BufferedImage;

public class Screen extends JPanel implements ActionListener, MouseListener {
   private Graph<Location> graph;
   private BufferedImage france;
   private Image imageFrance;
   private JButton showPath, unshowPath;
   private JTextField abField1, abField2;
   private JTextArea directions;
   private Location[] locations;
   private boolean drawCurrentPath;
   private Location clicked, location1, location2;// current 2 location
   private BufferedImage bi1, bi2, bi3, bi4, bi5, bi6, bi7, bi8, bi9, bi10, bi11, bi12, bi13, bi14, bi15, bi16, bi17,
         bi18, bi19, bi20;
   private Image i1, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20;
   private String imageAb, directionsText;

   public Screen() {
      this.setLayout(null);
      this.setFocusable(true);
      addMouseListener(this);// use mouselistener to get coordinates of each location on the 800-800 map
      // clickable will be 10x10
      drawCurrentPath = false;
      imageAb = "";
      directionsText = "";
      clicked = null;
      graph = new Graph<Location>();
      locations = new Location[] { new Location("PAR", "Paris", 400, 120),
            new Location("MEL", "Melun", 420, 130), new Location("VER", "Versailles", 370, 180),
            new Location("MEA", "Meaux", 410, 110), new Location("TRO", "Troyes", 505, 237),
            new Location("GRE", "Grenoble", 600, 478), new Location("FOU", "Fourvière", 542, 447),
            new Location("CAR", "Carcassone", 411, 639), new Location("COU", "Coudray", 371, 324),
            new Location("CHA", "Chambord", 360, 300), new Location("GAR", "Gard", 530, 590),
            new Location("FON", "Fontainebleau", 427, 215), new Location("TAN", "Tanguy", 42, 214),
            new Location("DIN", "Dinard", 180, 208),
            new Location("MAR", "Marseille", 570, 630),
            new Location("CAN", "Cannes", 656, 600), new Location("NIM", "Nimes", 509, 588),
            new Location("BOR", "Bordeaux", 235, 534), new Location("CHE", "Chenonceau", 322, 318),
            new Location("VIC", "Vichy", 440, 440) };
      for (Location each : locations) {
         graph.add(each);
      }
      // use km
      graph.addEdge(locations[0], locations[1], 5);
      graph.addEdge(locations[0], locations[19], 235);
      graph.addEdge(locations[1], locations[19], 3);
      graph.addEdge(locations[0], locations[3], 17);
      graph.addEdge(locations[1], locations[2], 40);
      graph.addEdge(locations[2], locations[3], 41);
      graph.addEdge(locations[3], locations[4], 110);
      graph.addEdge(locations[4], locations[6], 213);
      graph.addEdge(locations[5], locations[6], 132);
      graph.addEdge(locations[2], locations[6], 318);
      graph.addEdge(locations[7], locations[4], 413);
      graph.addEdge(locations[7], locations[8], 318);
      graph.addEdge(locations[4], locations[8], 160);
      graph.addEdge(locations[8], locations[9], 46);
      graph.addEdge(locations[9], locations[1], 180);
      graph.addEdge(locations[10], locations[11], 389);
      graph.addEdge(locations[11], locations[12], 385);
      graph.addEdge(locations[12], locations[13], 153);
      graph.addEdge(locations[13], locations[14], 565);
      graph.addEdge(locations[14], locations[15], 144);
      graph.addEdge(locations[15], locations[16], 129);
      graph.addEdge(locations[16], locations[17], 279);
      graph.addEdge(locations[17], locations[18], 233);
      graph.addEdge(locations[18], locations[19], 214);
      graph.addEdge(locations[0], locations[13], 223);
      graph.addEdge(locations[9], locations[10], 336);
      graph.addEdge(locations[7], locations[10], 129);
      graph.addEdge(locations[13], locations[15], 638);
      graph.addEdge(locations[4], locations[5], 259);
      graph.addEdge(locations[5], locations[8], 276);

      repaint();
      try {
         france = new BufferedImage(800, 800, BufferedImage.TYPE_INT_ARGB);
         france = ImageIO.read(new File("France.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      imageFrance = france.getScaledInstance(800, 800, Image.SCALE_DEFAULT);

      try {
         bi1 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi1 = ImageIO.read(new File("i1.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i1 = bi1.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      try {
         bi2 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi2 = ImageIO.read(new File("i2.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i2 = bi2.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      try {
         bi3 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi3 = ImageIO.read(new File("i3.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i3 = bi3.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      try {
         bi4 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi4 = ImageIO.read(new File("i4.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i4 = bi4.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      try {
         bi5 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi5 = ImageIO.read(new File("i5.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i5 = bi5.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      try {
         bi6 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi6 = ImageIO.read(new File("i6.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i6 = bi6.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      try {
         bi7 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi7 = ImageIO.read(new File("i7.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i7 = bi7.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      try {
         bi8 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi8 = ImageIO.read(new File("i8.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i8 = bi8.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      try {
         bi9 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi9 = ImageIO.read(new File("i9.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i9 = bi9.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      try {
         bi10 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi10 = ImageIO.read(new File("i10.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i10 = bi10.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      try {
         bi11 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi11 = ImageIO.read(new File("i11.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i11 = bi11.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      try {
         bi12 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi12 = ImageIO.read(new File("i12.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i12 = bi12.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      try {
         bi13 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi13 = ImageIO.read(new File("i13.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i13 = bi13.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      try {
         bi14 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi14 = ImageIO.read(new File("i14.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i14 = bi14.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      try {
         bi15 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi15 = ImageIO.read(new File("i15.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i15 = bi15.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      try {
         bi16 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi16 = ImageIO.read(new File("i16.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i16 = bi16.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      try {
         bi17 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi17 = ImageIO.read(new File("i17.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i17 = bi17.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      try { // bordeaux
         bi18 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi18 = ImageIO.read(new File("i18.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i18 = bi18.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      try {
         bi19 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi19 = ImageIO.read(new File("i19.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i19 = bi19.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      try {
         bi20 = new BufferedImage(250, 250, BufferedImage.TYPE_INT_ARGB);
         bi20 = ImageIO.read(new File("i20.png"));
      } catch (IOException e) {
         System.out.println(e);
      }
      i20 = bi20.getScaledInstance(250, 250, Image.SCALE_DEFAULT);

      showPath = new JButton();
      showPath.setFont(new Font("Arial", Font.BOLD, 20));
      showPath.setBounds(810, 410, 190, 30);
      showPath.setText("Show Path");
      this.add(showPath);
      showPath.addActionListener(this);

      unshowPath = new JButton();
      unshowPath.setFont(new Font("Arial", Font.BOLD, 20));
      unshowPath.setBounds(810, 500, 190, 30);
      unshowPath.setText("Back");
      this.add(unshowPath);
      unshowPath.addActionListener(this);
      // 250
      directions = new JTextArea();
      directions.setFont(new Font("Avenir Next Condensed", Font.PLAIN, 14));
      directions.setBounds(810, 260, 250, 150);
      directions.setText("");
      this.add(directions);

      abField1 = new JTextField();
      abField1.setFont(new Font("Courier New", Font.BOLD, 20));
      abField1.setBounds(810, 460, 80, 30);
      abField1.setText("");
      this.add(abField1);
      abField1.addActionListener(this);

      abField2 = new JTextField();
      abField2.setFont(new Font("Courier New", Font.BOLD, 20));
      abField2.setBounds(920, 460, 80, 30);
      abField2.setText("");
      this.add(abField2);
      abField2.addActionListener(this);
   }

   @Override
   public Dimension getPreferredSize() {
      return new Dimension(1150, 800);
   }

   @Override
   public void paintComponent(Graphics g) {
      super.paintComponent(g);
      g.drawImage(imageFrance, 0, 0, null);
      drawMe(graph, g, 0, 0);
      // draw legend
      g.setFont(new Font("Courier New", Font.PLAIN, 12));
      int startingStringX = 810;
      int startingStringY = 24;
      g.drawString("Click on the locations on the map for images", startingStringX, startingStringY - 12);
      for (int i = 1; i <= locations.length; i++) {
         g.drawString(i + ": " + locations[i - 1].toString(), startingStringX, startingStringY);
         startingStringY += 12;
      }
      g.drawString(" & ", 890, 475);
      g.setFont(new Font("Arial Narrow", Font.PLAIN, 10));
      g.drawString("Two location abbreviations: ", 810, 455);

      if (drawCurrentPath) {
         drawShortestPath(graph, g, location1, location2);
      } else {
         directionsText = "";
         directions.setText(directionsText);
      }

      int xIm = 810;
      int yIm = 540;

      if (clicked != null) {
         g.setColor(new Color(219, 172, 52));
         clicked.drawMe(g);
         g.setFont(new Font("Arial", Font.PLAIN, 8));
         g.drawString(clicked.getAb(), clicked.getX() - 5, clicked.getY() - 15);
      }

      switch (imageAb) {
         case "PAR" -> {
            g.drawImage(i1, xIm, yIm, null);
         }
         case "MEL" -> {
            g.drawImage(i2, xIm, yIm, null);
         }
         case "VER" -> {
            g.drawImage(i3, xIm, yIm, null);
         }
         case "MEA" -> {
            g.drawImage(i4, xIm, yIm, null);
         }
         case "TRO" -> {
            g.drawImage(i5, xIm, yIm, null);
         }
         case "GRE" -> {
            g.drawImage(i6, xIm, yIm, null);
         }
         case "FOU" -> {
            g.drawImage(i7, xIm, yIm, null);
         }
         case "CAR" -> {
            g.drawImage(i8, xIm, yIm, null);
         }
         case "COU" -> {
            g.drawImage(i9, xIm, yIm, null);
         }
         case "CHA" -> {
            g.drawImage(i10, xIm, yIm, null);
         }
         case "GAR" -> {
            g.drawImage(i11, xIm, yIm, null);
         }
         case "FON" -> {
            g.drawImage(i12, xIm, yIm, null);
         }
         case "TAN" -> {
            g.drawImage(i13, xIm, yIm, null);
         }
         case "DIN" -> {
            g.drawImage(i14, xIm, yIm, null);
         }
         case "MAR" -> {
            g.drawImage(i15, xIm, yIm, null);
         }
         case "CAN" -> {
            g.drawImage(i16, xIm, yIm, null);
         }
         case "NIM" -> {
            g.drawImage(i17, xIm, yIm, null);
         }
         case "BOR" -> {
            g.drawImage(i18, xIm, yIm, null);
         }
         case "CHE" -> {
            g.drawImage(i19, xIm, yIm, null);
         }
         case "VIC" -> {
            g.drawImage(i20, xIm, yIm, null);
         }
      }

   }

   public void drawShortestPath(Graph<Location> graph, Graphics g, Location l1, Location l2) {
      MyHashMap<Location, MyHashMap<Location, Integer>> map = graph.getMap();
      Location loc1 = graph.searchByAb(l1);
      Location loc2 = graph.searchByAb(l2);
      Pair<DLList<Location>, Integer> path = graph.shortestPath(loc1, loc2);
      // return new Pair<DLList<E>, Integer>(path, table.get(end).getKey());
      DLList<Location> locationsList = path.getKey();
      int totalDistance = path.getValue();
      g.setColor(Color.BLACK);
      // problem: rreturns the passed in Location and (0,0 );
      // drawMe() but with red color
      // have a get method for the graph to get by ID
      // System.out.println(locationsList);
      Location current = locationsList.get(0);
      Location old = current;
      g.setColor(new Color(2, 186, 51));

      g.setFont(new Font("Arial", Font.PLAIN, 8));
      old.drawMe(g);
      g.drawString(old.getAb(), old.getX() - 5, old.getY() - 15);
      directionsText = "";
      for (int i = 1; i < locationsList.size(); i++) {
         // System.out.println(key.getX() + ", " + key.getY());
         current = locationsList.get(i);
         current.drawMe(g);
         g.drawLine(old.getX(), old.getY(), current.getX(), current.getY());
         g.drawString(current.getAb(), current.getX() - 5, current.getY() - 15);
         g.drawString(map.get(old).get(current) + " km", (old.getX() + current.getX()) / 2,
               (old.getY() + current.getY()) / 2);
         directionsText += i + ". ";
         directionsText += (i > 1) ? "Then take " : "Take ";
         directionsText += old.getName() + " to " + current.getName() + " - " + graph.getWeight(old, current)
               + " km.\n";
         old = current;
      }
      directionsText += "The total distance is " + totalDistance + "km\n";
      directions.setText(directionsText);
   }

   public void drawMe(Graph<Location> graph, Graphics g, int x, int y) {

      MyHashMap<Location, MyHashMap<Location, Integer>> map = graph.getMap();
      // draw the locations and their connective lines.
      // x and y will be 0;
      g.setColor(Color.BLACK);
      for (Location key : map.keySet().toDLList()) {
         key.drawMe(g);
         g.setFont(new Font("Arial", Font.PLAIN, 8));
         g.drawString(key.getAb(), key.getX() - 5, key.getY() - 15);
         for (Location values : map.get(key).keySet().toDLList()) {
            // str += values + ":" + graph.get(key).get(values).toString() + ", ";
            // draw lines connecting the key's x and y to the x and y of each value
            int keyX = key.getX();
            int keyY = key.getY();
            int valueX = values.getX();
            int valueY = values.getY();
            g.setColor(Color.BLACK);

            g.drawLine(keyX, keyY, valueX, valueY);
            // draw the number+ km for each road in the middle of the road
            int distance = map.get(key).get(values);
            g.drawString(distance + " km", (keyX + valueX) / 2, (keyY + valueY) / 2);

         }
      }
   }

   @Override
   public void actionPerformed(ActionEvent e) {
      if (e.getSource() == showPath) {
         location1 = new Location(abField1.getText(), "name");
         location2 = new Location(abField2.getText(), "name2");
         drawCurrentPath = true;
      } else if (e.getSource() == unshowPath) {
         drawCurrentPath = false;
      }
      repaint();
   }

   @Override
   public void mousePressed(MouseEvent e) {
      int mouseX = e.getX();
      int mouseY = e.getY();
      // System.out.println(mouseX + ", " + mouseY);
      imageAb = "";
      clicked = null;
      for (Location each : locations) {
         if (each.clickedOn(mouseX, mouseY)) {
            imageAb = each.getAb();
            clicked = each;
         }
      }
      repaint();
   }

   @Override
   public void mouseExited(MouseEvent e) {

   }

   @Override
   public void mouseClicked(MouseEvent e) {

   }

   @Override
   public void mouseReleased(MouseEvent e) {

   }

   @Override
   public void mouseEntered(MouseEvent e) {

   }
}
