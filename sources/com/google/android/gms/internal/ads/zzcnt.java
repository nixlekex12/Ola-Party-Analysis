package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcnt extends com.google.android.gms.ads.internal.client.zzcn {
    private final Context zza;
    private final VersionInfoParcel zzb;
    private final zzdst zzc;
    private final zzehn zzd;
    private final zzeny zze;
    private final zzdxf zzf;
    private final zzcau zzg;
    private final zzdsy zzh;
    private final zzdya zzi;
    private final zzbhd zzj;
    private final zzfmq zzk;
    private final zzfik zzl;
    private final zzcxd zzm;
    private final zzdvc zzn;
    private boolean zzo;
    private final Long zzp;

    @VisibleForTesting
    zzcnt(Context r1, VersionInfoParcel r2, zzdst r3, zzehn r4, zzeny r5, zzdxf r6, zzcau r7, zzdsy r8, zzdya r9, zzbhd r10, zzfmq r11, zzfik r12, zzcxd r13, zzdvc r14) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        this.zzj = r10;
        this.zzk = r11;
        this.zzl = r12;
        this.zzm = r13;
        this.zzn = r14;
        this.zzp = Long.valueOf(com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime());
    }

    @VisibleForTesting
    final void zzb() {
        if (com.google.android.gms.ads.internal.zzu.zzo().zzi().zzR() == false) goto L8;
        String r0 = com.google.android.gms.ads.internal.zzu.zzo().zzi().zzl();
        Context r1 = this.zza;
        VersionInfoParcel r2 = this.zzb;
        if (com.google.android.gms.ads.internal.zzu.zzs().zzj(r1, r0, r2.afmaVersion) == true) goto L9;
        com.google.android.gms.ads.internal.zzu.zzo().zzi().zzC(false);
        com.google.android.gms.ads.internal.zzu.zzo().zzi().zzB("");
        return;
    L9:
        return;
    }

    @VisibleForTesting
    final void zzc(Runnable r7) {
        Preconditions.checkMainThread("Adapters must be initialized on the main thread.");
        Map r0 = com.google.android.gms.ads.internal.zzu.zzo().zzi().zzh().zze();
        if (r0.isEmpty() == true) goto L63;
        if (r7 == null) goto L12;
        r7.run();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Could not initialize rewarded ads.", th);
        return;
    L12:
        if (this.zzc.zzd() == false) goto L41;
        HashMap r8 = new HashMap();
        Iterator r1 = r0.values().iterator();
    L15:
        if (r1.hasNext() == false) goto L27;
        Iterator r2 = ((zzbqz) r1.next()).zza.iterator();
    L18:
        if (r2.hasNext() == false) goto L15;
        zzbqy r3 = (zzbqy) r2.next();
        String r4 = r3.zzk;
        Iterator r5 = r3.zzc.iterator();
    L21:
        if (r5.hasNext() == false) goto L18;
        String r6 = (String) r5.next();
        if (r8.containsKey(r6) == true) goto L25;
        r8.put(r6, new ArrayList());
    L25:
        if (r4 == null) goto L21;
        ((List) r8.get(r6)).add(r4);
        goto L21
    L27:
        JSONObject r9 = new JSONObject();
        Iterator r10 = r8.entrySet().iterator();
    L29:
        if (r10.hasNext() == false) goto L64;
        Map.Entry r11 = (Map.Entry) r10.next();
        String r12 = (String) r11.getKey();
        zzeho r13 = this.zzd.zza(r12, r9);     // Catch: zzfhv -> L39
        if (r13 == null) goto L29;
        zzfim r14 = (zzfim) r13.zzb;     // Catch: zzfhv -> L39
        if (r14.zzC() == true) goto L29;
        if (r14.zzB() == false) goto L29;
        r14.zzj(this.zza, (zzeji) r13.zzc, (List) r11.getValue());     // Catch: zzfhv -> L39
        com.google.android.gms.ads.internal.util.client.zzm.zze("Initialized rewarded video mediation adapter " + r12);     // Catch: zzfhv -> L39
    L39:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed to initialize rewarded video mediation adapter \"" + r12 + "\"", e);
        goto L29
    L64:
        return;
    L41:
        return;
    }

    final /* synthetic */ void zzd() {
        zzfit.zzb(this.zza, true);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final synchronized float zze() {
        monitor-enter(this);
        float r0 = com.google.android.gms.ads.internal.zzu.zzr().zza();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final String zzf() {
        return this.zzb.afmaVersion;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final List zzg() throws RemoteException {
        return this.zzf.zzg();
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzh(String r2) {
        this.zze.zzg(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzi() {
        this.zzf.zzl();
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzj(boolean r2) throws RemoteException {
        zzfvh.zzi(this.zza).zzn(r2);     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new RemoteException(e.getMessage());
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final synchronized void zzk() {
        monitor-enter(this);
    L24:
        th = move-exception;
        throw th;
    L4:
        if (this.zzo == false) goto L8;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Mobile ads is initialized already.");     // Catch: Throwable -> L24
        monitor-exit(this);
        return;
    L8:
        zzbep.zza(this.zza);     // Catch: Throwable -> L24
        Context r0 = this.zza;     // Catch: Throwable -> L24
        VersionInfoParcel r1 = this.zzb;     // Catch: Throwable -> L24
        com.google.android.gms.ads.internal.zzu.zzo().zzu(r0, r1);     // Catch: Throwable -> L24
        this.zzm.zzd();     // Catch: Throwable -> L24
        Context r2 = this.zza;     // Catch: Throwable -> L24
        com.google.android.gms.ads.internal.zzu.zzc().zzi(r2);     // Catch: Throwable -> L24
        this.zzo = true;     // Catch: Throwable -> L24
        this.zzf.zzr();     // Catch: Throwable -> L24
        this.zze.zze();     // Catch: Throwable -> L24
        zzbeg r3 = zzbep.zzdY;     // Catch: Throwable -> L24
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L11;
        this.zzh.zzc();     // Catch: Throwable -> L24
    L11:
        this.zzi.zzg();     // Catch: Throwable -> L24
        zzbeg r4 = zzbep.zzjj;     // Catch: Throwable -> L24
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L14;
        zzcci.zza.execute(new zzcno(this));     // Catch: Throwable -> L24
    L14:
        zzbeg r5 = zzbep.zzkT;     // Catch: Throwable -> L24
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == false) goto L17;
        zzcci.zza.execute(new zzcnq(this));     // Catch: Throwable -> L24
    L17:
        zzbeg r6 = zzbep.zzcO;     // Catch: Throwable -> L24
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue() == false) goto L22;
        zzcci.zza.execute(new zzcnp(this));     // Catch: Throwable -> L24
        monitor-exit(this);
        return;
    L22:
        monitor-exit(this);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzl(@Nullable String r12, IObjectWrapper r13) {
        zzbep.zza(this.zza);
        zzbeg r0 = zzbep.zzec;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L24;
    L8:
        String r1 = "";
    L9:
        boolean r2 = true;
        if (true != TextUtils.isEmpty(r1)) goto L12;
        String r6 = r12;
    L14:
        if (TextUtils.isEmpty(r6) == true) goto L27;
        zzbeg r14 = zzbep.zzdW;
        boolean r15 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r14)).booleanValue();
        zzbeg r3 = zzbep.zzaR;
        boolean r16 = r15 | ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L19;
        final Runnable r17 = (Runnable) ObjectWrapper.unwrap(r13);
        Runnable r18 = new zzcnr(this, r17);
    L20:
        Runnable r7 = r18;
        if (r2 == false) goto L26;
        Context r4 = this.zza;
        VersionInfoParcel r5 = this.zzb;
        zzfmq r8 = this.zzk;
        zzdvc r9 = this.zzn;
        Long r10 = this.zzp;
        com.google.android.gms.ads.internal.zzu.zza().zza(r4, r5, r6, r7, r8, r9, r10);
        return;
    L26:
        return;
    L19:
        r18 = null;
        r2 = r16;
        goto L20
    L27:
        return;
    L12:
        r6 = r1;
        goto L14
    L24:
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: RemoteException -> L6
        r1 = com.google.android.gms.ads.internal.util.zzt.zzp(this.zza);     // Catch: RemoteException -> L6
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "NonagonMobileAdsSettingManager_AppId");
        goto L8
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzm(com.google.android.gms.ads.internal.client.zzda r3) throws RemoteException {
        zzdxz r0 = zzdxz.zzb;
        this.zzi.zzh(r3, r0);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzn(IObjectWrapper r2, String r3) {
        if (r2 != null) goto L5;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Wrapped context is null. Failed to open debug menu.");
        return;
    L5:
        Context r4 = (Context) ObjectWrapper.unwrap(r2);
        if (r4 != null) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Context is null. Failed to open debug menu.");
        return;
    L9:
        com.google.android.gms.ads.internal.util.zzau r0 = new com.google.android.gms.ads.internal.util.zzau(r4);
        r0.zzn(r3);
        r0.zzo(this.zzb.afmaVersion);
        r0.zzr();
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzo(zzbrf r2) throws RemoteException {
        this.zzl.zzf(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final synchronized void zzp(boolean r2) {
        monitor-enter(this);
        com.google.android.gms.ads.internal.zzu.zzr().zzc(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final synchronized void zzq(float r2) {
        monitor-enter(this);
        com.google.android.gms.ads.internal.zzu.zzr().zzd(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final synchronized void zzr(String r10) {
        monitor-enter(this);
        zzbep.zza(this.zza);     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(r10) == true) goto L10;
        zzbeg r0 = zzbep.zzdW;     // Catch: Throwable -> L12
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L10;
        Context r2 = this.zza;     // Catch: Throwable -> L12
        VersionInfoParcel r3 = this.zzb;     // Catch: Throwable -> L12
        zzfmq r6 = this.zzk;     // Catch: Throwable -> L12
        com.google.android.gms.ads.internal.zzu.zza().zza(r2, r3, r10, null, r6, null, null);     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L10:
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzs(zzbnu r2) throws RemoteException {
        this.zzf.zzs(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzt(String r3) {
        zzbeg r0 = zzbep.zzju;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L6;
        com.google.android.gms.ads.internal.zzu.zzo().zzz(r3);
        return;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzu(com.google.android.gms.ads.internal.client.zzff r3) throws RemoteException {
        this.zzg.zzn(this.zza, r3);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final synchronized boolean zzv() {
        monitor-enter(this);
        boolean r0 = com.google.android.gms.ads.internal.zzu.zzr().zze();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ void zzw() {
        zzbwo r0 = new zzbwo();
        this.zzj.zza(r0);
    }
}
