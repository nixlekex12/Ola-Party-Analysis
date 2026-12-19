package com.yy.hiyo.camera.camera.utils.cropper.util;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public class c {
    public static Rect a(int r0, int r1, int r2, int r3) {
        return c(r0, r1, r2, r3);
    }

    public static Rect b(Bitmap r2, View r3) {
        int r0 = r3.getWidth();
        int r4 = r3.getHeight();
        return c(r2.getWidth(), r2.getHeight(), r0, r4);
    }

    public static Rect c(int r18, int r19, int r20, int r21) {
        double r2 = r20;
        double r4 = r18;
        double r8 = r21;
        double r10 = r19;
        if ((r2 / r4) <= (r8 / r10)) goto L5;
        double r5 = (r4 / r10) * r8;
        int r3 = (int) ((r2 - r5) / 2.0d);
        int r6 = 0;
    L10:
        return new Rect(r3, r6, ((int) Math.ceil(r5)) + r3, ((int) Math.ceil(r8)) + r6);
    L9:
        return new Rect(0, 0, r18, r19);
    L5:
        double r11 = (r10 / r4) * r2;
        int r7 = (int) ((r8 - r11) / 2.0d);
        r8 = r11;
        r6 = r7;
        r5 = r2;
        r3 = 0;
        goto L10
    }
}
