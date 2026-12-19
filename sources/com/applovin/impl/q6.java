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
public class q6 implements SensorEventListener, AppLovinBroadcastManager.Receiver {
    private final com.applovin.impl.sdk.k a;
    private final SensorManager b;
    private final Sensor c;
    private final a d;
    private float f;

    public interface a {
        void a();

        void b();
    }

    public q6(com.applovin.impl.sdk.k r2, a r3) {
        this.a = r2;
        SensorManager r4 = (SensorManager) com.applovin.impl.sdk.k.k().getSystemService("sensor");
        this.b = r4;
        this.c = r4.getDefaultSensor(1);
        this.d = r3;
    }

    public void a() {
        if (Boolean.parseBoolean(this.a.g0().getExtraParameters().get("disable_sensor_data_collection")) == false) goto L5;
        return;
    L5:
        this.b.unregisterListener(this);
        this.b.registerListener(this, this.c, (int) TimeUnit.MILLISECONDS.toMicros(50));
        AppLovinBroadcastManager.unregisterReceiver(this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_paused"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_resumed"));
    }

    public void b() {
        AppLovinBroadcastManager.unregisterReceiver(this);
        this.b.unregisterListener(this);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor r1, int r2) {
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent r1, Map r2) {
        String r3 = r1.getAction();
        if ("com.applovin.application_paused".equals(r3) == false) goto L6;
        this.b.unregisterListener(this);
        return;
    L6:
        if ("com.applovin.application_resumed".equals(r3) == false) goto L10;
        a();
        return;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent r4) {
        if (r4.sensor.getType() != 1) goto L15;
        float r5 = Math.max(Math.min(r4.values[2] / 9.81f, 1.0f), -1.0f);
        float r0 = this.f;
        float r2 = (r0 * 0.5f) + (r5 * 0.5f);
        this.f = r2;
        if (r0 >= 0.8f) goto L10;
        if (r2 <= 0.8f) goto L10;
        this.d.a();
        return;
    L10:
        if (r0 > (-0.8f)) goto L12;
        return;
    L12:
        if (r2 >= (-0.8f)) goto L18;
        this.d.b();
        return;
    L18:
        return;
    }
}
