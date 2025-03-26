package puissance_quatre.frontal.controles;

import ca.ntro.app.fx.controls.ResizableWorld2dCanvasFx;
import puissance_quatre.commun.monde2d.MondePuissanceQuatre2d;

public class CanvasTutoriel extends ResizableWorld2dCanvasFx {

    @Override
    protected void initialize() {

        setInitialWorldSize(MondePuissanceQuatre2d.LARGEUR_MONDE, MondePuissanceQuatre2d.HAUTEUR_MONDE);
    }

    public void vider() {
        drawOnCanvas(gc -> {
            gc.clearRect(0, 0, getWidth(), getHeight());
        });
    }

    public void afficherFps(String fps) {
        drawOnCanvas(gc -> {

            gc.fillText(fps, 0, 12);

        });
    }

}
