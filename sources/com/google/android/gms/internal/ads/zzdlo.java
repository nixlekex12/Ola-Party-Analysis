package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.AnyThread;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdlo extends zzcup {
    public static final zzgbc zzc = null;
    private final zzbap zzA;
    private final Executor zzd;
    private final zzdlt zze;
    private final zzdmb zzf;
    private final zzdmt zzg;
    private final zzdly zzh;
    private final zzdme zzi;
    private final zzhkj zzj;
    private final zzhkj zzk;
    private final zzhkj zzl;
    private final zzhkj zzm;
    private final zzhkj zzn;
    private zzdnp zzo;
    private boolean zzp;
    private boolean zzq;
    private boolean zzr;
    private final zzcaq zzs;
    private final zzaxd zzt;
    private final VersionInfoParcel zzu;
    private final Context zzv;
    private final zzdlq zzw;
    private final zzepf zzx;
    private final Map zzy;
    private final List zzz;

    static {
        zzc = zzgbc.zzr("3010", "3008", "1005", "1009", "2011", "2007");
    }

    public zzdlo(zzcuo r3, Executor r4, zzdlt r5, zzdmb r6, zzdmt r7, zzdly r8, zzdme r9, zzhkj r10, zzhkj r11, zzhkj r12, zzhkj r13, zzhkj r14, zzcaq r15, zzaxd r16, VersionInfoParcel r17, Context r18, zzdlq r19, zzepf r20, zzbap r21) {
        super(r3);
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
        this.zzs = r15;
        this.zzt = r16;
        this.zzu = r17;
        this.zzv = r18;
        this.zzw = r19;
        this.zzx = r20;
        this.zzy = new HashMap();
        this.zzz = new ArrayList();
        this.zzA = r21;
    }

    public static boolean zzX(View r8) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkE)).booleanValue() == false) goto L13;
        com.google.android.gms.ads.internal.zzu.zzp();
        long r4 = com.google.android.gms.ads.internal.util.zzt.zzw(r8);
        if (r8.isShown() == true) goto L7;
    L11:
        return false;
    L7:
        if (r8.getGlobalVisibleRect(new Rect(), null) == false) goto L11;
        if (r4 < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkF)).intValue()) goto L11;
        return true;
    L13:
        if (r8.isShown() == true) goto L15;
    L17:
        return false;
    L15:
        if (r8.getGlobalVisibleRect(new Rect(), null) == false) goto L17;
        return true;
    }

    @Nullable
    private final synchronized ImageView.ScaleType zzZ() {
        monitor-enter(this);
        zzdnp r0 = this.zzo;     // Catch: Throwable -> L17
        if (r0 != null) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Ad should be associated with an ad view before calling getMediaviewScaleType()");     // Catch: Throwable -> L17
        monitor-exit(this);
        return null;
    L9:
        IObjectWrapper r1 = r0.zzj();     // Catch: Throwable -> L17
        if (r1 == null) goto L14;
        ImageView.ScaleType r2 = (ImageView.ScaleType) ObjectWrapper.unwrap(r1);     // Catch: Throwable -> L17
        monitor-exit(this);
        return r2;
    L14:
        ImageView.ScaleType r3 = zzdmt.zza;     // Catch: Throwable -> L17
        monitor-exit(this);
        return r3;
    L17:
        th = move-exception;
        throw th;
    }

    private final void zzaa(String r3, boolean r4) {
        zzbeg r5 = zzbep.zzfi;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == false) goto L9;
        com.google.common.util.concurrent.m r6 = this.zze.zzw();
        if (r6 != null) goto L7;
        return;
    L7:
        zzgft.zzr(r6, new zzdlm(this, "Google", true), this.zzd);
        return;
    L9:
        zzf("Google", true);
    }

    private final synchronized void zzab(View r3, Map r4, Map r5) {
        monitor-enter(this);
        this.zzg.zzd(this.zzo);     // Catch: Throwable -> L6
        ImageView.ScaleType r0 = zzZ();     // Catch: Throwable -> L6
        this.zzf.zzq(r3, r4, r5, r0);     // Catch: Throwable -> L6
        this.zzq = true;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private final void zzac(View r3, @Nullable zzehg r4) {
        zzchd r0 = this.zze.zzr();
        if (this.zzh.zzd() == false) goto L9;
        if (r4 == null) goto L10;
        if (r0 == null) goto L11;
        if (r3 == null) goto L12;
        com.google.android.gms.ads.internal.zzu.zzA().zzj(r4.zza(), r3);
        return;
    L12:
        return;
    L11:
        return;
    L10:
        return;
    }

    private final synchronized void zzad(zzdnp r8) {
        monitor-enter(this);
    L32:
        th = move-exception;
        throw th;
    L4:
        if (this.zzp == true) goto L30;
        this.zzo = r8;     // Catch: Throwable -> L32
        this.zzg.zze(r8);     // Catch: Throwable -> L32
        this.zzf.zzy(r8.zzf(), r8.zzm(), r8.zzn(), r8, r8);     // Catch: Throwable -> L32
        zzbeg r0 = zzbep.zzcD;     // Catch: Throwable -> L32
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L11;
        zzawz r1 = this.zzt.zzc();     // Catch: Throwable -> L32
        if (r1 == null) goto L11;
        r1.zzo(r8.zzf());     // Catch: Throwable -> L32
    L11:
        zzbeg r2 = zzbep.zzbL;     // Catch: Throwable -> L32
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == false) goto L26;
        zzfgt r3 = this.zzb;     // Catch: Throwable -> L32
        if (r3.zzal == false) goto L26;
        Iterator<String> r4 = r3.zzak.keys();     // Catch: Throwable -> L32
        if (r4 == null) goto L26;
    L19:
        if (r4.hasNext() == false) goto L26;
        String r5 = r4.next();     // Catch: Throwable -> L32
        WeakReference r6 = (WeakReference) this.zzo.zzl().get(r5);     // Catch: Throwable -> L32
        this.zzy.put(r5, Boolean.FALSE);     // Catch: Throwable -> L32
        if (r6 == null) goto L19;
        View r7 = (View) r6.get();     // Catch: Throwable -> L32
        if (r7 == null) goto L19;
        zzbao r9 = new zzbao(this.zzv, r7);     // Catch: Throwable -> L32
        this.zzz.add(r9);     // Catch: Throwable -> L32
        r9.zzc(new zzdll(this, r5));     // Catch: Throwable -> L32
    L26:
        if (r8.zzi() == null) goto L30;
        r8.zzi().zzc(this.zzs);     // Catch: Throwable -> L32
        monitor-exit(this);
        return;
    L30:
        monitor-exit(this);
    }

    private final void zzae(zzdnp r4) {
        this.zzf.zzz(r4.zzf(), r4.zzl());
        if (r4.zzh() == null) goto L6;
        r4.zzh().setClickable(false);
        r4.zzh().removeAllViews();
    L6:
        if (r4.zzi() == null) goto L8;
        r4.zzi().zze(this.zzs);
    L8:
        this.zzo = null;
    }

    static /* bridge */ /* synthetic */ zzdlt zzd(zzdlo r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ zzdnp zze(zzdlo r0) {
        return r0.zzo;
    }

    static /* bridge */ /* synthetic */ Map zzh(zzdlo r0) {
        return r0.zzy;
    }

    public static /* synthetic */ void zzs(zzdlo r5) {
        zzdlt r0 = r5.zze;     // Catch: RemoteException -> L38
        int r1 = r0.zzc();     // Catch: RemoteException -> L38
        if (r1 == 1) goto L35;
        if (r1 == 2) goto L31;
        if (r1 == 3) goto L24;
        if (r1 == 6) goto L20;
        if (r1 == 7) goto L15;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Wrong native template id!");     // Catch: RemoteException -> L38
        return;
    L15:
        zzdme r2 = r5.zzi;     // Catch: RemoteException -> L38
        if (r2.zzg() == null) goto L42;
        r2.zzg().zzg((zzboc) r5.zzm.zzb());     // Catch: RemoteException -> L38
        return;
    L42:
        return;
    L20:
        if (r5.zzi.zzf() == null) goto L43;
        r5.zzaa("Google", true);     // Catch: RemoteException -> L38
        r5.zzi.zzf().zze((zzbjs) r5.zzl.zzb());     // Catch: RemoteException -> L38
        return;
    L43:
        return;
    L24:
        if (r5.zzi.zzd(r0.zzA()) != null) goto L26;
        return;
    L26:
        if (r5.zze.zzs() == null) goto L28;
        r5.zzf("Google", true);     // Catch: RemoteException -> L38
    L28:
        r5.zzi.zzd(r5.zze.zzA()).zze((zzbip) r5.zzn.zzb());     // Catch: RemoteException -> L38
        return;
    L31:
        if (r5.zzi.zza() == null) goto L45;
        r5.zzaa("Google", true);     // Catch: RemoteException -> L38
        r5.zzi.zza().zze((zzbik) r5.zzk.zzb());     // Catch: RemoteException -> L38
        return;
    L45:
        return;
    L35:
        if (r5.zzi.zzb() == null) goto L46;
        r5.zzaa("Google", true);     // Catch: RemoteException -> L38
        r5.zzi.zzb().zze((zzbim) r5.zzj.zzb());     // Catch: RemoteException -> L38
        return;
    L46:
        return;
    L38:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("RemoteException when notifyAdLoad is called", e);
    }

    static /* bridge */ /* synthetic */ void zzt(zzdlo r0, View r1, zzehg r2) {
        r0.zzac(r1, r2);
    }

    final /* synthetic */ void zzA(zzdnp r1) {
        zzae(r1);
    }

    public final synchronized void zzB(View r4, Map r5, Map r6, boolean r7) {
        monitor-enter(this);
    L35:
        th = move-exception;
        throw th;
    L4:
        if (this.zzq == true) goto L30;
        zzbeg r0 = zzbep.zzbL;     // Catch: Throwable -> L35
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L9;
    L16:
        if (r7 == true) goto L32;
        zzbeg r8 = zzbep.zzdS;     // Catch: Throwable -> L35
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue() == false) goto L30;
        if (r5 == null) goto L30;
        Iterator r9 = r5.entrySet().iterator();     // Catch: Throwable -> L35
    L22:
        if (r9.hasNext() == false) goto L30;
        View r1 = (View) ((WeakReference) ((Map.Entry) r9.next()).getValue()).get();     // Catch: Throwable -> L35
        if (r1 == null) goto L22;
        if (zzX(r1) == false) goto L22;
        zzab(r4, r5, r6);     // Catch: Throwable -> L35
        monitor-exit(this);
        return;
    L32:
        zzab(r4, r5, r6);     // Catch: Throwable -> L35
        monitor-exit(this);
        return;
    L9:
        if (this.zzb.zzal == false) goto L16;
        Iterator r2 = this.zzy.keySet().iterator();     // Catch: Throwable -> L35
    L12:
        if (r2.hasNext() == false) goto L16;
        String r3 = (String) r2.next();     // Catch: Throwable -> L35
        if (((Boolean) this.zzy.get(r3)).booleanValue() == true) goto L12;
    L30:
        monitor-exit(this);
    }

    public final synchronized void zzC(@Nullable com.google.android.gms.ads.internal.client.zzcw r2) {
        monitor-enter(this);
        this.zzf.zzj(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzD(View r10, View r11, Map r12, Map r13, boolean r14) {
        monitor-enter(this);
        this.zzg.zzc(this.zzo);     // Catch: Throwable -> L13
        ImageView.ScaleType r8 = zzZ();     // Catch: Throwable -> L13
        this.zzf.zzk(r10, r11, r12, r13, r14, r8);     // Catch: Throwable -> L13
        if (this.zzr == false) goto L11;
        zzdlt r15 = this.zze;     // Catch: Throwable -> L13
        if (r15.zzs() == null) goto L11;
        r15.zzs().zzd("onSdkAdUserInteractionClick", new androidx.collection.a());     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L11:
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzE(@Nullable final View r4, final int r5) {
        monitor-enter(this);
        zzbeg r0 = zzbep.zzlA;     // Catch: Throwable -> L15
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        zzdnp r1 = this.zzo;     // Catch: Throwable -> L15
        if (r1 != null) goto L12;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Ad should be associated with an ad view before calling performClickForCustomGesture()");     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L12:
        final boolean r2 = r1 instanceof zzdmn;     // Catch: Throwable -> L15
        this.zzd.execute(new zzdli(this, r4, r2, r5));     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L15:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzF(String r2) {
        monitor-enter(this);
        this.zzf.zzl(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzG(Bundle r2) {
        monitor-enter(this);
        this.zzf.zzm(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzH() {
        monitor-enter(this);
        zzdnp r0 = this.zzo;     // Catch: Throwable -> L11
        if (r0 != null) goto L8;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Ad should be associated with an ad view before calling recordCustomClickGesture()");     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        final boolean r1 = r0 instanceof zzdmn;     // Catch: Throwable -> L11
        this.zzd.execute(new zzdlk(this, r1));     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzI() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.zzq == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        this.zzf.zzr();     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    public final void zzJ(View r3) {
        zzbeg r0 = zzbep.zzfi;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L9;
        zzccn r1 = this.zze.zzp();
        if (r1 != null) goto L7;
        return;
    L7:
        zzgft.zzr(r1, new zzdln(this, r3), this.zzd);
        return;
    L9:
        zzac(r3, this.zze.zzu());
    }

    public final synchronized void zzK(View r2, MotionEvent r3, View r4) {
        monitor-enter(this);
        this.zzf.zzs(r2, r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzL(Bundle r2) {
        monitor-enter(this);
        this.zzf.zzt(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzM(View r2) {
        monitor-enter(this);
        this.zzf.zzu(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzN() {
        monitor-enter(this);
        this.zzf.zzv();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzO(com.google.android.gms.ads.internal.client.zzcs r2) {
        monitor-enter(this);
        this.zzf.zzw(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzP(com.google.android.gms.ads.internal.client.zzdg r2) {
        monitor-enter(this);
        this.zzx.zza(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzQ(zzbjp r2) {
        monitor-enter(this);
        this.zzf.zzx(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzR(final zzdnp r3) {
        monitor-enter(this);
        zzbeg r0 = zzbep.zzbJ;     // Catch: Throwable -> L11
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzdle(this, r3));     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        zzad(r3);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzS(final zzdnp r3) {
        monitor-enter(this);
        zzbeg r0 = zzbep.zzbJ;     // Catch: Throwable -> L11
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzdlf(this, r3));     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        zzae(r3);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public final boolean zzT() {
        return this.zzh.zze();
    }

    public final synchronized boolean zzU() {
        monitor-enter(this);
        boolean r0 = this.zzf.zzA();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean zzV() {
        monitor-enter(this);
        boolean r0 = this.zzf.zzB();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final boolean zzW() {
        return this.zzh.zzd();
    }

    public final synchronized boolean zzY(Bundle r2) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.zzq == true) goto L6;
        boolean r3 = this.zzf.zzC(r2);     // Catch: Throwable -> L11
        this.zzq = r3;     // Catch: Throwable -> L11
        monitor-exit(this);
        return r3;
    L6:
        monitor-exit(this);
        return true;
    }

    public final synchronized int zza() {
        monitor-enter(this);
        int r0 = this.zzf.zza();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzcup
    public final synchronized void zzb() {
        monitor-enter(this);
        this.zzp = true;     // Catch: Throwable -> L7
        Runnable r0 = new zzdlj(this);     // Catch: Throwable -> L7
        this.zzd.execute(r0);     // Catch: Throwable -> L7
        super.zzb();     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final zzdlq zzc() {
        return this.zzw;
    }

    @Nullable
    public final zzehg zzf(String r19, boolean r20) {
        if (this.zzh.zzd() == true) goto L5;
    L63:
        return null;
    L5:
        if (TextUtils.isEmpty(r19) == true) goto L63;
        zzdlt r1 = this.zze;
        zzchd r3 = r1.zzr();
        zzchd r2 = r1.zzs();
        if (r3 != null) goto L14;
        if (r2 != null) goto L14;
        String r4 = "Omid display and video webview are null. Skipping initialization.";
    L12:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(r4);
        return null;
    L14:
        boolean r5 = false;
        if (r3 == null) goto L17;
        boolean r6 = true;
    L18:
        if (r2 == null) goto L20;
        boolean r7 = true;
    L22:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfg)).booleanValue() == false) goto L39;
        this.zzh.zza();
        int r8 = this.zzh.zza().zzc();
        int r9 = r8 - 1;
        if (r9 == 0) goto L36;
        if (r9 == 1) goto L33;
        if (r8 != 1) goto L28;
        String r10 = "VIDEO";
    L32:
        r4 = "Unknown omid media type: " + r10 + ". Not initializing Omid.";
        goto L12
    L28:
        if (r8 == 2) goto L30;
        r10 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        goto L32
    L30:
        r10 = "DISPLAY";
        goto L32
    L33:
        if (r3 == null) goto L35;
        r5 = true;
        r7 = false;
    L40:
        if (r5 == false) goto L42;
        String r13 = null;
    L43:
        r3.zzG();
        if (com.google.android.gms.ads.internal.zzu.zzA().zzl(this.zzv) == true) goto L46;
        r4 = "Failed to initialize omid in InternalNativeAd";
        goto L12
    L46:
        VersionInfoParcel r11 = this.zzu;
        String r12 = r11.buddyApkVersion + "." + r11.clientJarVersion;
        if (r7 == false) goto L49;
        zzehc r16 = zzehc.zzc;
        zzehd r15 = zzehd.zzb;
    L54:
        zzehg r14 = com.google.android.gms.ads.internal.zzu.zzA().zzb(r12, r3.zzG(), "", "javascript", r13, r19, r15, r16, this.zzb.zzam);
        if (r14 != null) goto L57;
        r4 = "Failed to create omid session in InternalNativeAd";
        goto L12
    L57:
        this.zze.zzW(r14);
        r3.zzat(r14);
        if (r7 == false) goto L60;
        com.google.android.gms.ads.internal.zzu.zzA().zzj(r14.zza(), r2.zzF());
        this.zzr = true;
    L60:
        if (r20 == false) goto L62;
        com.google.android.gms.ads.internal.zzu.zzA().zzk(r14.zza());
        r3.zzd("onSdkLoaded", new androidx.collection.a());
    L62:
        return r14;
    L49:
        zzdlt r17 = this.zze;
        zzehc r18 = zzehc.zzb;
        if (r17.zzc() != 3) goto L52;
        zzehd r21 = zzehd.zzd;
    L53:
        r15 = r21;
        r16 = r18;
        goto L54
    L52:
        r21 = zzehd.zzc;
        goto L53
    L42:
        r13 = "javascript";
        r3 = r2;
        goto L43
    L35:
        r4 = "Omid media type was display but there was no display webview.";
        goto L12
    L36:
        if (r2 == null) goto L38;
        r7 = true;
        goto L40
    L38:
        r4 = "Omid media type was video but there was no video webview.";
        goto L12
    L39:
        r5 = r6;
        goto L40
    L20:
        r7 = false;
        goto L22
    L17:
        r6 = false;
        goto L18
    }

    public final String zzg() {
        return this.zzh.zzb();
    }

    public final synchronized JSONObject zzi(View r3, Map r4, Map r5) {
        monitor-enter(this);
        ImageView.ScaleType r0 = zzZ();     // Catch: Throwable -> L6
        JSONObject r6 = this.zzf.zze(r3, r4, r5, r0);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r6;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzcup
    @AnyThread
    public final void zzj() {
        Runnable r0 = new zzdlg(this);
        this.zzd.execute(r0);
        if (this.zze.zzc() == 7) goto L5;
        Executor r1 = this.zzd;
        final zzdmb r2 = this.zzf;
        Objects.requireNonNull(r2);
        r1.execute(new zzdlh(r2));
    L5:
        super.zzj();
    }

    public final synchronized JSONObject zzk(View r3, Map r4, Map r5) {
        monitor-enter(this);
        ImageView.ScaleType r0 = zzZ();     // Catch: Throwable -> L6
        JSONObject r6 = this.zzf.zzf(r3, r4, r5, r0);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r6;
    L6:
        th = move-exception;
        throw th;
    }

    public final void zzu(View r3) {
        zzehg r0 = this.zze.zzu();
        if (this.zzh.zzd() == false) goto L8;
        if (r0 == null) goto L9;
        if (r3 == null) goto L10;
        com.google.android.gms.ads.internal.zzu.zzA().zzg(r0.zza(), r3);
        return;
    L10:
        return;
    L9:
        return;
    }

    public final synchronized void zzv() {
        monitor-enter(this);
        this.zzf.zzh();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ void zzw() {
        this.zzf.zzi();
        this.zze.zzI();
    }

    final /* synthetic */ void zzx(View r10, boolean r11, int r12) {
        View r3 = this.zzo.zzf();
        Map r4 = this.zzo.zzl();
        Map r5 = this.zzo.zzm();
        ImageView.ScaleType r7 = zzZ();
        this.zzf.zzo(r10, r3, r4, r5, r11, r7, r12);
    }

    final /* synthetic */ void zzy(boolean r10) {
        View r3 = this.zzo.zzf();
        Map r4 = this.zzo.zzl();
        Map r5 = this.zzo.zzm();
        ImageView.ScaleType r7 = zzZ();
        this.zzf.zzo(null, r3, r4, r5, r10, r7, 0);
    }

    final /* synthetic */ void zzz(zzdnp r1) {
        zzad(r1);
    }
}
