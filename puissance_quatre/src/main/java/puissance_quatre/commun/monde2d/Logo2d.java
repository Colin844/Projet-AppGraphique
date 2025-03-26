package puissance_quatre.commun.monde2d;

import ca.ntro.app.Ntro;
import ca.ntro.app.fx.controls.World2dMouseEventFx;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.shape.ArcType;

public class Logo2d extends ObjetPuissanceQuatre2d {

    private static final double EPSILON = 0;

    private static final Image image = new Image("/images/logo_puissance_quatre.png");

    public Logo2d() {
        super();
    }

    @Override
    public void initialize() {
        setWidth(100);
        setHeight(100);
        setTopLeftX(100);
        setTopLeftY(100);

        setSpeedX(100 + Ntro.random().nextInt(100));
    }

    @Override
    public void drawOnWorld(GraphicsContext gc) {

        gc.fillArc(getTopLeftX(),
                getTopLeftY(),
                getWidth(),
                getHeight(),
                0,
                360,
                ArcType.CHORD);

        gc.drawImage(image, getTopLeftX(), getTopLeftY(), getWidth(), getHeight());

    }

    @Override
    protected boolean onMouseEvent(World2dMouseEventFx mouseEvent) {
        return false;
    }

    @Override
    public String id() {
        return "logo";
    }

    @Override
    public void onTimePasses(double secondsElapsed) {
        super.onTimePasses(secondsElapsed);

        if (logoFrappeMurDroit()) {
            logoRebondirSurMurDroit();
        } else if (logoFrappeMurGauche()) {
            logoRebondirSurMurGauche();
        }
    }

    private boolean logoFrappeMurGauche() {
        return getTopLeftX() <= 0;
    }

    private boolean logoFrappeMurDroit() {
        return getTopLeftX() + getWidth() >= getWorld2d().getWidth();
    }

    private void logoRebondirSurMurGauche() {
        setTopLeftX(0 + EPSILON);
        setSpeedX(-getSpeedX());
    }

    private void logoRebondirSurMurDroit() {
        setTopLeftX(getWorld2d().getWidth() - getWidth() - EPSILON);
        setSpeedX(-getSpeedX());
    }

}
