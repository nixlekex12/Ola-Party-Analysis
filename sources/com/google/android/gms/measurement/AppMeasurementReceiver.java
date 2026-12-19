package com.google.android.gms.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.measurement.internal.zzfr;

/* JADX INFO: loaded from: classes3.dex */
public final class AppMeasurementReceiver extends WakefulBroadcastReceiver implements zzfr.zza {
    private zzfr zza;

    public AppMeasurementReceiver() {
    }

    @NonNull
    public BroadcastReceiver.PendingResult doGoAsync() {
        return goAsync();
    }

    @Override // com.google.android.gms.measurement.internal.zzfr.zza
    @MainThread
    public void doStartService(@NonNull Context r1, @NonNull Intent r2) {
        WakefulBroadcastReceiver.startWakefulService(r1, r2);
    }

    @Override // android.content.BroadcastReceiver
    @MainThread
    public void onReceive(@NonNull Context r2, @NonNull Intent r3) {
        if (this.zza != null) goto L5;
        this.zza = new zzfr(this);
    L5:
        this.zza.zza(r2, r3);
    }
}
