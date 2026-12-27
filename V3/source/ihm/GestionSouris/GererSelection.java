package source.ihm.gestionSouris;


import source.ihm.menu.PanelSelection;

import java.awt.event.*;
import javax.swing.*;

import java.awt.Color;

public class GererSelection extends GererSouris
{

	public GererSelection(PanelSelection panelSrc, JButton[] tabSrc)
	{
		super(panelSrc, tabSrc);
	}

	@Override 
	public void mouseEntered(MouseEvent ev)
	{
		String nomBtn = ( (JButton) ev.getSource() ).getName().toLowerCase().trim();

		if (nomBtn.equals("campagne" ) ) this.tabComposants[0].setBackground(new Color(251,128,43) ); // Orange
		if (nomBtn.equals("edition"  ) ) this.tabComposants[1].setBackground(new Color(118,43,251) ); // Violet
		if (nomBtn.equals("retour"   ) ) this.tabComposants[2].setBackground(new Color(188,75,0  ) ); // Rouge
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
