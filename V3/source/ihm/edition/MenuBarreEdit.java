package source.ihm.edition;

import java.awt.event.*;

import javax.swing.*;

import source.Controleur;

public class MenuBarreEdit extends JMenuBar implements ActionListener
{

	private static final String[][] MODELE_BARRE = 
	{
		{ "M"  , "Fichier"           , "F", ""            , "true"  },
		{ "I"  , "Nouveau"           , "N", "CTRL+N"      , ""      },
		{ "I"  , "Ouvrir"            , "O", "CTRL+O"      , ""      },
		{ "I"  , "Enregistrer"       , "E", "CTRL+S"      , "false" },
		{ "I"  , "Enregistrer Sous"  , "S", "CTRL+SHIFT+S", "false" },
		{ "S"                                                       },
		{ "I"  , "Fermer"            , "F", "CTRL+W"      , "false" },
		{ "I"  , "Quitter"           , "Q", "ALT+F4"      , ""      },
		{ "M"  , "Edition"           , "E", ""            , "true"  },
		{ "I"  , "Palette d'éléments", "P", "ALT+P"       , ""      },
		{ "I"  , "Annuler"           , "A", "CTRL+Z"      , ""      },
		{ "I"  , "Rétablir"          , "R", "CTRL+Y"      , ""      },
		//{ "I"  , "Zoomer"            ,"m" , "CTRL+SHIFT+Z", "false" },
		{ "M"  , "Aide"              ,"A" ,  ""           , "false" },
	};

	private Controleur   ctrl;
	private FrameEdition frameMere;

	public MenuBarreEdit(Controleur ctrl, FrameEdition frameMere)
	{
		this.ctrl      = ctrl;
		this.frameMere = frameMere;

		this.ctrl      = ctrl;
		this.frameMere = frameMere;

		/* ---------------------------------- */
		/*      Composition de la MenuBar     */
		/* ---------------------------------- */

		JMenu menu = null;

		for (int cptLig = 0; cptLig < MenuBarreEdit.MODELE_BARRE.length; cptLig++) 
		{
			for (int cptCol = 0; cptCol < MenuBarreEdit.MODELE_BARRE[cptLig].length; cptCol++)
			{
				if ( MenuBarreEdit.MODELE_BARRE[cptLig][cptCol].equals("M") )
				{
					menu = new JMenu( MenuBarreEdit.MODELE_BARRE[cptLig][cptCol +1] );
					menu.setMnemonic( MenuBarreEdit.MODELE_BARRE[cptLig][cptCol +2].charAt(0) );
					menu.setName(menu.getText().toLowerCase() );

					if (!MenuBarreEdit.MODELE_BARRE[cptLig][cptCol +4].equals("") )
						menu.setEnabled(Boolean.parseBoolean(MenuBarreEdit.MODELE_BARRE[cptLig][cptCol +4]));
					
					this.add(menu);
				}

				if (MenuBarreEdit.MODELE_BARRE[cptLig][cptCol].equals("I") )
				{
					JMenuItem menui = new JMenuItem(MenuBarreEdit.MODELE_BARRE[cptLig][cptCol +1] );

					menui.setMnemonic      ( MenuBarreEdit.MODELE_BARRE[cptLig][cptCol +2].charAt(0) );
					menui.setName          (menui.getText().toLowerCase() );
					menui.addActionListener(this);

					if (!MenuBarreEdit.MODELE_BARRE[cptLig][cptCol +4].equals("") )
						menui.setEnabled(Boolean.parseBoolean(MenuBarreEdit.MODELE_BARRE[cptLig][cptCol +4]));

					if (MenuBarreEdit.MODELE_BARRE[cptLig][	MenuBarreEdit.MODELE_BARRE[cptLig].length -2].contains("+") )
					{
						int    iSep = 0;
						char sAccelerator;
						String sInput = "";
						String sLigne = MenuBarreEdit.MODELE_BARRE[cptLig][	MenuBarreEdit.MODELE_BARRE[cptLig].length -2];

						for (int cpt = 0; cpt < sLigne.length(); cpt++) 
						{
							if (sLigne.charAt(cpt) == '+') 
								iSep = cpt;
					
						}

						sInput       = sLigne.substring(0,iSep);
						sAccelerator = sLigne.charAt(iSep +1);;

						String kStroke = "";

						if (sInput.contains("CTRL" ) ) kStroke += "control ";
						if (sInput.contains("SHIFT") ) kStroke += "shift "  ;
						if (sInput.contains("ALT"  ) ) kStroke += "alt "    ;

						menui.setAccelerator(KeyStroke.getKeyStroke(kStroke += sAccelerator) );
					}
					menu.add( menui);
				}
				if (MenuBarreEdit.MODELE_BARRE[cptLig][0].equals("S") ) menu.addSeparator();
			}
		}

	}

	@Override
	public void actionPerformed(ActionEvent e) 
	{
		String nomMenui = ((JMenuItem) e.getSource() ).getText();

		switch (nomMenui) 
		{
			case "Quitter"            -> this.ctrl.lancerFrame("Menu");
			case "Palette d'éléments" -> this.frameMere.gererPanelAjout();


		}
	}

}
