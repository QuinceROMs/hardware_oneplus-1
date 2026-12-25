package android.view;

public class OplusViewScroller {

    /** Like {@link View#scrollTo(int, int)}, for views that call this from their override. */
    public static void scrollTo(View view, int x, int y) {
        int oldX = view.mScrollX;
        int oldY = view.mScrollY;
        if (oldX == x && oldY == y) {
            return;
        }
        view.mScrollX = x;
        view.mScrollY = y;
        view.invalidateParentCaches();
        view.onScrollChanged(x, y, oldX, oldY);
        if (!view.awakenScrollBars()) {
            view.postInvalidateOnAnimation();
        }
    }
}
