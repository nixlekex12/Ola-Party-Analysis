package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzcau {

    @VisibleForTesting
    final AtomicBoolean zza;
    private final AtomicReference zzb;
    private final Object zzc;

    @Nullable
    private String zzd;
    private final AtomicInteger zze;
    private final AtomicReference zzf;
    private final AtomicReference zzg;
    private final ConcurrentMap zzh;
    private final AtomicReference zzi;
    private final BlockingQueue zzj;
    private final Object zzk;

    public zzcau() {
        this.zzb = new AtomicReference(null);
        this.zzc = new Object();
        this.zzd = null;
        this.zza = new AtomicBoolean(false);
        this.zze = new AtomicInteger(-1);
        this.zzf = new AtomicReference(null);
        this.zzg = new AtomicReference(null);
        this.zzh = new ConcurrentHashMap(9);
        this.zzi = new AtomicReference(null);
        this.zzj = new ArrayBlockingQueue(20);
        this.zzk = new Object();
    }

    @VisibleForTesting
    static final boolean zzq(Context r4) {
        zzbeg r0 = zzbep.zzai;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L12;
        int r1 = DynamiteModule.getLocalVersion(r4, ModuleDescriptor.MODULE_ID);
        zzbeg r2 = zzbep.zzaj;
        if (r1 >= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).intValue()) goto L7;
        return false;
    L7:
        zzbeg r3 = zzbep.zzak;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == true) goto L14;
    L11:
        return true;
    L14:
        r4.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");     // Catch: ClassNotFoundException -> L13
        return false;
    L12:
        return false;
    }

    @Nullable
    private final Object zzr(String r5, Context r6) {
        if (zzw(r6, "com.google.android.gms.measurement.AppMeasurement", this.zzf, true) == true) goto L5;
        return null;
    L5:
        Method r7 = zzs(r6, r5);
        return r7.invoke(this.zzf.get(), new Object[0]);
    L8:
        zzv(r5, true);
        return null;
    }

    @Nullable
    private final Method zzs(Context r3, String r4) {
        Method r0 = (Method) this.zzh.get(r4);
        if (r0 == null) goto L10;
        return r0;
    L10:
        Method r5 = r3.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod(r4, new Class[0]);     // Catch: Exception -> L8
        this.zzh.put(r4, r5);     // Catch: Exception -> L8
        return r5;
    L8:
        zzv(r4, false);
        return null;
    }

    private final void zzt(Context r5, String r6, String r7) {
        if (zzw(r5, "com.google.android.gms.measurement.AppMeasurement", this.zzf, true) == true) goto L5;
        return;
    L5:
        Method r0 = (Method) this.zzh.get(r7);
        if (r0 != null) goto L17;
        r0 = r5.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod(r7, new Class[]{String.class});     // Catch: Exception -> L10
        this.zzh.put(r7, r0);     // Catch: Exception -> L10
    L10:
        zzv(r7, false);
        r0 = null;
    L17:
        r0.invoke(this.zzf.get(), new Object[]{r6});     // Catch: Exception -> L13
        com.google.android.gms.ads.internal.util.zze.zza("Invoke Firebase method " + r7 + ", Ad Unit Id: " + r6);     // Catch: Exception -> L13
        return;
    L13:
        zzv(r7, false);
    }

    private final void zzu(Context r8, String r9, String r10, @Nullable Bundle r11) {
        if (zzp(r8) == false) goto L36;
        Bundle r1 = new Bundle();
        r1.putLong("_aeid", Long.parseLong(r10));     // Catch: NumberFormatException -> L8 Throwable -> L10
    L13:
        if ("_ac".equals(r9) == false) goto L15;
        r1.putInt("_r", 1);
    L15:
        if (r11 == null) goto L18;
        r1.putAll(r11);
    L18:
        if (zzw(r8, "com.google.android.gms.measurement.AppMeasurement", this.zzf, true) == false) goto L35;
        Method r12 = (Method) this.zzh.get("logEventInternal");
        if (r12 == null) goto L31;
    L29:
        r12.invoke(this.zzf.get(), new Object[]{"am", r9, r1});     // Catch: Exception -> L27
        return;
    L27:
        zzv("logEventInternal", true);
        return;
    L31:
        r12 = r8.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod("logEventInternal", new Class[]{String.class, String.class, Bundle.class});     // Catch: Exception -> L24
        this.zzh.put("logEventInternal", r12);     // Catch: Exception -> L24
    L24:
        zzv("logEventInternal", true);
        r12 = null;
        goto L29
    L35:
        return;
    L10:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Invalid event ID: ".concat(String.valueOf(r10)), e);
        goto L13
    }

    private final void zzv(String r3, boolean r4) {
        if (this.zza.get() == true) goto L8;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Invoke Firebase method " + r3 + " error.");
        if (r4 == false) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("The Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires the latest Firebase SDK jar, but Firebase SDK is either missing or out of date");
        this.zza.set(true);
        return;
    L9:
        return;
    }

    private final boolean zzw(Context r6, String r7, AtomicReference r8, boolean r9) {
        if (r8.get() == null) goto L10;
    L9:
        return true;
    L10:
        zzcar.zza(r8, null, r6.getClassLoader().loadClass(r7).getDeclaredMethod("getInstance", new Class[]{Context.class}).invoke(null, new Object[]{r6}));     // Catch: Exception -> L7
    L7:
        zzv("getInstance", r9);
        return false;
    }

    @Nullable
    public final String zza(Context r2) {
        if (zzp(r2) == false) goto L11;
        Object r3 = zzr("generateEventId", r2);
        if (r3 != null) goto L8;
        return null;
    L8:
        return r3.toString();
    L11:
        return null;
    }

    @Nullable
    public final String zzb(final Context r15) {
        if (zzp(r15) == true) goto L5;
        return null;
    L5:
        zzbeg r0 = zzbep.zzag;
        long r2 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).longValue();
        if (r2 >= 0) goto L10;
        return (String) zzr("getAppInstanceId", r15);
    L10:
        if (this.zzb.get() == null) goto L12;
    L16:
        Future r16 = ((ExecutorService) this.zzb.get()).submit(new zzcas(this, r15));
        return (String) r16.get(r2, TimeUnit.MILLISECONDS);
    L20:
        return "TIME_OUT";
    L19:
        return null;
    L12:
        if (ClientLibraryUtils.isPackageSide() == false) goto L14;
        zzfur r1 = zzfuu.zza();
        zzbeg r4 = zzbep.zzah;
        ExecutorService r3 = r1.zzc(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).intValue(), new zzcat(this), 2);
    L15:
        zzcar.zza(this.zzb, null, r3);
        goto L16
    L14:
        zzbeg r5 = zzbep.zzah;
        r3 = new com.yy.base.taskexecutor.hook.g(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).intValue(), 1, TimeUnit.MINUTES, new LinkedBlockingQueue(), new zzcat(this), "\u200bcom.google.android.gms.internal.ads.zzcau", "com.google.android.gms.internal.ads.zzcau#zzb");
        goto L15
    }

    public final String zzc(Context r7) {
        if (zzp(r7) == true) goto L6;
    L16:
        return "";
    L6:
        if (zzw(r7, "com.google.android.gms.measurement.AppMeasurement", this.zzf, true) == false) goto L16;
        String r3 = (String) zzs(r7, "getCurrentScreenName").invoke(this.zzf.get(), new Object[0]);     // Catch: Exception -> L15
        if (r3 != null) goto L11;
        r3 = (String) zzs(r7, "getCurrentScreenClass").invoke(this.zzf.get(), new Object[0]);     // Catch: Exception -> L15
    L11:
        if (r3 != null) goto L14;
        return "";
    L14:
        return r3;
    L15:
        zzv("getCurrentScreenName", false);
        goto L16
    }

    @Nullable
    public final String zzd(Context r3) {
        if (zzp(r3) == true) goto L6;
        return null;
    L6:
        Object r0 = this.zzc;
        monitor-enter(r0);
        String r1 = this.zzd;     // Catch: Throwable -> L15
        if (r1 == null) goto L12;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r1;
    L12:
        String r4 = (String) zzr("getGmpAppId", r3);     // Catch: Throwable -> L15
        this.zzd = r4;     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r4;
    L15:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ String zze(Context r2) throws Exception {
        return (String) zzr("getAppInstanceId", r2);
    }

    public final void zzf(Context r2, String r3) {
        if (zzp(r2) == true) goto L5;
        return;
    L5:
        zzt(r2, r3, "beginAdUnitExposure");
    }

    public final void zzg(Context r2, String r3) {
        if (zzp(r2) == true) goto L5;
        return;
    L5:
        zzt(r2, r3, "endAdUnitExposure");
    }

    public final void zzh(Context r3, String r4) {
        zzu(r3, "_aa", r4, null);
    }

    public final void zzi(Context r3, String r4) {
        zzu(r3, "_aq", r4, null);
    }

    public final void zzj(Context r5, @Nullable String r6, @Nullable Map r7) {
        Bundle r0 = new Bundle();
        if (r7 == null) goto L8;
        Iterator r1 = r7.keySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        String r2 = (String) r1.next();
        r0.putString(r2, (String) r7.get(r2));
    L8:
        zzu(r5, "_ac", r6, r0);
    }

    public final void zzk(Context r5, @Nullable String r6, @Nullable Map r7) {
        Bundle r0 = new Bundle();
        if (r7 == null) goto L8;
        Iterator r1 = r7.keySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        String r2 = (String) r1.next();
        r0.putString(r2, (String) r7.get(r2));
    L8:
        zzu(r5, "_ai", r6, r0);
    }

    public final void zzl(Context r3, String r4, String r5, String r6, int r7) {
        if (zzp(r3) == true) goto L5;
        return;
    L5:
        Bundle r0 = new Bundle();
        r0.putString("_ai", r5);
        r0.putString("reward_type", r6);
        r0.putInt("reward_value", r7);
        zzu(r3, "_ar", r4, r0);
        com.google.android.gms.ads.internal.util.zze.zza("Log a Firebase reward video event, reward type: " + r6 + ", reward value: " + r7);
    }

    public final void zzm(Context r2, com.google.android.gms.ads.internal.client.zzl r3) {
        zzbeg r4 = zzbep.zzan;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == true) goto L5;
        return;
    L5:
        if (zzp(r2) == true) goto L7;
        return;
    L7:
        if (zzq(r2) == false) goto L20;
        Object r5 = this.zzk;
        monitor-enter(r5);
        monitor-exit(r5);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public final void zzn(Context r2, com.google.android.gms.ads.internal.client.zzff r3) {
        zzcav.zzd(r2).zzb().zzc(r3);
        zzbeg r4 = zzbep.zzan;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == true) goto L5;
        return;
    L5:
        if (zzp(r2) == true) goto L7;
        return;
    L7:
        if (zzq(r2) == false) goto L20;
        Object r5 = this.zzk;
        monitor-enter(r5);
        monitor-exit(r5);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    @Deprecated
    public final void zzo(Context r10, String r11) {
        if (zzp(r10) == true) goto L6;
        return;
    L6:
        if ((r10 instanceof Activity) == true) goto L8;
        return;
    L8:
        if (zzw(r10, "com.google.firebase.analytics.FirebaseAnalytics", this.zzg, false) == false) goto L24;
        Method r1 = (Method) this.zzh.get("setCurrentScreen");
        if (r1 != null) goto L21;
        r1 = r10.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics").getDeclaredMethod("setCurrentScreen", new Class[]{Activity.class, String.class, String.class});     // Catch: Exception -> L14
        this.zzh.put("setCurrentScreen", r1);     // Catch: Exception -> L14
    L14:
        zzv("setCurrentScreen", false);
        r1 = null;
    L21:
        r1.invoke(this.zzg.get(), new Object[]{(Activity) r10, r11, r10.getPackageName()});     // Catch: Exception -> L17
        return;
    L17:
        zzv("setCurrentScreen", false);
        return;
    }

    public final boolean zzp(Context r5) {
        zzbeg r0 = zzbep.zzaa;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
    L21:
        return false;
    L5:
        if (this.zza.get() == true) goto L21;
        zzbeg r1 = zzbep.zzal;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L11;
        return true;
    L11:
        if (this.zze.get() != (-1)) goto L19;
        com.google.android.gms.ads.internal.client.zzay.zzb();
        if (com.google.android.gms.ads.internal.util.client.zzf.zzt(r5, 12451000) == true) goto L17;
        com.google.android.gms.ads.internal.client.zzay.zzb();
        if (com.google.android.gms.ads.internal.util.client.zzf.zzu(r5) == false) goto L17;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Google Play Service is out of date, the Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires updated Google Play Service.");
        this.zze.set(0);
    L17:
        this.zze.set(1);
    L19:
        if (this.zze.get() != 1) goto L21;
        return true;
    }
}
