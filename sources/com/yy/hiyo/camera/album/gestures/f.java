package com.yy.hiyo.camera.album.gestures;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    @NotNull
    public static final a f = null;

    @NotNull
    private static final Matrix g = null;

    @NotNull
    private static final float[] h = null;

    @NotNull
    private static final Rect i = null;

    @NotNull
    private static final RectF j = null;

    @NotNull
    private final i a;

    @NotNull
    private final RectF b;
    private float c;
    private float d;
    private float e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
        g = new Matrix();
        h = new float[2];
        i = new Rect();
        j = new RectF();
    }

    public f(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "settings");
        this.a = r2;
        this.b = new RectF();
    }

    private final void a(RectF r5, Rect r6) {
        if (r5.width() >= r6.width()) goto L5;
        this.b.left = r5.left - (r6.width() - r5.width());
        this.b.right = r5.left;
    L7:
        if (r5.height() >= r6.height()) goto L9;
        this.b.top = r5.top - (r6.height() - r5.height());
        this.b.bottom = r5.top;
        return;
    L9:
        RectF r7 = this.b;
        float r8 = r6.top;
        r7.bottom = r8;
        r7.top = r8;
        return;
    L5:
        RectF r0 = this.b;
        float r1 = r6.left;
        r0.right = r1;
        r0.left = r1;
        goto L7
    }

    public final void b(float r6, float r7) {
        float[] r0 = h;
        r0[0] = r6;
        r0[1] = r7;
        float r8 = this.c;
        if (r8 != 0.0f) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == true) goto L8;
        Matrix r3 = g;
        r3.setRotate(-r8, this.d, this.e);
        r3.mapPoints(r0);
    L8:
        this.b.union(r0[0], r0[1]);
        return;
    L5:
        r2 = false;
        goto L6
    }

    public final void c(@NotNull RectF r5) {
        Intrinsics.checkNotNullParameter(r5, "out");
        float r0 = this.c;
        if (r0 != 0.0f) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        r5.set(this.b);
        return;
    L8:
        Matrix r2 = g;
        r2.setRotate(r0, this.d, this.e);
        r2.mapRect(r5, this.b);
        return;
    L5:
        r1 = false;
        goto L6
    }

    public final void d(float r7, float r8, float r9, float r10, @NotNull PointF r11) {
        Intrinsics.checkNotNullParameter(r11, "out");
        float[] r0 = h;
        r0[0] = r7;
        r0[1] = r8;
        float r12 = this.c;
        if (r12 != 0.0f) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == true) goto L8;
        Matrix r4 = g;
        r4.setRotate(-r12, this.d, this.e);
        r4.mapPoints(r0);
    L8:
        e r13 = e.a;
        float r5 = r0[0];
        RectF r6 = this.b;
        r0[0] = r13.e(r5, r6.left - r9, r6.right + r9);
        float r14 = r0[1];
        RectF r15 = this.b;
        r0[1] = r13.e(r14, r15.top - r10, r15.bottom + r10);
        float r16 = this.c;
        if (r16 != 0.0f) goto L11;
        boolean r17 = true;
    L12:
        if (r17 == true) goto L14;
        Matrix r18 = g;
        r18.setRotate(r16, this.d, this.e);
        r18.mapPoints(r0);
    L14:
        r11.set(r0[0], r0[1]);
        return;
    L11:
        r17 = false;
        goto L12
    L5:
        r3 = false;
        goto L6
    }

    public final void e(float r8, float r9, @NotNull PointF r10) {
        Intrinsics.checkNotNullParameter(r10, "out");
        d(r8, r9, 0.0f, 0.0f, r10);
    }

    @NotNull
    public final f f(@NotNull j r9) {
        Intrinsics.checkNotNullParameter(r9, "state");
        RectF r0 = j;
        d r1 = d.a;
        i r2 = this.a;
        Rect r3 = i;
        r1.d(r2, r3);
        r0.set(r3);
        this.c = 0.0f;
        this.e = 0.0f;
        this.d = 0.0f;
        Matrix r4 = g;
        r9.b(r4);
        if (j.g.b(this.c, 0.0f) == true) goto L5;
        r4.postRotate(-this.c, this.d, this.e);
    L5:
        r1.b(r4, this.a, r3);
        a(r0, r3);
        r9.b(r4);
        r0.set(0.0f, 0.0f, this.a.c(), this.a.b());
        r4.mapRect(r0);
        float[] r10 = h;
        r10[1] = 0.0f;
        r10[0] = 0.0f;
        r4.mapPoints(r10);
        this.b.offset(r10[0] - r0.left, r10[1] - r0.top);
        return this;
    }
}
