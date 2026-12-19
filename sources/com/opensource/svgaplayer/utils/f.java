package com.opensource.svgaplayer.utils;

import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class f {
    private float a;
    private float b;
    private float c;
    private float d;
    private float e;
    private boolean f;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ImageView.ScaleType.values().length];
            r0[ImageView.ScaleType.CENTER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L21:
            r0[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L31:
            r0[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L23:
            r0[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L25:
            r0[ImageView.ScaleType.FIT_START.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L19:
            r0[ImageView.ScaleType.FIT_END.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L27:
            r0[ImageView.ScaleType.FIT_XY.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L10:
            a = r0;
        }
    }

    public f() {
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 1.0f;
    }

    private final void g() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 1.0f;
        this.f = false;
    }

    public final boolean a() {
        return this.f;
    }

    public final float b() {
        return this.c;
    }

    public final float c() {
        return this.d;
    }

    public final float d() {
        return this.a;
    }

    public final float e() {
        return this.b;
    }

    public final void f(float r11, float r12, float r13, float r14, @NotNull ImageView.ScaleType r15) {
        Intrinsics.checkNotNullParameter(r15, "scaleType");
        boolean r1 = false;
        if (r11 != 0.0f) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L8;
        return;
    L8:
        if (r12 != 0.0f) goto L10;
        boolean r4 = true;
    L11:
        if (r4 == false) goto L13;
        return;
    L13:
        if (r13 != 0.0f) goto L15;
        boolean r5 = true;
    L16:
        if (r5 == false) goto L18;
        return;
    L18:
        if (r14 != 0.0f) goto L20;
        boolean r0 = true;
    L21:
        if (r0 == true) goto L65;
        g();
        float r2 = (r11 - r13) / 2.0f;
        float r6 = (r12 - r14) / 2.0f;
        float r7 = r13 / r14;
        float r8 = r11 / r12;
        float r9 = r12 / r14;
        float r10 = r11 / r13;
        switch(a.a[r15.ordinal()]) {
            case 1: goto L56;
            case 2: goto L51;
            case 3: goto L43;
            case 4: goto L40;
            case 5: goto L35;
            case 6: goto L31;
            case 7: goto L26;
            default: goto L25;
        };
    L25:
        this.e = r10;
        this.f = true;
        this.c = r10;
        this.d = r10;
        return;
    L26:
        this.e = Math.max(r10, r9);
        if (r10 <= r9) goto L29;
        r1 = true;
    L29:
        this.f = r1;
        this.c = r10;
    L38:
        this.d = r9;
        return;
    L56:
        this.a = r2;
        this.b = r6;
        return;
    L31:
        if (r7 <= r8) goto L33;
        this.e = r10;
        this.f = true;
        this.c = r10;
        this.d = r10;
        float r16 = r12 - (r14 * r10);
    L55:
        this.b = r16;
        return;
    L33:
        this.e = r9;
        this.f = false;
        this.c = r9;
        this.d = r9;
        float r17 = r11 - (r13 * r9);
    L53:
        this.a = r17;
        return;
    L35:
        if (r7 > r8) goto L25;
        this.e = r9;
        this.f = false;
        this.c = r9;
        goto L38
    L40:
        if (r7 > r8) goto L54;
    L52:
        this.e = r9;
        this.f = false;
        this.c = r9;
        this.d = r9;
        r17 = (r11 - (r13 * r9)) / 2.0f;
    L54:
        this.e = r10;
        this.f = true;
        this.c = r10;
        this.d = r10;
        r16 = (r12 - (r14 * r10)) / 2.0f;
        goto L55
    L43:
        if (r13 >= r11) goto L48;
        if (r14 < r12) goto L56;
    L48:
        if (r7 <= r8) goto L52;
    L51:
        if (r7 <= r8) goto L54;
    L65:
        return;
    L20:
        r0 = false;
        goto L21
    L15:
        r5 = false;
        goto L16
    L10:
        r4 = false;
        goto L11
    L5:
        r3 = false;
        goto L6
    }
}
