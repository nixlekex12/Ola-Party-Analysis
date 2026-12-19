package com.facebook.appevents.ml;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class h {

    @NotNull
    public static final h a = null;

    static {
        a = new h();
    }

    private h() {
    }

    @JvmStatic
    public static final void a(@NotNull a r13, @NotNull a r14) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L28;
        return;
    L28:
        Intrinsics.checkNotNullParameter(r13, "x");     // Catch: Throwable -> L25
        Intrinsics.checkNotNullParameter(r14, "b");     // Catch: Throwable -> L25
        int r2 = r13.b(0);     // Catch: Throwable -> L25
        int r3 = r13.b(1);     // Catch: Throwable -> L25
        int r4 = r13.b(2);     // Catch: Throwable -> L25
        float[] r15 = r13.a();     // Catch: Throwable -> L25
        float[] r16 = r14.a();     // Catch: Throwable -> L25
        if (r2 <= 0) goto L24;
        int r5 = 0;
    L8:
        int r6 = r5 + 1;     // Catch: Throwable -> L25
        if (r3 <= 0) goto L21;
        int r7 = 0;
    L11:
        int r8 = r7 + 1;     // Catch: Throwable -> L25
        if (r4 <= 0) goto L18;
        int r9 = 0;
    L14:
        int r10 = r9 + 1;     // Catch: Throwable -> L25
        int r11 = (((r5 * r3) * r4) + (r7 * r4)) + r9;     // Catch: Throwable -> L25
        r15[r11] = r15[r11] + r16[r9];     // Catch: Throwable -> L25
        if (r10 >= r4) goto L18;
        r9 = r10;
    L18:
        if (r8 >= r3) goto L21;
        r7 = r8;
    L21:
        if (r6 >= r2) goto L33;
        r5 = r6;
        goto L8
    L33:
        return;
    L24:
        return;
    L25:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
    }

    @JvmStatic
    @NotNull
    public static final a b(@NotNull a[] r16) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L31;
        return null;
    L31:
        Intrinsics.checkNotNullParameter(r16, "tensors");     // Catch: Throwable -> L28
        int r4 = r16[0].b(0);     // Catch: Throwable -> L28
        int r5 = r16.length - 1;     // Catch: Throwable -> L28
        if (r5 < 0) goto L12;
        int r7 = 0;
        int r8 = 0;
    L8:
        int r9 = r7 + 1;     // Catch: Throwable -> L28
        r8 = r8 + r16[r7].b(1);     // Catch: Throwable -> L28
        if (r9 > r5) goto L13;
        r7 = r9;
    L13:
        a r6 = new a(new int[]{r4, r8});     // Catch: Throwable -> L28
        float[] r10 = r6.a();     // Catch: Throwable -> L28
        if (r4 <= 0) goto L27;
        int r11 = 0;
    L16:
        int r12 = r11 + 1;     // Catch: Throwable -> L28
        int r13 = r11 * r8;     // Catch: Throwable -> L28
        int r14 = r16.length - 1;     // Catch: Throwable -> L28
        if (r14 < 0) goto L24;
        int r15 = 0;
    L19:
        int r17 = r15 + 1;     // Catch: Throwable -> L28
        float[] r18 = r16[r15].a();     // Catch: Throwable -> L28
        int r19 = r16[r15].b(1);     // Catch: Throwable -> L28
        System.arraycopy(r18, r11 * r19, r10, r13, r19);     // Catch: Throwable -> L28
        r13 = r13 + r19;
        if (r17 > r14) goto L24;
        r15 = r17;
    L24:
        if (r12 >= r4) goto L27;
        r11 = r12;
    L27:
        return r6;
    L12:
        r8 = 0;
    L28:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final a c(@NotNull a r24, @NotNull a r25) {
        Class<h> r2 = h.class;
        if (com.facebook.internal.instrument.crashshield.a.d(r2) == false) goto L52;
        return null;
    L52:
        Intrinsics.checkNotNullParameter(r24, "x");     // Catch: Throwable -> L46
        Intrinsics.checkNotNullParameter(r25, "w");     // Catch: Throwable -> L46
        int r5 = r24.b(0);     // Catch: Throwable -> L46
        int r7 = r24.b(1);     // Catch: Throwable -> L46
        int r9 = r24.b(2);     // Catch: Throwable -> L46
        int r10 = r25.b(0);     // Catch: Throwable -> L46
        int r11 = (r7 - r10) + 1;     // Catch: Throwable -> L46
        int r12 = r25.b(2);     // Catch: Throwable -> L46
        a r13 = new a(new int[]{r5, r11, r12});     // Catch: Throwable -> L46
        float[] r0 = r24.a();     // Catch: Throwable -> L46
        float[] r6 = r13.a();     // Catch: Throwable -> L46
        float[] r1 = r25.a();     // Catch: Throwable -> L46
        if (r5 <= 0) goto L45;
        int r8 = 0;
    L8:
        int r14 = r8 + 1;
        if (r12 <= 0) goto L40;
        int r15 = 0;
    L11:
        int r3 = r15 + 1;
        if (r11 <= 0) goto L36;
        int r16 = 0;
    L14:
        int r4 = r16 + 1;
        float r17 = 0.0f;
        if (r10 <= 0) goto L29;
        int r18 = 0;
    L17:
        Class<h> r19 = r2;
        int r20 = r18 + 1;
        if (r9 <= 0) goto L25;
        int r21 = 0;
    L20:
        a r22 = r13;
        int r110 = r21 + 1;
        r17 = r17 + (r0[(((r7 * r9) * r8) + ((r18 + r16) * r9)) + r21] * r1[(((r18 * r9) + r21) * r12) + r15]);     // Catch: Throwable -> L34
        if (r110 >= r9) goto L26;
        r21 = r110;
        r13 = r22;
    L26:
        if (r20 >= r10) goto L30;
        r18 = r20;
        r2 = r19;
        r13 = r22;
    L30:
        r6[(((r11 * r12) * r8) + (r16 * r12)) + r15] = r17;     // Catch: Throwable -> L34
        if (r4 >= r11) goto L37;
        r16 = r4;
        r2 = r19;
        r13 = r22;
    L37:
        if (r3 >= r12) goto L41;
        r15 = r3;
        r2 = r19;
        r13 = r22;
    L41:
        if (r14 >= r5) goto L59;
        r8 = r14;
        r2 = r19;
        r13 = r22;
        goto L8
    L59:
        return r22;
    L34:
        th = th;
        Class<h> r23 = r19;
    L48:
        com.facebook.internal.instrument.crashshield.a.b(th, r23);
        return null;
    L25:
        r22 = r13;
        goto L26
    L29:
        r19 = r2;
        r22 = r13;
        goto L30
    L36:
        r19 = r2;
        r22 = r13;
        goto L37
    L40:
        r19 = r2;
        r22 = r13;
        goto L41
    L45:
        return r13;
    L46:
        th = th;
        r23 = r2;
        goto L48
    }

    @JvmStatic
    @NotNull
    public static final a d(@NotNull a r11, @NotNull a r12, @NotNull a r13) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L22;
        return null;
    L22:
        Intrinsics.checkNotNullParameter(r11, "x");     // Catch: Throwable -> L19
        Intrinsics.checkNotNullParameter(r12, "w");     // Catch: Throwable -> L19
        Intrinsics.checkNotNullParameter(r13, "b");     // Catch: Throwable -> L19
        int r3 = r11.b(0);     // Catch: Throwable -> L19
        int r4 = r13.b(0);     // Catch: Throwable -> L19
        a r14 = h(r11, r12);     // Catch: Throwable -> L19
        float[] r15 = r13.a();     // Catch: Throwable -> L19
        float[] r16 = r14.a();     // Catch: Throwable -> L19
        if (r3 <= 0) goto L18;
        int r5 = 0;
    L8:
        int r6 = r5 + 1;     // Catch: Throwable -> L19
        if (r4 <= 0) goto L15;
        int r7 = 0;
    L11:
        int r8 = r7 + 1;     // Catch: Throwable -> L19
        int r9 = (r5 * r4) + r7;     // Catch: Throwable -> L19
        r16[r9] = r16[r9] + r15[r7];     // Catch: Throwable -> L19
        if (r8 >= r4) goto L15;
        r7 = r8;
    L15:
        if (r6 >= r3) goto L18;
        r5 = r6;
    L18:
        return r14;
    L19:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final a e(@NotNull String[] r17, int r18, @NotNull a r19) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L22;
        return null;
    L22:
        Intrinsics.checkNotNullParameter(r17, "texts");     // Catch: Throwable -> L19
        Intrinsics.checkNotNullParameter(r19, "w");     // Catch: Throwable -> L19
        int r4 = r17.length;     // Catch: Throwable -> L19
        int r7 = r19.b(1);     // Catch: Throwable -> L19
        a r8 = new a(new int[]{r4, r18, r7});     // Catch: Throwable -> L19
        float[] r6 = r8.a();     // Catch: Throwable -> L19
        float[] r2 = r19.a();     // Catch: Throwable -> L19
        if (r4 <= 0) goto L18;
        int r9 = 0;
    L8:
        int r11 = r9 + 1;     // Catch: Throwable -> L19
        int[] r12 = i.a.d(r17[r9], r18);     // Catch: Throwable -> L19
        if (r18 <= 0) goto L15;
        int r13 = 0;
    L11:
        int r14 = r13 + 1;     // Catch: Throwable -> L19
        System.arraycopy(r2, r12[r13] * r7, r6, ((r7 * r18) * r9) + (r13 * r7), r7);     // Catch: Throwable -> L19
        if (r14 >= r18) goto L15;
        r13 = r14;
    L15:
        if (r11 >= r4) goto L18;
        r9 = r11;
    L18:
        return r8;
    L19:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
        return null;
    }

    @JvmStatic
    public static final void f(@NotNull a r6, int r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L26;
        return;
    L26:
        Intrinsics.checkNotNullParameter(r6, "x");     // Catch: Throwable -> L23
        if (r7 < r6.c()) goto L8;
        return;
    L8:
        int r1 = r6.c();     // Catch: Throwable -> L23
        int r2 = 1;
        if (r7 >= r1) goto L15;
        int r3 = r7;
    L11:
        int r4 = r3 + 1;     // Catch: Throwable -> L23
        r2 = r2 * r6.b(r3);     // Catch: Throwable -> L23
        if (r4 >= r1) goto L15;
        r3 = r4;
    L15:
        int[] r5 = new int[r7 + 1];     // Catch: Throwable -> L23
        int r8 = 0;
        if (r7 <= 0) goto L21;
    L17:
        int r9 = r8 + 1;     // Catch: Throwable -> L23
        r5[r8] = r6.b(r8);     // Catch: Throwable -> L23
        if (r9 >= r7) goto L21;
        r8 = r9;
    L21:
        r5[r7] = r2;     // Catch: Throwable -> L23
        r6.d(r5);     // Catch: Throwable -> L23
        return;
    L23:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
    }

    @JvmStatic
    @NotNull
    public static final a g(@NotNull a r19, int r20) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L37;
        return null;
    L37:
        Intrinsics.checkNotNullParameter(r19, "x");     // Catch: Throwable -> L34
        int r5 = r19.b(0);     // Catch: Throwable -> L34
        int r7 = r19.b(1);     // Catch: Throwable -> L34
        int r9 = r19.b(2);     // Catch: Throwable -> L34
        int r10 = (r7 - r20) + 1;     // Catch: Throwable -> L34
        a r11 = new a(new int[]{r5, r10, r9});     // Catch: Throwable -> L34
        float[] r0 = r19.a();     // Catch: Throwable -> L34
        float[] r6 = r11.a();     // Catch: Throwable -> L34
        if (r5 <= 0) goto L33;
        int r8 = 0;
    L8:
        int r12 = r8 + 1;     // Catch: Throwable -> L34
        if (r9 <= 0) goto L29;
        int r13 = 0;
    L11:
        int r14 = r13 + 1;     // Catch: Throwable -> L34
        if (r10 <= 0) goto L25;
        int r15 = 0;
    L14:
        int r3 = r15 + 1;     // Catch: Throwable -> L34
        int r16 = r15 * r9;     // Catch: Throwable -> L34
        int r17 = (((r8 * r10) * r9) + r16) + r13;     // Catch: Throwable -> L34
        int r18 = (((r8 * r7) * r9) + r16) + r13;     // Catch: Throwable -> L34
        r6[r17] = Float.MIN_VALUE;     // Catch: Throwable -> L34
        if (r20 <= 0) goto L21;
        int r110 = 0;
    L17:
        int r4 = r110 + 1;     // Catch: Throwable -> L34
        int r111 = r7;
        r6[r17] = Math.max(r6[r17], r0[r18 + (r110 * r9)]);     // Catch: Throwable -> L34
        if (r4 >= r20) goto L22;
        r110 = r4;
        r7 = r111;
    L22:
        if (r3 >= r10) goto L26;
        r15 = r3;
        r7 = r111;
    L26:
        if (r14 >= r9) goto L30;
        r13 = r14;
        r7 = r111;
    L30:
        if (r12 >= r5) goto L33;
        r8 = r12;
        r7 = r111;
        goto L8
    L21:
        r111 = r7;
        goto L22
    L25:
        r111 = r7;
        goto L26
    L29:
        r111 = r7;
    L33:
        return r11;
    L34:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final a h(@NotNull a r18, @NotNull a r19) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L28;
        return null;
    L28:
        Intrinsics.checkNotNullParameter(r18, "x");     // Catch: Throwable -> L25
        Intrinsics.checkNotNullParameter(r19, "w");     // Catch: Throwable -> L25
        int r5 = r18.b(0);     // Catch: Throwable -> L25
        int r6 = r19.b(0);     // Catch: Throwable -> L25
        int r8 = r19.b(1);     // Catch: Throwable -> L25
        a r9 = new a(new int[]{r5, r8});     // Catch: Throwable -> L25
        float[] r0 = r18.a();     // Catch: Throwable -> L25
        float[] r1 = r19.a();     // Catch: Throwable -> L25
        float[] r7 = r9.a();     // Catch: Throwable -> L25
        if (r5 <= 0) goto L24;
        int r10 = 0;
    L8:
        int r11 = r10 + 1;     // Catch: Throwable -> L25
        if (r8 <= 0) goto L21;
        int r12 = 0;
    L11:
        int r13 = r12 + 1;     // Catch: Throwable -> L25
        int r14 = (r10 * r8) + r12;     // Catch: Throwable -> L25
        r7[r14] = 0.0f;     // Catch: Throwable -> L25
        if (r6 <= 0) goto L18;
        int r15 = 0;
    L14:
        int r3 = r15 + 1;     // Catch: Throwable -> L25
        r7[r14] = r7[r14] + (r0[(r10 * r6) + r15] * r1[(r15 * r8) + r12]);     // Catch: Throwable -> L25
        if (r3 >= r6) goto L18;
        r15 = r3;
    L18:
        if (r13 >= r8) goto L21;
        r12 = r13;
    L21:
        if (r11 >= r5) goto L24;
        r10 = r11;
    L24:
        return r9;
    L25:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
        return null;
    }

    @JvmStatic
    public static final void i(@NotNull a r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L17;
        return;
    L17:
        Intrinsics.checkNotNullParameter(r6, "x");     // Catch: Throwable -> L14
        float[] r7 = r6.a();     // Catch: Throwable -> L14
        int r1 = 0;
        int r2 = r7.length - 1;     // Catch: Throwable -> L14
        if (r2 < 0) goto L13;
    L7:
        int r3 = r1 + 1;     // Catch: Throwable -> L14
        if (r7[r1] >= 0.0f) goto L10;
        r7[r1] = 0.0f;     // Catch: Throwable -> L14
    L10:
        if (r3 > r2) goto L20;
        r1 = r3;
        goto L7
    L20:
        return;
    L13:
        return;
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
    }

    @JvmStatic
    public static final void j(@NotNull a r12) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L34;
        return;
    L34:
        Intrinsics.checkNotNullParameter(r12, "x");     // Catch: Throwable -> L31
        int r1 = 0;
        int r2 = r12.b(0);     // Catch: Throwable -> L31
        int r3 = r12.b(1);     // Catch: Throwable -> L31
        float[] r13 = r12.a();     // Catch: Throwable -> L31
        if (r2 <= 0) goto L30;
    L7:
        int r4 = r1 + 1;     // Catch: Throwable -> L31
        int r5 = r1 * r3;     // Catch: Throwable -> L31
        int r6 = r5 + r3;     // Catch: Throwable -> L31
        float r7 = Float.MIN_VALUE;
        float r8 = 0.0f;
        if (r5 >= r6) goto L16;
        int r9 = r5;
    L10:
        int r10 = r9 + 1;     // Catch: Throwable -> L31
        float r11 = r13[r9];     // Catch: Throwable -> L31
        if (r11 <= r7) goto L13;
        r7 = r11;
    L13:
        if (r10 >= r6) goto L16;
        r9 = r10;
    L16:
        if (r5 >= r6) goto L22;
        int r14 = r5;
    L18:
        int r15 = r14 + 1;     // Catch: Throwable -> L31
        float r16 = (float) Math.exp(r13[r14] - r7);     // Catch: Throwable -> L31
        r13[r14] = r16;     // Catch: Throwable -> L31
        r8 = r8 + r16;     // Catch: Throwable -> L31
        if (r15 >= r6) goto L22;
        r14 = r15;
    L22:
        if (r5 >= r6) goto L27;
    L23:
        int r17 = r5 + 1;     // Catch: Throwable -> L31
        r13[r5] = r13[r5] / r8;     // Catch: Throwable -> L31
        if (r17 >= r6) goto L27;
        r5 = r17;
    L27:
        if (r4 >= r2) goto L40;
        r1 = r4;
        goto L7
    L40:
        return;
    L30:
        return;
    L31:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
    }

    @JvmStatic
    @NotNull
    public static final a k(@NotNull a r13) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L22;
        return null;
    L22:
        Intrinsics.checkNotNullParameter(r13, "x");     // Catch: Throwable -> L19
        int r3 = r13.b(0);     // Catch: Throwable -> L19
        int r5 = r13.b(1);     // Catch: Throwable -> L19
        a r6 = new a(new int[]{r5, r3});     // Catch: Throwable -> L19
        float[] r14 = r13.a();     // Catch: Throwable -> L19
        float[] r4 = r6.a();     // Catch: Throwable -> L19
        if (r3 <= 0) goto L18;
        int r7 = 0;
    L8:
        int r8 = r7 + 1;     // Catch: Throwable -> L19
        if (r5 <= 0) goto L15;
        int r9 = 0;
    L11:
        int r10 = r9 + 1;     // Catch: Throwable -> L19
        r4[(r9 * r3) + r7] = r14[(r7 * r5) + r9];     // Catch: Throwable -> L19
        if (r10 >= r5) goto L15;
        r9 = r10;
    L15:
        if (r8 >= r3) goto L18;
        r7 = r8;
    L18:
        return r6;
    L19:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final a l(@NotNull a r18) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L28;
        return null;
    L28:
        Intrinsics.checkNotNullParameter(r18, "x");     // Catch: Throwable -> L25
        int r4 = r18.b(0);     // Catch: Throwable -> L25
        int r6 = r18.b(1);     // Catch: Throwable -> L25
        int r8 = r18.b(2);     // Catch: Throwable -> L25
        a r9 = new a(new int[]{r8, r6, r4});     // Catch: Throwable -> L25
        float[] r0 = r18.a();     // Catch: Throwable -> L25
        float[] r5 = r9.a();     // Catch: Throwable -> L25
        if (r4 <= 0) goto L24;
        int r7 = 0;
    L8:
        int r10 = r7 + 1;     // Catch: Throwable -> L25
        if (r6 <= 0) goto L21;
        int r11 = 0;
    L11:
        int r12 = r11 + 1;     // Catch: Throwable -> L25
        if (r8 <= 0) goto L18;
        int r13 = 0;
    L14:
        int r14 = r13 + 1;     // Catch: Throwable -> L25
        r5[(((r13 * r4) * r6) + (r11 * r4)) + r7] = r0[(((r7 * r6) * r8) + (r11 * r8)) + r13];     // Catch: Throwable -> L25
        if (r14 >= r8) goto L18;
        r13 = r14;
    L18:
        if (r12 >= r6) goto L21;
        r11 = r12;
    L21:
        if (r10 >= r4) goto L24;
        r7 = r10;
    L24:
        return r9;
    L25:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
        return null;
    }
}
