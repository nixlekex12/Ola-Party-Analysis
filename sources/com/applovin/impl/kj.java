package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class kj implements SensorEventListener, AppLovinBroadcastManager.Receiver {
    private final int a;
    private final float b;
    private final SensorManager c;
    private final Sensor d;
    private final Sensor f;
    private final com.applovin.impl.sdk.k g;
    private float[] h;
    private float i;

    public kj(com.applovin.impl.sdk.k r3) {
        this.g = r3;
        SensorManager r0 = (SensorManager) com.applovin.impl.sdk.k.k().getSystemService("sensor");
        this.c = r0;
        this.d = r0.getDefaultSensor(9);
        this.f = r0.getDefaultSensor(4);
        this.a = ((Integer) r3.a(oj.p4)).intValue();
        this.b = ((Float) r3.a(oj.o4)).floatValue();
    }

    private void a(Sensor r5) {
        this.c.registerListener(this, r5, (int) TimeUnit.MILLISECONDS.toMicros(this.a));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        this.g.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L11;
        this.g.L().a("SensorDataManager", "Unable to register sensor listener", th);
        return;
    }

    public float a() {
        float[] r0 = this.h;
        if (r0 != null) goto L7;
        return 0.0f;
    L7:
        return (float) Math.toDegrees(Math.acos(r0[2] / 9.81f));
    }

    public float b() {
        return this.i;
    }

    public void c() {
        if (Boolean.parseBoolean(this.g.g0().getExtraParameters().get("disable_sensor_data_collection")) == false) goto L5;
        return;
    L5:
        this.c.unregisterListener(this);
        if (((Boolean) this.g.h0().a(oj.l4)).booleanValue() == false) goto L9;
        a(this.d);
    L9:
        if (((Boolean) this.g.h0().a(oj.m4)).booleanValue() == false) goto L11;
        a(this.f);
    L11:
        AppLovinBroadcastManager.unregisterReceiver(this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_paused"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_resumed"));
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor r1, int r2) {
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent r1, Map r2) {
        String r3 = r1.getAction();
        if ("com.applovin.application_paused".equals(r3) == false) goto L6;
        this.c.unregisterListener(this);
        return;
    L6:
        if ("com.applovin.application_resumed".equals(r3) == false) goto L10;
        c();
        return;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent r5) {
        if (r5.sensor.getType() != 9) goto L6;
        this.h = r5.values;
        return;
    L6:
        if (r5.sensor.getType() != 4) goto L10;
        float r0 = this.i * this.b;
        this.i = r0;
        this.i = r0 + ((Math.abs(r5.values[0]) + Math.abs(r5.values[1])) + Math.abs(r5.values[2]));
        return;
    }
}
