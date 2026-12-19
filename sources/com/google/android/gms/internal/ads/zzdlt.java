package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdlt {
    private int zza;
    private com.google.android.gms.ads.internal.client.zzdq zzb;
    private zzbho zzc;
    private View zzd;
    private List zze;
    private List zzf;
    private com.google.android.gms.ads.internal.client.zzel zzg;
    private Bundle zzh;
    private zzchd zzi;
    private zzchd zzj;

    @Nullable
    private zzchd zzk;

    @Nullable
    private zzehg zzl;

    @Nullable
    private com.google.common.util.concurrent.m zzm;

    @Nullable
    private zzccn zzn;
    private View zzo;
    private View zzp;
    private IObjectWrapper zzq;
    private double zzr;
    private zzbhv zzs;
    private zzbhv zzt;
    private String zzu;
    private final androidx.collection.h zzv;
    private final androidx.collection.h zzw;
    private float zzx;

    @Nullable
    private String zzy;

    public zzdlt() {
        this.zzv = new androidx.collection.h();
        this.zzw = new androidx.collection.h();
        this.zzf = Collections.emptyList();
    }

    @Nullable
    public static zzdlt zzag(zzbrq r16) {
        zzdls r0 = zzak(r16.zzg(), null);     // Catch: RemoteException -> L5
        zzbho r2 = r16.zzh();     // Catch: RemoteException -> L5
        View r3 = (View) zzam(r16.zzj());     // Catch: RemoteException -> L5
        String r4 = r16.zzo();     // Catch: RemoteException -> L5
        List r5 = r16.zzr();     // Catch: RemoteException -> L5
        String r6 = r16.zzm();     // Catch: RemoteException -> L5
        Bundle r7 = r16.zzf();     // Catch: RemoteException -> L5
        String r8 = r16.zzn();     // Catch: RemoteException -> L5
        View r9 = (View) zzam(r16.zzk());     // Catch: RemoteException -> L5
        IObjectWrapper r10 = r16.zzl();     // Catch: RemoteException -> L5
        String r11 = r16.zzq();     // Catch: RemoteException -> L5
        String r12 = r16.zzp();     // Catch: RemoteException -> L5
        double r13 = r16.zze();     // Catch: RemoteException -> L5
        zzbhv r15 = r16.zzi();     // Catch: RemoteException -> L5
        zzdlt r1 = new zzdlt();     // Catch: RemoteException -> L5
        r1.zza = 2;     // Catch: RemoteException -> L5
        r1.zzb = r0;     // Catch: RemoteException -> L5
        r1.zzc = r2;     // Catch: RemoteException -> L5
        r1.zzd = r3;     // Catch: RemoteException -> L5
        r1.zzZ("headline", r4);     // Catch: RemoteException -> L5
        r1.zze = r5;     // Catch: RemoteException -> L5
        r1.zzZ("body", r6);     // Catch: RemoteException -> L5
        r1.zzh = r7;     // Catch: RemoteException -> L5
        r1.zzZ("call_to_action", r8);     // Catch: RemoteException -> L5
        r1.zzo = r9;     // Catch: RemoteException -> L5
        r1.zzq = r10;     // Catch: RemoteException -> L5
        r1.zzZ("store", r11);     // Catch: RemoteException -> L5
        r1.zzZ("price", r12);     // Catch: RemoteException -> L5
        r1.zzr = r13;     // Catch: RemoteException -> L5
        r1.zzs = r15;     // Catch: RemoteException -> L5
        return r1;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed to get native ad from app install ad mapper", e);
        return null;
    }

    @Nullable
    public static zzdlt zzah(zzbrr r14) {
        zzdls r1 = zzak(r14.zzf(), null);     // Catch: RemoteException -> L5
        zzbho r2 = r14.zzg();     // Catch: RemoteException -> L5
        View r3 = (View) zzam(r14.zzi());     // Catch: RemoteException -> L5
        String r4 = r14.zzo();     // Catch: RemoteException -> L5
        List r5 = r14.zzp();     // Catch: RemoteException -> L5
        String r6 = r14.zzm();     // Catch: RemoteException -> L5
        Bundle r7 = r14.zze();     // Catch: RemoteException -> L5
        String r8 = r14.zzn();     // Catch: RemoteException -> L5
        View r9 = (View) zzam(r14.zzj());     // Catch: RemoteException -> L5
        IObjectWrapper r10 = r14.zzk();     // Catch: RemoteException -> L5
        String r11 = r14.zzl();     // Catch: RemoteException -> L5
        zzbhv r15 = r14.zzh();     // Catch: RemoteException -> L5
        zzdlt r12 = new zzdlt();     // Catch: RemoteException -> L5
        r12.zza = 1;     // Catch: RemoteException -> L5
        r12.zzb = r1;     // Catch: RemoteException -> L5
        r12.zzc = r2;     // Catch: RemoteException -> L5
        r12.zzd = r3;     // Catch: RemoteException -> L5
        r12.zzZ("headline", r4);     // Catch: RemoteException -> L5
        r12.zze = r5;     // Catch: RemoteException -> L5
        r12.zzZ("body", r6);     // Catch: RemoteException -> L5
        r12.zzh = r7;     // Catch: RemoteException -> L5
        r12.zzZ("call_to_action", r8);     // Catch: RemoteException -> L5
        r12.zzo = r9;     // Catch: RemoteException -> L5
        r12.zzq = r10;     // Catch: RemoteException -> L5
        r12.zzZ("advertiser", r11);     // Catch: RemoteException -> L5
        r12.zzt = r15;     // Catch: RemoteException -> L5
        return r12;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed to get native ad from content ad mapper", e);
        return null;
    }

    @Nullable
    public static zzdlt zzai(zzbrq r19) {
        return zzal(zzak(r19.zzg(), null), r19.zzh(), (View) zzam(r19.zzj()), r19.zzo(), r19.zzr(), r19.zzm(), r19.zzf(), r19.zzn(), (View) zzam(r19.zzk()), r19.zzl(), r19.zzq(), r19.zzp(), r19.zze(), r19.zzi(), null, 0.0f);
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed to get native ad assets from app install ad mapper", e);
        return null;
    }

    @Nullable
    public static zzdlt zzaj(zzbrr r19) {
        return zzal(zzak(r19.zzf(), null), r19.zzg(), (View) zzam(r19.zzi()), r19.zzo(), r19.zzp(), r19.zzm(), r19.zze(), r19.zzn(), (View) zzam(r19.zzj()), r19.zzk(), null, null, -1.0d, r19.zzh(), r19.zzl(), 0.0f);
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed to get native ad assets from content ad mapper", e);
        return null;
    }

    @Nullable
    private static zzdls zzak(com.google.android.gms.ads.internal.client.zzdq r1, @Nullable zzbru r2) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return new zzdls(r1, r2);
    }

    private static zzdlt zzal(com.google.android.gms.ads.internal.client.zzdq r3, zzbho r4, View r5, String r6, List r7, String r8, Bundle r9, String r10, View r11, IObjectWrapper r12, String r13, String r14, double r15, zzbhv r17, String r18, float r19) {
        zzdlt r0 = new zzdlt();
        r0.zza = 6;
        r0.zzb = r3;
        r0.zzc = r4;
        r0.zzd = r5;
        r0.zzZ("headline", r6);
        r0.zze = r7;
        r0.zzZ("body", r8);
        r0.zzh = r9;
        r0.zzZ("call_to_action", r10);
        r0.zzo = r11;
        r0.zzq = r12;
        r0.zzZ("store", r13);
        r0.zzZ("price", r14);
        r0.zzr = r15;
        r0.zzs = r17;
        r0.zzZ("advertiser", r18);
        r0.zzR(r19);
        return r0;
    }

    private static Object zzam(@Nullable IObjectWrapper r0) {
        if (r0 != null) goto L6;
        return null;
    L6:
        return ObjectWrapper.unwrap(r0);
    }

    @Nullable
    public static zzdlt zzt(zzbru r18) {
        return zzal(zzak(r18.zzj(), r18), r18.zzk(), (View) zzam(r18.zzm()), r18.zzs(), r18.zzv(), r18.zzq(), r18.zzi(), r18.zzr(), (View) zzam(r18.zzn()), r18.zzo(), r18.zzu(), r18.zzt(), r18.zze(), r18.zzl(), r18.zzp(), r18.zzf());
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed to get native ad assets from unified ad mapper", e);
        return null;
    }

    public final synchronized String zzA() {
        monitor-enter(this);
        String r0 = this.zzu;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized String zzB() {
        monitor-enter(this);
        String r0 = zzF("headline");     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final synchronized String zzC() {
        monitor-enter(this);
        String r0 = this.zzy;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized String zzD() {
        monitor-enter(this);
        String r0 = zzF("price");     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized String zzE() {
        monitor-enter(this);
        String r0 = zzF("store");     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized String zzF(String r2) {
        monitor-enter(this);
        String r3 = (String) this.zzw.get(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized List zzG() {
        monitor-enter(this);
        List r0 = this.zze;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized List zzH() {
        monitor-enter(this);
        List r0 = this.zzf;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzI() {
        monitor-enter(this);
        zzchd r0 = this.zzi;     // Catch: Throwable -> L21
        if (r0 == null) goto L6;
        r0.destroy();     // Catch: Throwable -> L21
        this.zzi = null;     // Catch: Throwable -> L21
    L6:
        zzchd r1 = this.zzj;     // Catch: Throwable -> L21
        if (r1 == null) goto L9;
        r1.destroy();     // Catch: Throwable -> L21
        this.zzj = null;     // Catch: Throwable -> L21
    L9:
        zzchd r2 = this.zzk;     // Catch: Throwable -> L21
        if (r2 == null) goto L12;
        r2.destroy();     // Catch: Throwable -> L21
        this.zzk = null;     // Catch: Throwable -> L21
    L12:
        com.google.common.util.concurrent.m r3 = this.zzm;     // Catch: Throwable -> L21
        if (r3 == null) goto L15;
        r3.cancel(false);     // Catch: Throwable -> L21
        this.zzm = null;     // Catch: Throwable -> L21
    L15:
        zzccn r4 = this.zzn;     // Catch: Throwable -> L21
        if (r4 == null) goto L18;
        r4.cancel(false);     // Catch: Throwable -> L21
        this.zzn = null;     // Catch: Throwable -> L21
    L18:
        this.zzl = null;     // Catch: Throwable -> L21
        this.zzv.clear();     // Catch: Throwable -> L21
        this.zzw.clear();     // Catch: Throwable -> L21
        this.zzb = null;     // Catch: Throwable -> L21
        this.zzc = null;     // Catch: Throwable -> L21
        this.zzd = null;     // Catch: Throwable -> L21
        this.zze = null;     // Catch: Throwable -> L21
        this.zzh = null;     // Catch: Throwable -> L21
        this.zzo = null;     // Catch: Throwable -> L21
        this.zzp = null;     // Catch: Throwable -> L21
        this.zzq = null;     // Catch: Throwable -> L21
        this.zzs = null;     // Catch: Throwable -> L21
        this.zzt = null;     // Catch: Throwable -> L21
        this.zzu = null;     // Catch: Throwable -> L21
        monitor-exit(this);
        return;
    L21:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzJ(zzbho r1) {
        monitor-enter(this);
        this.zzc = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzK(String r1) {
        monitor-enter(this);
        this.zzu = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzL(@Nullable com.google.android.gms.ads.internal.client.zzel r1) {
        monitor-enter(this);
        this.zzg = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzM(zzbhv r1) {
        monitor-enter(this);
        this.zzs = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzN(String r2, zzbhi r3) {
        monitor-enter(this);
        if (r3 != null) goto L7;
        this.zzv.remove(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L7:
        this.zzv.put(r2, r3);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzO(zzchd r1) {
        monitor-enter(this);
        this.zzj = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzP(List r1) {
        monitor-enter(this);
        this.zze = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzQ(zzbhv r1) {
        monitor-enter(this);
        this.zzt = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzR(float r1) {
        monitor-enter(this);
        this.zzx = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzS(List r1) {
        monitor-enter(this);
        this.zzf = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzT(zzchd r1) {
        monitor-enter(this);
        this.zzk = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzU(com.google.common.util.concurrent.m r1) {
        monitor-enter(this);
        this.zzm = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzV(@Nullable String r1) {
        monitor-enter(this);
        this.zzy = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzW(zzehg r1) {
        monitor-enter(this);
        this.zzl = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzX(zzccn r1) {
        monitor-enter(this);
        this.zzn = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzY(double r1) {
        monitor-enter(this);
        this.zzr = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzZ(String r2, String r3) {
        monitor-enter(this);
        if (r3 != null) goto L7;
        this.zzw.remove(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L7:
        this.zzw.put(r2, r3);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized double zza() {
        monitor-enter(this);
        double r0 = this.zzr;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzaa(int r1) {
        monitor-enter(this);
        this.zza = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzab(com.google.android.gms.ads.internal.client.zzdq r1) {
        monitor-enter(this);
        this.zzb = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzac(View r1) {
        monitor-enter(this);
        this.zzo = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzad(zzchd r1) {
        monitor-enter(this);
        this.zzi = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzae(View r1) {
        monitor-enter(this);
        this.zzp = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean zzaf() {
        monitor-enter(this);
        if (this.zzj == null) goto L8;
        boolean r0 = true;
    L6:
        monitor-exit(this);
        return r0;
    L8:
        r0 = false;
    L9:
        th = move-exception;
        throw th;
    }

    public final synchronized float zzb() {
        monitor-enter(this);
        float r0 = this.zzx;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized int zzc() {
        monitor-enter(this);
        int r0 = this.zza;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized Bundle zzd() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.zzh != null) goto L6;
        this.zzh = new Bundle();     // Catch: Throwable -> L9
    L6:
        Bundle r0 = this.zzh;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    public final synchronized View zze() {
        monitor-enter(this);
        View r0 = this.zzd;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized View zzf() {
        monitor-enter(this);
        View r0 = this.zzo;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized View zzg() {
        monitor-enter(this);
        View r0 = this.zzp;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized androidx.collection.h zzh() {
        monitor-enter(this);
        androidx.collection.h r0 = this.zzv;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized androidx.collection.h zzi() {
        monitor-enter(this);
        androidx.collection.h r0 = this.zzw;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized com.google.android.gms.ads.internal.client.zzdq zzj() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.client.zzdq r0 = this.zzb;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final synchronized com.google.android.gms.ads.internal.client.zzel zzk() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.client.zzel r0 = this.zzg;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized zzbho zzl() {
        monitor-enter(this);
        zzbho r0 = this.zzc;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final zzbhv zzm() {
        List r0 = this.zze;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.isEmpty() == true) goto L14;
        Object r1 = this.zze.get(0);
        if ((r1 instanceof IBinder) == true) goto L10;
        return null;
    L10:
        return zzbhu.zzg((IBinder) r1);
    L14:
        return null;
    }

    public final synchronized zzbhv zzn() {
        monitor-enter(this);
        zzbhv r0 = this.zzs;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized zzbhv zzo() {
        monitor-enter(this);
        zzbhv r0 = this.zzt;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final synchronized zzccn zzp() {
        monitor-enter(this);
        zzccn r0 = this.zzn;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized zzchd zzq() {
        monitor-enter(this);
        zzchd r0 = this.zzj;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final synchronized zzchd zzr() {
        monitor-enter(this);
        zzchd r0 = this.zzk;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized zzchd zzs() {
        monitor-enter(this);
        zzchd r0 = this.zzi;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final synchronized zzehg zzu() {
        monitor-enter(this);
        zzehg r0 = this.zzl;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized IObjectWrapper zzv() {
        monitor-enter(this);
        IObjectWrapper r0 = this.zzq;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final synchronized com.google.common.util.concurrent.m zzw() {
        monitor-enter(this);
        com.google.common.util.concurrent.m r0 = this.zzm;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized String zzx() {
        monitor-enter(this);
        String r0 = zzF("advertiser");     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized String zzy() {
        monitor-enter(this);
        String r0 = zzF("body");     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized String zzz() {
        monitor-enter(this);
        String r0 = zzF("call_to_action");     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
