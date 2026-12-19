package com.tencent.monet.e;

import android.hardware.SensorManager;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    public static void a(float[] r3, int r4, float[] r5) {
        float[] r0 = new float[16];
        if (r4 != 0) goto L5;
    L12:
        SensorManager.getRotationMatrixFromVector(r5, r3);
        return;
    L5:
        if (r4 == 1) goto L11;
        if (r4 == 2) goto L12;
        if (r4 != 3) goto L16;
        SensorManager.getRotationMatrixFromVector(r0, r3);
        SensorManager.remapCoordinateSystem(r0, 130, 1, r5);
        return;
    L16:
        return;
    L11:
        SensorManager.getRotationMatrixFromVector(r0, r3);
        SensorManager.remapCoordinateSystem(r0, 2, 129, r5);
    }
}
