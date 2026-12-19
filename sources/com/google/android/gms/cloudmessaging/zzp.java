package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzp<T> {
    final int zza;
    final TaskCompletionSource<T> zzb;
    final int zzc;
    final Bundle zzd;

    zzp(int r2, int r3, Bundle r4) {
        this.zzb = new TaskCompletionSource();
        this.zza = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    public final String toString() {
        int r0 = this.zzc;
        int r1 = this.zza;
        StringBuilder r2 = new StringBuilder(55);
        r2.append("Request { what=");
        r2.append(r0);
        r2.append(" id=");
        r2.append(r1);
        r2.append(" oneWay=");
        r2.append(zzb());
        r2.append("}");
        return r2.toString();
    }

    abstract void zza(Bundle r1);

    abstract boolean zzb();

    final void zzc(zzq r4) {
        if (Log.isLoggable("MessengerIpcClient", 3) == false) goto L5;
        String r0 = String.valueOf(this);
        String r1 = String.valueOf(r4);
        int r2 = r0.length();
        int r3 = r2 + 14;
        new StringBuilder(r3 + r1.length());
    L5:
        this.zzb.setException(r4);
    }

    final void zzd(T r4) {
        if (Log.isLoggable("MessengerIpcClient", 3) == false) goto L5;
        String r0 = String.valueOf(this);
        String r1 = String.valueOf(r4);
        int r2 = r0.length();
        int r3 = r2 + 16;
        new StringBuilder(r3 + r1.length());
    L5:
        this.zzb.setResult(r4);
    }
}
