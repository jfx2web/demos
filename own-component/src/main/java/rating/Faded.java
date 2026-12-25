package rating;

import javafx.scene.effect.Effect;

import javafx.beans.property.*;
import javafx.scene.effect.Effect;

/** An effect of one's own: less colour, by a share of 0 to 1. */
public class Faded extends Effect {
    final DoubleProperty share = new SimpleDoubleProperty(this, "share", 0.5);

    public Faded() { web_follow(share); }

    @Override protected String web_own() { return web_filter("grayscale(" + share.get() + ")"); }

    public final DoubleProperty shareProperty() { return share; }
}
