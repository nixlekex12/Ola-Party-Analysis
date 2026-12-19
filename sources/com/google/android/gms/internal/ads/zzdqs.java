package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdqs {
    private final zzdqf zza;
    private final com.google.android.gms.ads.internal.zza zzb;
    private final zzchq zzc;
    private final Context zzd;
    private final zzdvc zze;
    private final Executor zzf;
    private final zzaxd zzg;
    private final VersionInfoParcel zzh;
    private final zzbmf zzi;
    private final zzefz zzj;
    private final zzfoe zzk;
    private final zzegk zzl;
    private final zzfhs zzm;
    private com.google.common.util.concurrent.m zzn;

    zzdqs(zzdqp r2) {
        this.zzd = zzdqp.zza(r2);
        this.zzf = zzdqp.zzk(r2);
        this.zzg = zzdqp.zzb(r2);
        this.zzh = zzdqp.zzd(r2);
        this.zzb = zzdqp.zzc(r2);
        this.zza = new zzdqf();
        this.zzc = zzdqp.zze(r2);
        this.zzi = new zzbmf();
        this.zzj = zzdqp.zzg(r2);
        this.zzk = zzdqp.zzj(r2);
        this.zze = zzdqp.zzf(r2);
        this.zzl = zzdqp.zzh(r2);
        this.zzm = zzdqp.zzi(r2);
    }

    static /* bridge */ /* synthetic */ zzdqf zzb(zzdqs r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ zzdvc zzc(zzdqs r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ zzefz zzd(zzdqs r0) {
        return r0.zzj;
    }

    static /* bridge */ /* synthetic */ zzfoe zze(zzdqs r0) {
        return r0.zzk;
    }

    final /* synthetic */ zzchd zza(zzchd r25) {
        r25.zzag("/result", this.zzi);
        zzciv r4 = r25.zzN();
        com.google.android.gms.ads.internal.zzb r2 = new com.google.android.gms.ads.internal.zzb(this.zzd, null, null);
        zzefz r15 = this.zzj;
        zzfoe r3 = this.zzk;
        zzdvc r5 = this.zze;
        zzdqf r6 = this.zza;
        r4.zzR(null, r6, r6, r6, r6, false, null, r2, null, null, r15, r3, r5, null, null, null, null, null, null);
        return r25;
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzf(String r2, JSONObject r3, zzchd r4) throws Exception {
        return this.zzi.zzb(r4, r2, r3);
    }

    public final synchronized com.google.common.util.concurrent.m zzg(final String r3, final JSONObject r4) {
        monitor-enter(this);
        com.google.common.util.concurrent.m r0 = this.zzn;     // Catch: Throwable -> L11
        if (r0 != null) goto L8;
        com.google.common.util.concurrent.m r5 = zzgft.zzh(null);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r5;
    L8:
        com.google.common.util.concurrent.m r6 = zzgft.zzn(r0, new zzdqg(this, r3, r4), this.zzf);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r6;
    L11:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzh(zzfgt r3, zzfgw r4, zzcqd r5) {
        monitor-enter(this);
        com.google.common.util.concurrent.m r0 = this.zzn;     // Catch: Throwable -> L10
        if (r0 != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        zzgft.zzr(r0, new zzdqm(this, r3, r4, r5), this.zzf);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzi() {
        monitor-enter(this);
        com.google.common.util.concurrent.m r0 = this.zzn;     // Catch: Throwable -> L10
        if (r0 != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        zzgft.zzr(r0, new zzdqi(this), this.zzf);     // Catch: Throwable -> L10
        this.zzn = null;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzj(String r3, Map r4) {
        monitor-enter(this);
        com.google.common.util.concurrent.m r5 = this.zzn;     // Catch: Throwable -> L10
        if (r5 != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        zzgft.zzr(r5, new zzdql(this, "sendMessageToNativeJs", r4), this.zzf);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzk() {
        monitor-enter(this);
        zzbeg r0 = zzbep.zzdL;     // Catch: Throwable -> L6
        final String r8 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0);     // Catch: Throwable -> L6
        final Context r2 = this.zzd;     // Catch: Throwable -> L6
        final zzaxd r3 = this.zzg;     // Catch: Throwable -> L6
        final VersionInfoParcel r4 = this.zzh;     // Catch: Throwable -> L6
        final com.google.android.gms.ads.internal.zza r5 = this.zzb;     // Catch: Throwable -> L6
        final zzegk r6 = this.zzl;     // Catch: Throwable -> L6
        final zzfhs r7 = this.zzm;     // Catch: Throwable -> L6
        com.google.common.util.concurrent.m r1 = zzgft.zzm(zzgft.zzk(new zzcho(r2, r3, r4, r5, r6, r7, r8), zzcci.zze), new zzdqh(this), this.zzf);     // Catch: Throwable -> L6
        this.zzn = r1;     // Catch: Throwable -> L6
        zzccl.zza(r1, "NativeJavascriptExecutor.initializeEngine");     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzl(String r3, zzblp r4) {
        monitor-enter(this);
        com.google.common.util.concurrent.m r0 = this.zzn;     // Catch: Throwable -> L10
        if (r0 != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        zzgft.zzr(r0, new zzdqj(this, r3, r4), this.zzf);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final void zzm(WeakReference r8, String r9, zzblp r10) {
        zzl(r9, new zzdqr(this, r8, r9, r10, null));
    }

    public final synchronized void zzn(String r3, zzblp r4) {
        monitor-enter(this);
        com.google.common.util.concurrent.m r0 = this.zzn;     // Catch: Throwable -> L10
        if (r0 != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        zzgft.zzr(r0, new zzdqk(this, r3, r4), this.zzf);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
