package com.google.android.gms.internal.ads;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfvc implements SensorEventListener {

    @Nullable
    final zzfuw zza;

    protected zzfvc(String r1, String r2) {
        zzfvb.zza();
        zzfqz r3 = zzfqz.zza;
        zzfuy.zza();
        this.zza = zzfuy.zza;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor r1, int r2) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent r1) {
        zza(r1);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        throw th;
    }

    public abstract void zza(SensorEvent r1);
}
