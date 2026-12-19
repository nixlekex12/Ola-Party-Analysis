package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfme implements zzfmc {
    private final Context zza;
    private final zzfmu zzb;
    private long zzc;
    private long zzd;
    private boolean zze;
    private zzfmw zzf;
    private zzfmy zzg;
    private int zzh;
    private String zzi;
    private String zzj;
    private String zzk;
    private String zzl;
    private zzfnc zzm;
    private String zzn;
    private String zzo;
    private String zzp;
    private boolean zzq;
    private boolean zzr;

    zzfme(Context r3, zzfmu r4) {
        this.zzd = -1;
        this.zzf = zzfmw.zza;
        this.zzg = zzfmy.zza;
        this.zzi = "";
        this.zzj = "";
        this.zzk = "";
        this.zzl = "";
        this.zzm = zzfnc.zzb;
        this.zzn = "";
        this.zzo = "";
        this.zzp = "";
        this.zza = r3;
        this.zzb = r4;
    }

    static /* bridge */ /* synthetic */ zzfmu zzC(zzfme r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ zzfmw zzD(zzfme r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ zzfmy zzE(zzfme r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ zzfnc zzF(zzfme r0) {
        return r0.zzm;
    }

    static /* bridge */ /* synthetic */ String zzG(zzfme r0) {
        return r0.zzj;
    }

    static /* bridge */ /* synthetic */ String zzH(zzfme r0) {
        return r0.zzp;
    }

    static /* bridge */ /* synthetic */ String zzI(zzfme r0) {
        return r0.zzi;
    }

    static /* bridge */ /* synthetic */ String zzJ(zzfme r0) {
        return r0.zzk;
    }

    static /* bridge */ /* synthetic */ String zzK(zzfme r0) {
        return r0.zzl;
    }

    static /* bridge */ /* synthetic */ String zzL(zzfme r0) {
        return r0.zzo;
    }

    static /* bridge */ /* synthetic */ String zzM(zzfme r0) {
        return r0.zzn;
    }

    static /* bridge */ /* synthetic */ boolean zzN(zzfme r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ int zzo(zzfme r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ long zzp(zzfme r2) {
        return r2.zzc;
    }

    static /* bridge */ /* synthetic */ long zzq(zzfme r2) {
        return r2.zzd;
    }

    public final synchronized zzfme zzA() {
        monitor-enter(this);
        this.zzh = com.google.android.gms.ads.internal.zzu.zzq().zzm(this.zza);     // Catch: Throwable -> L16
        Resources r0 = this.zza.getResources();     // Catch: Throwable -> L16
        if (r0 != null) goto L6;
    L5:
        zzfmy r1 = zzfmy.zza;     // Catch: Throwable -> L16
    L13:
        this.zzg = r1;     // Catch: Throwable -> L16
        this.zzc = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime();     // Catch: Throwable -> L16
        this.zzr = true;     // Catch: Throwable -> L16
        monitor-exit(this);
        return this;
    L6:
        Configuration r2 = r0.getConfiguration();     // Catch: Throwable -> L16
        if (r2 == null) goto L5;
        if (r2.orientation != 2) goto L12;
        r1 = zzfmy.zzc;     // Catch: Throwable -> L16
        goto L13
    L12:
        r1 = zzfmy.zzb;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    public final synchronized zzfme zzB() {
        monitor-enter(this);
        this.zzd = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime();     // Catch: Throwable -> L6
        monitor-exit(this);
        return this;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzfmc
    public final /* bridge */ /* synthetic */ zzfmc zza(com.google.android.gms.ads.internal.client.zze r1) {
        zzr(r1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfmc
    public final /* bridge */ /* synthetic */ zzfmc zzb(zzfhe r1) {
        zzs(r1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfmc
    public final /* bridge */ /* synthetic */ zzfmc zzc(String r1) {
        zzt(r1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfmc
    public final /* bridge */ /* synthetic */ zzfmc zzd(zzfmw r1) {
        zzu(r1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfmc
    public final /* bridge */ /* synthetic */ zzfmc zze(String r1) {
        zzv(r1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfmc
    public final /* bridge */ /* synthetic */ zzfmc zzf(String r1) {
        zzw(r1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfmc
    public final /* bridge */ /* synthetic */ zzfmc zzg(zzfnc r1) {
        zzx(r1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfmc
    public final /* bridge */ /* synthetic */ zzfmc zzh(boolean r1) {
        zzy(r1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfmc
    public final /* bridge */ /* synthetic */ zzfmc zzi(Throwable r1) {
        zzz(r1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfmc
    public final /* bridge */ /* synthetic */ zzfmc zzj() {
        zzA();
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfmc
    public final /* bridge */ /* synthetic */ zzfmc zzk() {
        zzB();
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfmc
    public final synchronized boolean zzl() {
        monitor-enter(this);
        boolean r0 = this.zzr;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzfmc
    public final boolean zzm() {
        if (TextUtils.isEmpty(this.zzk) == true) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfmc
    @Nullable
    public final synchronized zzfmg zzn() {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        zzfmf r1 = null;
        if (this.zzq == false) goto L9;
        monitor-exit(this);
        return null;
    L9:
        this.zzq = true;     // Catch: Throwable -> L18
        if (this.zzr == true) goto L13;
        zzA();     // Catch: Throwable -> L18
    L13:
        if (this.zzd >= 0) goto L15;
        zzB();     // Catch: Throwable -> L18
    L15:
        zzfmg r0 = new zzfmg(this, r1);     // Catch: Throwable -> L18
        monitor-exit(this);
        return r0;
    }

    public final synchronized zzfme zzr(com.google.android.gms.ads.internal.client.zze r3) {
        monitor-enter(this);
        IBinder r4 = r3.zze;     // Catch: Throwable -> L14
        if (r4 == null) goto L12;
        zzcze r5 = (zzcze) r4;     // Catch: Throwable -> L14
        String r0 = r5.zzk();     // Catch: Throwable -> L14
        if (TextUtils.isEmpty(r0) == true) goto L9;
        this.zzi = r0;     // Catch: Throwable -> L14
    L9:
        String r6 = r5.zzi();     // Catch: Throwable -> L14
        if (TextUtils.isEmpty(r6) == true) goto L12;
        this.zzj = r6;     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
        return this;
    L14:
        th = move-exception;
        throw th;
    }

    public final synchronized zzfme zzs(zzfhe r3) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r3.zzb.zzb) == true) goto L6;
        this.zzi = r3.zzb.zzb;     // Catch: Throwable -> L14
    L6:
        Iterator r4 = r3.zza.iterator();     // Catch: Throwable -> L14
    L8:
        if (r4.hasNext() == false) goto L12;
        zzfgt r0 = (zzfgt) r4.next();     // Catch: Throwable -> L14
        if (TextUtils.isEmpty(r0.zzac) == true) goto L8;
        this.zzj = r0.zzac;     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
        return this;
    }

    public final synchronized zzfme zzt(String r3) {
        monitor-enter(this);
        zzbeg r0 = zzbep.zziP;     // Catch: Throwable -> L8
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L6;
        this.zzp = r3;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return this;
    L8:
        th = move-exception;
        throw th;
    }

    public final synchronized zzfme zzu(zzfmw r1) {
        monitor-enter(this);
        this.zzf = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return this;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized zzfme zzv(String r1) {
        monitor-enter(this);
        this.zzk = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return this;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized zzfme zzw(String r1) {
        monitor-enter(this);
        this.zzl = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return this;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized zzfme zzx(zzfnc r1) {
        monitor-enter(this);
        this.zzm = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return this;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized zzfme zzy(boolean r1) {
        monitor-enter(this);
        this.zze = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return this;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized zzfme zzz(Throwable r3) {
        monitor-enter(this);
        zzbeg r0 = zzbep.zziP;     // Catch: Throwable -> L8
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L6;
        this.zzo = zzbwj.zzf(r3);     // Catch: Throwable -> L8
        String r4 = zzbwj.zze(r3);     // Catch: Throwable -> L8
        this.zzn = (String) zzfyt.zzc(zzfxr.zzc('\n')).zzd(r4).iterator().next();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return this;
    L8:
        th = move-exception;
        throw th;
    }
}
