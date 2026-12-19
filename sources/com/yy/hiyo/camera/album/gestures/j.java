package com.yy.hiyo.camera.album.gestures;

import android.graphics.Matrix;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    @NotNull
    public static final a g = null;

    @NotNull
    private final Matrix a;

    @NotNull
    private final float[] b;
    private float c;
    private float d;
    private float e;
    private float f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a(float r2) {
            if (r2 <= 0.001f) goto L6;
            return 1;
        L6:
            if (r2 >= (-0.001f)) goto L8;
            return -1;
        L8:
            return 0;
        }

        public final boolean b(float r3, float r4) {
            if (r3 >= (r4 - 0.001f)) goto L5;
        L7:
            return false;
        L5:
            if (r3 > (r4 + 0.001f)) goto L7;
            return true;
        }
    }

    static {
        g = new a(null);
    }

    public j() {
        this.a = new Matrix();
        this.b = new float[9];
        this.e = 1.0f;
    }

    private final void m(boolean r7, boolean r8) {
        this.a.getValues(this.b);
        float[] r0 = this.b;
        this.c = r0[2];
        this.d = r0[5];
        if (r7 == false) goto L5;
        this.e = (float) Math.hypot(r0[1], r0[4]);
    L5:
        if (r8 == false) goto L8;
        float[] r9 = this.b;
        this.f = (float) Math.toDegrees(Math.atan2(r9[3], r9[4]));
        return;
    }

    @NotNull
    public final j a() {
        j r0 = new j();
        r0.j(this);
        return r0;
    }

    public final void b(@NotNull Matrix r2) {
        Intrinsics.checkNotNullParameter(r2, "matrix");
        r2.set(this.a);
    }

    public final float c() {
        return this.f;
    }

    public final float d() {
        return this.c;
    }

    public final float e() {
        return this.d;
    }

    public boolean equals(@Nullable Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if (r6 != null) goto L8;
    L21:
        return false;
    L8:
        if (Intrinsics.c(j.class, r6.getClass()) == false) goto L21;
        j r7 = (j) r6;
        a r2 = g;
        if (r2.b(r7.c, this.c) == true) goto L13;
    L19:
        return false;
    L13:
        if (r2.b(r7.d, this.d) == false) goto L19;
        if (r2.b(r7.e, this.e) == false) goto L19;
        if (r2.b(r7.f, this.f) == false) goto L19;
        return true;
    }

    public final float f() {
        return this.e;
    }

    public final void g(float r2, float r3, float r4) {
        this.a.postRotate(r2, r3, r4);
        m(false, true);
    }

    public final void h(float r3, float r4, float r5) {
        this.a.postRotate((-this.f) + r3, r4, r5);
        m(false, true);
    }

    public int hashCode() {
        float r0 = this.c;
        boolean r1 = true;
        int r3 = 0;
        if (r0 != 0.0f) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == true) goto L8;
        int r2 = Float.floatToIntBits(r0);
    L9:
        int r5 = r2 * 31;
        float r6 = this.d;
        if (r6 != 0.0f) goto L12;
        boolean r7 = true;
    L13:
        if (r7 == true) goto L15;
        int r8 = Float.floatToIntBits(r6);
    L16:
        int r9 = (r5 + r8) * 31;
        float r10 = this.e;
        if (r10 != 0.0f) goto L19;
        boolean r11 = true;
    L20:
        if (r11 == true) goto L22;
        int r12 = Float.floatToIntBits(r10);
    L23:
        int r13 = (r9 + r12) * 31;
        float r14 = this.f;
        if (r14 == 0.0f) goto L27;
        r1 = false;
    L27:
        if (r1 == true) goto L30;
        r3 = Float.floatToIntBits(r14);
    L30:
        return r13 + r3;
    L22:
        r12 = 0;
        goto L23
    L19:
        r11 = false;
        goto L20
    L15:
        r8 = 0;
        goto L16
    L12:
        r7 = false;
        goto L13
    L8:
        r2 = 0;
        goto L9
    L5:
        r4 = false;
        goto L6
    }

    public final void i(float r4, float r5, float r6, float r7) {
    L3:
        if (r7 >= (-180.0f)) goto L6;
        r7 = r7 + 360.0f;
    L6:
        if (r7 <= 180.0f) goto L8;
        r7 = r7 - 360.0f;
        goto L6
    L8:
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.a.reset();
        boolean r1 = true;
        if (r6 != 1.0f) goto L11;
        boolean r0 = true;
    L12:
        if (r0 == true) goto L15;
        this.a.postScale(r6, r6);
    L15:
        if (r7 == 0.0f) goto L18;
        r1 = false;
    L18:
        if (r1 == true) goto L20;
        this.a.postRotate(r7);
    L20:
        this.a.postTranslate(r4, r5);
        return;
    L11:
        r0 = false;
        goto L12
    }

    public final void j(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "other");
        this.c = r2.c;
        this.d = r2.d;
        this.e = r2.e;
        this.f = r2.f;
        this.a.set(r2.a);
    }

    public final void k(float r2, float r3) {
        this.a.postTranslate(r2, r3);
        m(false, false);
    }

    public final void l(float r3, float r4) {
        this.a.postTranslate((-this.c) + r3, (-this.d) + r4);
        m(false, false);
    }

    public final void n(float r2, float r3, float r4) {
        this.a.postScale(r2, r2, r3, r4);
        m(true, false);
    }

    public final void o(float r4, float r5, float r6) {
        Matrix r0 = this.a;
        float r1 = this.e;
        r0.postScale(r4 / r1, r4 / r1, r5, r6);
        m(true, false);
    }

    @NotNull
    public String toString() {
        return "State(x=" + this.c + ", y=" + this.d + ", zoom=" + this.e + ", rotation=" + this.f + ')';
    }
}
