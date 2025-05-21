package seng201.team092;

import seng201.team092.gui.MainWindow;

/**
 * Default entry point class
 * @author Harsh Kathiirya
 */
public class App {

    /**
     * Creates a new instance of App.
     */
    public App() {
        //Present only to provide Javadoc and avoid warnings
    }
    /**
     * Entry point which runs the javaFX application
     * @param args program arguments from command line
     */
    public static void main(String[] args) {
        MainWindow.launchWrapper(args);
    }
}
