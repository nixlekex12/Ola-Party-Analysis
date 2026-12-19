package com.bytedance.sdk.component.adexpress.Jd;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.bytedance.component.sdk.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    @RequiresApi(api = 17)
    public static Bitmap pvs(Context r4, Bitmap r5, int r6) {
    L13:
        return null;
    L4:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == true) goto L6;
    L8:
        Bitmap r7 = Bitmap.createScaledBitmap(r5, Math.round(r5.getWidth() * 0.2f), Math.round(r5.getHeight() * 0.2f), false);     // Catch: Throwable -> L13
        Bitmap r1 = Bitmap.createBitmap(r7);     // Catch: Throwable -> L13
        RenderScript r8 = RenderScript.create(r4);     // Catch: Throwable -> L13
        if (r8 != null) goto L11;
        return null;
    L11:
        ScriptIntrinsicBlur r2 = ScriptIntrinsicBlur.create(r8, Element.U8_4(r8));     // Catch: Throwable -> L13
        Allocation r9 = Allocation.createFromBitmap(r8, r7);     // Catch: Throwable -> L13
        Allocation r10 = Allocation.createFromBitmap(r8, r1);     // Catch: Throwable -> L13
        r2.setRadius(r6);     // Catch: Throwable -> L13
        r2.setInput(r9);     // Catch: Throwable -> L13
        r2.forEach(r10);     // Catch: Throwable -> L13
        r10.copyTo(r1);     // Catch: Throwable -> L13
        return r1;
    L6:
        if (Build.VERSION.SDK_INT >= 26) goto L8;
        return null;
    }
}
