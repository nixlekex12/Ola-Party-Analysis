package com.yy.hiyo.camera.album.gestures;

import android.graphics.Matrix;
import android.graphics.RectF;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    @NotNull
    public static final a e = null;

    @NotNull
    private static final Matrix f = null;

    @NotNull
    private static final RectF g = null;

    @NotNull
    private final i a;
    private float b;
    private float c;
    private float d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
        f = new Matrix();
        g = new RectF();
    }

    public l(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "settings");
        this.a = r2;
    }

    public final float a() {
        return this.d;
    }

    public final float b() {
        return this.c;
    }

    public final float c() {
        return this.b;
    }

    public final float d(float r4, float r5) {
        return e.a.e(r4, this.b / r5, this.c * r5);
    }

    @NotNull
    public final l e(@NotNull j r9) {
        Intrinsics.checkNotNullParameter(r9, "state");
        float r0 = this.a.c();
        float r1 = this.a.b();
        float r2 = this.a.g();
        float r3 = this.a.f();
        boolean r4 = true;
        if (r0 != 0.0f) goto L5;
        boolean r7 = true;
    L6:
        if (r7 == false) goto L8;
    L39:
        this.d = 1.0f;
        this.c = 1.0f;
        this.b = 1.0f;
        return this;
    L8:
        if (r1 != 0.0f) goto L10;
        boolean r8 = true;
    L11:
        if (r8 == true) goto L39;
        if (r2 != 0.0f) goto L15;
        boolean r10 = true;
    L16:
        if (r10 == true) goto L39;
        if (r3 == 0.0f) goto L21;
        r4 = false;
    L21:
        if (r4 == true) goto L39;
        this.b = this.d;
        this.c = this.a.e();
        float r11 = r9.c();
        if (j.g.b(r11, 0.0f) == true) goto L26;
        Matrix r5 = f;
        r5.setRotate(r11);
        RectF r12 = g;
        r12.set(0.0f, 0.0f, r0, r1);
        r5.mapRect(r12);
        r0 = r12.width();
        r1 = r12.height();
    L26:
        float r13 = Math.min(r2 / r0, r3 / r1);
        this.d = r13;
        if (this.c > 0.0f) goto L30;
        this.c = r13;
    L30:
        if (r13 <= this.c) goto L32;
        this.c = r13;
    L32:
        float r6 = this.b;
        float r14 = this.c;
        if (r6 <= r14) goto L36;
        this.b = r14;
    L36:
        if (r13 >= this.b) goto L38;
        this.b = r13;
    L38:
        return this;
    L15:
        r10 = false;
        goto L16
    L10:
        r8 = false;
        goto L11
    L5:
        r7 = false;
        goto L6
    }
}
