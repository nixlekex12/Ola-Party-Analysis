package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.admanager.AppEventListener;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdfa {
    private final Set zza;
    private final Set zzb;
    private final Set zzc;
    private final Set zzd;
    private final Set zze;
    private final Set zzf;
    private final Set zzg;
    private final Set zzh;
    private final Set zzi;
    private final Set zzj;
    private final Set zzk;
    private final Set zzl;
    private final Set zzm;
    private final Set zzn;
    private zzfeh zzo;

    public zzdfa() {
        this.zza = new HashSet();
        this.zzb = new HashSet();
        this.zzc = new HashSet();
        this.zzd = new HashSet();
        this.zze = new HashSet();
        this.zzf = new HashSet();
        this.zzg = new HashSet();
        this.zzh = new HashSet();
        this.zzi = new HashSet();
        this.zzj = new HashSet();
        this.zzk = new HashSet();
        this.zzl = new HashSet();
        this.zzm = new HashSet();
        this.zzn = new HashSet();
    }

    static /* bridge */ /* synthetic */ Set zzA(zzdfa r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ Set zzB(zzdfa r0) {
        return r0.zzk;
    }

    static /* bridge */ /* synthetic */ Set zzC(zzdfa r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ zzfeh zzo(zzdfa r0) {
        return r0.zzo;
    }

    static /* bridge */ /* synthetic */ Set zzp(zzdfa r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ Set zzq(zzdfa r0) {
        return r0.zzi;
    }

    static /* bridge */ /* synthetic */ Set zzr(zzdfa r0) {
        return r0.zzl;
    }

    static /* bridge */ /* synthetic */ Set zzs(zzdfa r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ Set zzt(zzdfa r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ Set zzu(zzdfa r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ Set zzv(zzdfa r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ Set zzw(zzdfa r0) {
        return r0.zzj;
    }

    static /* bridge */ /* synthetic */ Set zzx(zzdfa r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ Set zzy(zzdfa r0) {
        return r0.zzn;
    }

    static /* bridge */ /* synthetic */ Set zzz(zzdfa r0) {
        return r0.zzm;
    }

    public final zzdfa zza(com.google.android.gms.ads.internal.client.zza r2, Executor r3) {
        zzdha r0 = new zzdha(r2, r3);
        this.zzc.add(r0);
        return this;
    }

    public final zzdfa zzb(zzczo r2, Executor r3) {
        zzdha r0 = new zzdha(r2, r3);
        this.zzi.add(r0);
        return this;
    }

    public final zzdfa zzc(zzdab r2, Executor r3) {
        zzdha r0 = new zzdha(r2, r3);
        this.zzl.add(r0);
        return this;
    }

    public final zzdfa zzd(zzdaf r2, Executor r3) {
        zzdha r0 = new zzdha(r2, r3);
        this.zzf.add(r0);
        return this;
    }

    public final zzdfa zze(zzczl r2, Executor r3) {
        zzdha r0 = new zzdha(r2, r3);
        this.zze.add(r0);
        return this;
    }

    public final zzdfa zzf(zzdaz r2, Executor r3) {
        zzdha r0 = new zzdha(r2, r3);
        this.zzh.add(r0);
        return this;
    }

    public final zzdfa zzg(zzdbk r2, Executor r3) {
        zzdha r0 = new zzdha(r2, r3);
        this.zzg.add(r0);
        return this;
    }

    public final zzdfa zzh(com.google.android.gms.ads.internal.overlay.zzp r2, Executor r3) {
        zzdha r0 = new zzdha(r2, r3);
        this.zzn.add(r0);
        return this;
    }

    public final zzdfa zzi(zzdbw r2, Executor r3) {
        zzdha r0 = new zzdha(r2, r3);
        this.zzm.add(r0);
        return this;
    }

    public final zzdfa zzj(zzdcg r2, Executor r3) {
        zzdha r0 = new zzdha(r2, r3);
        this.zzb.add(r0);
        return this;
    }

    public final zzdfa zzk(AppEventListener r2, Executor r3) {
        zzdha r0 = new zzdha(r2, r3);
        this.zzk.add(r0);
        return this;
    }

    public final zzdfa zzl(zzdhi r2, Executor r3) {
        zzdha r0 = new zzdha(r2, r3);
        this.zzd.add(r0);
        return this;
    }

    public final zzdfa zzm(zzfeh r1) {
        this.zzo = r1;
        return this;
    }

    public final zzdfc zzn() {
        return new zzdfc(this, null);
    }
}
