package com.tencent.monet.e.a;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class b implements SensorEventListener {
    private SensorManager a;
    private boolean b;
    private a c;
    private Handler d;
    private Context f;

    public b(@NonNull Context r2, Handler r3) {
        this.b = false;
        this.c = null;
        this.f = r2;
        this.d = r3;
    }

    public void a() {
        if (this.b == false) goto L20;
        com.tencent.monet.e.b.f("Monet[MonetRotationVectorSensor.java]", "sensor was started.");
        return;
    L20:
    L17:
        th = move-exception;
        com.tencent.monet.e.b.c("Monet[MonetRotationVectorSensor.java]", th.toString());
        return;
    L8:
        SensorManager r0 = (SensorManager) this.f.getSystemService("sensor");     // Catch: Throwable -> L17
        this.a = r0;     // Catch: Throwable -> L17
        Sensor r1 = r0.getDefaultSensor(11);     // Catch: Throwable -> L17
        if (r1 == null) goto L15;
        boolean r2 = this.a.registerListener(this, r1, 1, this.d);
        this.b = r2;
        if (r2 == false) goto L13;
        return;
    L13:
        com.tencent.monet.e.b.c("Monet[MonetRotationVectorSensor.java]", "listener registered fail.");
        throw new IllegalStateException("listener registered fail.");
    L15:
        com.tencent.monet.e.b.c("Monet[MonetRotationVectorSensor.java]", "sensor do not support TYPE_ROTATION_VECTOR");
        throw new IllegalStateException("sensor do not support TYPE_ROTATION_VECTOR.");
    }

    public void b(a r2) {
        this.c = r2;
        com.tencent.monet.e.b.f("Monet[MonetRotationVectorSensor.java]", "sensorDataListener was set.");
    }

    public void c() {
        if (this.b == true) goto L5;
        return;
    L5:
        this.a.unregisterListener(this);
        this.b = false;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor r2, int r3) {
        com.tencent.monet.e.b.f("Monet[MonetRotationVectorSensor.java]", "onAccuracyChanged, " + r3);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent r6) {
        if (r6.accuracy != 0) goto L5;
        return;
    L5:
        float[] r1 = r6.values;
        float[] r0 = {r1[0], r1[1], r1[2]};
        a r2 = this.c;
        if (r2 != null) goto L9;
        com.tencent.monet.e.b.c("Monet[MonetRotationVectorSensor.java]", "sensorDataListener was not set." + r6);
        return;
    L9:
        r2.a(1, r6.timestamp, r0);
    }
}
