package documentundomanagement;

import javax.swing.SwingUtilities;

/**
 * Entry point of the application.
 * The program starts at the login screen; after a successful login,
 * LoginFrame opens DocumentGUI.
 */
public class DocumentUndoManagement {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                LoginFrame login = new LoginFrame();
                login.setLocationRelativeTo(null); // center on screen
                login.setVisible(true);
            }
        });
    }
}