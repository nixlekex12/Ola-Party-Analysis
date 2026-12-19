package com.bytedance.adsdk.ugeno.icD;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;

/* JADX INFO: loaded from: classes.dex */
public class so {
    public static int icD(Context r1, float r2) {
        float r3 = r1.getResources().getDisplayMetrics().density;
        if (r3 > 0.0f) goto L6;
        r3 = 1.0f;
    L6:
        return (int) ((r2 / r3) + 0.5f);
    }

    public static float pvs(Context r0, float r1) {
        return (r1 * r0.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static float pvs(Context r0, String r1) {
        float r2 = r0.getResources().getDisplayMetrics().density;
        float r3 = Float.parseFloat(r1);     // Catch: NumberFormatException -> L5
    L7:
        return (r3 * r2) + 0.5f;
    L5:
        r3 = 0.0f;
        goto L7
    }

    public static Bitmap pvs(Context r4, Bitmap r5, int r6) {
        Bitmap r7 = Bitmap.createScaledBitmap(r5, Math.round(r5.getWidth() * 0.2f), Math.round(r5.getHeight() * 0.2f), false);     // Catch: Throwable -> L8
        Bitmap r1 = Bitmap.createBitmap(r7);     // Catch: Throwable -> L8
        RenderScript r8 = RenderScript.create(r4);     // Catch: Throwable -> L8
        if (r8 != null) goto L6;
        return null;
    L6:
        ScriptIntrinsicBlur r2 = ScriptIntrinsicBlur.create(r8, Element.U8_4(r8));     // Catch: Throwable -> L8
        Allocation r9 = Allocation.createFromBitmap(r8, r7);     // Catch: Throwable -> L8
        Allocation r10 = Allocation.createFromBitmap(r8, r1);     // Catch: Throwable -> L8
        r2.setRadius(r6);     // Catch: Throwable -> L8
        r2.setInput(r9);     // Catch: Throwable -> L8
        r2.forEach(r10);     // Catch: Throwable -> L8
        r10.copyTo(r1);     // Catch: Throwable -> L8
        return r1;
    L8:
        return null;
    }
}
