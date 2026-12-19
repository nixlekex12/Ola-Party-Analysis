package com.yy.hiyo.camera.camera.utils.cropper.util;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static float a(float r0, float r1, float r2, float r3) {
        return (r2 - r0) / (r3 - r1);
    }

    public static float b(Rect r1) {
        return r1.width() / r1.height();
    }

    public static float c(float r0, float r1, float r2, float r3) {
        return ((r2 - r0) / r3) + r1;
    }

    public static float d(float r0, float r1, float r2) {
        return (r1 - r0) / r2;
    }

    public static float e(float r0, float r1, float r2, float r3) {
        return r1 - (r3 * (r2 - r0));
    }

    public static float f(float r0, float r1, float r2, float r3) {
        return (r3 * (r2 - r1)) + r0;
    }

    public static float g(float r0, float r1, float r2, float r3) {
        return r2 - ((r1 - r0) / r3);
    }

    public static float h(float r0, float r1, float r2) {
        return r2 * (r1 - r0);
    }
}
