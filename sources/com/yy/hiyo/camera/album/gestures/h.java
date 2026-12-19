package com.yy.hiyo.camera.album.gestures;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends ScaleGestureDetector {
    private float a;
    private float b;

    public h(@NotNull Context r2, @NotNull ScaleGestureDetector.OnScaleGestureListener r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2, r3);
        b();
    }

    private final boolean a() {
        if (isQuickScaleEnabled() == true) goto L5;
    L10:
        return false;
    L5:
        if (getCurrentSpan() != getCurrentSpanY()) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == false) goto L10;
        return true;
    L7:
        r0 = false;
        goto L8
    }

    private final void b() {
        long r2 = System.currentTimeMillis();
        MotionEvent r0 = MotionEvent.obtain(r2, r2, 3, 0.0f, 0.0f, 0);
        Intrinsics.checkNotNullExpressionValue(r0, "event");
        onTouchEvent(r0);
        r0.recycle();
    }

    @Override // android.view.ScaleGestureDetector
    public float getScaleFactor() {
        float r0 = super.getScaleFactor();
        if (a() == false) goto L15;
        float r1 = this.a;
        float r3 = this.b;
        if (r1 <= r3) goto L9;
        if (r0 <= 1.0f) goto L9;
    L16:
        return Math.max(0.8f, Math.min(r0, 1.25f));
    L9:
        if (r1 < r3) goto L11;
    L13:
        return 1.0f;
    L11:
        if (r0 >= 1.0f) goto L13;
    L15:
        return r0;
    }

    @Override // android.view.ScaleGestureDetector
    public boolean onTouchEvent(@NotNull MotionEvent r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        boolean r0 = super.onTouchEvent(r3);
        this.b = this.a;
        this.a = r3.getY();
        if (r3.getActionMasked() != 0) goto L5;
        this.b = r3.getY();
    L5:
        return r0;
    }
}
