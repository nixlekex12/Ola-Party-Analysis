package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.StrictMode;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class zzp implements ServiceConnection, zzt {
    final /* synthetic */ zzs zza;
    private final Map zzb;
    private int zzc;
    private boolean zzd;

    @Nullable
    private IBinder zze;
    private final zzo zzf;
    private ComponentName zzg;

    public zzp(zzs r1, zzo r2) {
        this.zza = r1;
        this.zzf = r2;
        this.zzb = new HashMap();
        this.zzc = 2;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName r1) {
        onServiceDisconnected(r1);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r5, IBinder r6) {
        HashMap r0 = zzs.zzh(this.zza);
        monitor-enter(r0);
        zzs.zzf(this.zza).removeMessages(1, this.zzf);     // Catch: Throwable -> L11
        this.zze = r6;     // Catch: Throwable -> L11
        this.zzg = r5;     // Catch: Throwable -> L11
        Iterator r1 = this.zzb.values().iterator();     // Catch: Throwable -> L11
    L6:
        if (r1.hasNext() == false) goto L8;
        ((ServiceConnection) r1.next()).onServiceConnected(r5, r6);     // Catch: Throwable -> L11
        goto L6
    L8:
        this.zzc = 1;     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r5) {
        HashMap r0 = zzs.zzh(this.zza);
        monitor-enter(r0);
        zzs.zzf(this.zza).removeMessages(1, this.zzf);     // Catch: Throwable -> L11
        this.zze = null;     // Catch: Throwable -> L11
        this.zzg = r5;     // Catch: Throwable -> L11
        Iterator r1 = this.zzb.values().iterator();     // Catch: Throwable -> L11
    L6:
        if (r1.hasNext() == false) goto L8;
        ((ServiceConnection) r1.next()).onServiceDisconnected(r5);     // Catch: Throwable -> L11
        goto L6
    L8:
        this.zzc = 2;     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public final int zza() {
        return this.zzc;
    }

    public final ComponentName zzb() {
        return this.zzg;
    }

    @Nullable
    public final IBinder zzc() {
        return this.zze;
    }

    public final void zzd(ServiceConnection r1, ServiceConnection r2, String r3) {
        this.zzb.put(r1, r2);
    }

    public final void zze(String r10, @Nullable Executor r11) {
        this.zzc = 3;
        StrictMode.VmPolicy r0 = StrictMode.getVmPolicy();
        if (PlatformVersion.isAtLeastS() == false) goto L18;
        StrictMode.setVmPolicy(a.a(new StrictMode.VmPolicy.Builder(r0)).build());
    L18:
        zzs r1 = this.zza;     // Catch: Throwable -> L12
        boolean r12 = zzs.zzg(r1).zza(zzs.zze(r1), r10, this.zzf.zzb(zzs.zze(r1)), this, 4225, r11);     // Catch: Throwable -> L12
        this.zzd = r12;     // Catch: Throwable -> L12
        if (r12 == false) goto L8;
        Message r13 = zzs.zzf(this.zza).obtainMessage(1, this.zzf);     // Catch: Throwable -> L12
        zzs.zzf(this.zza).sendMessageDelayed(r13, zzs.zzd(this.zza));     // Catch: Throwable -> L12
    L10:
        StrictMode.setVmPolicy(r0);
        return;
    L8:
        this.zzc = 2;     // Catch: Throwable -> L12
        zzs r14 = this.zza;     // Catch: IllegalArgumentException -> L15 Throwable -> L12
        zzs.zzg(r14).unbindService(zzs.zze(r14), this);     // Catch: IllegalArgumentException -> L15 Throwable -> L12
    L12:
        th = move-exception;
        StrictMode.setVmPolicy(r0);
        throw th;
    }

    public final void zzf(ServiceConnection r1, String r2) {
        this.zzb.remove(r1);
    }

    public final void zzg(String r3) {
        zzo r4 = this.zzf;
        zzs.zzf(this.zza).removeMessages(1, r4);
        zzs r5 = this.zza;
        zzs.zzg(r5).unbindService(zzs.zze(r5), this);
        this.zzd = false;
        this.zzc = 2;
    }

    public final boolean zzh(ServiceConnection r2) {
        return this.zzb.containsKey(r2);
    }

    public final boolean zzi() {
        return this.zzb.isEmpty();
    }

    public final boolean zzj() {
        return this.zzd;
    }
}
