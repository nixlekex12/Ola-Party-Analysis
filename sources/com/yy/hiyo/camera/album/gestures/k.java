package com.yy.hiyo.camera.album.gestures;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    @NotNull
    public static final a f = null;

    @NotNull
    private static final j g = null;

    @NotNull
    private static final Rect h = null;

    @NotNull
    private static final RectF i = null;

    @NotNull
    private static final Point j = null;

    @NotNull
    private static final PointF k = null;

    @NotNull
    private final i a;
    private boolean b;
    private float c;

    @NotNull
    private final l d;

    @NotNull
    private final f e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
        g = new j();
        h = new Rect();
        i = new RectF();
        j = new Point();
        k = new PointF();
    }

    public k(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "settings");
        this.a = r2;
        this.b = true;
        this.d = new l(r2);
        this.e = new f(r2);
    }

    private final float a(float r6, float r7, float r8, float r9, float r10) {
        boolean r0 = true;
        if (r10 != 0.0f) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L8;
        return r6;
    L8:
        float r4 = (r6 + r7) * 0.5f;
        if (r4 >= r8) goto L14;
        if (r6 >= r7) goto L14;
        float r11 = (r8 - r4) / r10;
    L20:
        if (r11 == 0.0f) goto L23;
        r0 = false;
    L23:
        if (r0 == false) goto L26;
        return r6;
    L26:
        if (r11 <= 1.0f) goto L29;
        r11 = 1.0f;
    L29:
        return r6 - (((float) Math.sqrt(r11)) * (r6 - r7));
    L14:
        if (r4 > r9) goto L16;
    L18:
        r11 = 0.0f;
        goto L20
    L16:
        if (r6 <= r7) goto L18;
        r11 = (r4 - r9) / r10;
        goto L20
    L5:
        r3 = false;
        goto L6
    }

    private final float c(float r6, float r7, float r8, float r9, float r10) {
        boolean r0 = true;
        if (r10 != 1.0f) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
        return r6;
    L8:
        float r3 = r8 / r10;
        float r11 = r10 * r9;
        if (r6 >= r8) goto L14;
        if (r6 >= r7) goto L14;
        float r12 = (r8 - r6) / (r8 - r3);
    L20:
        if (r12 == 0.0f) goto L23;
        r0 = false;
    L23:
        if (r0 == false) goto L26;
        return r6;
    L26:
        return r6 + (((float) Math.sqrt(r12)) * (r7 - r6));
    L14:
        if (r6 > r9) goto L16;
    L18:
        r12 = 0.0f;
        goto L20
    L16:
        if (r6 <= r7) goto L18;
        r12 = (r6 - r9) / (r11 - r9);
        goto L20
    L5:
        r2 = false;
        goto L6
    }

    public final void b(@NotNull j r5) {
        Intrinsics.checkNotNullParameter(r5, "state");
        if (this.c <= 0.0f) goto L6;
        r5.i(r5.d(), r5.e(), r5.f() * this.c, r5.c());
        return;
    }

    public final void d(@NotNull j r2, @NotNull RectF r3) {
        Intrinsics.checkNotNullParameter(r2, "state");
        Intrinsics.checkNotNullParameter(r3, "out");
        this.e.f(r2).c(r3);
    }

    public final boolean e(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "state");
        this.b = true;
        return j(r2);
    }

    public final boolean f(@NotNull j r23, @Nullable j r24, float r25, float r26, boolean r27, boolean r28) {
        Intrinsics.checkNotNullParameter(r23, "state");
        if (Float.isNaN(r25) == false) goto L5;
    L8:
        d r0 = d.a;
        i r1 = this.a;
        Point r2 = j;
        r0.a(r1, r2);
        float r8 = r2.x;
        float r9 = r2.y;
    L10:
        if (r28 == false) goto L14;
        float r3 = Math.round(r23.c() / 90.0f) * 90.0f;
        if (j.g.b(r3, r23.c()) == true) goto L14;
        r23.h(r3, r8, r9);
        boolean r11 = true;
    L15:
        this.d.e(r23);
        float r12 = this.d.c();
        float r4 = this.d.b();
        if (r27 == false) goto L18;
        float r14 = 2.0f;
    L19:
        float r5 = this.d.d(r23.f(), r14);
        if (r24 == null) goto L22;
        r5 = c(r5, r24.f(), r12, r4, r14);
    L22:
        j.a r15 = j.g;
        if (r15.b(r5, r23.f()) == true) goto L25;
        r23.o(r5, r8, r9);
        r11 = true;
    L25:
        this.e.f(r23);
        f r6 = this.e;
        float r17 = r23.d();
        float r18 = r23.e();
        PointF r7 = k;
        r6.d(r17, r18, 0.0f, 0.0f, r7);
        float r10 = r7.x;
        float r13 = r7.y;
        if (r5 >= r12) goto L28;
        float r16 = (float) Math.sqrt((((r5 * r14) / r12) - 1.0f) / (r14 - 1.0f));
        this.e.e(r10, r13, r7);
        float r19 = r7.x;
        float r20 = r7.y;
        float r21 = r20 + (r16 * (r13 - r20));
        float r22 = r19 + ((r10 - r19) * r16);
    L29:
        if (r24 == null) goto L32;
        f r29 = this.e;
        RectF r110 = i;
        r29.c(r110);
        float r111 = a(r22, r24.d(), r110.left, r110.right, 0.0f);
        r21 = a(r21, r24.e(), r110.top, r110.bottom, 0.0f);
        r22 = r111;
    L32:
        if (r15.b(r22, r23.d()) == true) goto L34;
    L37:
        r23.l(r22, r21);
        return true;
    L34:
        if (r15.b(r21, r23.e()) == false) goto L37;
        return r11;
    L28:
        r22 = r10;
        r21 = r13;
        goto L29
    L18:
        r14 = 1.0f;
    L14:
        r11 = false;
        goto L15
    L5:
        if (Float.isNaN(r26) == true) goto L8;
        r8 = r25;
        r9 = r26;
        goto L10
    }

    @Nullable
    public final j g(@NotNull j r9, @NotNull j r10, float r11, float r12) {
        Intrinsics.checkNotNullParameter(r9, "state");
        Intrinsics.checkNotNullParameter(r10, "prevState");
        j r0 = g;
        r0.j(r9);
        if (f(r0, r10, r11, r12, false, true) == true) goto L7;
        return null;
    L7:
        return r0.a();
    }

    public final void h(float r1) {
        this.c = r1;
    }

    @NotNull
    public final j i(@NotNull j r5, float r6, float r7) {
        Intrinsics.checkNotNullParameter(r5, "state");
        this.d.e(r5);
        float r0 = this.d.a();
        if (this.a.a() <= 0.0f) goto L5;
        float r1 = this.a.a();
    L6:
        float r3 = (r0 + r1) * 0.5f;
        if (r5.f() >= r3) goto L9;
        r0 = r1;
    L9:
        j r8 = r5.a();
        r8.o(r0, r6, r7);
        return r8;
    L5:
        r1 = this.d.b();
        goto L6
    }

    public final boolean j(@NotNull j r11) {
        Intrinsics.checkNotNullParameter(r11, "state");
        if (this.b == false) goto L14;
        r11.i(0.0f, 0.0f, this.d.e(r11).a(), 0.0f);
        d r0 = d.a;
        i r3 = this.a;
        Rect r4 = h;
        r0.c(r11, r3, r4);
        r11.l(r4.left, r4.top);
        if (this.a.h() == true) goto L7;
    L10:
        boolean r12 = true;
    L11:
        this.b = r12;
        if (r12 == false) goto L17;
    L15:
        return false;
    L17:
        return true;
    L7:
        if (this.a.i() == false) goto L10;
        r12 = false;
        goto L11
    L14:
        f(r11, r11, Float.NaN, Float.NaN, false, true);
        goto L15
    }
}
