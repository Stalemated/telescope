package com.stalemated.telescope.config;

import com.stalemated.lib.config.annotation.Comment;
import com.stalemated.lib.config.annotation.EnabledIf;
import com.stalemated.lib.config.annotation.Format;
import com.stalemated.lib.config.annotation.RangeDouble;
import com.stalemated.lib.config.annotation.RangeInt;
import com.stalemated.lib.config.annotation.Title;
import com.stalemated.lib.util.math.Easing;
import com.stalemated.telescope.zoom.ZoomMode;

public class TelescopeConfig {
    @Title("zoom")
    @Comment("HOLD zooms while the key is held. TOGGLE turns the zoom on and off with each press. TAP_OR_HOLD zooms while the key is held, and a quick tap keeps the zoom on until the next press")
    public ZoomMode zoomMode = ZoomMode.TAP_OR_HOLD;

    @Comment("How many times closer the view gets when you press the key. With Auto Focus, only used when there is nothing in sight")
    @RangeDouble(min = 1.5, max = 50.0, step = 0.5)
    @Format("%.1fx")
    public double zoomAmount = 4.0;

    @Comment("The most that the scroll wheel and Auto Focus can zoom")
    @RangeDouble(min = 2.0, max = 100.0, step = 1.0)
    @Format("%.0fx")
    public double maxZoom = 20.0;

    @Comment("Picks the zoom from the distance to the block or entity you are looking at, so it looks Focus Distance blocks away")
    public boolean autoFocus = true;

    @Comment("With Auto Focus, how many blocks away the target looks after zooming")
    @EnabledIf("autoFocus")
    @RangeDouble(min = 2.0, max = 32.0, step = 1.0)
    @Format("%.0f blocks")
    public double focusDistance = 8.0;

    @Comment("Zooms the hand and the held item too")
    public boolean zoomHand = false;

    @Title("scroll")
    @Comment("While zoomed, the scroll wheel zooms further in or out instead of changing the hotbar slot")
    public boolean scrollZoom = true;

    @Comment("How much each scroll step zooms, in percent")
    @EnabledIf("scrollZoom")
    @RangeInt(min = 5, max = 100, step = 5)
    @Format("%d%%")
    public int scrollStep = 25;

    @Comment("Starts the next zoom where the scroll wheel left the last one, until the game closes. Auto Focus ignores it")
    @EnabledIf("scrollZoom")
    public boolean rememberScrollZoom = false;

    @Title("animation")
    @Comment("Seconds the zoom takes to get closer. 0 is instant")
    @RangeDouble(min = 0.0, max = 3.0, step = 0.05)
    @Format("%.2f s")
    public double zoomInTime = 0.25;

    @Comment("The curve of the zoom as it gets closer: LINEAR, or EASE_IN_, EASE_OUT_ or EASE_IN_OUT_ followed by SINE, QUAD, CUBIC or EXPO")
    public Easing zoomInEasing = Easing.EASE_OUT_CUBIC;

    @Comment("Seconds the zoom takes to go back. 0 is instant")
    @RangeDouble(min = 0.0, max = 3.0, step = 0.05)
    @Format("%.2f s")
    public double zoomOutTime = 0.20;

    @Comment("The curve of the zoom as it goes back: LINEAR, or EASE_IN_, EASE_OUT_ or EASE_IN_OUT_ followed by SINE, QUAD, CUBIC or EXPO")
    public Easing zoomOutEasing = Easing.EASE_OUT_CUBIC;

    @Comment("Seconds each scroll step takes. 0 is instant")
    @EnabledIf("scrollZoom")
    @RangeDouble(min = 0.0, max = 1.0, step = 0.05)
    @Format("%.2f s")
    public double scrollTime = 0.10;

    @Title("camera")
    @Comment("How much slower the mouse turns while zoomed, in percent. At 100 the view moves across the screen as fast as without zoom")
    @RangeInt(min = 0, max = 100, step = 5)
    @Format("%d%%")
    public int sensitivityReduction = 100;

    @Comment("Smooths the mouse like the cinematic camera while zoomed")
    public boolean cinematicCamera = false;

    @Comment("While zoomed, draws entities as many times further away as the zoom brings them closer")
    public boolean farSight = true;

    @Comment("Takes the zoom off when you get hurt")
    public boolean zoomOutWhenHurt = false;
}
