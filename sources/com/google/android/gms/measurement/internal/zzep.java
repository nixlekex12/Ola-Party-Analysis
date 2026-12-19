package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.InstantApps;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzof;
import com.google.android.gms.internal.measurement.zzpp;
import com.google.android.gms.internal.measurement.zzpv;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzep extends zzf {
    private String zza;
    private String zzb;
    private int zzc;
    private String zzd;
    private String zze;
    private long zzf;
    private final long zzg;
    private List zzh;
    private String zzi;
    private int zzj;
    private String zzk;
    private String zzl;
    private String zzm;
    private long zzn;
    private String zzo;

    zzep(zzgi r1, long r2) {
        super(r1);
        this.zzg = r2;
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    @EnsuresNonNull
    @WorkerThread
    protected final void zzd() {
        String r0 = this.zzs.zzav().getPackageName();
        PackageManager r1 = this.zzs.zzav().getPackageManager();
        String r2 = ChangedBindAccount.PayPlatform.UNKNOWN;
        int r3 = Integer.MIN_VALUE;
        String r4 = "";
        String r6 = "unknown";
        if (r1 != null) goto L89;
        this.zzs.zzaz().zzd().zzb("PackageManager is null, app identity information might be inaccurate. appId", zzey.zzn(r0));
    L5:
        String r8 = ChangedBindAccount.PayPlatform.UNKNOWN;
    L26:
        this.zza = r0;
        this.zzd = r6;
        this.zzb = r2;
        this.zzc = r3;
        this.zze = r8;
        this.zzf = 0;
        if (TextUtils.isEmpty(this.zzs.zzw()) == false) goto L29;
    L31:
        boolean r5 = false;
    L32:
        int r7 = this.zzs.zza();
        zzey r9 = this.zzs.zzaz();
        switch(r7) {
            case 0: goto L42;
            case 1: goto L41;
            case 2: goto L40;
            case 3: goto L39;
            case 4: goto L38;
            case 5: goto L37;
            case 6: goto L36;
            case 7: goto L35;
            default: goto L34;
        };
    L34:
        zzew r10 = r9.zzi();
        String r11 = "App measurement disabled due to denied storage consent";
    L43:
        r10.zza(r11);
        this.zzk = "";
        this.zzl = "";
        this.zzs.zzax();
        if (r5 == false) goto L83;
        this.zzl = this.zzs.zzw();
    L83:
        String r12 = zzit.zzc(this.zzs.zzav(), "google_app_id", this.zzs.zzz());     // Catch: IllegalStateException -> L63
        if (true == TextUtils.isEmpty(r12)) goto L49;
        r4 = r12;
    L49:
        this.zzk = r4;     // Catch: IllegalStateException -> L63
        if (TextUtils.isEmpty(r12) == true) goto L56;
        Context r13 = this.zzs.zzav();     // Catch: IllegalStateException -> L63
        String r14 = this.zzs.zzz();     // Catch: IllegalStateException -> L63
        Preconditions.checkNotNull(r13);     // Catch: IllegalStateException -> L63
        Resources r15 = r13.getResources();     // Catch: IllegalStateException -> L63
        if (TextUtils.isEmpty(r14) == false) goto L55;
        r14 = zzga.zza(r13);     // Catch: IllegalStateException -> L63
    L55:
        this.zzl = zzga.zzb("admob_app_id", r15, r14);     // Catch: IllegalStateException -> L63
    L56:
        if (r7 != 0) goto L65;
        zzew r16 = this.zzs.zzaz().zzj();     // Catch: IllegalStateException -> L63
        String r17 = this.zza;     // Catch: IllegalStateException -> L63
        if (TextUtils.isEmpty(this.zzk) == false) goto L60;
        String r18 = this.zzl;     // Catch: IllegalStateException -> L63
    L61:
        r16.zzc("App measurement enabled for app package, google app id", r17, r18);     // Catch: IllegalStateException -> L63
        goto L65
    L60:
        r18 = this.zzk;     // Catch: IllegalStateException -> L63
    L65:
        this.zzh = null;
        this.zzs.zzax();
        List r19 = this.zzs.zzf().zzp("analytics.safelisted_events");
        if (r19 != null) goto L69;
    L77:
        this.zzh = r19;
    L78:
        if (r1 == null) goto L81;
        this.zzj = InstantApps.isInstantApp(this.zzs.zzav()) ? 1 : 0;
        return;
    L81:
        this.zzj = 0;
        return;
    L69:
        if (r19.isEmpty() == false) goto L71;
        this.zzs.zzaz().zzl().zza("Safelisted event list is empty. Ignoring");
        goto L78
    L71:
        Iterator r20 = r19.iterator();
    L73:
        if (r20.hasNext() == false) goto L77;
        String r21 = (String) r20.next();
        if (this.zzs.zzv().zzab("safelisted event", r21) == true) goto L73;
    L63:
        e = move-exception;
        this.zzs.zzaz().zzd().zzc("Fetching Google App Id failed with exception. appId", zzey.zzn(r0), e);
        goto L65
    L35:
        r10 = r9.zzi();
        r11 = "App measurement disabled via the global data collection setting";
        goto L43
    L36:
        r10 = r9.zzl();
        r11 = "App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics";
        goto L43
    L37:
        r10 = r9.zzj();
        r11 = "App measurement disabled via the init parameters";
        goto L43
    L38:
        r10 = r9.zzi();
        r11 = "App measurement disabled via the manifest";
        goto L43
    L39:
        r10 = r9.zzi();
        r11 = "App measurement disabled by setAnalyticsCollectionEnabled(false)";
        goto L43
    L40:
        r10 = r9.zzj();
        r11 = "App measurement deactivated via the init parameters";
        goto L43
    L41:
        r10 = r9.zzi();
        r11 = "App measurement deactivated via the manifest";
        goto L43
    L42:
        r10 = r9.zzj();
        r11 = "App measurement collection enabled";
        goto L43
    L29:
        if ("am".equals(this.zzs.zzx()) == false) goto L31;
        r5 = true;
        goto L32
    L89:
        r6 = r1.getInstallerPackageName(r0);     // Catch: IllegalArgumentException -> L8
    L9:
        if (r6 != null) goto L12;
        r6 = "manual_install";
    L85:
        PackageInfo r22 = r1.getPackageInfo(this.zzs.zzav().getPackageName(), 0);     // Catch: PackageManager.NameNotFoundException -> L24
        if (r22 == null) goto L5;
        CharSequence r23 = r1.getApplicationLabel(r22.applicationInfo);     // Catch: PackageManager.NameNotFoundException -> L24
        if (TextUtils.isEmpty(r23) == true) goto L20;
        r8 = r23.toString();     // Catch: PackageManager.NameNotFoundException -> L24
    L87:
        r2 = r22.versionName;     // Catch: PackageManager.NameNotFoundException -> L23
        r3 = r22.versionCode;     // Catch: PackageManager.NameNotFoundException -> L23
    L23:
        String r24 = r2;
        r2 = r8;
    L25:
        this.zzs.zzaz().zzd().zzc("Error retrieving package info. appId, appName", zzey.zzn(r0), r2);
        r8 = r2;
        r2 = r24;
        goto L26
    L20:
        r8 = ChangedBindAccount.PayPlatform.UNKNOWN;
    L24:
        r24 = ChangedBindAccount.PayPlatform.UNKNOWN;
        goto L25
    L12:
        if ("com.android.vending".equals(r6) == false) goto L85;
        r6 = "";
    L8:
        this.zzs.zzaz().zzd().zzb("Error retrieving app installer package name. appId", zzey.zzn(r0));
        goto L9
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    protected final boolean zzf() {
        return true;
    }

    @WorkerThread
    final int zzh() {
        zza();
        return this.zzj;
    }

    @WorkerThread
    final int zzi() {
        zza();
        return this.zzc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v39, types: [com.google.android.gms.measurement.internal.zzhb, com.google.android.gms.measurement.internal.zzlp] */
    /* JADX WARN: Type inference failed for: r9v40, types: [com.google.android.gms.measurement.internal.zzhb] */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v49 */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v51 */
    @WorkerThread
    final zzp zzj(String r37) {
        zzg();
        String r3 = zzl();
        String r4 = zzm();
        zza();
        String r5 = this.zzb;
        zza();
        long r6 = this.zzc;
        zza();
        Preconditions.checkNotNull(this.zzd);
        String r8 = this.zzd;
        this.zzs.zzf().zzh();
        zza();
        zzg();
        long r9 = this.zzf;
        long r10 = r9;
        if (r9 != 0) goto L23;
        ?? r11 = this.zzs.zzv();
        Context r0 = this.zzs.zzav();
        String r12 = this.zzs.zzav().getPackageName();
        r11.zzg();
        Preconditions.checkNotNull(r0);
        Preconditions.checkNotEmpty(r12);
        PackageManager r13 = r0.getPackageManager();
        MessageDigest r14 = zzlp.zzF();
        long r15 = -1;
        r15 = -1;
        if (r14 != null) goto L8;
        r11.zzs.zzaz().zzd().zza("Could not get MD5 instance");
    L7:
        long r16 = r15;
    L22:
        this.zzf = r16;
        r10 = r16;
        goto L23
    L8:
        if (r13 != null) goto L84;
    L21:
        r16 = 0;
        goto L22
    L84:
    L19:
        e = move-exception;
        r11.zzs.zzaz().zzd().zzb("Package name not found", e);
        goto L21
    L10:
        if (r11.zzag(r0, r12) == true) goto L18;
        Signature[] r1 = Wrappers.packageManager(r0).getPackageInfo(r11.zzs.zzav().getPackageName(), 64).signatures;     // Catch: PackageManager.NameNotFoundException -> L19
        if (r1 != null) goto L14;
    L16:
        r11.zzs.zzaz().zzk().zza("Could not get signatures");     // Catch: PackageManager.NameNotFoundException -> L19
        r11 = r11;
    L83:
        goto L7
    L14:
        if (r1.length <= 0) goto L16;
        long r17 = zzlp.zzp(r14.digest(r1[0].toByteArray()));     // Catch: PackageManager.NameNotFoundException -> L19
        r15 = r17;
        r11 = r17;
        goto L83
    L18:
        r15 = 0;
        r11 = r11;
    L23:
        long r18 = r10;
        boolean r2 = this.zzs.zzJ();
        boolean r19 = !this.zzs.zzm().zzk;
        zzg();
        if (this.zzs.zzJ() == true) goto L26;
    L25:
        String r20 = null;
    L42:
        zzgi r21 = this.zzs;
        long r110 = r21.zzm().zzc.zza();
        if (r110 != 0) goto L45;
        long r22 = r21.zzc;
    L46:
        zza();
        int r111 = this.zzj;
        boolean r24 = this.zzs.zzf().zzr();
        zzfn r7 = this.zzs.zzm();
        r7.zzg();
        boolean r25 = r7.zza().getBoolean("deferred_analytics_collection", false);
        zza();
        String r23 = this.zzl;
        Boolean r26 = this.zzs.zzf().zzk("google_analytics_default_allow_ad_personalization_signals");
        if (r26 != null) goto L49;
        Boolean r27 = null;
    L50:
        long r28 = this.zzg;
        List r29 = this.zzh;
        String r30 = this.zzs.zzm().zzc().zzh();
        if (this.zzi != null) goto L58;
        if (this.zzs.zzf().zzs(null, zzel.zzaN) == false) goto L55;
        String r31 = this.zzs.zzv().zzC();
    L56:
        this.zzi = r31;
        goto L58
    L55:
        r31 = "";
    L58:
        String r32 = this.zzi;
        zzpp.zzc();
        if (this.zzs.zzf().zzs(null, zzel.zzaI) == false) goto L74;
        zzg();
        if (this.zzn != 0) goto L63;
        String r112 = r32;
    L71:
        if (this.zzm != null) goto L73;
        zzo();
    L73:
        String r33 = this.zzm;
    L76:
        return new zzp(r3, r4, r5, r6, r8, 61000, r18, r37, r2, r19, r20, 0, r22, r111, r24, r25, r23, r27, r28, r29, null, r30, r112, r33);
    L63:
        r112 = r32;
        long r34 = this.zzs.zzaw().currentTimeMillis() - this.zzn;
        if (this.zzm == null) goto L71;
        if (r34 <= 86400000) goto L71;
        if (this.zzo != null) goto L71;
        zzo();
        goto L71
    L74:
        r112 = r32;
        r33 = null;
        goto L76
    L49:
        r27 = Boolean.valueOf(!r26.booleanValue());
        goto L50
    L45:
        r22 = Math.min(r21.zzc, r110);
        goto L46
    L26:
        zzpv.zzc();
        if (this.zzs.zzf().zzs(null, zzel.zzab) == false) goto L77;
        this.zzs.zzaz().zzj().zza("Disabled IID for tests.");
        goto L25
    L77:
        Class<?> r35 = this.zzs.zzav().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");     // Catch: ClassNotFoundException -> L40
        if (r35 == null) goto L25;
        Object r113 = r35.getDeclaredMethod("getInstance", new Class[]{Context.class}).invoke(null, new Object[]{this.zzs.zzav()});     // Catch: Exception -> L38
        if (r113 == null) goto L41;
        r20 = (String) r35.getDeclaredMethod("getFirebaseInstanceId", new Class[0]).invoke(r113, new Object[0]);     // Catch: Exception -> L37
    L37:
        zzew r36 = this.zzs.zzaz().zzl();
        String r114 = "Failed to retrieve Firebase Instance Id";
    L39:
        r36.zza(r114);
    L38:
        r36 = this.zzs.zzaz().zzm();
        r114 = "Failed to obtain Firebase Analytics instance";
    L41:
        r20 = null;
        goto L42
    }

    @WorkerThread
    final String zzk() {
        zza();
        return this.zzl;
    }

    @WorkerThread
    final String zzl() {
        zza();
        Preconditions.checkNotNull(this.zza);
        return this.zza;
    }

    @WorkerThread
    final String zzm() {
        zzof.zzc();
        if (this.zzs.zzf().zzs(null, zzel.zzal) == false) goto L5;
        zzg();
    L5:
        zza();
        Preconditions.checkNotNull(this.zzk);
        return this.zzk;
    }

    @WorkerThread
    final List zzn() {
        return this.zzh;
    }

    @WorkerThread
    final void zzo() {
        zzg();
        if (this.zzs.zzm().zzc().zzi(zzag.zzb) == true) goto L5;
        this.zzs.zzaz().zzc().zza("Analytics Storage consent is not granted");
        String r0 = null;
    L6:
        zzew r3 = this.zzs.zzaz().zzc();
        Object[] r2 = new Object[1];
        if (r0 != null) goto L9;
        String r4 = "null";
    L10:
        r2[0] = r4;
        r3.zza(String.format("Resetting session stitching token to %s", r2));
        this.zzm = r0;
        this.zzn = this.zzs.zzaw().currentTimeMillis();
        return;
    L9:
        r4 = "not null";
        goto L10
    L5:
        byte[] r1 = new byte[16];
        this.zzs.zzv().zzG().nextBytes(r1);
        r0 = String.format(Locale.US, "%032x", new Object[]{new BigInteger(1, r1)});
        goto L6
    }

    final boolean zzp(String r3) {
        String r0 = this.zzo;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        this.zzo = r3;
        return r1;
    L5:
        if (r0.equals(r3) == true) goto L7;
        r1 = true;
        goto L7
    }
}
