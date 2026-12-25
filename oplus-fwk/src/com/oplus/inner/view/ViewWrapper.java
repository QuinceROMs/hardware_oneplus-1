package com.oplus.inner.view;

import android.compat.annotation.UnsupportedAppUsage;
import android.view.OplusViewScroller;
import android.view.View;

public class ViewWrapper {

    @UnsupportedAppUsage
    public static void setScrollXForColor(View view, int x) {
        OplusViewScroller.scrollTo(view, x, view.getScrollY());
    }

    @UnsupportedAppUsage
    public static void setScrollYForColor(View view, int y) {
        OplusViewScroller.scrollTo(view, view.getScrollX(), y);
    }
}
