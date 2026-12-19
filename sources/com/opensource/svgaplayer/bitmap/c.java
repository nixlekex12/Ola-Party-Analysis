package com.opensource.svgaplayer.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import androidx.annotation.Nullable;
import com.opensource.svgaplayer.DownSampleStrategy;
import java.io.IOException;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static final Queue<BitmapFactory.Options> d = null;
    private final com.opensource.svgaplayer.recycle.b a;
    private com.opensource.svgaplayer.recycle.d b;
    private final com.opensource.svgaplayer.a c;

    static {
        d = com.opensource.svgaplayer.utils.g.b(0);
    }

    public c(com.opensource.svgaplayer.a r1, com.opensource.svgaplayer.recycle.b r2, com.opensource.svgaplayer.recycle.d r3) {
        this.a = (com.opensource.svgaplayer.recycle.b) com.opensource.svgaplayer.utils.b.a(r2);
        this.b = r3;
        this.c = (com.opensource.svgaplayer.a) com.opensource.svgaplayer.utils.b.a(r1);
    }

    private boolean a(int r5, int r6, int r7, int r8, double r9) {
        double r0 = ((double) r5) / ((double) r7);
        double r10 = ((double) r6) / ((double) r8);
        if (Math.abs(r0 - 1.0d) < r9) goto L5;
    L7:
        return false;
    L5:
        if (Math.abs(r10 - 1.0d) >= r9) goto L7;
        return true;
    }

    private void b(int r22, int r23, int r24, int r25, BitmapFactory.Options r26) {
        if (r22 <= 0) goto L71;
        if (r23 <= 0) goto L71;
        if ((r22 * r23) > (this.c.d() * this.c.c())) goto L12;
        r26.inSampleSize = 1;
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L74;
        com.opensource.svgaplayer.utils.log.d.g("Downsampler", "Source is too small, use inSampleSize=1, source: [" + r22 + "x" + r23 + "], target: [" + r24 + "x" + r25 + "]");
        return;
    L74:
        return;
    L12:
        DownSampleStrategy r0 = this.c.f();
        DownSampleStrategy r1 = DownSampleStrategy.MEMORY;
        if (r0 != r1) goto L15;
    L18:
        float r2 = g(r22, r23, r24, r25);
    L19:
        float r5 = r2;
        if (r5 > 0.0f) goto L27;
        String r3 = "Cannot scale with factor: " + r5 + ", source: [" + r22 + "x" + r23 + "], target: [" + r24 + "x" + r25 + "]";
        if (com.opensource.svgaplayer.d.l() == true) goto L26;
        com.opensource.svgaplayer.utils.log.d.g("Downsampler", r3);
        r26.inSampleSize = 1;
        return;
    L26:
        throw new IllegalArgumentException(r3);
    L27:
        int r4 = r22 / q(r22 * r5);
        int r6 = r23 / q(r23 * r5);
        DownSampleStrategy r7 = this.c.f();
        DownSampleStrategy r8 = DownSampleStrategy.QUALITY;
        if (r7 == r8) goto L30;
    L32:
        int r9 = Math.max(r4, r6);
    L33:
        int r10 = r9;
        int r11 = Math.max(1, Integer.highestOneBit(r10));
        if (this.c.f() != r8) goto L38;
        if (com.opensource.svgaplayer.d.o() == true) goto L38;
    L41:
        if (this.c.e() > 0) goto L43;
    L48:
        int r12 = r11;
        if (r12 < 2) goto L51;
    L64:
        int r13 = r12;
        int r19 = r10;
        float r20 = r5;
    L65:
        int r14 = r13;
    L66:
        r26.inSampleSize = r14;
        if (com.opensource.svgaplayer.utils.log.e.d() == false) goto L75;
        com.opensource.svgaplayer.utils.log.d.a("Downsampler", "Calculate scaling, source: [" + r22 + "x" + r23 + "], target: [" + r24 + "x" + r25 + "], exact scale factor: " + r20 + ", real scale factor: " + r19 + ", power of 2 sample size: " + r14);
        return;
    L75:
        return;
    L51:
        if (this.c.f() == r1) goto L55;
        if (com.opensource.svgaplayer.d.o() == false) goto L64;
    L55:
        if (this.c.b() == false) goto L57;
    L58:
        r13 = r12;
        r19 = r10;
        r20 = r5;
        if (a(r22, r23, r24, r25, this.c.g()) == false) goto L65;
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L63;
        com.opensource.svgaplayer.utils.log.d.g("Downsampler", "Sample size (" + r13 + ") is less than 2, but the image is close to the target size, so we will use 2 as the sample size");
    L63:
        r14 = 2;
        goto L66
    L57:
        if (com.opensource.svgaplayer.d.o() == false) goto L64;
    L43:
        if (r11 <= this.c.e()) goto L48;
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L47;
        com.opensource.svgaplayer.utils.log.d.g("Downsampler", "Sample size (" + r11 + ") is larger than max sample size (" + this.c.e() + ")");
    L47:
        r11 = Integer.highestOneBit(this.c.e());
    L38:
        if (r11 >= (1.0f / r5)) goto L41;
        r11 = r11 << 1;
        goto L41
    L30:
        if (com.opensource.svgaplayer.d.o() == true) goto L32;
        r9 = Math.min(r4, r6);
        goto L33
    L15:
        if (com.opensource.svgaplayer.d.o() == true) goto L18;
        r2 = f(r22, r23, r24, r25);
    L71:
        if (com.opensource.svgaplayer.utils.log.e.d() == false) goto L76;
        com.opensource.svgaplayer.utils.log.d.a("Downsampler", "Unable to determine dimensions for: " + r22 + "x" + r23 + " -> " + r24 + "x" + r25);
        return;
    }

    private Bitmap d(e r16, BitmapFactory.Options r17, int r18, int r19) throws IOException {
        long r13 = com.opensource.svgaplayer.utils.log.c.b();
        int[] r0 = k(r16, r17, this.b);
        int r8 = r0[0];
        int r10 = r0[1];
        if (r18 != 0) goto L5;
        int r3 = r8;
    L6:
        if (r19 != 0) goto L8;
        int r4 = r10;
    L9:
        b(r8, r10, r3, r4, r17);
        int r1 = r17.inSampleSize;
        float r2 = r1;
        int r5 = (int) Math.ceil(r8 / r2);
        int r6 = (int) Math.ceil(r10 / r2);
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L12;
        com.opensource.svgaplayer.utils.log.d.a("Downsampler", "Calculated target [" + r5 + "x" + r6 + "] for source [" + r8 + "x" + r10 + "], sampleSize: " + r1 + ", targetDensity: " + r17.inTargetDensity + ", density: " + r17.inDensity);
    L12:
        if (r5 <= 0) goto L17;
        if (r6 <= 0) goto L17;
        com.opensource.svgaplayer.recycle.d r7 = this.b;
        if (r7 == null) goto L17;
        r(r17, r7, r5, r6);
    L17:
        Bitmap r9 = e(r16, r17, this.b);
        if (com.opensource.svgaplayer.utils.log.e.d() == false) goto L20;
        m(r8, r10, r17, r9, r18, r19, r13);
    L20:
        return r9;
    L8:
        r4 = r19;
        goto L9
    L5:
        r3 = r18;
        goto L6
    }

    private static Bitmap e(e r4, BitmapFactory.Options r5, com.opensource.svgaplayer.recycle.d r6) throws IOException {
        int r0 = r5.outWidth;
        int r1 = r5.outHeight;
        String r2 = r5.outMimeType;
        return r4.a(r5);
    L5:
        e = move-exception;
        IOException r3 = n(e, r0, r1, r2, r5);
        if (com.opensource.svgaplayer.utils.log.e.d() == false) goto L9;
        com.opensource.svgaplayer.utils.log.d.c("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", r3);
    L9:
        Bitmap r7 = r5.inBitmap;
        if (r7 == null) goto L15;
        if (r6 == null) goto L21;
        r6.b(r7);     // Catch: IOException -> L14
        r5.inBitmap = null;     // Catch: IOException -> L14
        return e(r4, r5, r6);
    L20:
        throw r3;
    L14:
        throw r3;
    L21:
        throw r3;
    L15:
        throw r3;
    }

    public static float f(int r0, int r1, int r2, int r3) {
        int r4 = Math.min(r1 / r3, r0 / r2);
        if (r4 != 0) goto L6;
        return 1.0f;
    L6:
        return 1.0f / Integer.highestOneBit(r4);
    }

    private static float g(int r0, int r1, int r2, int r3) {
        int r4 = (int) Math.ceil(Math.max(r1 / r3, r0 / r2));
        int r5 = 1;
        int r6 = Math.max(1, Integer.highestOneBit(r4));
        if (r6 < r4) goto L7;
        r5 = 0;
    L7:
        return 1.0f / (r6 << r5);
    }

    @Nullable
    private static String h(Bitmap r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return "[" + r3.getWidth() + "x" + r3.getHeight() + "] " + r3.getConfig() + (" (" + r3.getAllocationByteCount() + ")");
    }

    private static synchronized BitmapFactory.Options j() {
        monitor-enter(c.class);
        Queue<BitmapFactory.Options> r1 = d;     // Catch: Throwable -> L15
        monitor-enter(r1);     // Catch: Throwable -> L15
        BitmapFactory.Options r2 = r1.poll();     // Catch: Throwable -> L12
        monitor-exit(r1);     // Catch: Throwable -> L12
        if (r2 != null) goto L10;
        r2 = new BitmapFactory.Options();     // Catch: Throwable -> L15
        p(r2);     // Catch: Throwable -> L15
    L10:
        monitor-exit(c.class);
        return r2;
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    private static int[] k(e r2, BitmapFactory.Options r3, com.opensource.svgaplayer.recycle.d r4) throws IOException {
        r3.inJustDecodeBounds = true;
        e(r2, r3, r4);
        r3.inJustDecodeBounds = false;
        return new int[]{r3.outWidth, r3.outHeight};
    }

    private static String l(BitmapFactory.Options r0) {
        return h(r0.inBitmap);
    }

    private static void m(int r2, int r3, BitmapFactory.Options r4, Bitmap r5, int r6, int r7, long r8) {
        com.opensource.svgaplayer.utils.log.d.a("Downsampler", "Decoded " + h(r5) + " from [" + r2 + "x" + r3 + "]  with inBitmap " + l(r4) + " for [" + r6 + "x" + r7 + "], sample size: " + r4.inSampleSize + ", density: " + r4.inDensity + ", target density: " + r4.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + com.opensource.svgaplayer.utils.log.c.a(r8));
    }

    private static IOException n(IllegalArgumentException r3, int r4, int r5, String r6, BitmapFactory.Options r7) {
        return new IOException("Exception decoding bitmap, outWidth: " + r4 + ", outHeight: " + r5 + ", outMimeType: " + r6 + ", inBitmap: " + l(r7), r3);
    }

    private static void o(BitmapFactory.Options r1) {
        p(r1);
        Queue<BitmapFactory.Options> r0 = d;
        monitor-enter(r0);
        r0.offer(r1);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static void p(BitmapFactory.Options r5) {
        r5.inTempStorage = null;
        r5.inDither = false;
        r5.inScaled = false;
        r5.inSampleSize = 1;
        r5.inPreferredConfig = null;
        r5.inJustDecodeBounds = false;
        r5.inDensity = 0;
        r5.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT < 26) goto L5;
        r5.inPreferredColorSpace = null;
        r5.outColorSpace = null;
        r5.outConfig = null;
    L5:
        r5.outWidth = 0;
        r5.outHeight = 0;
        r5.outMimeType = null;
        r5.inBitmap = null;
        r5.inMutable = true;
    }

    private static int q(double r2) {
        return (int) (r2 + 0.5d);
    }

    private static void r(BitmapFactory.Options r2, com.opensource.svgaplayer.recycle.d r3, int r4, int r5) {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        Bitmap.Config r0 = r2.outConfig;
    L6:
        if (r0 != null) goto L8;
        r0 = r2.inPreferredConfig;
    L8:
        r2.inBitmap = r3.e(r4, r5, r0);
        return;
    L5:
        r0 = null;
        goto L6
    }

    public androidx.core.util.d<Bitmap, Integer> c(e r4, int r5, int r6) throws IOException {
        byte[] r0 = (byte[]) this.a.d(65536, byte[].class);
        BitmapFactory.Options r1 = j();
        r1.inTempStorage = r0;
        r1.inPreferredConfig = Bitmap.Config.RGB_565;
        androidx.core.util.d<Bitmap, Integer> r7 = new androidx.core.util.d(d(r4, r1, r5, r6), Integer.valueOf(r1.inSampleSize));     // Catch: Throwable -> L6
        o(r1);
        this.a.put(r0);
        return r7;
    L6:
        th = move-exception;
        o(r1);
        this.a.put(r0);
        throw th;
    }

    public com.opensource.svgaplayer.recycle.b i() {
        return this.a;
    }
}
