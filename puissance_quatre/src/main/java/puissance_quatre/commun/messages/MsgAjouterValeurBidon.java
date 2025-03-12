package puissance_quatre.commun.messages;

import ca.ntro.app.messages.Message;
import puissance_quatre.commun.modeles.ModeleMaPage;
import puissance_quatre.commun.valeurs.MaValeur;

public class MsgAjouterValeurBidon extends Message<MsgAjouterValeurBidon> {
	
	private MaValeur valeur;

	public MaValeur getValeur() {
		return valeur;
	}

	public MsgAjouterValeurBidon setValeur(MaValeur valeur) {

		this.valeur = valeur;
		
		return this;
	}

	public void ajouterA(ModeleMaPage modeleMaPage) {
		modeleMaPage.ajouterValeur(valeur);
	}
	


}
