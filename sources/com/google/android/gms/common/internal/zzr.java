package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
final class zzr implements Handler.Callback {
    final /* synthetic */ zzs zza;

    /* synthetic */ zzr(zzs r1, zzq r2) {
        this.zza = r1;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message r8) {
        int r0 = r8.what;
        if (r0 == 0) goto L24;
        if (r0 == 1) goto L7;
        return false;
    L7:
        HashMap r1 = zzs.zzh(this.zza);
        monitor-enter(r1);
        zzo r9 = (zzo) r8.obj;     // Catch: Throwable -> L21
        zzp r2 = (zzp) zzs.zzh(this.zza).get(r9);     // Catch: Throwable -> L21
        if (r2 != null) goto L12;
    L19:
        monitor-exit(r1);     // Catch: Throwable -> L21
        return true;
    L12:
        if (r2.zza() != 3) goto L19;
        Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback " + String.valueOf(r9), new Exception());     // Catch: Throwable -> L21
        ComponentName r3 = r2.zzb();     // Catch: Throwable -> L21
        if (r3 != null) goto L16;
        r3 = r9.zza();     // Catch: Throwable -> L21
    L16:
        if (r3 != null) goto L18;
        String r10 = r9.zzc();     // Catch: Throwable -> L21
        Preconditions.checkNotNull(r10);     // Catch: Throwable -> L21
        r3 = new ComponentName(r10, "unknown");     // Catch: Throwable -> L21
    L18:
        r2.onServiceDisconnected(r3);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L24:
        HashMap r4 = zzs.zzh(this.zza);
        monitor-enter(r4);
        zzo r11 = (zzo) r8.obj;     // Catch: Throwable -> L36
        zzp r5 = (zzp) zzs.zzh(this.zza).get(r11);     // Catch: Throwable -> L36
        if (r5 != null) goto L29;
    L34:
        monitor-exit(r4);     // Catch: Throwable -> L36
        return true;
    L29:
        if (r5.zzi() == false) goto L34;
        if (r5.zzj() == false) goto L33;
        r5.zzg("GmsClientSupervisor");     // Catch: Throwable -> L36
    L33:
        zzs.zzh(this.zza).remove(r11);     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        throw th;
    }
}
