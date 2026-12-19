package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzoc;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.checkerframework.dataflow.qual.Pure;
import org.checkerframework.dataflow.qual.SideEffectFree;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgi implements zzhd {
    private static volatile zzgi zzd;
    private zzep zzA;
    private boolean zzB;
    private Boolean zzC;
    private long zzD;
    private volatile Boolean zzE;
    private volatile boolean zzF;
    private int zzG;
    private final AtomicInteger zzH;

    @VisibleForTesting
    protected Boolean zza;

    @VisibleForTesting
    protected Boolean zzb;

    @VisibleForTesting
    final long zzc;
    private final Context zze;
    private final String zzf;
    private final String zzg;
    private final String zzh;
    private final boolean zzi;
    private final zzaa zzj;
    private final zzaf zzk;
    private final zzfn zzl;
    private final zzey zzm;
    private final zzgf zzn;
    private final zzkr zzo;
    private final zzlp zzp;
    private final zzet zzq;
    private final Clock zzr;
    private final zzjb zzs;
    private final zzin zzt;
    private final zzd zzu;
    private final zzir zzv;
    private final String zzw;
    private zzer zzx;
    private zzkb zzy;
    private zzap zzz;

    zzgi(zzhl r10) {
        boolean r1 = false;
        this.zzH = new AtomicInteger(0);
        Preconditions.checkNotNull(r10);
        Context r0 = r10.zza;
        zzaa r2 = new zzaa(r0);
        this.zzj = r2;
        zzei.zza = r2;
        this.zze = r0;
        this.zzf = r10.zzb;
        this.zzg = r10.zzc;
        this.zzh = r10.zzd;
        this.zzi = r10.zzh;
        this.zzE = r10.zze;
        this.zzw = r10.zzj;
        this.zzF = true;
        com.google.android.gms.internal.measurement.zzcl r3 = r10.zzg;
        if (r3 == null) goto L12;
        Bundle r4 = r3.zzg;
        if (r4 == null) goto L12;
        Object r5 = r4.get("measurementEnabled");
        if ((r5 instanceof Boolean) == false) goto L9;
        this.zza = (Boolean) r5;
    L9:
        Object r6 = r3.zzg.get("measurementDeactivated");
        if ((r6 instanceof Boolean) == false) goto L12;
        this.zzb = (Boolean) r6;
    L12:
        com.google.android.gms.internal.measurement.zzhy.zze(r0);
        Clock r7 = DefaultClock.getInstance();
        this.zzr = r7;
        Long r8 = r10.zzi;
        if (r8 == null) goto L15;
        long r9 = r8.longValue();
    L16:
        this.zzc = r9;
        this.zzk = new zzaf(this);
        zzfn r11 = new zzfn(this);
        r11.zzv();
        this.zzl = r11;
        zzey r12 = new zzey(this);
        r12.zzv();
        this.zzm = r12;
        zzlp r13 = new zzlp(this);
        r13.zzv();
        this.zzp = r13;
        this.zzq = new zzet(new zzhk(r10, this));
        this.zzu = new zzd(this);
        zzjb r14 = new zzjb(this);
        r14.zzb();
        this.zzs = r14;
        zzin r15 = new zzin(this);
        r15.zzb();
        this.zzt = r15;
        zzkr r16 = new zzkr(this);
        r16.zzb();
        this.zzo = r16;
        zzir r17 = new zzir(this);
        r17.zzv();
        this.zzv = r17;
        zzgf r18 = new zzgf(this);
        r18.zzv();
        this.zzn = r18;
        com.google.android.gms.internal.measurement.zzcl r19 = r10.zzg;
        if (r19 != null) goto L19;
    L21:
        r1 = true;
    L23:
        if ((r0.getApplicationContext() instanceof Application) == false) goto L31;
        zzin r20 = zzq();
        if ((r20.zzs.zze.getApplicationContext() instanceof Application) == false) goto L33;
        Application r21 = (Application) r20.zzs.zze.getApplicationContext();
        if (r20.zza != null) goto L29;
        r20.zza = new zzim(r20, null);
    L29:
        if (r1 == false) goto L33;
        r21.unregisterActivityLifecycleCallbacks(r20.zza);
        r21.registerActivityLifecycleCallbacks(r20.zza);
        zzew r22 = r20.zzs.zzaz().zzj();
        String r23 = "Registered activity lifecycle callback";
    L32:
        r22.zza(r23);
    L33:
        r18.zzp(new zzgh(this, r10));
        return;
    L31:
        r22 = zzaz().zzk();
        r23 = "Application context is not an Application";
        goto L32
    L19:
        if (r19.zzb == 0) goto L21;
    L15:
        r9 = r7.currentTimeMillis();
        goto L16
    }

    static /* bridge */ /* synthetic */ void zzA(zzgi r3, zzhl r4) {
        r3.zzaA().zzg();
        r3.zzk.zzn();
        zzap r0 = new zzap(r3);
        r0.zzv();
        r3.zzz = r0;
        zzep r1 = new zzep(r3, r4.zzf);
        r1.zzb();
        r3.zzA = r1;
        zzer r5 = new zzer(r3);
        r5.zzb();
        r3.zzx = r5;
        zzkb r6 = new zzkb(r3);
        r6.zzb();
        r3.zzy = r6;
        r3.zzp.zzw();
        r3.zzl.zzw();
        r3.zzA.zzc();
        zzew r7 = r3.zzaz().zzi();
        r3.zzk.zzh();
        r7.zzb("App measurement initialized, version", 61000L);
        r3.zzaz().zzi().zza("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String r8 = r1.zzl();
        if (TextUtils.isEmpty(r3.zzf) == true) goto L5;
    L8:
        r3.zzaz().zzc().zza("Debug-level message logging enabled");
        if (r3.zzG == r3.zzH.get()) goto L11;
        r3.zzaz().zzd().zzc("Not all components initialized", Integer.valueOf(r3.zzG), Integer.valueOf(r3.zzH.get()));
    L11:
        r3.zzB = true;
        return;
    L5:
        if (r3.zzv().zzae(r8) == false) goto L7;
        r3.zzaz().zzi().zza("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
        goto L8
    L7:
        r3.zzaz().zzi().zza("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(r8)));
        goto L8
    }

    static final void zzO() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    private static final void zzP(zzhb r1) {
        if (r1 == null) goto L5;
        return;
    L5:
        throw new IllegalStateException("Component not created");
    }

    private static final void zzQ(zzf r2) {
        if (r2 == null) goto L9;
        if (r2.zze() == false) goto L7;
        return;
    L7:
        throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(r2.getClass())));
    L9:
        throw new IllegalStateException("Component not created");
    }

    private static final void zzR(zzhc r2) {
        if (r2 == null) goto L9;
        if (r2.zzx() == false) goto L7;
        return;
    L7:
        throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(r2.getClass())));
    L9:
        throw new IllegalStateException("Component not created");
    }

    public static zzgi zzp(Context r12, com.google.android.gms.internal.measurement.zzcl r13, Long r14) {
        if (r13 != null) goto L4;
    L8:
        Preconditions.checkNotNull(r12);
        Preconditions.checkNotNull(r12.getApplicationContext());
        if (zzd == null) goto L11;
        if (r13 == null) goto L26;
        Bundle r15 = r13.zzg;
        if (r15 == null) goto L26;
        if (r15.containsKey("dataCollectionDefaultEnabled") == false) goto L26;
        Preconditions.checkNotNull(zzd);
        zzgi r16 = zzd;
        r16.zzE = Boolean.valueOf(r13.zzg.getBoolean("dataCollectionDefaultEnabled"));
    L26:
        Preconditions.checkNotNull(zzd);
        return zzd;
    L11:
        monitor-enter(zzgi.class);
    L17:
        th = move-exception;
        throw th;
    L13:
        if (zzd != null) goto L15;
        zzd = new zzgi(new zzhl(r12, r13, r14));     // Catch: Throwable -> L17
    L15:
        monitor-exit(zzgi.class);     // Catch: Throwable -> L17
        goto L26
    L4:
        if (r13.zze != null) goto L6;
    L7:
        r13 = new com.google.android.gms.internal.measurement.zzcl(r13.zza, r13.zzb, r13.zzc, r13.zzd, null, null, r13.zzg, null);
        goto L8
    L6:
        if (r13.zzf != null) goto L8;
        goto L7
    }

    final void zzB() {
        this.zzH.incrementAndGet();
    }

    final /* synthetic */ void zzC(String r7, int r8, Throwable r9, byte[] r10, Map r11) {
        if (r8 != 200) goto L5;
    L8:
        if (r9 != null) goto L43;
        zzm().zzm.zza(true);
        if (r10 != null) goto L12;
    L41:
        zzaz().zzc().zza("Deferred Deep Link response empty.");
        return;
    L12:
        if (r10.length == 0) goto L41;
        JSONObject r12 = new JSONObject(new String(r10));     // Catch: JSONException -> L38
        String r13 = r12.optString("deeplink", "");     // Catch: JSONException -> L38
        String r14 = r12.optString("gclid", "");     // Catch: JSONException -> L38
        double r2 = r12.optDouble("timestamp", 0.0d);     // Catch: JSONException -> L38
        if (TextUtils.isEmpty(r13) == false) goto L19;
        zzaz().zzc().zza("Deferred Deep Link is empty.");     // Catch: JSONException -> L38
        return;
    L19:
        zzlp r15 = zzv();     // Catch: JSONException -> L38
        zzgi r0 = r15.zzs;     // Catch: JSONException -> L38
        if (TextUtils.isEmpty(r13) == true) goto L36;
        List<ResolveInfo> r16 = r15.zzs.zze.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(r13)), 0);     // Catch: JSONException -> L38
        if (r16 == null) goto L36;
        if (r16.isEmpty() == true) goto L36;
        Bundle r17 = new Bundle();     // Catch: JSONException -> L38
        r17.putString("gclid", r14);     // Catch: JSONException -> L38
        r17.putString("_cis", "ddp");     // Catch: JSONException -> L38
        this.zzt.zzH("auto", "_cmp", r17);     // Catch: JSONException -> L38
        zzlp r18 = zzv();     // Catch: JSONException -> L38
        if (TextUtils.isEmpty(r13) == true) goto L49;
        SharedPreferences.Editor r19 = r18.zzs.zze.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();     // Catch: RuntimeException -> L33 JSONException -> L38
        r19.putString("deeplink", r13);     // Catch: RuntimeException -> L33 JSONException -> L38
        r19.putLong("timestamp", Double.doubleToRawLongBits(r2));     // Catch: RuntimeException -> L33 JSONException -> L38
        if (r19.commit() == false) goto L48;
        Intent r20 = new Intent("android.google.analytics.action.DEEPLINK_ACTION");     // Catch: JSONException -> L38
        r18.zzs.zze.sendBroadcast(r20);     // Catch: JSONException -> L38
        return;
    L48:
        return;
    L33:
        e = move-exception;
        r18.zzs.zzaz().zzd().zzb("Failed to persist Deferred Deep Link. exception", e);     // Catch: JSONException -> L38
        return;
    L49:
        return;
    L36:
        zzaz().zzk().zzc("Deferred Deep Link validation failed. gclid, deep link", r14, r13);     // Catch: JSONException -> L38
        return;
    L38:
        e = move-exception;
        zzaz().zzd().zzb("Failed to parse the Deferred Deep Link response. exception", e);
        return;
    L43:
        zzaz().zzk().zzc("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(r8), r9);
        return;
    L5:
        if (r8 == 204) goto L8;
        if (r8 != 304) goto L43;
        r8 = 304;
        goto L8
    }

    final void zzD() {
        this.zzG++;
    }

    @WorkerThread
    public final void zzE() {
        zzaA().zzg();
        zzR(zzr());
        String r0 = zzh().zzl();
        Pair r1 = zzm().zzb(r0);
        if (this.zzk.zzr() == true) goto L5;
    L23:
        zzaz().zzc().zza("ADID unavailable to retrieve Deferred Deep Link. Skipping");
        return;
    L5:
        if (((Boolean) r1.second).booleanValue() == true) goto L23;
        if (TextUtils.isEmpty((CharSequence) r1.first) == true) goto L23;
        zzir r2 = zzr();
        r2.zzu();
        ConnectivityManager r3 = (ConnectivityManager) r2.zzs.zze.getSystemService("connectivity");
        NetworkInfo r4 = null;
        if (r3 != null) goto L25;
    L14:
        if (r4 != null) goto L16;
    L21:
        zzaz().zzk().zza("Network is not available for Deferred Deep Link request. Skipping");
        return;
    L16:
        if (r4.isConnected() == false) goto L21;
        zzlp r5 = zzv();
        zzh().zzs.zzk.zzh();
        URL r6 = r5.zzE(61000, r0, (String) r1.first, zzm().zzn.zza() - 1);
        if (r6 == null) goto L27;
        zzir r7 = zzr();
        zzgg r8 = new zzgg(this);
        r7.zzg();
        r7.zzu();
        Preconditions.checkNotNull(r6);
        Preconditions.checkNotNull(r8);
        r7.zzs.zzaA().zzo(new zziq(r7, r0, r6, null, null, r8, null));
        return;
    L27:
        return;
    L25:
        r4 = r3.getActiveNetworkInfo();     // Catch: SecurityException -> L13
        goto L14
    }

    @WorkerThread
    final void zzF(boolean r1) {
        this.zzE = Boolean.valueOf(r1);
    }

    @WorkerThread
    public final void zzG(boolean r2) {
        zzaA().zzg();
        this.zzF = r2;
    }

    @WorkerThread
    protected final void zzH(com.google.android.gms.internal.measurement.zzcl r11) {
        zzaA().zzg();
        zzah r0 = zzm().zzc();
        zzfn r1 = zzm();
        zzgi r2 = r1.zzs;
        r1.zzg();
        int r3 = 100;
        int r4 = r1.zza().getInt("consent_source", 100);
        zzaf r5 = this.zzk;
        zzgi r6 = r5.zzs;
        Boolean r7 = r5.zzk("google_analytics_default_allow_ad_storage");
        zzaf r8 = this.zzk;
        zzgi r9 = r8.zzs;
        Boolean r10 = r8.zzk("google_analytics_default_allow_analytics_storage");
        if (r7 != null) goto L6;
        if (r10 != null) goto L6;
    L9:
        if (TextUtils.isEmpty(zzh().zzm()) == true) goto L20;
        if (r4 == 0) goto L18;
        if (r4 == 30) goto L18;
        if (r4 == 10) goto L18;
        if (r4 == 30) goto L18;
        if (r4 == 30) goto L18;
        if (r4 != 40) goto L20;
    L18:
        zzq().zzT(zzah.zza, -10, this.zzc);
    L29:
        zzah r12 = null;
    L30:
        if (r12 == null) goto L32;
        zzq().zzT(r12, r3, this.zzc);
        r0 = r12;
    L32:
        zzq().zzX(r0);
        if (zzm().zzc.zza() != 0) goto L35;
        zzaz().zzj().zzb("Persisting first open", Long.valueOf(this.zzc));
        zzm().zzc.zzb(this.zzc);
    L35:
        zzq().zzb.zzc();
        if (zzM() == true) goto L57;
        if (zzJ() == true) goto L40;
    L90:
        zzm().zzi.zza(true);
        return;
    L40:
        if (zzv().zzad("android.permission.INTERNET") == true) goto L43;
        zzaz().zzd().zza("App is missing INTERNET permission");
    L43:
        if (zzv().zzad("android.permission.ACCESS_NETWORK_STATE") == true) goto L46;
        zzaz().zzd().zza("App is missing ACCESS_NETWORK_STATE permission");
    L46:
        if (Wrappers.packageManager(this.zze).isCallerInstantApp() == false) goto L48;
    L55:
        zzaz().zzd().zza("Uploading is not possible. App measurement disabled");
        goto L90
    L48:
        if (this.zzk.zzx() == true) goto L55;
        if (zzlp.zzaj(this.zze) == true) goto L53;
        zzaz().zzd().zza("AppMeasurementReceiver not registered/enabled");
    L53:
        if (zzlp.zzak(this.zze, false) == true) goto L55;
        zzaz().zzd().zza("AppMeasurementService not registered/enabled");
        goto L55
    L57:
        if (TextUtils.isEmpty(zzh().zzm()) == true) goto L59;
    L60:
        zzlp r13 = zzv();
        String r14 = zzh().zzm();
        zzfn r15 = zzm();
        r15.zzg();
        String r16 = r15.zza().getString("gmp_app_id", null);
        String r17 = zzh().zzk();
        zzfn r18 = zzm();
        r18.zzg();
        if (r13.zzan(r14, r16, r17, r18.zza().getString("admob_app_id", null)) == false) goto L66;
        zzaz().zzi().zza("Rechecking which service to use due to a GMP App Id change");
        zzfn r19 = zzm();
        r19.zzg();
        Boolean r20 = r19.zzd();
        SharedPreferences.Editor r21 = r19.zza().edit();
        r21.clear();
        r21.apply();
        if (r20 == null) goto L65;
        r19.zzh(r20);
    L65:
        zzi().zzj();
        this.zzy.zzs();
        this.zzy.zzr();
        zzm().zzc.zzb(this.zzc);
        zzm().zze.zzb(null);
    L66:
        zzfn r110 = zzm();
        String r22 = zzh().zzm();
        r110.zzg();
        SharedPreferences.Editor r111 = r110.zza().edit();
        r111.putString("gmp_app_id", r22);
        r111.apply();
        zzfn r112 = zzm();
        String r23 = zzh().zzk();
        r112.zzg();
        SharedPreferences.Editor r113 = r112.zza().edit();
        r113.putString("admob_app_id", r23);
        r113.apply();
    L68:
        if (zzm().zzc().zzi(zzag.zzb) == true) goto L70;
        zzm().zze.zzb(null);
    L70:
        zzq().zzP(zzm().zze.zza());
        zzoc.zzc();
        if (this.zzk.zzs(null, zzel.zzad) == false) goto L79;
        zzv().zzs.zze.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");     // Catch: ClassNotFoundException -> L75
    L76:
        if (TextUtils.isEmpty(zzm().zzo.zza()) == true) goto L79;
        zzaz().zzk().zza("Remote config removed with active feature rollouts");
        zzm().zzo.zzb(null);
    L79:
        if (TextUtils.isEmpty(zzh().zzm()) == true) goto L81;
    L82:
        boolean r114 = zzJ();
        if (zzm().zzj() == false) goto L85;
    L87:
        if (r114 == false) goto L89;
        zzq().zzz();
    L89:
        zzu().zza.zza();
        zzt().zzu(new AtomicReference());
        zzt().zzH(zzm().zzr.zza());
        goto L90
    L85:
        if (this.zzk.zzv() == true) goto L87;
        zzm().zzi(!r114);
        goto L87
    L81:
        if (TextUtils.isEmpty(zzh().zzk()) == true) goto L90;
    L59:
        if (TextUtils.isEmpty(zzh().zzk()) == true) goto L68;
    L20:
        if (TextUtils.isEmpty(zzh().zzm()) == false) goto L29;
        if (r11 == null) goto L29;
        if (r11.zzg == null) goto L29;
        if (zzm().zzl(30) == false) goto L29;
        r12 = zzah.zza(r11.zzg);
        if (r12.equals(zzah.zza) == true) goto L29;
        r3 = 30;
    L6:
        if (zzm().zzl(-10) == false) goto L9;
        r12 = new zzah(r7, r10);
        r3 = -10;
        goto L30
    }

    @WorkerThread
    public final boolean zzI() {
        if (this.zzE != null) goto L5;
        return false;
    L5:
        if (this.zzE.booleanValue() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @WorkerThread
    public final boolean zzJ() {
        if (zza() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @WorkerThread
    public final boolean zzK() {
        zzaA().zzg();
        return this.zzF;
    }

    @Pure
    public final boolean zzL() {
        return TextUtils.isEmpty(this.zzf);
    }

    @WorkerThread
    protected final boolean zzM() {
        if (this.zzB == false) goto L38;
        zzaA().zzg();
        Boolean r0 = this.zzC;
        if (r0 != null) goto L7;
    L12:
        this.zzD = this.zzr.elapsedRealtime();
        boolean r1 = true;
        if (zzv().zzad("android.permission.INTERNET") == true) goto L15;
    L25:
        boolean r2 = false;
    L26:
        Boolean r3 = Boolean.valueOf(r2);
        this.zzC = r3;
        if (r3.booleanValue() == true) goto L29;
    L36:
        return this.zzC.booleanValue();
    L29:
        if (zzv().zzX(zzh().zzm(), zzh().zzk()) == false) goto L31;
    L34:
        this.zzC = Boolean.valueOf(r1);
        goto L36
    L31:
        if (TextUtils.isEmpty(zzh().zzk()) == false) goto L34;
        r1 = false;
        goto L34
    L15:
        if (zzv().zzad("android.permission.ACCESS_NETWORK_STATE") == false) goto L25;
        if (Wrappers.packageManager(this.zze).isCallerInstantApp() == false) goto L19;
    L24:
        r2 = true;
        goto L26
    L19:
        if (this.zzk.zzx() == true) goto L24;
        if (zzlp.zzaj(this.zze) == false) goto L25;
        if (zzlp.zzak(this.zze, false) == false) goto L25;
    L7:
        if (this.zzD == 0) goto L12;
        if (r0.booleanValue() == true) goto L36;
        if (Math.abs(this.zzr.elapsedRealtime() - this.zzD) <= 1000) goto L36;
    L38:
        throw new IllegalStateException("AppMeasurement is not initialized");
    }

    @Pure
    public final boolean zzN() {
        return this.zzi;
    }

    @WorkerThread
    public final int zza() {
        zzaA().zzg();
        if (this.zzk.zzv() == false) goto L6;
        return 1;
    L6:
        Boolean r0 = this.zzb;
        if (r0 != null) goto L9;
    L13:
        zzaA().zzg();
        if (this.zzF == true) goto L17;
        return 8;
    L17:
        Boolean r1 = zzm().zzd();
        if (r1 != null) goto L20;
        zzaf r2 = this.zzk;
        zzaa r3 = r2.zzs.zzj;
        Boolean r4 = r2.zzk("firebase_analytics_collection_enabled");
        if (r4 != null) goto L27;
        Boolean r5 = this.zza;
        if (r5 == null) goto L39;
        if (r5.booleanValue() == false) goto L36;
        return 0;
    L36:
        return 5;
    L39:
        if (this.zzE != null) goto L41;
        return 0;
    L41:
        if (this.zzE.booleanValue() == false) goto L43;
        return 0;
    L43:
        return 7;
    L27:
        if (r4.booleanValue() == false) goto L29;
        return 0;
    L29:
        return 4;
    L20:
        if (r1.booleanValue() == false) goto L22;
        return 0;
    L22:
        return 3;
    L9:
        if (r0.booleanValue() == false) goto L13;
        return 2;
    }

    @Override // com.google.android.gms.measurement.internal.zzhd
    @Pure
    public final zzgf zzaA() {
        zzR(this.zzn);
        return this.zzn;
    }

    @Override // com.google.android.gms.measurement.internal.zzhd
    @Pure
    public final Context zzav() {
        return this.zze;
    }

    @Override // com.google.android.gms.measurement.internal.zzhd
    @Pure
    public final Clock zzaw() {
        return this.zzr;
    }

    @Override // com.google.android.gms.measurement.internal.zzhd
    @Pure
    public final zzaa zzax() {
        return this.zzj;
    }

    @Override // com.google.android.gms.measurement.internal.zzhd
    @Pure
    public final zzey zzaz() {
        zzR(this.zzm);
        return this.zzm;
    }

    @Pure
    public final zzd zzd() {
        zzd r0 = this.zzu;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Component not created");
    }

    @Pure
    public final zzaf zzf() {
        return this.zzk;
    }

    @Pure
    public final zzap zzg() {
        zzR(this.zzz);
        return this.zzz;
    }

    @Pure
    public final zzep zzh() {
        zzQ(this.zzA);
        return this.zzA;
    }

    @Pure
    public final zzer zzi() {
        zzQ(this.zzx);
        return this.zzx;
    }

    @Pure
    public final zzet zzj() {
        return this.zzq;
    }

    public final zzey zzl() {
        zzey r0 = this.zzm;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.zzx() == false) goto L9;
        return r0;
    L9:
        return null;
    }

    @Pure
    public final zzfn zzm() {
        zzP(this.zzl);
        return this.zzl;
    }

    @SideEffectFree
    final zzgf zzo() {
        return this.zzn;
    }

    @Pure
    public final zzin zzq() {
        zzQ(this.zzt);
        return this.zzt;
    }

    @Pure
    public final zzir zzr() {
        zzR(this.zzv);
        return this.zzv;
    }

    @Pure
    public final zzjb zzs() {
        zzQ(this.zzs);
        return this.zzs;
    }

    @Pure
    public final zzkb zzt() {
        zzQ(this.zzy);
        return this.zzy;
    }

    @Pure
    public final zzkr zzu() {
        zzQ(this.zzo);
        return this.zzo;
    }

    @Pure
    public final zzlp zzv() {
        zzP(this.zzp);
        return this.zzp;
    }

    @Pure
    public final String zzw() {
        return this.zzf;
    }

    @Pure
    public final String zzx() {
        return this.zzg;
    }

    @Pure
    public final String zzy() {
        return this.zzh;
    }

    @Pure
    public final String zzz() {
        return this.zzw;
    }
}
