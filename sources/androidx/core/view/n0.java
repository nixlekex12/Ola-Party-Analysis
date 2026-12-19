package androidx.core.view;

import android.view.MotionEvent;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class n0 {
    @Deprecated
    public static int a(MotionEvent r0, int r1) {
        return r0.findPointerIndex(r1);
    }

    @Deprecated
    public static int b(MotionEvent r0) {
        return r0.getActionIndex();
    }

    @Deprecated
    public static int c(MotionEvent r0) {
        return r0.getActionMasked();
    }

    @Deprecated
    public static int d(MotionEvent r0, int r1) {
        return r0.getPointerId(r1);
    }

    @Deprecated
    public static float e(MotionEvent r0, int r1) {
        return r0.getX(r1);
    }

    @Deprecated
    public static float f(MotionEvent r0, int r1) {
        return r0.getY(r1);
    }

    public static boolean g(@NonNull MotionEvent r0, int r1) {
        if ((r0.getSource() & r1) != r1) goto L5;
        return true;
    L5:
        return false;
    }
}
