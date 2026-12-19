package com.bytedance.adsdk.lottie.sUS;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.provider.Settings;
import com.bytedance.adsdk.lottie.pvs.pvs.rCZ;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes.dex */
public final class sUS {
    private static final ThreadLocal<float[]> Jd = null;
    private static final float NB = 0.0f;
    private static final ThreadLocal<Path> icD = null;
    private static final ThreadLocal<PathMeasure> pvs = null;
    private static final ThreadLocal<Path> vG = null;

    static {
        pvs = new AnonymousClass1();
        icD = new AnonymousClass2();
        vG = new AnonymousClass3();
        Jd = new AnonymousClass4();
        NB = (float) (Math.sqrt(2.0d) / 2.0d);
    }

    public static boolean icD(Matrix r6) {
        float[] r0 = Jd.get();
        r0[0] = 0.0f;
        r0[1] = 0.0f;
        r0[2] = 37394.73f;
        r0[3] = 39575.234f;
        r6.mapPoints(r0);
        if (r0[0] != r0[2]) goto L5;
    L8:
        return true;
    L5:
        if (r0[1] == r0[3]) goto L8;
        return false;
    }

    public static float pvs() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    public static float pvs(Context r2) {
        return Settings.Global.getFloat(r2.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    public static float pvs(Matrix r6) {
        float[] r0 = Jd.get();
        r0[0] = 0.0f;
        r0[1] = 0.0f;
        float r2 = NB;
        r0[2] = r2;
        r0[3] = r2;
        r6.mapPoints(r0);
        return (float) Math.hypot(r0[2] - r0[0], r0[3] - r0[1]);
    }

    public static int pvs(float r2, float r3, float r4, float r5) {
        if (r2 == 0.0f) goto L5;
        int r6 = (int) (r2 * 527.0f);
    L7:
        if (r3 == 0.0f) goto L10;
        r6 = (int) ((r6 * 31) * r3);
    L10:
        if (r4 == 0.0f) goto L13;
        r6 = (int) ((r6 * 31) * r4);
    L13:
        if (r5 != 0.0f) goto L15;
        return r6;
    L15:
        return (int) ((r6 * 31) * r5);
    L5:
        r6 = 17;
        goto L7
    }

    public static Bitmap pvs(Bitmap r1, int r2, int r3) {
        if (r1.getWidth() == r2) goto L5;
    L7:
        Bitmap r4 = Bitmap.createScaledBitmap(r1, r2, r3, true);
        r1.recycle();
        return r4;
    L5:
        if (r1.getHeight() != r3) goto L7;
        return r1;
    }

    public static Path pvs(PointF r8, PointF r9, PointF r10, PointF r11) {
        Path r7 = new Path();
        r7.moveTo(r8.x, r8.y);
        if (r10 == null) goto L10;
        if (r11 == null) goto L10;
        if (r10.length() == 0.0f) goto L8;
    L9:
        float r0 = r8.x;
        float r1 = r10.x + r0;
        float r2 = r8.y + r10.y;
        float r5 = r9.x;
        float r3 = r5 + r11.x;
        float r6 = r9.y;
        r7.cubicTo(r1, r2, r3, r6 + r11.y, r5, r6);
    L11:
        return r7;
    L8:
        if (r11.length() != 0.0f) goto L9;
    L10:
        r7.lineTo(r9.x, r9.y);
        goto L11
    }

    public static void pvs(Canvas r1, RectF r2, Paint r3) {
        pvs(r1, r2, r3, 31);
    }

    public static void pvs(Canvas r3, RectF r4, Paint r5, int r6) {
        com.bytedance.adsdk.lottie.NB.pvs("Utils#saveLayer");
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        r3.saveLayer(r4, r5, r6);
    L6:
        com.bytedance.adsdk.lottie.NB.icD("Utils#saveLayer");
        return;
    L5:
        r3.saveLayer(r4, r5);
        goto L6
    }

    public static void pvs(Path r11, float r12, float r13, float r14) {
        com.bytedance.adsdk.lottie.NB.pvs("applyTrimPathIfNeeded");
        PathMeasure r1 = pvs.get();
        Path r2 = icD.get();
        Path r3 = vG.get();
        r1.setPath(r11, false);
        float r4 = r1.getLength();
        if (r12 != 1.0f) goto L9;
        if (r13 != 0.0f) goto L9;
        com.bytedance.adsdk.lottie.NB.icD("applyTrimPathIfNeeded");
        return;
    L9:
        if (r4 >= 1.0f) goto L11;
    L39:
        com.bytedance.adsdk.lottie.NB.icD("applyTrimPathIfNeeded");
        return;
    L11:
        if (Math.abs((r13 - r12) - 1.0f) < 0.01d) goto L39;
        float r15 = r12 * r4;
        float r16 = r13 * r4;
        float r17 = r14 * r4;
        float r5 = Math.min(r15, r16) + r17;
        float r18 = Math.max(r15, r16) + r17;
        if (r5 < r4) goto L19;
        if (r18 < r4) goto L19;
        r5 = NB.pvs(r5, r4);
        r18 = NB.pvs(r18, r4);
    L19:
        if (r5 >= 0.0f) goto L22;
        r5 = NB.pvs(r5, r4);
    L22:
        if (r18 >= 0.0f) goto L25;
        r18 = NB.pvs(r18, r4);
    L25:
        if (r5 != r18) goto L29;
        r11.reset();
    L27:
        com.bytedance.adsdk.lottie.NB.icD("applyTrimPathIfNeeded");
        return;
    L29:
        if (r5 < r18) goto L31;
        r5 = r5 - r4;
    L31:
        r2.reset();
        r1.getSegment(r5, r18, r2, true);
        if (r18 <= r4) goto L36;
        r3.reset();
        r1.getSegment(0.0f, r18 % r4, r3, true);
    L34:
        r2.addPath(r3);
    L38:
        r11.set(r2);
        goto L27
    L36:
        if (r5 >= 0.0f) goto L38;
        r3.reset();
        r1.getSegment(r5 + r4, r4, r3, true);
        goto L34
    }

    public static void pvs(Path r3, rCZ r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.sUS() == true) goto L9;
        float r0 = ((com.bytedance.adsdk.lottie.pvs.icD.Jd) r4.vG()).Mxy();
        float r1 = ((com.bytedance.adsdk.lottie.pvs.icD.Jd) r4.Jd()).Mxy();
        pvs(r3, r0 / 100.0f, r1 / 100.0f, ((com.bytedance.adsdk.lottie.pvs.icD.Jd) r4.NB()).Mxy() / 360.0f);
        return;
    }

    public static void pvs(Closeable r0) {
        if (r0 != null) goto L9;
        return;
    L9:
        r0.close();     // Catch: RuntimeException -> L5 Exception -> L8
        return;
    L5:
        e = move-exception;
        throw e;
    }

    public static boolean pvs(int r2, int r3, int r4, int r5, int r6, int r7) {
        if (r2 >= r5) goto L6;
        return false;
    L6:
        if (r2 <= r5) goto L8;
        return true;
    L8:
        if (r3 >= r6) goto L10;
        return false;
    L10:
        if (r3 <= r6) goto L12;
        return true;
    L12:
        if (r4 < r7) goto L14;
        return true;
    L14:
        return false;
    }

    public static boolean pvs(Throwable r1) {
        if ((r1 instanceof SocketException) == false) goto L5;
        return true;
    L5:
        if ((r1 instanceof ClosedChannelException) == false) goto L7;
        return true;
    L7:
        if ((r1 instanceof InterruptedIOException) == false) goto L9;
        return true;
    L9:
        if ((r1 instanceof ProtocolException) == false) goto L11;
        return true;
    L11:
        if ((r1 instanceof SSLException) == false) goto L13;
        return true;
    L13:
        if ((r1 instanceof UnknownHostException) == false) goto L15;
        return true;
    L15:
        if ((r1 instanceof UnknownServiceException) == true) goto L26;
        return false;
    L26:
        return true;
    }
}
