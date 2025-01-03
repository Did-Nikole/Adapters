package com.apptsolutionz.adapters;
import java.awt.event.KeyEvent; // Import for KeyEvent class
import java.awt.event.KeyListener; // Import for KeyListener interface

/**
 * An abstract adapter class for the KeyListener interface.
 * 
 * This class provides empty implementations for the keyTyped(), keyReleased(), and keyPressed() methods.
 * Subclasses can override these methods to provide specific behavior for key events.
 */
public abstract class KeyListenerAdapter implements KeyListener {

    /**
     * Invoked when a key is typed.
     * 
     * @param e The KeyEvent object.
     */
    @Override
    public void keyTyped(KeyEvent e) {
        // Default implementation: do nothing
    }

    /**
     * Invoked when a key is released.
     * 
     * @param e The KeyEvent object.
     */
    @Override
    public void keyReleased(KeyEvent e) {
        // Default implementation: do nothing
    }

    /**
     * Invoked when a key is pressed.
     * 
     * @param e The KeyEvent object.
     */
    @Override
    public void keyPressed(KeyEvent e) {
        // Default implementation: do nothing
    }
}