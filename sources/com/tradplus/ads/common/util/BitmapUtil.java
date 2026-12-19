package com.tradplus.ads.common.util;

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
public class BitmapUtil {
    public BitmapUtil() {
    }

    public static Bitmap blurBitmap(Context r4, Bitmap r5) {
        Bitmap.Config r0 = r5.getConfig();     // Catch: Exception -> L8
        Bitmap.Config r1 = Bitmap.Config.ARGB_8888;     // Catch: Exception -> L8
        if (r0 != r1) goto L5;
        Bitmap r2 = r5;
    L6:
        Bitmap r6 = Bitmap.createBitmap(r2.getWidth() / 3, r5.getHeight() / 3, Bitmap.Config.ARGB_8888);     // Catch: Exception -> L8
        RenderScript r7 = RenderScript.create(r4);     // Catch: Exception -> L8
        ScriptIntrinsicBlur r3 = ScriptIntrinsicBlur.create(r7, Element.U8_4(r7));     // Catch: Exception -> L8
        Allocation r8 = Allocation.createFromBitmap(r7, r2);     // Catch: Exception -> L8
        Allocation r9 = Allocation.createFromBitmap(r7, r6);     // Catch: Exception -> L8
        r3.setRadius(25.0f);     // Catch: Exception -> L8
        r3.setInput(r8);     // Catch: Exception -> L8
        r3.forEach(r9);     // Catch: Exception -> L8
        r9.copyTo(r6);     // Catch: Exception -> L8
        new Canvas(r6).drawColor(855638016);     // Catch: Exception -> L8
        r7.destroy();     // Catch: Exception -> L8
        return r6;
    L5:
        r2 = r5.copy(r1, true);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public static int calculateSampleSize(int r2, int r3, int r4, int r5) {
        int r0 = 1;
        if (r4 > 0) goto L7;
        if (r5 > 0) goto L7;
        return 1;
    L7:
        if ((r2 / r0) <= r4) goto L11;
        if ((r3 / r0) <= r5) goto L11;
        r0 = r0 * 2;
    L11:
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
