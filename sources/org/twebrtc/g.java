package org.twebrtc;

import androidx.annotation.Nullable;
import javax.microedition.khronos.egl.EGLContext;

/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class g {
    static {
        Object r0 = EglBase.lock;
    }

    public static EglBase.ConfigBuilder a() {
        return new EglBase.ConfigBuilder();
    }

    public static EglBase b() {
        return d(null, EglBase.CONFIG_PLAIN);
    }

    public static EglBase c(EglBase.Context r1) {
        return d(r1, EglBase.CONFIG_PLAIN);
    }

    public static EglBase d(@Nullable EglBase.Context r1, int[] r2) {
        if (r1 != null) goto L6;
        return j(r2);
    L6:
        if ((r1 instanceof EglBase14.Context) == false) goto L10;
        return i((EglBase14.Context) r1, r2);
    L10:
        if ((r1 instanceof EglBase10.Context) == false) goto L14;
        return f((EglBase10.Context) r1, r2);
    L14:
        throw new IllegalArgumentException("Unrecognized Context");
    }

    public static EglBase10 e(EGLContext r1, int[] r2) {
        return new EglBase10Impl(r1, r2);
    }

    public static EglBase10 f(EglBase10.Context r1, int[] r2) {
        if (r1 != null) goto L5;
        EGLContext r3 = null;
    L7:
        return new EglBase10Impl(r3, r2);
    L5:
        r3 = r1.getRawContext();
        goto L7
    }

    public static EglBase10 g(int[] r2) {
        return new EglBase10Impl(null, r2);
    }

    public static EglBase14 h(android.opengl.EGLContext r1, int[] r2) {
        return new EglBase14Impl(r1, r2);
    }

    public static EglBase14 i(EglBase14.Context r1, int[] r2) {
        if (r1 != null) goto L5;
        android.opengl.EGLContext r3 = null;
    L7:
        return new EglBase14Impl(r3, r2);
    L5:
        r3 = r1.getRawContext();
        goto L7
    }

    public static EglBase14 j(int[] r2) {
        return new EglBase14Impl(null, r2);
    }

    public static int k(int[] r4) {
        int r0 = 0;
    L4:
        if (r0 >= (r4.length - 1)) goto L17;
        if (r4[r0] == 12352) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        int r5 = r4[r0 + 1];
        if (r5 != 4) goto L10;
        return 2;
    L10:
        if (r5 == 64) goto L12;
        return 1;
    L12:
        return 3;
    L17:
        return 1;
    }
}
