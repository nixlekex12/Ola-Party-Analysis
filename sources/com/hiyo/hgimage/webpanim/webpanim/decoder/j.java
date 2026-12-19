package com.hiyo.hgimage.webpanim.webpanim.decoder;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.DisplayMetrics;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.y;
import com.hiyo.hgimage.webpanim.webpanim.WebpHeaderParser;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;
import com.yy.base.imageloader.webpanim.WebpBitmapFactory;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public final class j {
    public static final com.bumptech.glide.load.e<Boolean> e = null;
    private static final com.bumptech.glide.load.resource.bitmap.l.b f = null;
    private static final Queue<BitmapFactory.Options> g = null;
    private final com.bumptech.glide.load.engine.bitmap_recycle.d a;
    private final DisplayMetrics b;
    private final com.bumptech.glide.load.engine.bitmap_recycle.b c;
    private final List<ImageHeaderParser> d;

    class a implements com.bumptech.glide.load.resource.bitmap.l.b {
        a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l.b
        public void a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l.b
        public void b(com.bumptech.glide.load.engine.bitmap_recycle.d r1, Bitmap r2) throws IOException {
        }
    }

    static {
        e = com.bumptech.glide.load.e.f("com.yy.base.imageloader.webpanim.decoder.WebpDownsampler.DisableDecoder", Boolean.FALSE);
        f = new a();
        g = com.bumptech.glide.util.m.g(0);
    }

    public j(List<ImageHeaderParser> r1, DisplayMetrics r2, com.bumptech.glide.load.engine.bitmap_recycle.d r3, com.bumptech.glide.load.engine.bitmap_recycle.b r4) {
        this.d = r1;
        this.b = (DisplayMetrics) com.bumptech.glide.util.l.d(r2);
        this.a = (com.bumptech.glide.load.engine.bitmap_recycle.d) com.bumptech.glide.util.l.d(r3);
        this.c = (com.bumptech.glide.load.engine.bitmap_recycle.b) com.bumptech.glide.util.l.d(r4);
    }

    private static int a(double r3) {
        int r0 = s(1.0E9d * r3);
        return s((r3 / ((double) (r0 / 1.0E9f))) * ((double) r0));
    }

    private void b(InputStream r1, DecodeFormat r2, boolean r3, boolean r4, BitmapFactory.Options r5, int r6, int r7) throws IOException {
        if (r2 == DecodeFormat.PREFER_ARGB_8888) goto L19;
        boolean r8 = false;
        r8 = com.bumptech.glide.load.b.f(this.d, r1, this.c).hasAlpha();     // Catch: IOException -> L7
    L8:
        if (r8 == false) goto L10;
        Bitmap.Config r9 = Bitmap.Config.ARGB_8888;
    L11:
        r5.inPreferredConfig = r9;
        if (r9 != Bitmap.Config.RGB_565) goto L14;
    L17:
        r5.inDither = true;
        return;
    L14:
        if (r9 == Bitmap.Config.ARGB_4444) goto L17;
        if (r9 == Bitmap.Config.ALPHA_8) goto L17;
        return;
    L10:
        r9 = Bitmap.Config.RGB_565;
    L7:
        com.bumptech.glide.util.m.u("WebpDownsampler", 3);
        goto L8
    L19:
        r5.inPreferredConfig = Bitmap.Config.ARGB_8888;
    }

    static void c(ImageHeaderParser.ImageType r15, InputStream r16, com.bumptech.glide.load.resource.bitmap.l.b r17, com.bumptech.glide.load.engine.bitmap_recycle.d r18, DownsampleStrategy r19, int r20, int r21, int r22, int r23, int r24, BitmapFactory.Options r25) throws IOException {
        if (r21 <= 0) goto L62;
        if (r22 > 0) goto L7;
        return;
    L7:
        if (r20 != 90) goto L9;
    L12:
        float r2 = r19.b(r22, r21, r23, r24);
    L14:
        if (r2 <= 0.0f) goto L61;
        DownsampleStrategy.SampleSizeRounding r8 = r19.a(r21, r22, r23, r24);
        if (r8 == null) goto L59;
        float r9 = r21;
        float r11 = r22;
        int r10 = r21 / s(r2 * r9);
        int r12 = r22 / s(r2 * r11);
        DownsampleStrategy.SampleSizeRounding r13 = DownsampleStrategy.SampleSizeRounding.MEMORY;
        if (r8 != r13) goto L20;
        int r14 = Math.max(r10, r12);
    L21:
        int r110 = Math.max(1, Integer.highestOneBit(r14));
        if (r8 == r13) goto L24;
    L26:
        r25.inSampleSize = r110;
        if (r15 != ImageHeaderParser.ImageType.JPEG) goto L32;
        float r3 = Math.min(r110, 8);
        int r4 = (int) Math.ceil(r9 / r3);
        int r5 = (int) Math.ceil(r11 / r3);
        int r111 = r110 / 8;
        if (r111 <= 0) goto L52;
        r4 = r4 / r111;
        r5 = r5 / r111;
    L52:
        r25.inTargetDensity = a(r19.b(r4, r5, r23, r24));
        r25.inDensity = 1000000000;
        if (n(r25) == false) goto L55;
        r25.inScaled = true;
    L56:
        com.bumptech.glide.util.m.u("WebpDownsampler", 2);
        return;
    L55:
        r25.inTargetDensity = 0;
        r25.inDensity = 0;
        goto L56
    L32:
        if (r15 != ImageHeaderParser.ImageType.PNG) goto L34;
    L51:
        float r0 = r110;
        r4 = (int) Math.floor(r9 / r0);
        r5 = (int) Math.floor(r11 / r0);
        goto L52
    L34:
        if (r15 == ImageHeaderParser.ImageType.PNG_A) goto L51;
        if (r15 == ImageHeaderParser.ImageType.WEBP) goto L49;
        if (r15 == ImageHeaderParser.ImageType.WEBP_A) goto L49;
        if ((r21 % r110) == 0) goto L44;
    L47:
        int[] r1 = j(r16, r25, r17, r18);
        r4 = r1[0];
        r5 = r1[1];
        goto L52
    L44:
        if ((r22 % r110) != 0) goto L47;
        r4 = r21 / r110;
        r5 = r22 / r110;
    L49:
        if (Build.VERSION.SDK_INT < 24) goto L51;
        float r6 = r110;
        r4 = Math.round(r9 / r6);
        r5 = Math.round(r11 / r6);
        goto L52
    L24:
        if (r110 >= (1.0f / r2)) goto L26;
        r110 = r110 << 1;
        goto L26
    L20:
        r14 = Math.min(r10, r12);
        goto L21
    L59:
        throw new IllegalArgumentException("Cannot round with null rounding");
    L61:
        throw new IllegalArgumentException("Cannot scale with factor: " + r2 + " from: " + r19 + ", source: [" + r21 + "x" + r22 + "], target: [" + r23 + "x" + r24 + "]");
    L9:
        if (r20 == 270) goto L12;
        r2 = r19.b(r21, r22, r23, r24);
        goto L14
    }

    private Bitmap f(InputStream r29, BitmapFactory.Options r30, DownsampleStrategy r31, DecodeFormat r32, boolean r33, int r34, int r35, boolean r36, com.bumptech.glide.load.resource.bitmap.l.b r37, com.bumptech.glide.load.engine.g.b r38) throws IOException {
        long r20 = com.bumptech.glide.util.g.b();
        int[] r1 = j(r29, r30, r37, this.a);
        int r4 = r1[0];
        int r2 = r1[1];
        String r15 = r30.outMimeType;
        if (r4 == (-1)) goto L7;
        if (r2 == (-1)) goto L7;
        boolean r22 = r33;
    L8:
        int r3 = com.bumptech.glide.load.b.b(this.d, r29, this.c);
        int r14 = y.i(r3);
        boolean r23 = y.l(r3);
        if (r34 != Integer.MIN_VALUE) goto L11;
        int r24 = r4;
    L12:
        if (r35 != Integer.MIN_VALUE) goto L14;
        int r25 = r2;
    L15:
        ImageHeaderParser.ImageType r11 = com.bumptech.glide.load.b.f(this.d, r29, this.c);
        if (r38 == null) goto L18;
        r38.a(r11);
    L18:
        c(r11, r29, r37, this.a, r31, r14, r4, r2, r24, r25, r30);
        b(r29, r32, r22, r23, r30, r24, r25);
        int r0 = r30.inSampleSize;
        if (u(r11) == false) goto L30;
        if (r36 == false) goto L23;
    L21:
        int r5 = r24;
        int r6 = r25;
        if (r5 <= 0) goto L30;
        if (r6 <= 0) goto L30;
        t(r30, this.a, r5, r6);
        goto L30
    L23:
        if (n(r30) == false) goto L25;
        float r7 = r30.inTargetDensity / r30.inDensity;
    L26:
        float r8 = r30.inSampleSize;
        int r9 = (int) Math.ceil(r4 / r8);
        int r10 = (int) Math.ceil(r2 / r8);
        r24 = Math.round(r9 * r7);
        r25 = Math.round(r10 * r7);
        com.bumptech.glide.util.m.u("WebpDownsampler", 2);
        goto L21
    L25:
        r7 = 1.0f;
    L30:
        Bitmap r12 = g(r29, r30, r37, this.a);
        r37.b(this.a, r12);
        if (com.bumptech.glide.util.m.u("WebpDownsampler", 2) == false) goto L34;
        o(r4, r2, r15, r30, r12, r34, r35, r20);
    L34:
        Bitmap r13 = null;
        if (r12 == null) goto L39;
        r12.setDensity(this.b.densityDpi);
        r13 = y.n(this.a, r12, r3);
        if (r12.equals(r13) == true) goto L39;
        this.a.b(r12);
    L39:
        return r13;
    L14:
        r25 = r35;
        goto L15
    L11:
        r24 = r34;
    L7:
        r22 = false;
        goto L8
    }

    private static Bitmap g(InputStream r5, BitmapFactory.Options r6, com.bumptech.glide.load.resource.bitmap.l.b r7, com.bumptech.glide.load.engine.bitmap_recycle.d r8) throws IOException {
        if (r6.inJustDecodeBounds == false) goto L5;
        r5.mark(10485760);
    L6:
        int r0 = r6.outWidth;
        int r1 = r6.outHeight;
        String r2 = r6.outMimeType;
        y.h().lock();
        Bitmap r9 = WebpBitmapFactory.decodeStream(r5, null, r6);     // Catch: Throwable -> L12 IllegalArgumentException -> L14
        y.h().unlock();
        if (r6.inJustDecodeBounds == false) goto L11;
        r5.reset();
    L11:
        return r9;
    L14:
        e = move-exception;
        IOException r3 = p(e, r0, r1, r2, r6);     // Catch: Throwable -> L12
        com.bumptech.glide.util.m.u("WebpDownsampler", 3);     // Catch: Throwable -> L12
        if (r6.inBitmap != null) goto L24;
        throw r3;     // Catch: Throwable -> L12
    L24:
        r5.reset();     // Catch: Throwable -> L12 IOException -> L20
        r8.b(r6.inBitmap);     // Catch: Throwable -> L12 IOException -> L20
        r6.inBitmap = null;     // Catch: Throwable -> L12 IOException -> L20
        Bitmap r10 = g(r5, r6, r7, r8);     // Catch: Throwable -> L12 IOException -> L20
        y.h().unlock();
        return r10;
    L28:
        throw r3;     // Catch: Throwable -> L12
    L20:
        throw r3;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        y.h().unlock();
        throw th;
    L5:
        r7.a();
        goto L6
    }

    @Nullable
    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    private static String h(Bitmap r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return "[" + r3.getWidth() + "x" + r3.getHeight() + "] " + r3.getConfig() + (" (" + r3.getAllocationByteCount() + ")");
    }

    private static synchronized BitmapFactory.Options i() {
        monitor-enter(j.class);
        Queue<BitmapFactory.Options> r1 = g;     // Catch: Throwable -> L15
        monitor-enter(r1);     // Catch: Throwable -> L15
        BitmapFactory.Options r2 = r1.poll();     // Catch: Throwable -> L12
        monitor-exit(r1);     // Catch: Throwable -> L12
        if (r2 != null) goto L10;
        r2 = new BitmapFactory.Options();     // Catch: Throwable -> L15
        r(r2);     // Catch: Throwable -> L15
    L10:
        monitor-exit(j.class);
        return r2;
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    private static int[] j(InputStream r1, BitmapFactory.Options r2, com.bumptech.glide.load.resource.bitmap.l.b r3, com.bumptech.glide.load.engine.bitmap_recycle.d r4) throws IOException {
        r2.inJustDecodeBounds = true;
        g(r1, r2, r3, r4);
        r2.inJustDecodeBounds = false;
        return new int[]{r2.outWidth, r2.outHeight};
    }

    private static String k(BitmapFactory.Options r0) {
        return h(r0.inBitmap);
    }

    private static boolean n(BitmapFactory.Options r1) {
        int r0 = r1.inTargetDensity;
        if (r0 <= 0) goto L8;
        int r2 = r1.inDensity;
        if (r2 <= 0) goto L8;
        if (r0 == r2) goto L8;
        return true;
    L8:
        return false;
    }

    private static void o(int r0, int r1, String r2, BitmapFactory.Options r3, Bitmap r4, int r5, int r6, long r7) {
    }

    private static IOException p(IllegalArgumentException r3, int r4, int r5, String r6, BitmapFactory.Options r7) {
        return new IOException("Exception decoding bitmap, outWidth: " + r4 + ", outHeight: " + r5 + ", outMimeType: " + r6 + ", inBitmap: " + k(r7), r3);
    }

    private static void q(BitmapFactory.Options r1) {
        r(r1);
        Queue<BitmapFactory.Options> r0 = g;
        monitor-enter(r0);
        r0.offer(r1);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static void r(BitmapFactory.Options r3) {
        r3.inTempStorage = null;
        r3.inDither = false;
        r3.inScaled = false;
        r3.inSampleSize = 1;
        r3.inPreferredConfig = null;
        r3.inJustDecodeBounds = false;
        r3.inDensity = 0;
        r3.inTargetDensity = 0;
        r3.outWidth = 0;
        r3.outHeight = 0;
        r3.outMimeType = null;
        r3.inBitmap = null;
        r3.inMutable = true;
    }

    private static int s(double r2) {
        return (int) (r2 + 0.5d);
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    private static void t(BitmapFactory.Options r2, com.bumptech.glide.load.engine.bitmap_recycle.d r3, int r4, int r5) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
    L7:
        r2.inBitmap = r3.e(r4, r5, r2.inPreferredConfig);
        return;
    L5:
        if (r2.inPreferredConfig != Bitmap.Config.HARDWARE) goto L7;
    }

    private boolean u(ImageHeaderParser.ImageType r1) throws IOException {
        return true;
    }

    public t<Bitmap> d(InputStream r8, int r9, int r10, com.bumptech.glide.load.f r11, com.bumptech.glide.load.engine.g.b r12) throws IOException {
        return e(r8, r9, r10, r11, f, r12);
    }

    public t<Bitmap> e(InputStream r17, int r18, int r19, com.bumptech.glide.load.f r20, com.bumptech.glide.load.resource.bitmap.l.b r21, com.bumptech.glide.load.engine.g.b r22) throws IOException {
        com.bumptech.glide.util.l.a(r17.markSupported(), "You must provide an InputStream that supports mark()");
        byte[] r14 = (byte[]) this.c.d(65536, byte[].class);
        BitmapFactory.Options r15 = i();
        r15.inTempStorage = r14;
        DecodeFormat r5 = (DecodeFormat) r20.c(com.bumptech.glide.load.resource.bitmap.l.f);
        DownsampleStrategy r4 = (DownsampleStrategy) r20.c(com.bumptech.glide.load.resource.bitmap.l.h);
        boolean r9 = ((Boolean) r20.c(com.bumptech.glide.load.resource.bitmap.l.i)).booleanValue();
        com.bumptech.glide.load.e<Boolean> r1 = com.bumptech.glide.load.resource.bitmap.l.j;
        if (r20.c(r1) != null) goto L5;
    L7:
        boolean r6 = false;
    L15:
        com.bumptech.glide.load.resource.bitmap.d r0 = com.bumptech.glide.load.resource.bitmap.d.d(f(r17, r15, r4, r5, r6, r18, r19, r9, r21, r22), this.a);     // Catch: Throwable -> L12
        q(r15);
        this.c.f(r14, byte[].class);
        return r0;
    L12:
        th = move-exception;
        q(r15);
        this.c.f(r14, byte[].class);
        throw th;
    L5:
        if (((Boolean) r20.c(r1)).booleanValue() == false) goto L7;
        r6 = true;
        goto L15
    }

    public boolean l(InputStream r2, com.bumptech.glide.load.f r3) throws IOException {
        if (((Boolean) r3.c(e)).booleanValue() == false) goto L5;
        return false;
    L5:
        if (WebpHeaderParser.a == true) goto L16;
        WebpHeaderParser.WebpImageType r4 = WebpHeaderParser.b(r2, this.c);
        if (WebpHeaderParser.g(r4) == true) goto L10;
        return false;
    L10:
        if (r4 == WebpHeaderParser.WebpImageType.WEBP_SIMPLE) goto L15;
        return true;
    L15:
        return false;
    L16:
        return false;
    }

    public boolean m(ByteBuffer r2, com.bumptech.glide.load.f r3) throws IOException {
        if (((Boolean) r3.c(e)).booleanValue() == false) goto L5;
        return false;
    L5:
        if (WebpHeaderParser.a == true) goto L16;
        WebpHeaderParser.WebpImageType r4 = WebpHeaderParser.c(r2);
        if (WebpHeaderParser.g(r4) == true) goto L10;
        return false;
    L10:
        if (r4 == WebpHeaderParser.WebpImageType.WEBP_SIMPLE) goto L15;
        return true;
    L15:
        return false;
    L16:
        return false;
    }
}
