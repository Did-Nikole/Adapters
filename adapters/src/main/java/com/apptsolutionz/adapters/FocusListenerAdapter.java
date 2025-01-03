package com.apptsolutionz.adapters;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

public abstract class FocusListenerAdapter implements FocusListener{
	
	@Override
	public void focusLost(FocusEvent e) {
		// Default implementation: do nothing
	}
	
	@Override
	public void focusGained(FocusEvent e) {
		// Default implementation: do nothing
		
	}
}
