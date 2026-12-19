package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RSRuntimeException;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3454Lv {
    public static Bitmap A00(C3780Yn r6, Bitmap r7, int r8) throws RSRuntimeException {
        RenderScript r5 = null;
        Allocation r3 = null;
        Allocation output = null;
        ScriptIntrinsicBlur r1 = null;
        r5 = RenderScript.create(r6);     // Catch: Throwable -> L13
        r5.setMessageHandler(new RenderScript.RSMessageHandler());     // Catch: Throwable -> L13
        r3 = Allocation.createFromBitmap(r5, r7, Allocation.MipmapControl.MIPMAP_NONE, 1);     // Catch: Throwable -> L13
        output = Allocation.createTyped(r5, r3.getType());     // Catch: Throwable -> L13
        r1 = ScriptIntrinsicBlur.create(r5, Element.U8_4(r5));     // Catch: Throwable -> L13
        r1.setInput(r3);     // Catch: Throwable -> L13
        r1.setRadius(r8);     // Catch: Throwable -> L13
        r1.forEach(output);     // Catch: Throwable -> L13
        output.copyTo(r7);     // Catch: Throwable -> L13
        if (r5 == null) goto L6;
        r5.destroy();
    L6:
        if (r3 == null) goto L8;
        r3.destroy();
    L8:
        if (output == null) goto L10;
        output.destroy();
    L10:
        if (r1 == null) goto L12;
        r1.destroy();
    L12:
        return r7;
    L13:
        th = move-exception;
        if (r5 == null) goto L16;
        r5.destroy();
    L16:
        if (r3 == null) goto L18;
        r3.destroy();
    L18:
        if (output == null) goto L20;
        output.destroy();
    L20:
        if (r1 == null) goto L22;
        r1.destroy();
    L22:
        throw th;
    }

    public static Bitmap A01(C3780Yn r6, Bitmap r7, int r8, int r9) {
        int r3 = r7.getWidth() / r9;
        int r2 = r7.getHeight() / r9;
        if (r3 == 0) goto L7;
        if (r2 == 0) goto L19;
        int height = Build.VERSION.SDK_INT;
        if (height < 18) goto L20;
        Bitmap r4 = Bitmap.createBitmap(r3, r2, Bitmap.Config.ARGB_8888);
        Canvas r5 = new Canvas(r4);
        r5.scale(1.0f / r9, 1.0f / r9);
        Paint r10 = new Paint();
        r10.setFlags(3);
        r10.setColorFilter(new PorterDuffColorFilter(0, PorterDuff.Mode.SRC_ATOP));
        r5.drawBitmap(r7, 0.0f, 0.0f, r10);
        Bitmap r11 = A00(r6, r4, r8);     // Catch: RSRuntimeException -> L14
        if (r9 == 1) goto L18;
        int height2 = r7.getWidth();
        int width = r7.getHeight();
        Bitmap r0 = Bitmap.createScaledBitmap(r11, height2, width, true);
        r11.recycle();
        return r0;
    L18:
        return r11;
    L15:
        return new C3667Ua().A02(r4, r8);
    L20:
        return null;
    L19:
        return null;
    L7:
        return null;
    }
}
