package source.ihm.gestionSouris;

import javax.swing.*;
import java.awt.event.*;

import java.awt.Color;

public abstract class GererSouris extends MouseAdapter
{

	protected JPanel     panelSrc;
	protected JComponent[] tabComposants;

	public GererSouris(JPanel paneSrc, JComponent[] tabComp)
	{

		this.panelSrc      = paneSrc;
		this.tabComposants = tabComp;
		
		for (JComponent comp : tabComp) 
			comp.addMouseListener(this);

	}

	public abstract void mouseEntered (MouseEvent ev);
	
	public void mouseExited  (MouseEvent ev) 
	{
	
		Color bgNeutre = new JButton().getBackground();

		for (JComponent comp : this.tabComposants) 
		
			if (comp.getBackground() != bgNeutre )
				comp.setBackground(bgNeutre );
	
	}
	public void mouseReleased(MouseEvent ev) {}


}
