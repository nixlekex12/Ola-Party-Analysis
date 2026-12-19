package com.tradplus.crosspro.ui.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import java.io.FileDescriptor;

/* JADX INFO: loaded from: classes4.dex */
public class CPImageUtil {
    public CPImageUtil() {
    }

    public static Bitmap blurBitmap(Context r4, Bitmap r5) {
        Bitmap r0 = Bitmap.createBitmap(r5.getWidth() / 3, r5.getHeight() / 3, Bitmap.Config.ARGB_8888);     // Catch: Exception -> L4
        RenderScript r6 = RenderScript.create(r4);     // Catch: Exception -> L4
        ScriptIntrinsicBlur r1 = ScriptIntrinsicBlur.create(r6, Element.U8_4(r6));     // Catch: Exception -> L4
        Allocation r7 = Allocation.createFromBitmap(r6, r5);     // Catch: Exception -> L4
        Allocation r2 = Allocation.createFromBitmap(r6, r0);     // Catch: Exception -> L4
        r1.setRadius(25.0f);     // Catch: Exception -> L4
        r1.setInput(r7);     // Catch: Exception -> L4
        r1.forEach(r2);     // Catch: Exception -> L4
        r2.copyTo(r0);     // Catch: Exception -> L4
        new Canvas(r0).drawColor(855638016);     // Catch: Exception -> L4
        r6.destroy();     // Catch: Exception -> L4
        return r0;
    L4:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public static int calculateSampleSize(int r2, int r3, int r4, int r5) {
        int r0 = 1;
    L4:
        if ((r2 / r0) <= r4) goto L8;
        if ((r3 / r0) <= r5) goto L8;
        r0 = r0 * 2;
    L8:
        return r0;
    }

    public static Bitmap getBitmap(FileDescriptor r4, int r5, int r6) {
        BitmapFactory.Options r1 = new BitmapFactory.Options();     // Catch: Throwable -> L5 OutOfMemoryError -> L7
        r1.inJustDecodeBounds = true;     // Catch: Throwable -> L5 OutOfMemoryError -> L7
        BitmapFactory.decodeFileDescriptor(r4, null, r1);     // Catch: Throwable -> L5 OutOfMemoryError -> L7
        r1.inSampleSize = calculateSampleSize(r1.outWidth, r1.outHeight, r5, r6);     // Catch: Throwable -> L5 OutOfMemoryError -> L7
        r1.inJustDecodeBounds = false;     // Catch: Throwable -> L5 OutOfMemoryError -> L7
        return BitmapFactory.decodeFileDescriptor(r4, null, r1);
    L5:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public static Bitmap getBitmap(String r3, int r4, int r5) {
        BitmapFactory.Options r0 = new BitmapFactory.Options();     // Catch: Exception -> L4 OutOfMemoryError -> L8
        r0.inJustDecodeBounds = true;     // Catch: Exception -> L4 OutOfMemoryError -> L8
        BitmapFactory.decodeFile(r3, r0);     // Catch: Exception -> L4 OutOfMemoryError -> L8
        r0.inSampleSize = calculateSampleSize(r0.outWidth, r0.outHeight, r4, r5);     // Catch: Exception -> L4 OutOfMemoryError -> L8
        r0.inJustDecodeBounds = false;     // Catch: Exception -> L4 OutOfMemoryError -> L8
        return BitmapFactory.decodeFile(r3, r0);
    L4:
        e = move-exception;
        e.printStackTrace();
        return null;
    L11:
        return null;
    }
}
