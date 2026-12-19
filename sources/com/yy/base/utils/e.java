package com.yy.base.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class e {
    public static Bitmap a(Bitmap r2, int r3) {
        Bitmap r4 = r2.copy(Bitmap.Config.ARGB_8888, true);
        new Canvas(r4).drawColor((r3 & 255) << 24, PorterDuff.Mode.DST_IN);
        return r4;
    }

    public static String b(String r1, String r2) {
        return c(r1, w1.d0(), r2);
    }

    public static String c(String r3, String r4, String r5) {
        if (com.yy.base.taskexecutor.u.O() == false) goto L10;
        com.yy.base.logger.m.d("BitmapUtils", "do not convert base64 to file in mainThread", new Object[]{Log.getStackTraceString(new Throwable())});
        if (com.yy.base.g.f == false) goto L10;
        throw new IllegalStateException("do not convert base64 to file in mainThread");
    L10:
        return com.yy.base.imageloader.q.h(i(r3), r5, r4, g(r5));
    }

    @Nullable
    public static Bitmap d(Bitmap r6) {
        if (r6 != null) goto L8;
        return null;
    L8:
        int r1 = r6.getWidth();     // Catch: OutOfMemoryError -> L7
        Paint r2 = new Paint();     // Catch: OutOfMemoryError -> L7
        r2.setAntiAlias(true);     // Catch: OutOfMemoryError -> L7
        Bitmap r3 = Bitmap.createBitmap(r1, r1, Bitmap.Config.ARGB_8888);     // Catch: OutOfMemoryError -> L7
        Canvas r4 = new Canvas(r3);     // Catch: OutOfMemoryError -> L7
        float r5 = r1 / 2.0f;     // Catch: OutOfMemoryError -> L7
        r4.drawCircle(r5, r5, r5, r2);     // Catch: OutOfMemoryError -> L7
        r2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));     // Catch: OutOfMemoryError -> L7
        r4.drawBitmap(r6, 0.0f, 0.0f, r2);     // Catch: OutOfMemoryError -> L7
        return r3;
    L7:
        return null;
    }

    public static Bitmap e(Bitmap r8) {
        int r0 = r8.getWidth() - 1;     // Catch: Throwable -> L52
        int r1 = r8.getWidth() / 2;     // Catch: Throwable -> L52
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r1 >= r8.getWidth()) goto L18;
        int r4 = 0;
    L7:
        if (r4 >= r8.getHeight()) goto L15;
        if (r8.getPixel(r1, r4) != 0) goto L10;
        r4 = r4 + 2;     // Catch: Throwable -> L52
        goto L7
    L10:
        if (r3 != 0) goto L12;
        r3 = r4;
    L12:
        r3 = Math.min(r3, r4);     // Catch: Throwable -> L52
    L15:
        if (r4 >= (r8.getHeight() - 1)) goto L16;
        r1 = r1 + 2;     // Catch: Throwable -> L52
        goto L4
    L16:
        r0 = r1;
    L18:
        int r5 = (r8.getWidth() / 2) - 1;     // Catch: Throwable -> L52
    L19:
        if (r5 < 0) goto L33;
        int r6 = 0;
    L22:
        if (r6 >= r8.getHeight()) goto L30;
        if (r8.getPixel(r5, r6) != 0) goto L25;
        r6 = r6 + 2;     // Catch: Throwable -> L52
        goto L22
    L25:
        if (r3 != 0) goto L27;
        r3 = r6;
    L27:
        r3 = Math.min(r3, r6);     // Catch: Throwable -> L52
    L30:
        if (r6 >= (r8.getHeight() - 1)) goto L34;
        r5 = r5 - 2;     // Catch: Throwable -> L52
    L34:
        int r7 = r5;
        int r9 = 0;
    L35:
        if (r7 > r0) goto L43;
        int r10 = r8.getHeight() - 1;     // Catch: Throwable -> L52
    L37:
        if (r10 < r3) goto L42;
        if (r8.getPixel(r7, r10) != 0) goto L40;
        r10 = r10 - 1;     // Catch: Throwable -> L52
        goto L37
    L40:
        r9 = Math.max(r9, r10);     // Catch: Throwable -> L52
    L42:
        r7 = r7 + 1;     // Catch: Throwable -> L52
        goto L35
    L43:
        int r11 = (int) Math.max(r5, 0.0f);     // Catch: Throwable -> L52
        int r12 = (int) Math.max(r3, 0.0f);     // Catch: Throwable -> L52
        int r13 = Math.min(r0 - r5, r8.getWidth() - r11);     // Catch: Throwable -> L52
        int r14 = Math.min(r9 - r3, r8.getHeight() - r12);     // Catch: Throwable -> L52
        if ((r11 + r13) <= r8.getWidth()) goto L47;
        r13 = r8.getWidth();     // Catch: Throwable -> L52
        r11 = 0;
    L47:
        if ((r12 + r14) <= r8.getHeight()) goto L49;
        r14 = r8.getHeight();     // Catch: Throwable -> L52
    L50:
        return Bitmap.createBitmap(r8, r11, r2, r13, r14);
    L49:
        r2 = r12;
        goto L50
    L33:
        r5 = 0;
    L52:
        return null;
    }

    @Nullable
    public static Bitmap f(Context r8, Drawable r9) {
        if (r9 != null) goto L6;
        return null;
    L6:
        if ((r9 instanceof BitmapDrawable) == true) goto L8;
        Bitmap r1 = com.yy.base.imageloader.g.m(r9);
        if (r1 == null) goto L12;
        return r1;
    L12:
        boolean r4 = true;
        if ((r9 instanceof TransitionDrawable) == true) goto L52;
    L50:
    L49:
        return null;
    L25:
        if ((r9 instanceof ColorDrawable) == false) goto L36;
        Bitmap r10 = com.bumptech.glide.c.d(r8).g().d(1, 1, Bitmap.Config.ARGB_8888);     // Catch: OutOfMemoryError -> L49
        if (com.yy.base.logger.m.o() == true) goto L33;
        Object[] r2 = new Object[1];     // Catch: OutOfMemoryError -> L49
        if (r10 == null) goto L31;
        boolean r6 = true;
    L32:
        r2[0] = Boolean.valueOf(r6);     // Catch: OutOfMemoryError -> L49
        com.yy.base.logger.m.b("BitmapUtils", "getBitmapFromDrawable reuse bitmap %b", r2);     // Catch: OutOfMemoryError -> L49
        goto L33
    L31:
        r6 = false;
    L33:
        if (r10 != null) goto L47;
        r10 = com.yy.base.memoryrecycle.b.a(1, 1, Bitmap.Config.ARGB_8888);     // Catch: OutOfMemoryError -> L49
    L47:
        Canvas r3 = new Canvas(r10);     // Catch: OutOfMemoryError -> L49
        r9.setBounds(0, 0, r3.getWidth(), r3.getHeight());     // Catch: OutOfMemoryError -> L49
        r9.draw(r3);     // Catch: OutOfMemoryError -> L49
        return r10;
    L36:
        if (r9.getIntrinsicWidth() >= 0) goto L38;
        return null;
    L38:
        r10 = com.bumptech.glide.c.d(r8).g().d(r9.getIntrinsicWidth(), r9.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);     // Catch: OutOfMemoryError -> L49
        if (com.yy.base.logger.m.o() == true) goto L45;
        Object[] r5 = new Object[1];     // Catch: OutOfMemoryError -> L49
        if (r10 != null) goto L44;
        r4 = false;
    L44:
        r5[0] = Boolean.valueOf(r4);     // Catch: OutOfMemoryError -> L49
        com.yy.base.logger.m.b("BitmapUtils", "getBitmapFromDrawable reuse bitmap %b", r5);     // Catch: OutOfMemoryError -> L49
    L45:
        if (r10 != null) goto L47;
        r10 = com.yy.base.memoryrecycle.b.a(r9.getIntrinsicWidth(), r9.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);     // Catch: OutOfMemoryError -> L49
        goto L47
    L52:
        Drawable r7 = ((TransitionDrawable) r9).getDrawable(1);     // Catch: Exception -> L21
        if ((r7 instanceof BitmapDrawable) == true) goto L17;
        Bitmap r11 = com.yy.base.imageloader.g.m(r7);     // Catch: Exception -> L21
        if (r11 == null) goto L50;
        return r11;
    L17:
        return ((BitmapDrawable) r7).getBitmap();
    L21:
        e = move-exception;
        com.yy.base.logger.m.c("BitmapUtils", "Get TransitionDrawable error.", e, new Object[0]);
        goto L50
    L8:
        return ((BitmapDrawable) r9).getBitmap();
    }

    @NonNull
    public static Bitmap.CompressFormat g(String r2) {
        Bitmap.CompressFormat r0 = Bitmap.CompressFormat.JPEG;
        if (r2.endsWith(".png") == false) goto L6;
        return Bitmap.CompressFormat.PNG;
    L6:
        if (r2.endsWith(".webp") == true) goto L8;
        return r0;
    L8:
        return Bitmap.CompressFormat.WEBP;
    }

    @Nullable
    public static Bitmap h(@Nullable Bitmap r3, float r4, boolean r5) {
        int r0 = r3.getWidth();     // Catch: Throwable -> L7
        int r1 = r3.getHeight();     // Catch: Throwable -> L7
        Bitmap.Config r2 = Bitmap.Config.RGB_565;     // Catch: Throwable -> L7
        if (r5 == false) goto L5;
        r2 = Bitmap.Config.ARGB_8888;     // Catch: Throwable -> L7
    L5:
        Bitmap r6 = Bitmap.createBitmap(r0, r1, r2);     // Catch: Throwable -> L7
        Canvas r7 = new Canvas(r6);     // Catch: Throwable -> L7
        Paint r8 = new Paint();     // Catch: Throwable -> L7
        ColorMatrix r9 = new ColorMatrix();     // Catch: Throwable -> L7
        r9.setSaturation(r4);     // Catch: Throwable -> L7
        r8.setColorFilter(new ColorMatrixColorFilter(r9));     // Catch: Throwable -> L7
        r7.drawBitmap(r3, 0.0f, 0.0f, r8);     // Catch: Throwable -> L7
        return r6;
    L7:
        return null;
    }

    public static Bitmap i(String r3) {
        if (r3.contains(",") == false) goto L11;
        r3 = r3.substring(r3.indexOf(",") + 1);
    L11:
        byte[] r4 = Base64.decode(r3, 0);     // Catch: Exception -> L8
        return com.yy.base.memoryrecycle.b.g(r4, 0, r4.length);
    L8:
        e = move-exception;
        e.printStackTrace();
        return null;
    }
}
