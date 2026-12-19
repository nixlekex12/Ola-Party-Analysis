package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzcby {
    private final Object zza;
    private final com.google.android.gms.ads.internal.util.zzj zzb;
    private final zzccc zzc;
    private boolean zzd;
    private Context zze;
    private VersionInfoParcel zzf;
    private String zzg;

    @Nullable
    private zzbeu zzh;

    @Nullable
    private Boolean zzi;
    private final AtomicInteger zzj;
    private final AtomicInteger zzk;
    private final zzcbx zzl;
    private final Object zzm;

    @GuardedBy
    private com.google.common.util.concurrent.m zzn;
    private final AtomicBoolean zzo;

    public zzcby() {
        this.zza = new Object();
        com.google.android.gms.ads.internal.util.zzj r0 = new com.google.android.gms.ads.internal.util.zzj();
        this.zzb = r0;
        this.zzc = new zzccc(com.google.android.gms.ads.internal.client.zzay.zzd(), r0);
        this.zzd = false;
        this.zzh = null;
        this.zzi = null;
        this.zzj = new AtomicInteger(0);
        this.zzk = new AtomicInteger(0);
        this.zzl = new zzcbx(null);
        this.zzm = new Object();
        this.zzo = new AtomicBoolean();
    }

    static /* bridge */ /* synthetic */ Context zzc(zzcby r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ zzbeu zzf(zzcby r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ VersionInfoParcel zzj(zzcby r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ Object zzm(zzcby r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ AtomicBoolean zzp(zzcby r0) {
        return r0.zzo;
    }

    public final boolean zzA(Context r3) {
        if (PlatformVersion.isAtLeastO() == false) goto L9;
        zzbeg r0 = zzbep.zzix;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L9;
        return this.zzo.get();
    L9:
        NetworkInfo r4 = ((ConnectivityManager) r3.getSystemService("connectivity")).getActiveNetworkInfo();
        if (r4 != null) goto L12;
        return false;
    L12:
        if (r4.isConnected() == false) goto L17;
        return true;
    L17:
        return false;
    }

    public final int zza() {
        return this.zzk.get();
    }

    public final int zzb() {
        return this.zzj.get();
    }

    @Nullable
    public final Context zzd() {
        return this.zze;
    }

    @Nullable
    public final Resources zze() {
        if (this.zzf.isClientJar == false) goto L16;
        return this.zze.getResources();
    L16:
        zzbeg r1 = zzbep.zzkQ;     // Catch: com.google.android.gms.ads.internal.util.client.zzp -> L13
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L10;
        com.google.android.gms.ads.internal.util.client.zzq.zza(this.zze).getResources();     // Catch: com.google.android.gms.ads.internal.util.client.zzp -> L13
        return null;
    L10:
        return com.google.android.gms.ads.internal.util.client.zzq.zza(this.zze).getResources();
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Cannot load resource from dynamite apk or local jar", e);
        return null;
    }

    @Nullable
    public final zzbeu zzg() {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzbeu r1 = this.zzh;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final zzccc zzh() {
        return this.zzc;
    }

    public final com.google.android.gms.ads.internal.util.zzg zzi() {
        Object r0 = this.zza;
        monitor-enter(r0);
        com.google.android.gms.ads.internal.util.zzj r1 = this.zzb;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final com.google.common.util.concurrent.m zzk() {
        if (this.zze == null) goto L20;
        zzbeg r0 = zzbep.zzcJ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L20;
        Object r1 = this.zzm;
        monitor-enter(r1);
        com.google.common.util.concurrent.m r2 = this.zzn;     // Catch: Throwable -> L16
        if (r2 == null) goto L13;
        monitor-exit(r1);     // Catch: Throwable -> L16
        return r2;
    L13:
        com.google.common.util.concurrent.m r3 = zzcci.zza.zzb(new zzcbt(this));     // Catch: Throwable -> L16
        this.zzn = r3;     // Catch: Throwable -> L16
        monitor-exit(r1);     // Catch: Throwable -> L16
        return r3;
    L16:
        th = move-exception;
        throw th;
    L20:
        return zzgft.zzh(new ArrayList());
    }

    public final Boolean zzl() {
        Object r0 = this.zza;
        monitor-enter(r0);
        Boolean r1 = this.zzi;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final String zzn() {
        return this.zzg;
    }

    final /* synthetic */ ArrayList zzo() throws Exception {
        Context r0 = zzbyf.zza(this.zze);
        ArrayList r1 = new ArrayList();
        PackageInfo r2 = Wrappers.packageManager(r0).getPackageInfo(r0.getApplicationInfo().packageName, 4096);     // Catch: PackageManager.NameNotFoundException -> L16
        if (r2.requestedPermissions == null) goto L15;
        if (r2.requestedPermissionsFlags == null) goto L15;
        int r3 = 0;
    L9:
        String[] r4 = r2.requestedPermissions;
        if (r3 >= r4.length) goto L15;
        if ((r2.requestedPermissionsFlags[r3] & 2) == 0) goto L14;
        r1.add(r4[r3]);
    L14:
        r3 = r3 + 1;
    L15:
        return r1;
    }

    public final void zzq() {
        this.zzl.zza();
    }

    public final void zzr() {
        this.zzj.decrementAndGet();
    }

    public final void zzs() {
        this.zzk.incrementAndGet();
    }

    public final void zzt() {
        this.zzj.incrementAndGet();
    }

    @TargetApi(23)
    public final void zzu(Context r5, VersionInfoParcel r6) {
        Object r0 = this.zza;
        monitor-enter(r0);
    L26:
        th = move-exception;
        throw th;
    L5:
        if (this.zzd == true) goto L23;
        this.zze = r5.getApplicationContext();     // Catch: Throwable -> L26
        this.zzf = r6;     // Catch: Throwable -> L26
        com.google.android.gms.ads.internal.zzu.zzb().zzc(this.zzc);     // Catch: Throwable -> L26
        this.zzb.zzs(this.zze);     // Catch: Throwable -> L26
        zzbwj.zzb(this.zze, this.zzf);     // Catch: Throwable -> L26
        com.google.android.gms.ads.internal.zzu.zze();     // Catch: Throwable -> L26
        zzbeg r1 = zzbep.zzbY;     // Catch: Throwable -> L26
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L9;
        com.google.android.gms.ads.internal.util.zze.zza("CsiReporterFactory: CSI is not enabled. No CSI reporter created.");     // Catch: Throwable -> L26
        zzbeu r2 = null;
    L10:
        this.zzh = r2;     // Catch: Throwable -> L26
        if (r2 == null) goto L14;
        zzccl.zza(new zzcbu(this).zzb(), "AppState.registerCsiReporter");     // Catch: Throwable -> L26
    L14:
        if (PlatformVersion.isAtLeastO() == false) goto L22;
        zzbeg r3 = zzbep.zzix;     // Catch: Throwable -> L26
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L22;
        ConnectivityManager r4 = (ConnectivityManager) r5.getSystemService("connectivity");     // Catch: Throwable -> L26
        androidx.work.impl.constraints.trackers.f.a(r4, new zzcbv(this));     // Catch: RuntimeException -> L20 Throwable -> L26
    L20:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed to register network callback", e);     // Catch: Throwable -> L26
        this.zzo.set(true);     // Catch: Throwable -> L26
    L22:
        this.zzd = true;     // Catch: Throwable -> L26
        zzk();     // Catch: Throwable -> L26
        goto L23
    L9:
        r2 = new zzbeu();     // Catch: Throwable -> L26
    L23:
        monitor-exit(r0);     // Catch: Throwable -> L26
        com.google.android.gms.ads.internal.zzu.zzp().zzc(r5, r6.afmaVersion);
    }

    public final void zzv(Throwable r3, String r4) {
        zzbwj.zzb(this.zze, this.zzf).zzi(r3, r4, ((Double) zzbgt.zzg.zze()).floatValue());
    }

    public final void zzw(Throwable r3, String r4) {
        zzbwj.zzb(this.zze, this.zzf).zzh(r3, r4);
    }

    public final void zzx(Throwable r3, String r4) {
        zzbwj.zzd(this.zze, this.zzf).zzh(r3, r4);
    }

    public final void zzy(Boolean r2) {
        Object r0 = this.zza;
        monitor-enter(r0);
        this.zzi = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzz(String r1) {
        this.zzg = r1;
    }
}
