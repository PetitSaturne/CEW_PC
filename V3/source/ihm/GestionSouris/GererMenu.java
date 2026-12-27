package source.ihm.gestionSouris;

import source.ihm.menu.PanelMenu;

import java.awt.event.*;
import javax.swing.*;

import java.awt.Color;


public class GererMenu extends GererSouris
{

	public GererMenu(PanelMenu panelSrc, JButton[] tabSrc)
	{
		super(panelSrc, tabSrc);
	}
	

	@Override 
	public void mouseEntered(MouseEvent ev)
	{
		String nomBtn = ( (JButton) ev.getSource() ).getName();

		if (nomBtn.equals("jouer"       ) ) this.tabComposants[0].setBackground(new Color(100,188,0) );
		if (nomBtn.equals("paramètres"  ) ) this.tabComposants[1].setBackground(new Color(100,188,0) );
		if (nomBtn.equals("quitter"     ) ) this.tabComposants[2].setBackground(new Color(188,75,0 ) );
	}

	/*@Override
	public void mouseExited(MouseEvent ev)
	{
		Color bgNeutre = new JButton().getBackground();

		for (JComponent comp : this.tabComposants) 
		
			if (comp.getBackground() != bgNeutre )
				comp.setBackground(bgNeutre );
	}*/

	
	
}
