package com.google.android.gms.measurement.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.facebook.ads.AdError;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaf extends zzhb {
    private Boolean zza;
    private zzae zzb;
    private Boolean zzc;

    zzaf(zzgi r1) {
        super(r1);
        this.zzb = zzad.zza;
    }

    public static final long zzA() {
        return ((Long) zzel.zzC.zza(null)).longValue();
    }

    private final String zzB(String r7, String r8) {
        String r9 = (String) Class.forName("android.os.SystemProperties").getMethod("get", new Class[]{String.class, String.class}).invoke(null, new Object[]{r7, ""});     // Catch: InvocationTargetException -> L5 IllegalAccessException -> L7 NoSuchMethodException -> L9 ClassNotFoundException -> L11
        Preconditions.checkNotNull(r9);     // Catch: InvocationTargetException -> L5 IllegalAccessException -> L7 NoSuchMethodException -> L9 ClassNotFoundException -> L11
        return r9;
    L11:
        e = e;
        zzew r10 = this.zzs.zzaz().zzd();
        String r1 = "Could not find SystemProperties class";
    L13:
        r10.zzb(r1, e);
        return "";
    L7:
        e = e;
        r10 = this.zzs.zzaz().zzd();
        r1 = "Could not access SystemProperties.get()";
    L9:
        e = e;
        r10 = this.zzs.zzaz().zzd();
        r1 = "Could not find SystemProperties.get() method";
    L5:
        e = e;
        r10 = this.zzs.zzaz().zzd();
        r1 = "SystemProperties.get() threw an exception";
        goto L13
    }

    public static final long zzz() {
        return ((Long) zzel.zzc.zza(null)).longValue();
    }

    @WorkerThread
    public final double zza(String r4, zzek r5) {
        if (r4 == null) goto L5;
        String r6 = this.zzb.zza(r4, r5.zzb());
        if (TextUtils.isEmpty(r6) == true) goto L5;
        return ((Double) r5.zza(Double.valueOf(Double.parseDouble(r6)))).doubleValue();
    L5:
        return ((Double) r5.zza(null)).doubleValue();
    }

    final int zzb(@Size String r4) {
        return zzf(r4, zzel.zzG, 500, AdError.SERVER_ERROR_CODE);
    }

    public final int zzc() {
        zzlp r0 = this.zzs.zzv();
        Boolean r1 = r0.zzs.zzt().zzj();
        if (r0.zzm() >= 201500) goto L10;
        if (r1 != null) goto L6;
        return 25;
    L6:
        if (r1.booleanValue() == false) goto L13;
        return 25;
    L13:
        return 100;
    L10:
        return 100;
    }

    public final int zzd(@Size String r4) {
        return zzf(r4, zzel.zzH, 25, 100);
    }

    @WorkerThread
    public final int zze(String r4, zzek r5) {
        if (r4 == null) goto L5;
        String r6 = this.zzb.zza(r4, r5.zzb());
        if (TextUtils.isEmpty(r6) == true) goto L5;
        return ((Integer) r5.zza(Integer.valueOf(Integer.parseInt(r6)))).intValue();
    L5:
        return ((Integer) r5.zza(null)).intValue();
    }

    @WorkerThread
    public final int zzf(String r1, zzek r2, int r3, int r4) {
        return Math.max(Math.min(zze(r1, r2), r4), r3);
    }

    public final long zzh() {
        this.zzs.zzax();
        return 61000;
    }

    @WorkerThread
    public final long zzi(String r4, zzek r5) {
        if (r4 == null) goto L5;
        String r6 = this.zzb.zza(r4, r5.zzb());
        if (TextUtils.isEmpty(r6) == true) goto L5;
        return ((Long) r5.zza(Long.valueOf(Long.parseLong(r6)))).longValue();
    L5:
        return ((Long) r5.zza(null)).longValue();
    }

    @VisibleForTesting
    final Bundle zzj() {
    L13:
        e = move-exception;
        this.zzs.zzaz().zzd().zzb("Failed to load metadata: Package name not found", e);
        return null;
    L4:
        if (this.zzs.zzav().getPackageManager() != null) goto L7;
        this.zzs.zzaz().zzd().zza("Failed to load metadata: PackageManager is null");     // Catch: PackageManager.NameNotFoundException -> L13
        return null;
    L7:
        ApplicationInfo r1 = Wrappers.packageManager(this.zzs.zzav()).getApplicationInfo(this.zzs.zzav().getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L13
        if (r1 != null) goto L12;
        this.zzs.zzaz().zzd().zza("Failed to load metadata: ApplicationInfo is null");     // Catch: PackageManager.NameNotFoundException -> L13
        return null;
    L12:
        return r1.metaData;
    }

    @VisibleForTesting
    final Boolean zzk(@Size String r4) {
        Preconditions.checkNotEmpty(r4);
        Bundle r0 = zzj();
        if (r0 != null) goto L7;
        this.zzs.zzaz().zzd().zza("Failed to load metadata: Metadata bundle is null");
        return null;
    L7:
        if (r0.containsKey(r4) == true) goto L10;
        return null;
    L10:
        return Boolean.valueOf(r0.getBoolean(r4));
    }

    public final String zzl() {
        return zzB("debug.firebase.analytics.app", "");
    }

    public final String zzm() {
        return zzB("debug.deferred.deeplink", "");
    }

    final String zzn() {
        this.zzs.zzax();
        return "FA";
    }

    @WorkerThread
    public final String zzo(String r3, zzek r4) {
        if (r3 != null) goto L6;
        String r5 = null;
    L5:
        return (String) r4.zza(r5);
    L6:
        r5 = this.zzb.zza(r3, r4.zzb());
        goto L5
    }

    @VisibleForTesting
    final List zzp(@Size String r4) {
        Preconditions.checkNotEmpty("analytics.safelisted_events");
        Bundle r0 = zzj();
        if (r0 != null) goto L7;
        this.zzs.zzaz().zzd().zza("Failed to load metadata: Metadata bundle is null");
    L5:
        Integer r5 = null;
    L10:
        if (r5 != null) goto L19;
    L18:
        return null;
    L19:
        String[] r6 = this.zzs.zzav().getResources().getStringArray(r5.intValue());     // Catch: Resources.NotFoundException -> L16
        if (r6 != null) goto L14;
        return null;
    L14:
        return Arrays.asList(r6);
    L16:
        e = move-exception;
        this.zzs.zzaz().zzd().zzb("Failed to load string array from metadata: resource not found", e);
        goto L18
    L7:
        if (r0.containsKey("analytics.safelisted_events") == false) goto L5;
        r5 = Integer.valueOf(r0.getInt("analytics.safelisted_events"));
        goto L10
    }

    final void zzq(zzae r1) {
        this.zzb = r1;
    }

    public final boolean zzr() {
        Boolean r0 = zzk("google_analytics_adid_collection_enabled");
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r0.booleanValue() == true) goto L11;
        return false;
    L11:
        return true;
    }

    @WorkerThread
    public final boolean zzs(String r4, zzek r5) {
        if (r4 != null) goto L7;
    L4:
        Object r6 = r5.zza(null);
    L6:
        return ((Boolean) r6).booleanValue();
    L7:
        String r7 = this.zzb.zza(r4, r5.zzb());
        if (TextUtils.isEmpty(r7) == true) goto L4;
        r6 = r5.zza(Boolean.valueOf("1".equals(r7)));
        goto L6
    }

    public final boolean zzt(String r3) {
        return "1".equals(this.zzb.zza(r3, "gaia_collection_enabled"));
    }

    public final boolean zzu() {
        Boolean r0 = zzk("google_analytics_automatic_screen_reporting_enabled");
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r0.booleanValue() == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final boolean zzv() {
        this.zzs.zzax();
        Boolean r0 = zzk("firebase_analytics_collection_deactivated");
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.booleanValue() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final boolean zzw(String r3) {
        return "1".equals(this.zzb.zza(r3, "measurement.event_sampling_enabled"));
    }

    @WorkerThread
    final boolean zzx() {
        if (this.zza != null) goto L8;
        Boolean r0 = zzk("app_measurement_lite");
        this.zza = r0;
        if (r0 != null) goto L8;
        this.zza = Boolean.FALSE;
    L8:
        if (this.zza.booleanValue() == false) goto L10;
        return true;
    L10:
        if (this.zzs.zzN() == false) goto L16;
        return false;
    L16:
        return true;
    }

    @EnsuresNonNull
    public final boolean zzy() {
        if (this.zzc != null) goto L24;
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L6:
        if (this.zzc != null) goto L18;
        ApplicationInfo r0 = this.zzs.zzav().getApplicationInfo();     // Catch: Throwable -> L20
        String r1 = ProcessUtils.getMyProcessName();     // Catch: Throwable -> L20
        if (r0 == null) goto L16;
        String r2 = r0.processName;     // Catch: Throwable -> L20
        boolean r3 = false;
        if (r2 != null) goto L12;
    L14:
        this.zzc = Boolean.valueOf(r3);     // Catch: Throwable -> L20
        goto L16
    L12:
        if (r2.equals(r1) == false) goto L14;
        r3 = true;
    L16:
        if (this.zzc != null) goto L18;
        this.zzc = Boolean.TRUE;     // Catch: Throwable -> L20
        this.zzs.zzaz().zzd().zza("My process not in the list of running processes");     // Catch: Throwable -> L20
    L18:
        monitor-exit(this);     // Catch: Throwable -> L20
    L24:
        return this.zzc.booleanValue();
    }
}
