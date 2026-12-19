package com.yy.hiyo.camera.album.gestures;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.Gravity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    @NotNull
    public static final d a = null;

    @NotNull
    private static final Matrix b = null;

    @NotNull
    private static final RectF c = null;

    @NotNull
    private static final Rect d = null;

    @NotNull
    private static final Rect e = null;

    static {
        a = new d();
        b = new Matrix();
        c = new RectF();
        d = new Rect();
        e = new Rect();
    }

    private d() {
    }

    public final void a(@NotNull i r4, @NotNull Point r5) {
        Intrinsics.checkNotNullParameter(r4, "settings");
        Intrinsics.checkNotNullParameter(r5, "out");
        Rect r0 = e;
        d(r4, r0);
        Rect r6 = d;
        Gravity.apply(17, 0, 0, r0, r6);
        r5.set(r6.left, r6.top);
    }

    public final void b(@NotNull Matrix r5, @NotNull i r6, @NotNull Rect r7) {
        Intrinsics.checkNotNullParameter(r5, "matrix");
        Intrinsics.checkNotNullParameter(r6, "settings");
        Intrinsics.checkNotNullParameter(r7, "out");
        RectF r0 = c;
        r0.set(0.0f, 0.0f, r6.c(), r6.b());
        r5.mapRect(r0);
        int r8 = Math.round(r0.width());
        int r1 = Math.round(r0.height());
        Rect r2 = d;
        r2.set(0, 0, r6.g(), r6.f());
        Gravity.apply(17, r8, r1, r2, r7);
    }

    public final void c(@NotNull j r2, @NotNull i r3, @NotNull Rect r4) {
        Intrinsics.checkNotNullParameter(r2, "state");
        Intrinsics.checkNotNullParameter(r3, "settings");
        Intrinsics.checkNotNullParameter(r4, "out");
        Matrix r0 = b;
        r2.b(r0);
        b(r0, r3, r4);
    }

    public final void d(@NotNull i r5, @NotNull Rect r6) {
        Intrinsics.checkNotNullParameter(r5, "settings");
        Intrinsics.checkNotNullParameter(r6, "out");
        Rect r0 = d;
        r0.set(0, 0, r5.g(), r5.f());
        Gravity.apply(17, r5.g(), r5.f(), r0, r6);
    }
}
