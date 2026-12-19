package com.yy.base.imageloader.webpanim;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.util.Log;
import android.util.TypedValue;
import androidx.annotation.Keep;
import com.hiyo.hgimage.glide.RuntimeContextKt;
import com.hiyo.hgimage.webpanim.webpanim.WebpHeaderParser;
import java.io.BufferedInputStream;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class WebpBitmapFactory {
    private static final int IN_TEMP_BUFFER_SIZE = 8192;
    private static final int MAX_WEBP_HEADER_SIZE = 21;

    public WebpBitmapFactory() {
    }

    @Keep
    private static Bitmap createBitmap(int r1, int r2, BitmapFactory.Options r3) {
        if (r3 == null) goto L9;
        Bitmap r0 = r3.inBitmap;
        if (r0 == null) goto L9;
        if (r0.isMutable() == false) goto L9;
        return r3.inBitmap;
    L9:
        Bitmap r4 = RuntimeContextKt.a().b(r1, r2, Bitmap.Config.ARGB_8888);
        r4.setHasAlpha(true);
        r4.eraseColor(0);
        return r4;
    }

    public static Bitmap decodeByteArray(byte[] r1, int r2, int r3) {
        return decodeByteArray(r1, r2, r3, null);
    }

    public static Bitmap decodeByteArray(byte[] r7, int r8, int r9, BitmapFactory.Options r10) {
        if ((r8 | r9) < 0) goto L12;
        if (r7.length < (r8 + r9)) goto L12;
        if (webpSupportRequired(r7, r8, r9) == false) goto L10;
        Bitmap r11 = nativeDecodeByteArray(r7, r8, r9, r10, getScaleFromOptions(r10), getInTempStorageFromOptions(r10));
        setWebpBitmapOptions(r11, r10);
        return r11;
    L10:
        return RuntimeContextKt.a().c(r7, r8, r9, r10);
    L12:
        throw new ArrayIndexOutOfBoundsException();
    }

    public static Bitmap decodeFile(String r1) {
        return decodeFile(r1, null);
    }

    public static Bitmap decodeFile(String r4, BitmapFactory.Options r5) {
        FileInputStream r0 = null;
        Bitmap r1 = null;
        r1 = null;
        FileInputStream r2 = new FileInputStream(r4);     // Catch: Throwable -> L9 Exception -> L11
        r1 = decodeStream(r2, null, r5);     // Catch: Exception -> L7 Throwable -> L17
    L28:
        r2.close();     // Catch: IOException -> L22
    L16:
        return r1;
    L7:
        e = e;
    L13:
        Log.e("WebpBitmapFactory", "Unable to decode stream: " + e);     // Catch: Throwable -> L17
        if (r2 == null) goto L16;
    L17:
        th = th;
        r0 = r2;
    L19:
        if (r0 != null) goto L26;
    L21:
        throw th;
    L26:
        r0.close();     // Catch: IOException -> L23
        goto L21
    L11:
        e = e;
        r2 = null;
    L9:
        th = th;
        goto L19
    }

    public static Bitmap decodeFileDescriptor(FileDescriptor r1) {
        return decodeFileDescriptor(r1, null, null);
    }

    public static Bitmap decodeFileDescriptor(FileDescriptor r4, Rect r5, BitmapFactory.Options r6) {
        InputStream r0 = wrapToMarkSupportedStream(new FileInputStream(r4));
    L9:
        th = move-exception;
        r0.close();     // Catch: Throwable -> L13
    L11:
        throw th;
    L4:
        if (webpSupportRequired(getImageHeader(r0), 0, 21) == false) goto L6;
        Bitmap r7 = nativeDecodeStream(r0, r6, getScaleFromOptions(r6), getInTempStorageFromOptions(r6));     // Catch: Throwable -> L9
        setWebpBitmapOptions(r7, r6);     // Catch: Throwable -> L9
        setDefaultPadding(r5);     // Catch: Throwable -> L9
    L14:
        r0.close();     // Catch: Throwable -> L12
    L8:
        return r7;
    L6:
        r7 = RuntimeContextKt.a().g(r4, r5, r6);     // Catch: Throwable -> L9
        goto L14
    }

    public static Bitmap decodeResource(Resources r1, int r2) {
        return decodeResource(r1, r2, null);
    }

    public static Bitmap decodeResource(Resources r2, int r3, BitmapFactory.Options r4) {
        InputStream r0 = null;
        Bitmap r1 = null;
        r1 = null;
        TypedValue r5 = new TypedValue();     // Catch: Throwable -> L11 Exception -> L15
        InputStream r6 = r2.openRawResource(r3, r5);     // Catch: Throwable -> L11 Exception -> L15
    L34:
        r1 = decodeResourceStream(r2, r5, r6, null, r4);     // Catch: Throwable -> L9 Exception -> L27
        if (r6 != null) goto L28;
    L18:
        if (r1 != null) goto L25;
        if (r4 == null) goto L25;
        if (r4.inBitmap == null) goto L25;
        throw new IllegalArgumentException("Problem decoding into existing bitmap");
    L25:
        return r1;
    L28:
        r6.close();     // Catch: IOException -> L8
        goto L18
    L9:
        th = th;
        r0 = r6;
    L12:
        if (r0 != null) goto L30;
    L14:
        throw th;
    L30:
        r0.close();     // Catch: IOException -> L26
    L16:
        if (r6 == null) goto L18;
    L15:
        r6 = null;
    L11:
        th = th;
        goto L12
    }

    public static Bitmap decodeResourceStream(Resources r1, TypedValue r2, InputStream r3, Rect r4, BitmapFactory.Options r5) {
        if (r5 != null) goto L5;
        r5 = new BitmapFactory.Options();
    L5:
        if (r5.inDensity != 0) goto L15;
        if (r2 == null) goto L15;
        int r6 = r2.density;
        if (r6 != 0) goto L12;
        r6 = 160;
    L10:
        r5.inDensity = r6;
        goto L15
    L12:
        if (r6 != 65535) goto L10;
    L15:
        if (r5.inTargetDensity != 0) goto L19;
        if (r1 == null) goto L19;
        r5.inTargetDensity = r1.getDisplayMetrics().densityDpi;
    L19:
        return decodeStream(r3, r4, r5);
    }

    public static Bitmap decodeStream(InputStream r1) {
        return decodeStream(r1, null, null);
    }

    public static Bitmap decodeStream(InputStream r3, Rect r4, BitmapFactory.Options r5) {
        if (r3 != null) goto L5;
        return null;
    L5:
        InputStream r6 = wrapToMarkSupportedStream(r3);
        if (webpSupportRequired(getImageHeader(r6), 0, 21) == false) goto L9;
        Bitmap r7 = nativeDecodeStream(r6, r5, getScaleFromOptions(r5), getInTempStorageFromOptions(r5));
        setWebpBitmapOptions(r7, r5);
        setDefaultPadding(r4);
        return r7;
    L9:
        return RuntimeContextKt.a().e(r6, r4, r5);
    }

    private static byte[] getImageHeader(InputStream r3) {
        if (r3.markSupported() == true) goto L5;
        r3 = new BufferedInputStream(r3, 21);
    L5:
        r3.mark(21);
        byte[] r0 = new byte[21];
        r3.read(r0, 0, 21);     // Catch: IOException -> L8
        r3.reset();     // Catch: IOException -> L8
        return r0;
    L8:
        return null;
    }

    private static byte[] getInTempStorageFromOptions(BitmapFactory.Options r0) {
        if (r0 == null) goto L7;
        byte[] r1 = r0.inTempStorage;
        if (r1 == null) goto L7;
        return r1;
    L7:
        return new byte[8192];
    }

    private static float getScaleFromOptions(BitmapFactory.Options r3) {
        float r0 = 1.0f;
        if (r3 == null) goto L15;
        int r1 = r3.inSampleSize;
        if (r1 <= 1) goto L8;
        r0 = 1.0f / r1;
    L8:
        if (r3.inScaled == false) goto L16;
        int r2 = r3.inDensity;
        int r4 = r3.inTargetDensity;
        int r5 = r3.inScreenDensity;
        if (r2 == 0) goto L17;
        if (r4 == 0) goto L18;
        if (r2 != r5) goto L14;
        return r0;
    L14:
        return r4 / r2;
    L18:
        return r0;
    L17:
        return r0;
    L16:
        return r0;
    L15:
        return 1.0f;
    }

    private static native Bitmap nativeDecodeByteArray(byte[] r0, int r1, int r2, BitmapFactory.Options r3, float r4, byte[] r5);

    private static native Bitmap nativeDecodeStream(InputStream r0, BitmapFactory.Options r1, float r2, byte[] r3);

    private static void setDefaultPadding(Rect r1) {
        if (r1 == null) goto L5;
        r1.top = -1;
        r1.left = -1;
        r1.bottom = -1;
        r1.right = -1;
        return;
    }

    private static void setDensityFromOptions(Bitmap r3, BitmapFactory.Options r4) {
        if (r3 == null) goto L23;
        if (r4 == null) goto L27;
        int r0 = r4.inDensity;
        if (r0 == 0) goto L18;
        r3.setDensity(r0);
        int r1 = r4.inTargetDensity;
        if (r1 == 0) goto L16;
        if (r0 != r1) goto L11;
        return;
    L11:
        if (r0 != r4.inScreenDensity) goto L14;
        return;
    L14:
        if (r4.inScaled == false) goto L24;
        r3.setDensity(r1);
        return;
    L24:
        return;
    L16:
        return;
    L18:
        if (r4.inBitmap == null) goto L26;
        r3.setDensity(160);
        return;
    L26:
        return;
    L27:
        return;
    }

    @Keep
    private static boolean setOutDimensions(BitmapFactory.Options r0, int r1, int r2) {
        if (r0 == null) goto L5;
        r0.outWidth = r1;
        r0.outHeight = r2;
        return r0.inJustDecodeBounds;
    L5:
        return false;
    }

    private static void setWebpBitmapOptions(Bitmap r0, BitmapFactory.Options r1) {
        setDensityFromOptions(r0, r1);
        if (r1 == null) goto L6;
        r1.outMimeType = "image/webp";
        return;
    }

    public static boolean webpSupportRequired(byte[] r0, int r1, int r2) {
        WebpHeaderParser.d(r0, r1, r2);     // Catch: IOException -> L4
        return false;
    L4:
        WebpHeaderParser.WebpImageType r3 = WebpHeaderParser.WebpImageType.WEBP_SIMPLE;
        return false;
    }

    private static InputStream wrapToMarkSupportedStream(InputStream r2) {
        if (r2.markSupported() == false) goto L5;
        return r2;
    L5:
        return new BufferedInputStream(r2, 8192);
    }
}
