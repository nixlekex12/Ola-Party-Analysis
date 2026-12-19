package com.applovin.impl;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;

/* JADX INFO: loaded from: classes.dex */
final class ug implements SensorEventListener {
    private final float[] a;
    private final float[] b;
    private final float[] c;
    private final float[] d;
    private final Display f;
    private final a[] g;
    private boolean h;

    public interface a {
        void a(float[] r1, float r2);
    }

    public ug(Display r3, a... r4) {
        this.a = new float[16];
        this.b = new float[16];
        this.c = new float[16];
        this.d = new float[3];
        this.f = r3;
        this.g = r4;
    }

    private float a(float[] r4) {
        SensorManager.remapCoordinateSystem(r4, 1, 131, this.b);
        SensorManager.getOrientation(this.b, this.d);
        return this.d[2];
    }

    private void a(float[] r5, float r6) {
        a[] r0 = this.g;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0[r2].a(r5, r6);
        r2 = r2 + 1;
        goto L3
    }

    private void a(float[] r5, int r6) {
        if (r6 == 0) goto L15;
        int r0 = 130;
        int r1 = 129;
        if (r6 == 1) goto L12;
        if (r6 != 2) goto L7;
        r0 = 129;
        r1 = 130;
    L13:
        float[] r7 = this.b;
        System.arraycopy(r5, 0, r7, 0, r7.length);
        SensorManager.remapCoordinateSystem(this.b, r0, r1, r5);
        return;
    L7:
        if (r6 != 3) goto L10;
        r1 = 1;
        goto L13
    L10:
        throw new IllegalStateException();
    L12:
        r0 = 2;
        goto L13
    }

    private void b(float[] r10) {
        if (this.h == true) goto L5;
        i9.a(this.c, r10);
        this.h = true;
    L5:
        float[] r0 = this.b;
        System.arraycopy(r10, 0, r0, 0, r0.length);
        Matrix.multiplyMM(r10, 0, this.b, 0, this.c, 0);
    }

    private static void c(float[] r6) {
        Matrix.rotateM(r6, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor r1, int r2) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent r2) {
        SensorManager.getRotationMatrixFromVector(this.a, r2.values);
        a(this.a, this.f.getRotation());
        float r3 = a(this.a);
        c(this.a);
        b(this.a);
        a(this.a, r3);
    }
}
