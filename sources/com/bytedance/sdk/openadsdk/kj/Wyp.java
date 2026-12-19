package com.bytedance.sdk.openadsdk.kj;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.os.Vibrator;

/* JADX INFO: loaded from: classes2.dex */
public class Wyp {
    protected static final float[] Jd = null;
    protected static final float[] NB = null;
    protected static final float[] icD = null;
    public static pvs pvs;
    protected static final float[] vG = null;

    static {
        icD = new float[3];
        vG = new float[3];
        Jd = new float[9];
        NB = new float[3];
    }

    public static void Jd(Context r0, SensorEventListener r1, int r2) {
    }

    public static void icD(Context r0, SensorEventListener r1, int r2) {
    }

    public static void pvs(Context r1, long r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        ((Vibrator) r1.getSystemService("vibrator")).vibrate(r2);
    }

    public static void pvs(Context r0, SensorEventListener r1) {
    }

    public static void pvs(Context r0, SensorEventListener r1, int r2) {
    }

    public static void pvs(pvs r0) {
        pvs = r0;
    }

    public static void vG(Context r0, SensorEventListener r1, int r2) {
    }
}
