package rating;

import javafx.scene.paint.Color;
import jfx2web.Dom;
import jfx2web.Gfx;
import jfx2web.Graphic;

import javafx.beans.property.DoubleProperty;
import jfx2web.*;

/** A bar of a length, drawn. */
public class Bar extends Graphic {
    final DoubleProperty length = web_number("length", 100);

    @Override protected double[] web_box() { return new double[] { 0, 0, length.get(), 8 }; }

    @Override
    protected void web_draw() {
        Dom.clear(web_host);
        web_spanX = length.get();
        web_spanY = 8;
        var svg = Gfx.svg(web_host, "svg");
        Gfx.set(svg, "width", web_spanX);
        Gfx.set(svg, "height", web_spanY);
        var line = Gfx.svg(svg, "rect");
        Gfx.set(line, "width", web_spanX);
        Gfx.set(line, "height", web_spanY);
        Gfx.set(line, "rx", 4);
        Gfx.set(line, "fill", Color.STEELBLUE.web_css());
    }

    public final DoubleProperty lengthProperty() { return length; }
}
