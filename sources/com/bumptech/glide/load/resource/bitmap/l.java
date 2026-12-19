package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final com.bumptech.glide.load.e<DecodeFormat> f = null;
    public static final com.bumptech.glide.load.e<PreferredColorSpace> g = null;

    @Deprecated
    public static final com.bumptech.glide.load.e<DownsampleStrategy> h = null;
    public static final com.bumptech.glide.load.e<Boolean> i = null;
    public static final com.bumptech.glide.load.e<Boolean> j = null;
    private static final Set<String> k = null;
    private static final b l = null;
    private static final Set<ImageHeaderParser.ImageType> m = null;
    private static final Queue<BitmapFactory.Options> n = null;
    private final com.bumptech.glide.load.engine.bitmap_recycle.d a;
    private final DisplayMetrics b;
    private final com.bumptech.glide.load.engine.bitmap_recycle.b c;
    private final List<ImageHeaderParser> d;
    private final q e;

    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l.b
        public void a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l.b
        public void b(com.bumptech.glide.load.engine.bitmap_recycle.d r1, Bitmap r2) {
        }
    }

    public interface b {
        void a();

        void b(com.bumptech.glide.load.engine.bitmap_recycle.d r1, Bitmap r2) throws IOException;
    }

    static {
        f = com.bumptech.glide.load.e.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.DEFAULT);
        g = com.bumptech.glide.load.e.e("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");
        h = DownsampleStrategy.h;
        Boolean r0 = Boolean.FALSE;
        i = com.bumptech.glide.load.e.f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", r0);
        j = com.bumptech.glide.load.e.f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", r0);
        k = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"image/vnd.wap.wbmp", "image/x-ico"})));
        l = new a();
        m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        n = com.bumptech.glide.util.m.g(0);
    }

    public l(List<ImageHeaderParser> r2, DisplayMetrics r3, com.bumptech.glide.load.engine.bitmap_recycle.d r4, com.bumptech.glide.load.engine.bitmap_recycle.b r5) {
        this.e = q.b();
        this.d = r2;
        this.b = (DisplayMetrics) com.bumptech.glide.util.l.d(r3);
        this.a = (com.bumptech.glide.load.engine.bitmap_recycle.d) com.bumptech.glide.util.l.d(r4);
        this.c = (com.bumptech.glide.load.engine.bitmap_recycle.b) com.bumptech.glide.util.l.d(r5);
    }

    private static int a(double r4) {
        int r0 = l(r4);
        int r1 = x(((double) r0) * r4);
        return x((r4 / ((double) (r1 / r0))) * ((double) r1));
    }

    private void b(r r7, DecodeFormat r8, boolean r9, boolean r10, BitmapFactory.Options r11, int r12, int r13) {
        if (this.e.i(r12, r13, r11, r9, r10) == false) goto L6;
        return;
    L6:
        if (r8 == DecodeFormat.PREFER_ARGB_8888) goto L18;
        boolean r14 = false;
        r14 = r7.d().hasAlpha();     // Catch: IOException -> L10
    L11:
        if (r14 == false) goto L13;
        Bitmap.Config r15 = Bitmap.Config.ARGB_8888;
    L14:
        r11.inPreferredConfig = r15;
        if (r15 != Bitmap.Config.RGB_565) goto L22;
        r11.inDither = true;
        return;
    L22:
        return;
    L13:
        r15 = Bitmap.Config.RGB_565;
    L10:
        com.bumptech.glide.util.m.u("Downsampler", 3);
        goto L11
    L18:
        r11.inPreferredConfig = Bitmap.Config.ARGB_8888;
    }

    private static void c(ImageHeaderParser.ImageType r17, r r18, b r19, com.bumptech.glide.load.engine.bitmap_recycle.d r20, DownsampleStrategy r21, int r22, int r23, int r24, int r25, int r26, BitmapFactory.Options r27) throws IOException {
        if (r23 <= 0) goto L62;
        if (r24 <= 0) goto L62;
        if (r(r22) == false) goto L9;
        int r9 = r23;
        int r8 = r24;
    L10:
        float r10 = r21.b(r8, r9, r25, r26);
        if (r10 <= 0.0f) goto L61;
        DownsampleStrategy.SampleSizeRounding r2 = r21.a(r8, r9, r25, r26);
        if (r2 == null) goto L59;
        float r3 = r8;
        float r12 = r9;
        int r11 = r8 / x(r10 * r3);
        int r13 = r9 / x(r10 * r12);
        DownsampleStrategy.SampleSizeRounding r14 = DownsampleStrategy.SampleSizeRounding.MEMORY;
        if (r2 != r14) goto L17;
        int r15 = Math.max(r11, r13);
    L18:
        int r16 = Build.VERSION.SDK_INT;
        if (r16 <= 23) goto L21;
    L23:
        int r7 = Math.max(1, Integer.highestOneBit(r15));
        if (r2 == r14) goto L26;
    L28:
        int r110 = r7;
    L29:
        r27.inSampleSize = r110;
        if (r17 != ImageHeaderParser.ImageType.JPEG) goto L35;
        float r4 = Math.min(r110, 8);
        int r5 = (int) Math.ceil(r3 / r4);
        int r6 = (int) Math.ceil(r12 / r4);
        int r111 = r110 / 8;
        if (r111 <= 0) goto L52;
        r5 = r5 / r111;
        r6 = r6 / r111;
    L52:
        double r0 = r21.b(r5, r6, r25, r26);
        r27.inTargetDensity = a(r0);
        r27.inDensity = l(r0);
        if (s(r27) == false) goto L55;
        r27.inScaled = true;
    L56:
        com.bumptech.glide.util.m.u("Downsampler", 2);
        return;
    L55:
        r27.inTargetDensity = 0;
        r27.inDensity = 0;
        goto L56
    L35:
        if (r17 != ImageHeaderParser.ImageType.PNG) goto L37;
    L51:
        float r1 = r110;
        r5 = (int) Math.floor(r3 / r1);
        r6 = (int) Math.floor(r12 / r1);
        goto L52
    L37:
        if (r17 == ImageHeaderParser.ImageType.PNG_A) goto L51;
        if (r17.isWebp() == false) goto L45;
        if (r16 < 24) goto L51;
        float r28 = r110;
        r5 = Math.round(r3 / r28);
        r6 = Math.round(r12 / r28);
        goto L52
    L45:
        if ((r8 % r110) == 0) goto L47;
    L50:
        int[] r29 = m(r18, r27, r19, r20);
        r5 = r29[0];
        r6 = r29[1];
        goto L52
    L47:
        if ((r9 % r110) != 0) goto L50;
        r5 = r8 / r110;
        r6 = r9 / r110;
        goto L52
    L26:
        if (r7 >= (1.0f / r10)) goto L28;
        r110 = r7 << 1;
        goto L29
    L21:
        if (k.contains(r27.outMimeType) == false) goto L23;
        r110 = 1;
        goto L29
    L17:
        r15 = Math.min(r11, r13);
        goto L18
    L59:
        throw new IllegalArgumentException("Cannot round with null rounding");
    L61:
        throw new IllegalArgumentException("Cannot scale with factor: " + r10 + " from: " + r21 + ", source: [" + r23 + "x" + r24 + "], target: [" + r25 + "x" + r26 + "]");
    L9:
        r8 = r23;
        r9 = r24;
    L62:
        com.bumptech.glide.util.m.u("Downsampler", 3);
    }

    private com.bumptech.glide.load.engine.t<Bitmap> e(r r17, int r18, int r19, com.bumptech.glide.load.f r20, b r21, com.bumptech.glide.load.engine.g.b r22) throws IOException {
        byte[] r14 = (byte[]) this.c.d(65536, byte[].class);
        BitmapFactory.Options r15 = k();
        r15.inTempStorage = r14;
        DecodeFormat r5 = (DecodeFormat) r20.c(f);
        PreferredColorSpace r6 = (PreferredColorSpace) r20.c(g);
        DownsampleStrategy r4 = (DownsampleStrategy) r20.c(DownsampleStrategy.h);
        boolean r10 = ((Boolean) r20.c(i)).booleanValue();
        com.bumptech.glide.load.e<Boolean> r1 = j;
        if (r20.c(r1) != null) goto L5;
    L7:
        boolean r7 = false;
    L15:
        d r0 = d.d(h(r17, r15, r4, r5, r6, r7, r18, r19, r10, r21, r22), this.a);     // Catch: Throwable -> L12
        v(r15);
        this.c.put(r14);
        return r0;
    L12:
        th = move-exception;
        v(r15);
        this.c.put(r14);
        throw th;
    L5:
        if (((Boolean) r20.c(r1)).booleanValue() == false) goto L7;
        r7 = true;
        goto L15
    }

    private Bitmap h(r r30, BitmapFactory.Options r31, DownsampleStrategy r32, DecodeFormat r33, PreferredColorSpace r34, boolean r35, int r36, int r37, boolean r38, b r39, com.bumptech.glide.load.engine.g.b r40) throws IOException {
        long r20 = com.bumptech.glide.util.g.b();
        int[] r1 = m(r30, r31, r39, this.a);
        boolean r22 = false;
        int r3 = r1[0];
        int r2 = r1[1];
        String r15 = r31.outMimeType;
        if (r3 == (-1)) goto L7;
        if (r2 == (-1)) goto L7;
        boolean r23 = r35;
    L8:
        int r14 = r30.c();
        int r16 = y.i(r14);
        boolean r24 = y.l(r14);
        if (r36 != Integer.MIN_VALUE) goto L14;
        int r12 = r37;
        if (r(r16) == false) goto L13;
        int r25 = r2;
    L15:
        if (r12 == Integer.MIN_VALUE) goto L17;
        int r26 = r12;
    L21:
        ImageHeaderParser.ImageType r11 = r30.d();
        if (r40 == null) goto L24;
        r40.a(r11);
    L24:
        c(r11, r30, r39, this.a, r32, r16, r3, r2, r25, r26, r31);
        int r10 = r2;
        b(r30, r33, r23, r24, r31, r25, r26);
        int r0 = Build.VERSION.SDK_INT;
        int r4 = r31.inSampleSize;
        if (z(r11) == false) goto L39;
        if (r3 < 0) goto L31;
        if (r10 < 0) goto L31;
        if (r38 == false) goto L31;
    L35:
        int r5 = r25;
        int r6 = r26;
        if (r5 <= 0) goto L40;
        if (r6 <= 0) goto L40;
        y(r31, this.a, r5, r6);
    L40:
        if (r34 != null) goto L42;
    L58:
        Bitmap r7 = i(r30, r11, r31, r39, this.a);
        r39.b(this.a, r7);
        if (com.bumptech.glide.util.m.u("Downsampler", 2) == false) goto L62;
        t(r3, r10, r15, r31, r7, r36, r37, r20);
    L62:
        Bitmap r8 = null;
        if (r7 == null) goto L67;
        r7.setDensity(this.b.densityDpi);
        r8 = y.n(this.a, r7, r14);
        if (r7.equals(r8) == true) goto L67;
        this.a.b(r7);
    L67:
        return r8;
    L42:
        if (r0 < 28) goto L55;
        if (r34 != PreferredColorSpace.DISPLAY_P3) goto L50;
        ColorSpace r9 = r31.outColorSpace;
        if (r9 == null) goto L50;
        if (j.a(r9) == false) goto L50;
        r22 = true;
    L50:
        if (r22 == false) goto L52;
        ColorSpace.Named r13 = ColorSpace.Named.DISPLAY_P3;
    L53:
        ColorSpace r17 = k.a(r13);
    L57:
        r31.inPreferredColorSpace = r17;
        goto L58
    L52:
        r13 = ColorSpace.Named.SRGB;
        goto L53
    L55:
        if (r0 < 26) goto L58;
        r17 = k.a(ColorSpace.Named.SRGB);
    L31:
        if (s(r31) == false) goto L33;
        float r18 = r31.inTargetDensity / r31.inDensity;
    L34:
        float r19 = r31.inSampleSize;
        int r21 = (int) Math.ceil(r3 / r19);
        int r27 = (int) Math.ceil(r10 / r19);
        r25 = Math.round(r21 * r18);
        r26 = Math.round(r27 * r18);
        com.bumptech.glide.util.m.u("Downsampler", 2);
        goto L35
    L33:
        r18 = 1.0f;
        goto L34
    L39:
        r10 = r10;
        goto L40
    L17:
        if (r(r16) == false) goto L19;
        r26 = r3;
        goto L21
    L19:
        r26 = r2;
        goto L21
    L13:
        r25 = r3;
        goto L15
    L14:
        r12 = r37;
        r25 = r36;
    L7:
        r23 = false;
        goto L8
    }

    private static Bitmap i(r r4, ImageHeaderParser.ImageType r5, BitmapFactory.Options r6, b r7, com.bumptech.glide.load.engine.bitmap_recycle.d r8) throws IOException {
        if (r6.inJustDecodeBounds == true) goto L5;
        r7.a();
        r4.b();
    L5:
        int r0 = r6.outWidth;
        int r1 = r6.outHeight;
        String r2 = r6.outMimeType;
        y.h().lock();
        Bitmap r9 = r4.a(r6);     // Catch: Throwable -> L9 IllegalArgumentException -> L11
        y.h().unlock();
        return r9;
    L11:
        e = move-exception;
        IOException r3 = u(e, r0, r1, r2, r6);     // Catch: Throwable -> L9
        com.bumptech.glide.util.m.u("Downsampler", 3);     // Catch: Throwable -> L9
        if (r6.inBitmap != null) goto L21;
        throw r3;     // Catch: Throwable -> L9
    L21:
        r8.b(r6.inBitmap);     // Catch: Throwable -> L9 IOException -> L17
        r6.inBitmap = null;     // Catch: Throwable -> L9 IOException -> L17
        Bitmap r10 = i(r4, r5, r6, r7, r8);     // Catch: Throwable -> L9 IOException -> L17
        y.h().unlock();
        return r10;
    L25:
        throw r3;     // Catch: Throwable -> L9
    L17:
        throw r3;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        y.h().unlock();
        throw th;
    }

    @Nullable
    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    private static String j(Bitmap r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return "[" + r3.getWidth() + "x" + r3.getHeight() + "] " + r3.getConfig() + (" (" + r3.getAllocationByteCount() + ")");
    }

    private static synchronized BitmapFactory.Options k() {
        monitor-enter(l.class);
        Queue<BitmapFactory.Options> r1 = n;     // Catch: Throwable -> L15
        monitor-enter(r1);     // Catch: Throwable -> L15
        BitmapFactory.Options r2 = r1.poll();     // Catch: Throwable -> L12
        monitor-exit(r1);     // Catch: Throwable -> L12
        if (r2 != null) goto L10;
        r2 = new BitmapFactory.Options();     // Catch: Throwable -> L15
        w(r2);     // Catch: Throwable -> L15
    L10:
        monitor-exit(l.class);
        return r2;
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    private static int l(double r3) {
        if (r3 <= 1.0d) goto L7;
        r3 = 1.0d / r3;
    L7:
        return (int) Math.round(r3 * 2.147483647E9d);
    }

    private static int[] m(r r2, BitmapFactory.Options r3, b r4, com.bumptech.glide.load.engine.bitmap_recycle.d r5) throws IOException {
        r3.inJustDecodeBounds = true;
        i(r2, null, r3, r4, r5);
        r3.inJustDecodeBounds = false;
        return new int[]{r3.outWidth, r3.outHeight};
    }

    private static String n(BitmapFactory.Options r0) {
        return j(r0.inBitmap);
    }

    private static boolean r(int r1) {
        if (r1 != 90) goto L5;
    L8:
        return true;
    L5:
        if (r1 == 270) goto L8;
        return false;
    }

    private static boolean s(BitmapFactory.Options r1) {
        int r0 = r1.inTargetDensity;
        if (r0 <= 0) goto L8;
        int r2 = r1.inDensity;
        if (r2 <= 0) goto L8;
        if (r0 == r2) goto L8;
        return true;
    L8:
        return false;
    }

    private static void t(int r0, int r1, String r2, BitmapFactory.Options r3, Bitmap r4, int r5, int r6, long r7) {
    }

    private static IOException u(IllegalArgumentException r3, int r4, int r5, String r6, BitmapFactory.Options r7) {
        return new IOException("Exception decoding bitmap, outWidth: " + r4 + ", outHeight: " + r5 + ", outMimeType: " + r6 + ", inBitmap: " + n(r7), r3);
    }

    private static void v(BitmapFactory.Options r1) {
        w(r1);
        Queue<BitmapFactory.Options> r0 = n;
        monitor-enter(r0);
        r0.offer(r1);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static void w(BitmapFactory.Options r5) {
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

    private static int x(double r2) {
        return (int) (r2 + 0.5d);
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    private static void y(BitmapFactory.Options r2, com.bumptech.glide.load.engine.bitmap_recycle.d r3, int r4, int r5) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        Bitmap.Config r0 = null;
    L9:
        if (r0 != null) goto L11;
        r0 = r2.inPreferredConfig;
    L11:
        r2.inBitmap = r3.e(r4, r5, r0);
        return;
    L5:
        if (r2.inPreferredConfig != Bitmap.Config.HARDWARE) goto L7;
        return;
    L7:
        r0 = r2.outConfig;
        goto L9
    }

    private boolean z(ImageHeaderParser.ImageType r1) {
        return true;
    }

    @RequiresApi
    public com.bumptech.glide.load.engine.t<Bitmap> d(ParcelFileDescriptor r8, int r9, int r10, com.bumptech.glide.load.f r11, com.bumptech.glide.load.engine.g.b r12) throws IOException {
        return e(new r.c(r8, this.d, this.c), r9, r10, r11, l, r12);
    }

    public com.bumptech.glide.load.engine.t<Bitmap> f(InputStream r8, int r9, int r10, com.bumptech.glide.load.f r11, b r12, com.bumptech.glide.load.engine.g.b r13) throws IOException {
        return e(new r.b(r8, this.d, this.c), r9, r10, r11, r12, r13);
    }

    public com.bumptech.glide.load.engine.t<Bitmap> g(ByteBuffer r8, int r9, int r10, com.bumptech.glide.load.f r11, com.bumptech.glide.load.engine.g.b r12) throws IOException {
        return e(new r.a(r8, this.d, this.c), r9, r10, r11, l, r12);
    }

    public boolean o(ParcelFileDescriptor r1) {
        return ParcelFileDescriptorRewinder.c();
    }

    public boolean p(InputStream r1) {
        return true;
    }

    public boolean q(ByteBuffer r1) {
        return true;
    }
}
