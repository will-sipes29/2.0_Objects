//Basic Game Application
//Version 2
// Basic Object, Image, Movement
// Astronaut moves to the right.
// Threaded

//K. Chun 8/2018

//*******************************************************************************
//Import Section
//Add Java libraries needed for the game
//import java.awt.Canvas;

//Graphics Libraries
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;


//*******************************************************************************
// Class Definition Section

public class BasicGameApp implements Runnable {

   //Variable Definition Section
   
   //Sets the width and height of the program window
	final int WIDTH = 1200;
	final int HEIGHT = 700;

	public JFrame frame;
	public Canvas canvas;
    public JPanel panel;
   
	public BufferStrategy bufferStrategy;
	public Image astroPic;
	public Image blackHolePic;
	public Image asteroidPic;

	public Astronaut astro1;
	public Astronaut astro2;
	public Astronaut astro3;

	public Asteroid asteroid1;

	public static void main(String[] args) {
		BasicGameApp ex = new BasicGameApp();   //creates a new instance of the game
		new Thread(ex).start();                 //creates a thread & starts up the code in the run( ) method
	}


	public BasicGameApp() {
      
      setUpGraphics();

		astroPic = Toolkit.getDefaultToolkit().getImage("astronaut.png"); //load the picture
		blackHolePic = Toolkit.getDefaultToolkit().getImage("blackHole.png");
		asteroidPic = Toolkit.getDefaultToolkit().getImage("asteroid.png");

		astro1 = new Astronaut(300,350);
		astro2 = new Astronaut(900,350);
		astro3 = new Astronaut((int)(Math.random()*1000)+100,(int)(Math.random()*500)+100);

		astro2.dx = -10;
		astro2.dy = (int)(Math.random()*10)+1;
		astro3.dx = (int)(Math.random()*20)+1;
		astro3.dy = (int)(Math.random()*20)+1;

		asteroid1 = new Asteroid(0,0);

	}// BasicGameApp()

   
//*******************************************************************************

   // plays the game
	public void run() {

      //for the moment we will loop things forever.
		while (true) {

         moveThings();  //move all the game objects
         render();  // paint the graphics
         pause(20); // sleep for 10 ms
		}
	}


	public void moveThings() {
      //calls the move( ) code in the objects
		astro1.move();
		astro2.move();
		astro3.move();
		asteroid1.move();
		crash();
	}

	public void crash(){
		if(astro1.hitbox.intersects(astro2.hitbox) && astro1.isCrashing == false){

			System.out.println("CRASH");

			astro1.isCrashing = true;
			astro2.isCrashing = true;
			astro2.isAlive = false;

			astro1.width = astro1.width + 10;
			astro1.height = astro1.height + 10;
			astro2.width = astro2.width + 10;
			astro2.height = astro2.height + 10;

			if(Math.abs(astro1.xpos-astro2.xpos) < Math.abs(astro1.ypos-astro2.ypos)){
				astro1.dy = astro1.dy * -1;
				astro2.dy = astro2.dy * -1;
			}
			if(Math.abs(astro1.ypos-astro2.ypos) < Math.abs(astro1.xpos-astro2.xpos)){
				astro1.dx = astro1.dx * -1;
				astro2.dx = astro2.dx * -1;
			}
		}
		if(!astro1.hitbox.intersects(astro2.hitbox)){
			astro1.isCrashing = false;
			astro2.isCrashing = false;
		}
	}

   //Pauses or sleeps the computer for the amount specified in milliseconds
   public void pause(int time ){
			try {
				Thread.sleep(time);
			} catch (InterruptedException e) {

			}
   }

   //Graphics setup method
   private void setUpGraphics() {
      frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.
   
      panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
      panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
      panel.setLayout(null);   //set the layout
   
      // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
      // and trap input events (Mouse and Keyboard events)
      canvas = new Canvas();  
      canvas.setBounds(0, 0, WIDTH, HEIGHT);
      canvas.setIgnoreRepaint(true);
   
      panel.add(canvas);  // adds the canvas to the panel.
   
      // frame operations
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
      frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
      frame.setResizable(false);   //makes it so the frame cannot be resized
      frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!
      
      // sets up things so the screen displays images nicely.
      canvas.createBufferStrategy(2);
      bufferStrategy = canvas.getBufferStrategy();
      canvas.requestFocus();
      System.out.println("DONE graphic setup");
   
   }

	//paints things on the screen
	private void render() {
		Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
		g.clearRect(0, 0, WIDTH, HEIGHT);
		//todo: start code here

		g.drawImage(blackHolePic, 0, 0, WIDTH, HEIGHT, null);

        //draw the image of the astronaut
		g.drawImage(astroPic, astro1.xpos, astro1.ypos, astro1.width, astro1.height, null);
		g.drawRect(astro1.hitbox.x, astro1.hitbox.y, astro1.hitbox.width, astro1.hitbox.height);

		if(astro2.isAlive == true){
			g.drawImage(astroPic, astro2.xpos, astro2.ypos, astro2.width, astro2.height, null);
			g.drawRect(astro2.hitbox.x, astro2.hitbox.y, astro2.hitbox.width, astro2.hitbox.height);
		}

		g.drawImage(astroPic, astro3.xpos, astro3.ypos, astro3.width, astro3.height, null);

		g.drawImage(asteroidPic, asteroid1.xpos, asteroid1.ypos, asteroid1.width, asteroid1.height, null);
		g.drawRect(asteroid1.hitbox.x, asteroid1.hitbox.y, asteroid1.hitbox.width, asteroid1.hitbox.height);



		// end here
		g.dispose();

		bufferStrategy.show();
	}
}