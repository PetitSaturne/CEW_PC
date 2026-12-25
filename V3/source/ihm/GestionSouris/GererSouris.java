package source.ihm.GestionSouris;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JComponent;
import javax.swing.JPanel;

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

	/*protected void setPanelSrc(JPanel panel)
	{
		if (panel != null) this.panelSrc = panel;	
	}

	protected void setComposants(JComponent[] tab)
	{

		boolean estValide = true;

		if (tab == null) estValide = false;

		for (JComponent comp : tab) 
			if (comp == null) 
				estValide = false;

		if (estValide) this.tabComposants = tab;
		
	}*/



	public void mouseEntered (MouseEvent ev  ) {}
	public void mouseExited  (MouseEvent ev  ) {}
	public void mouseReleased(MouseEvent ev  ) {}


}
