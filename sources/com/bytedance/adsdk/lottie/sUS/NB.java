package com.bytedance.adsdk.lottie.sUS;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.lottie.vG.icD.IP;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.inmobi.commons.core.configs.CrashConfig;

/* JADX INFO: loaded from: classes.dex */
public class NB {
    private static final PointF pvs = null;

    static {
        pvs = new PointF();
    }

    public static float icD(float r0, float r1, float r2) {
        return Math.max(r1, Math.min(r2, r0));
    }

    private static int icD(int r2, int r3) {
        int r0 = r2 / r3;
        if ((r2 ^ r3) < 0) goto L5;
        boolean r1 = true;
    L6:
        int r4 = r2 % r3;
        if (r1 == true) goto L11;
        if (r4 != 0) goto L10;
        return r0;
    L10:
        return r0 - 1;
    L11:
        return r0;
    L5:
        r1 = false;
        goto L6
    }

    public static float pvs(float r0, float r1, @FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT) float r2) {
        return r0 + (r2 * (r1 - r0));
    }

    static int pvs(float r0, float r1) {
        return pvs((int) r0, (int) r1);
    }

    private static int pvs(int r1, int r2) {
        return r1 - (r2 * icD(r1, r2));
    }

    public static int pvs(int r1, int r2, @FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT) float r3) {
        return (int) (r1 + (r3 * (r2 - r1)));
    }

    public static int pvs(int r0, int r1, int r2) {
        return Math.max(r1, Math.min(r2, r0));
    }

    public static PointF pvs(PointF r3, PointF r4) {
        return new PointF(r3.x + r4.x, r3.y + r4.y);
    }

    public static void pvs(IP r12, Path r13) {
        r13.reset();
        PointF r0 = r12.pvs();
        r13.moveTo(r0.x, r0.y);
        pvs.set(r0.x, r0.y);
        int r1 = 0;
    L4:
        if (r1 >= r12.vG().size()) goto L13;
        com.bytedance.adsdk.lottie.vG.pvs r2 = r12.vG().get(r1);
        PointF r3 = r2.pvs();
        PointF r4 = r2.icD();
        PointF r5 = r2.vG();
        PointF r6 = pvs;
        if (r3.equals(r6) == true) goto L8;
    L10:
        r13.cubicTo(r3.x, r3.y, r4.x, r4.y, r5.x, r5.y);
    L11:
        r6.set(r5.x, r5.y);
        r1 = r1 + 1;
        goto L4
    L8:
        if (r4.equals(r5) == false) goto L10;
        r13.lineTo(r5.x, r5.y);
        goto L11
    L13:
        if (r12.icD() == false) goto L19;
        r13.close();
        return;
    }

    public static boolean vG(float r0, float r1, float r2) {
        if (r0 >= r1) goto L5;
        return false;
    L5:
        if (r0 > r2) goto L10;
        return true;
    L10:
        return false;
    }
}
