package com.dw.android.itna;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* JADX INFO: loaded from: classes2.dex */
class a implements SensorEventListener {
    private static a s;
    private Context a;
    private SensorManager b;
    private Sensor c;
    private Sensor d;
    private Sensor f;
    private Sensor g;
    private long h;
    private long i;
    private float[] j;
    private float[] k;
    private float[] l;
    private float[] m;
    float n;
    float o;
    float p;
    float q;
    private Sensor r;

    a() {
        this.q = 1.0f;
    }

    private native void a(SensorEvent r1);

    public static native a b();

    public native void c();

    public native int d(SensorEvent r1);

    public native void e(Context r1);

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor r1, int r2) {
    }

    @Override // android.hardware.SensorEventListener
    public native void onSensorChanged(SensorEvent r1);
}
