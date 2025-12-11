import javax.swing.*;

public class GameFrame extends JFrame {
    //JFrame is a top-level GUI window in swing
    GameFrame()
    {
        this.add(new GamePanel()); //bcz all drawings and game logic happen inside game panel
        this.setTitle("Snake");//Sets the title seen at the top of the window.
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //If user clicks X, the program will close completely.
        this.setResizable(false);//Prevents resizing the window — Avoids messing the grid.
        this.pack(); //This automatically sizes the JFrame to fit GamePanel based on its preferred size
        this.setVisible(true);// shows the window
        this.setLocationRelativeTo(null);//Centers the window on the screen
    }
}
//Game Frame handle window size, title, close button, adding the game panel
