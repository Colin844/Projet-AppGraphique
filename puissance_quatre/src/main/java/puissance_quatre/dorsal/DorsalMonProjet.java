package puissance_quatre.dorsal;

import ca.ntro.app.backend.LocalBackendNtro;
import ca.ntro.app.tasks.backend.BackendTasks;
import puissance_quatre.dorsal.taches.ModifierMonModele;

public class DorsalMonProjet extends LocalBackendNtro {

	@Override
	public void createTasks(BackendTasks tasks) {
		ModifierMonModele.creerTaches(tasks);
	}


}
