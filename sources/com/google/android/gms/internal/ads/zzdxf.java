package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdxf {
    private boolean zza;
    private boolean zzb;

    @GuardedBy
    private boolean zzc;
    private final long zzd;
    private final zzccn zze;
    private final Context zzf;
    private final WeakReference zzg;
    private final zzdst zzh;
    private final Executor zzi;
    private final Executor zzj;
    private final ScheduledExecutorService zzk;
    private final zzdvm zzl;
    private final VersionInfoParcel zzm;
    private final Map zzn;
    private final zzdgh zzo;
    private final zzfmq zzp;
    private boolean zzq;

    public zzdxf(Executor r2, Context r3, WeakReference r4, Executor r5, zzdst r6, ScheduledExecutorService r7, zzdvm r8, VersionInfoParcel r9, zzdgh r10, zzfmq r11) {
        this.zze = new zzccn();
        this.zzn = new ConcurrentHashMap();
        this.zzq = true;
        this.zzh = r6;
        this.zzf = r3;
        this.zzg = r4;
        this.zzi = r5;
        this.zzk = r7;
        this.zzj = r2;
        this.zzl = r8;
        this.zzm = r9;
        this.zzo = r10;
        this.zzp = r11;
        this.zzd = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime();
        zzv("com.google.android.gms.ads.MobileAds", false, "", 0);
    }

    static /* bridge */ /* synthetic */ long zza(zzdxf r2) {
        return r2.zzd;
    }

    static /* bridge */ /* synthetic */ zzccn zzb(zzdxf r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ zzdgh zzc(zzdxf r0) {
        return r0.zzo;
    }

    static /* bridge */ /* synthetic */ zzdvm zzd(zzdxf r0) {
        return r0.zzl;
    }

    static /* bridge */ /* synthetic */ zzfmq zze(zzdxf r0) {
        return r0.zzp;
    }

    static /* bridge */ /* synthetic */ Executor zzh(zzdxf r0) {
        return r0.zzi;
    }

    static /* bridge */ /* synthetic */ void zzi(zzdxf r0, boolean r1) {
        r0.zzc = true;
    }

    static /* bridge */ /* synthetic */ void zzj(final zzdxf r21, String r22) {
        final zzfmc r11 = zzfmb.zza(r21.zzf, zzfmu.zzf);
        r11.zzj();
        ArrayList r13 = new ArrayList();     // Catch: JSONException -> L30
        JSONObject r14 = new JSONObject(r22).getJSONObject("initializer_settings").getJSONObject("config");     // Catch: JSONException -> L30
        Iterator<String> r15 = r14.keys();     // Catch: JSONException -> L30
    L5:
        if (r15.hasNext() == false) goto L28;
        final String r0 = r15.next();     // Catch: JSONException -> L30
        final zzfmc r8 = zzfmb.zza(r21.zzf, zzfmu.zzf);     // Catch: JSONException -> L30
        r8.zzj();     // Catch: JSONException -> L30
        r8.zze(r0);     // Catch: JSONException -> L30
        final Object r16 = new Object();     // Catch: JSONException -> L30
        final zzccn r6 = new zzccn();     // Catch: JSONException -> L30
        zzbeg r1 = zzbep.zzbP;     // Catch: JSONException -> L30
        com.google.common.util.concurrent.m r7 = zzgft.zzo(r6, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).longValue(), TimeUnit.SECONDS, r21.zzk);     // Catch: JSONException -> L30
        r21.zzl.zzc(r0);     // Catch: JSONException -> L30
        r21.zzo.zzc(r0);     // Catch: JSONException -> L30
        final long r17 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime();     // Catch: JSONException -> L30
        Iterator<String> r23 = r15;
        r7.addListener(new zzdww(r21, r16, r6, r0, r17, r8), r21.zzi);     // Catch: JSONException -> L30
        r13.add(r7);     // Catch: JSONException -> L30
        final zzdxe r12 = new zzdxe(r21, r16, r0, r17, r8, r6);     // Catch: JSONException -> L30
        JSONObject r2 = r14.optJSONObject(r0);     // Catch: JSONException -> L30
        final ArrayList r9 = new ArrayList();     // Catch: JSONException -> L30
        if (r2 == null) goto L21;
        JSONArray r3 = r2.getJSONArray(RemoteMessageConst.DATA);     // Catch: JSONException -> L33
        int r4 = 0;
    L11:
        if (r4 >= r3.length()) goto L21;
        JSONObject r5 = r3.getJSONObject(r4);     // Catch: JSONException -> L33
        String r10 = r5.optString("format", "");     // Catch: JSONException -> L33
        JSONObject r18 = r5.optJSONObject(RemoteMessageConst.DATA);     // Catch: JSONException -> L33
        Bundle r19 = new Bundle();     // Catch: JSONException -> L33
        if (r18 == null) goto L18;
        Iterator<String> r20 = r18.keys();     // Catch: JSONException -> L33
    L16:
        if (r20.hasNext() == false) goto L18;
        String r110 = r20.next();     // Catch: JSONException -> L33
        JSONArray r111 = r3;
        r19.putString(r110, r18.optString(r110, ""));     // Catch: JSONException -> L33
        r3 = r111;
    L18:
        JSONArray r112 = r3;
        r9.add(new zzbnx(r10, r19));     // Catch: JSONException -> L33
        r4 = r4 + 1;
        r3 = r112;
    L21:
        r21.zzv(r0, false, "", 0);     // Catch: JSONException -> L30
        final zzfim r24 = r21.zzh.zzc(r0, new JSONObject());     // Catch: zzfhv -> L24 JSONException -> L30
        r21.zzj.execute(new zzdxa(r21, r0, r12, r24, r9));     // Catch: zzfhv -> L24 JSONException -> L30
    L25:
        r15 = r23;
    L24:
        r12.zze("Failed to create Adapter.");     // Catch: RemoteException -> L26 JSONException -> L30
    L26:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);     // Catch: JSONException -> L30
        goto L25
    L28:
        zzgft.zza(r13).zza(new zzdwx(r21, r11), r21.zzi);     // Catch: JSONException -> L30
        return;
    L30:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Malformed CLD response", e);
        r21.zzo.zza("MalformedJson");
        r21.zzl.zza("MalformedJson");
        r21.zze.zzd(e);
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AdapterInitializer.updateAdapterStatus");
        zzfmq r25 = r21.zzp;
        r11.zzi(e);
        r11.zzh(false);
        r25.zzb(r11.zzn());
    }

    static /* bridge */ /* synthetic */ void zzk(zzdxf r0, String r1, boolean r2, String r3, int r4) {
        r0.zzv(r1, r2, r3, r4);
    }

    private final synchronized com.google.common.util.concurrent.m zzu() {
        monitor-enter(this);
        String r0 = com.google.android.gms.ads.internal.zzu.zzo().zzi().zzh().zzc();     // Catch: Throwable -> L11
        if (TextUtils.isEmpty(r0) == true) goto L8;
        com.google.common.util.concurrent.m r1 = zzgft.zzh(r0);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    L8:
        final zzccn r2 = new zzccn();     // Catch: Throwable -> L11
        com.google.android.gms.ads.internal.zzu.zzo().zzi().zzr(new zzdwy(this, r2));     // Catch: Throwable -> L11
        monitor-exit(this);
        return r2;
    L11:
        th = move-exception;
        throw th;
    }

    private final void zzv(String r2, boolean r3, String r4, int r5) {
        zzbnn r0 = new zzbnn(r2, r3, r5, r4);
        this.zzn.put(r2, r0);
    }

    final /* synthetic */ Object zzf(zzfmc r3) throws Exception {
        this.zze.zzc(Boolean.TRUE);
        r3.zzh(true);
        this.zzp.zzb(r3.zzn());
        return null;
    }

    public final List zzg() {
        ArrayList r0 = new ArrayList();
        Iterator r1 = this.zzn.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        String r2 = (String) r1.next();
        zzbnn r3 = (zzbnn) this.zzn.get(r2);
        r0.add(new zzbnn(r2, r3.zzb, r3.zzc, r3.zzd));
        goto L4
    L6:
        return r0;
    }

    public final void zzl() {
        this.zzq = false;
    }

    final /* synthetic */ void zzm() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.zzc == false) goto L7;
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L7:
        zzv("com.google.android.gms.ads.MobileAds", false, "Timeout.", (int) (com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - this.zzd));     // Catch: Throwable -> L10
        this.zzl.zzb("com.google.android.gms.ads.MobileAds", "timeout");     // Catch: Throwable -> L10
        this.zzo.zzb("com.google.android.gms.ads.MobileAds", "timeout");     // Catch: Throwable -> L10
        this.zze.zzd(new Exception());     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
    }

    final /* synthetic */ void zzn(String r2, zzbnr r3, zzfim r4, List r5) {
    L12:
        e = move-exception;
        throw new zzfzb(e);
    L15:
        r3.zze("Failed to initialize adapter. " + r2 + " does not implement the initialize() method.");     // Catch: RemoteException -> L17
        return;
    L17:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return;
    L3:
        if (Objects.equals(r2, "com.google.ads.mediation.admob.AdMobAdapter") == false) goto L6;
        r3.zzf();     // Catch: RemoteException -> L12 zzfhv -> L15
        return;
    L6:
        Context r0 = (Context) this.zzg.get();     // Catch: RemoteException -> L12 zzfhv -> L15
        if (r0 != null) goto L10;
        r0 = this.zzf;     // Catch: RemoteException -> L12 zzfhv -> L15
    L10:
        r4.zzi(r0, r3, r5);     // Catch: RemoteException -> L12 zzfhv -> L15
    }

    final /* synthetic */ void zzo(final zzccn r2) {
        Runnable r0 = new zzdwv(this, r2);
        this.zzi.execute(r0);
    }

    final /* synthetic */ void zzp() {
        this.zzl.zze();
        this.zzo.zze();
        this.zzb = true;
    }

    final /* synthetic */ void zzq(Object r4, zzccn r5, String r6, long r7, zzfmc r9) {
        monitor-enter(r4);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (r5.isDone() == true) goto L6;
        zzv(r6, false, "Timeout.", (int) (com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - r7));     // Catch: Throwable -> L8
        this.zzl.zzb(r6, "timeout");     // Catch: Throwable -> L8
        this.zzo.zzb(r6, "timeout");     // Catch: Throwable -> L8
        zzfmq r8 = this.zzp;     // Catch: Throwable -> L8
        r9.zzc("Timeout");     // Catch: Throwable -> L8
        r9.zzh(false);     // Catch: Throwable -> L8
        r8.zzb(r9.zzn());     // Catch: Throwable -> L8
        r5.zzc(Boolean.FALSE);     // Catch: Throwable -> L8
    L6:
        monitor-exit(r4);     // Catch: Throwable -> L8
    }

    public final void zzr() {
        if (((Boolean) zzbgq.zza.zze()).booleanValue() == true) goto L23;
        int r0 = this.zzm.clientJarVersion;
        zzbeg r2 = zzbep.zzbO;
        if (r0 < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).intValue()) goto L23;
        if (this.zzq == false) goto L23;
        if (this.zza == true) goto L27;
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L13:
        if (this.zza == false) goto L16;
        monitor-exit(this);     // Catch: Throwable -> L19
        return;
    L16:
        this.zzl.zzf();     // Catch: Throwable -> L19
        this.zzo.zzf();     // Catch: Throwable -> L19
        this.zze.addListener(new zzdxb(this), this.zzi);     // Catch: Throwable -> L19
        this.zza = true;     // Catch: Throwable -> L19
        com.google.common.util.concurrent.m r1 = zzu();     // Catch: Throwable -> L19
        ScheduledExecutorService r3 = this.zzk;     // Catch: Throwable -> L19
        Runnable r4 = new zzdwu(this);     // Catch: Throwable -> L19
        zzbeg r5 = zzbep.zzbQ;     // Catch: Throwable -> L19
        r3.schedule(r4, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).longValue(), TimeUnit.SECONDS);     // Catch: Throwable -> L19
        zzgft.zzr(r1, new zzdxd(this), this.zzi);     // Catch: Throwable -> L19
        monitor-exit(this);     // Catch: Throwable -> L19
        return;
    L27:
        return;
    L23:
        if (this.zza == true) goto L28;
        zzv("com.google.android.gms.ads.MobileAds", true, "", 0);
        this.zze.zzc(Boolean.FALSE);
        this.zza = true;
        this.zzb = true;
        return;
    }

    public final void zzs(final zzbnu r3) {
        Runnable r0 = new zzdwz(this, r3);
        Executor r4 = this.zzj;
        this.zze.addListener(r0, r4);
    }

    public final boolean zzt() {
        return this.zzb;
    }
}
