package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.yy.base.taskexecutor.hook.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzee {
    private static volatile zzee zzc;
    protected final Clock zza;
    protected final ExecutorService zzb;
    private final String zzd;
    private final AppMeasurementSdk zze;

    @GuardedBy
    private final List zzf;
    private int zzg;
    private boolean zzh;
    private final String zzi;
    private volatile zzcc zzj;

    protected zzee(Context r11, String r12, String r13, String r14, Bundle r15) {
        if (r12 != null) goto L5;
    L6:
        r12 = "FA";
    L7:
        this.zzd = r12;
        this.zza = DefaultClock.getInstance();
        zzbx.zza();
        zzdi r7 = new zzdi(this);
        g r16 = new g(1, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), r7, "\u200bcom.google.android.gms.internal.measurement.zzee", "com.google.android.gms.internal.measurement.zzee#<init>");
        boolean r0 = true;
        r16.allowCoreThreadTimeOut(true);
        this.zzb = Executors.unconfigurableExecutorService(r16);
        this.zze = new AppMeasurementSdk(this);
        this.zzf = new ArrayList();
        if (com.google.android.gms.measurement.internal.zzit.zzc(r11, "google_app_id", com.google.android.gms.measurement.internal.zzga.zza(r11)) == null) goto L17;
        if (zzR() == true) goto L17;
        this.zzi = null;
        this.zzh = true;
        Log.w(this.zzd, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
        return;
    L17:
        if (zzV(r13, r14) == true) goto L32;
        this.zzi = "fa";
        if (r13 == null) goto L23;
        if (r14 == null) goto L23;
    L33:
        zzU(new zzcx(this, r13, r14, r11, r15));
        Application r17 = (Application) r11.getApplicationContext();
        if (r17 != null) goto L37;
        Log.w(this.zzd, "Unable to register lifecycle notifications. Application null.");
        return;
    L37:
        r17.registerActivityLifecycleCallbacks(new zzed(this));
        return;
    L23:
        if (r13 != null) goto L25;
        boolean r1 = true;
    L26:
        if (r14 == null) goto L30;
        r0 = false;
    L30:
        if ((r1 ^ r0) == false) goto L33;
        Log.w(this.zzd, "Specified origin or custom app id is null. Both parameters will be ignored.");
        goto L33
    L25:
        r1 = false;
        goto L26
    L32:
        this.zzi = r13;
        goto L33
    L5:
        if (zzV(r13, r14) == true) goto L7;
        goto L6
    }

    static /* bridge */ /* synthetic */ boolean zzP(zzee r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ boolean zzQ(zzee r0, String r1, String r2) {
        return zzV(r1, r2);
    }

    protected static final boolean zzR() {
        return true;
    }

    private final void zzS(Exception r7, boolean r8, boolean r9) {
        this.zzh |= r8;
        if (r8 == false) goto L7;
        Log.w(this.zzd, "Data collection startup failed. No data will be collected.", r7);
        return;
    L7:
        if (r9 == false) goto L9;
        zzA(5, "Error with data collection. Data lost.", r7, null, null);
    L9:
        Log.w(this.zzd, "Error with data collection. Data lost.", r7);
    }

    private final void zzT(String r10, String r11, Bundle r12, boolean r13, boolean r14, Long r15) {
        zzU(new zzdr(this, r15, r10, r11, r12, r13, r14));
    }

    private final void zzU(zzdt r2) {
        this.zzb.execute(r2);
    }

    private static final boolean zzV(String r0, String r1) {
        if (r1 == null) goto L8;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (zzR() == true) goto L11;
        return true;
    L11:
        return false;
    L8:
        return false;
    }

    static /* bridge */ /* synthetic */ zzcc zze(zzee r0) {
        return r0.zzj;
    }

    public static zzee zzg(Context r8, String r9, String r10, String r11, Bundle r12) {
        Preconditions.checkNotNull(r8);
        if (zzc != null) goto L15;
        monitor-enter(zzee.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (zzc != null) goto L9;
        zzc = new zzee(r8, r9, r10, r11, r12);     // Catch: Throwable -> L11
    L9:
        monitor-exit(zzee.class);     // Catch: Throwable -> L11
    L15:
        return zzc;
    }

    static /* bridge */ /* synthetic */ String zzi(zzee r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ void zzr(zzee r0, zzcc r1) {
        r0.zzj = r1;
    }

    static /* bridge */ /* synthetic */ void zzs(zzee r0, Exception r1, boolean r2, boolean r3) {
        r0.zzS(r1, r2, r3);
    }

    static /* bridge */ /* synthetic */ void zzt(zzee r0, zzdt r1) {
        r0.zzU(r1);
    }

    public final void zzA(int r9, String r10, Object r11, Object r12, Object r13) {
        zzU(new zzdg(this, false, 5, r10, r11, null, null));
    }

    public final void zzB(com.google.android.gms.measurement.internal.zzhj r5) {
        Preconditions.checkNotNull(r5);
        List r0 = this.zzf;
        monitor-enter(r0);
        int r1 = 0;
    L27:
    L22:
        th = move-exception;
        throw th;
    L6:
        if (r1 >= this.zzf.size()) goto L13;
        if (r5.equals(((Pair) this.zzf.get(r1)).first) == true) goto L9;
        r1 = r1 + 1;     // Catch: Throwable -> L22
        goto L27
    L9:
        Log.w(this.zzd, "OnEventListener already registered.");     // Catch: Throwable -> L22
        monitor-exit(r0);     // Catch: Throwable -> L22
        return;
    L13:
        zzdv r2 = new zzdv(r5);     // Catch: Throwable -> L22
        this.zzf.add(new Pair(r5, r2));     // Catch: Throwable -> L22
        monitor-exit(r0);     // Catch: Throwable -> L22
        if (this.zzj != null) goto L25;
    L20:
        zzU(new zzdp(this, r2));
        return;
    L25:
        this.zzj.registerOnMeasurementEventListener(r2);     // Catch: Throwable -> L19
        return;
    L19:
        Log.w(this.zzd, "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
        goto L20
    }

    public final void zzC() {
        zzU(new zzcv(this));
    }

    public final void zzD(Bundle r2) {
        zzU(new zzcn(this, r2));
    }

    public final void zzE(Bundle r2) {
        zzU(new zzct(this, r2));
    }

    public final void zzF(Bundle r2) {
        zzU(new zzcu(this, r2));
    }

    public final void zzG(Activity r2, String r3, String r4) {
        zzU(new zzcr(this, r2, r3, r4));
    }

    public final void zzH(boolean r2) {
        zzU(new zzdm(this, r2));
    }

    public final void zzI(Bundle r2) {
        zzU(new zzdn(this, r2));
    }

    public final void zzJ(com.google.android.gms.measurement.internal.zzhi r3) {
        zzdu r0 = new zzdu(r3);
        if (this.zzj != null) goto L9;
    L7:
        zzU(new zzdo(this, r0));
        return;
    L9:
        this.zzj.setEventInterceptor(r0);     // Catch: Throwable -> L6
        return;
    L6:
        Log.w(this.zzd, "Failed to set event interceptor on calling thread. Trying again on the dynamite thread.");
        goto L7
    }

    public final void zzK(Boolean r2) {
        zzU(new zzcs(this, r2));
    }

    public final void zzL(long r2) {
        zzU(new zzcw(this, r2));
    }

    public final void zzM(String r2) {
        zzU(new zzcq(this, r2));
    }

    public final void zzN(String r8, String r9, Object r10, boolean r11) {
        zzU(new zzds(this, r8, r9, r10, r11));
    }

    public final void zzO(com.google.android.gms.measurement.internal.zzhj r4) {
        Preconditions.checkNotNull(r4);
        List r0 = this.zzf;
        monitor-enter(r0);
        int r1 = 0;
    L30:
    L25:
        th = move-exception;
        throw th;
    L6:
        if (r1 >= this.zzf.size()) goto L11;
        if (r4.equals(((Pair) this.zzf.get(r1)).first) == true) goto L9;
        r1 = r1 + 1;     // Catch: Throwable -> L25
        goto L30
    L9:
        Pair r5 = (Pair) this.zzf.get(r1);     // Catch: Throwable -> L25
    L12:
        if (r5 != null) goto L16;
        Log.w(this.zzd, "OnEventListener had not been registered.");     // Catch: Throwable -> L25
        monitor-exit(r0);     // Catch: Throwable -> L25
        return;
    L16:
        this.zzf.remove(r5);     // Catch: Throwable -> L25
        zzdv r6 = (zzdv) r5.second;     // Catch: Throwable -> L25
        monitor-exit(r0);     // Catch: Throwable -> L25
        if (this.zzj != null) goto L28;
    L23:
        zzU(new zzdq(this, r6));
        return;
    L28:
        this.zzj.unregisterOnMeasurementEventListener(r6);     // Catch: Throwable -> L22
        return;
    L22:
        Log.w(this.zzd, "Failed to unregister event listener on calling thread. Trying again on the dynamite thread.");
        goto L23
    L11:
        r5 = null;
        goto L12
    }

    public final int zza(String r4) {
        zzbz r0 = new zzbz();
        zzU(new zzdj(this, r4, r0));
        Integer r5 = (Integer) zzbz.zze(r0.zzb(10000), Integer.class);
        if (r5 != null) goto L7;
        return 25;
    L7:
        return r5.intValue();
    }

    public final long zzb() {
        zzbz r0 = new zzbz();
        zzU(new zzdc(this, r0));
        Long r1 = (Long) zzbz.zze(r0.zzb(500), Long.class);
        if (r1 != null) goto L6;
        long r2 = new Random(System.nanoTime() ^ this.zza.currentTimeMillis()).nextLong();
        int r3 = this.zzg + 1;
        this.zzg = r3;
        return r2 + ((long) r3);
    L6:
        return r1.longValue();
    }

    public final Bundle zzc(Bundle r3, boolean r4) {
        zzbz r0 = new zzbz();
        zzU(new zzdh(this, r3, r0));
        if (r4 == true) goto L5;
        return null;
    L5:
        return r0.zzb(5000);
    }

    public final AppMeasurementSdk zzd() {
        return this.zze;
    }

    protected final zzcc zzf(Context r2, boolean r3) {
        return zzcb.asInterface(DynamiteModule.load(r2, DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION, ModuleDescriptor.MODULE_ID).instantiate("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
    L4:
        e = move-exception;
        zzS(e, true, false);
        return null;
    }

    public final Object zzh(int r4) {
        zzbz r0 = new zzbz();
        zzU(new zzdl(this, r0, r4));
        return zzbz.zze(r0.zzb(15000), Object.class);
    }

    public final String zzj() {
        return this.zzi;
    }

    @WorkerThread
    public final String zzk() {
        zzbz r0 = new zzbz();
        zzU(new zzdk(this, r0));
        return r0.zzc(120000);
    }

    public final String zzl() {
        zzbz r0 = new zzbz();
        zzU(new zzdb(this, r0));
        return r0.zzc(50);
    }

    public final String zzm() {
        zzbz r0 = new zzbz();
        zzU(new zzde(this, r0));
        return r0.zzc(500);
    }

    public final String zzn() {
        zzbz r0 = new zzbz();
        zzU(new zzdd(this, r0));
        return r0.zzc(500);
    }

    public final String zzo() {
        zzbz r0 = new zzbz();
        zzU(new zzda(this, r0));
        return r0.zzc(500);
    }

    public final List zzp(String r3, String r4) {
        zzbz r0 = new zzbz();
        zzU(new zzcp(this, r3, r4, r0));
        List r5 = (List) zzbz.zze(r0.zzb(5000), List.class);
        if (r5 == null) goto L5;
        return r5;
    L5:
        return Collections.emptyList();
    }

    public final Map zzq(String r9, String r10, boolean r11) {
        zzbz r6 = new zzbz();
        zzU(new zzdf(this, r9, r10, r11, r6));
        Bundle r12 = r6.zzb(5000);
        if (r12 == null) goto L19;
        if (r12.size() == 0) goto L19;
        HashMap r13 = new HashMap(r12.size());
        Iterator<String> r14 = r12.keySet().iterator();
    L9:
        if (r14.hasNext() == false) goto L17;
        String r0 = r14.next();
        Object r1 = r12.get(r0);
        if ((r1 instanceof Double) == true) goto L16;
        if ((r1 instanceof Long) == true) goto L16;
        if ((r1 instanceof String) == false) goto L9;
    L16:
        r13.put(r0, r1);
        goto L9
    L17:
        return r13;
    L19:
        return Collections.emptyMap();
    }

    public final void zzu(String r2) {
        zzU(new zzcy(this, r2));
    }

    public final void zzv(String r2, String r3, Bundle r4) {
        zzU(new zzco(this, r2, r3, r4));
    }

    public final void zzw(String r2) {
        zzU(new zzcz(this, r2));
    }

    public final void zzx(@NonNull String r8, Bundle r9) {
        zzT(null, r8, r9, false, true, null);
    }

    public final void zzy(String r8, String r9, Bundle r10) {
        zzT(r8, r9, r10, true, true, null);
    }

    public final void zzz(String r8, String r9, Bundle r10, long r11) {
        zzT(r8, r9, r10, true, false, Long.valueOf(r11));
    }
}
