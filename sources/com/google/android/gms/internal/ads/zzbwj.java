package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.wrappers.Wrappers;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.ParametersAreNonnullByDefault;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzbwj implements zzbwl {

    @VisibleForTesting
    public static zzbwl zza;

    @VisibleForTesting
    static zzbwl zzb;

    @VisibleForTesting
    static zzbwl zzc;

    @VisibleForTesting
    static Boolean zzd;
    private static final Object zze = null;
    private final Object zzf;
    private final Context zzg;
    private final WeakHashMap zzh;
    private final ExecutorService zzi;
    private final VersionInfoParcel zzj;
    private final PackageInfo zzk;
    private final String zzl;
    private final String zzm;
    private final AtomicBoolean zzn;
    private boolean zzo;

    static {
        zze = new Object();
    }

    protected zzbwj(Context r3, VersionInfoParcel r4) {
        this.zzf = new Object();
        this.zzh = new WeakHashMap();
        zzfuu.zza();
        this.zzi = Executors.unconfigurableExecutorService(com.yy.base.taskexecutor.hook.a.b("\u200bcom.google.android.gms.internal.ads.zzbwj", "com.google.android.gms.internal.ads.zzbwj#<init>"));
        this.zzn = new AtomicBoolean();
        if (r3.getApplicationContext() == null) goto L5;
        r3 = r3.getApplicationContext();
    L5:
        this.zzg = r3;
        this.zzj = r4;
        String r0 = null;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzhS)).booleanValue() == false) goto L15;
        Handler r5 = com.google.android.gms.ads.internal.util.client.zzf.zza;
        if (r3 == null) goto L15;
        if (r3.getApplicationInfo() == null) goto L15;
        PackageInfo r6 = Wrappers.packageManager(r3).getPackageInfo(r3.getApplicationInfo().packageName, 0);     // Catch: PackageManager.NameNotFoundException -> L14
    L16:
        this.zzk = r6;
        zzbeg r7 = zzbep.zzhQ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == false) goto L19;
        String r8 = Locale.getDefault().getCountry();
    L20:
        this.zzl = r8;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == false) goto L30;
        Context r9 = this.zzg;
        Handler r10 = com.google.android.gms.ads.internal.util.client.zzf.zza;
        if (r9 != null) goto L34;
    L31:
        this.zzm = r0;
        return;
    L34:
        PackageInfo r11 = Wrappers.packageManager(r9).getPackageInfo("com.android.vending", TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L33
        if (r11 == null) goto L31;
        r0 = Integer.toString(r11.versionCode);     // Catch: PackageManager.NameNotFoundException -> L33
        goto L31
    L30:
        r0 = "unknown";
        goto L31
    L19:
        r8 = "unknown";
    L15:
        r6 = null;
        goto L16
    }

    protected zzbwj(Context r1, VersionInfoParcel r2, boolean r3) {
        this(r1, r2);
        this.zzo = true;
    }

    public static zzbwl zza(Context r3) {
        Object r0 = zze;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (zza == null) goto L7;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return zza;
    L7:
        if (zzl() == false) goto L9;
        zza = new zzbwj(r3, VersionInfoParcel.forPackage());     // Catch: Throwable -> L13
        goto L10
    L9:
        zza = new zzbwk();     // Catch: Throwable -> L13
        goto L10
    }

    public static zzbwl zzb(Context r5, VersionInfoParcel r6) {
        Object r0 = zze;
        monitor-enter(r0);
    L23:
        th = move-exception;
        throw th;
    L5:
        if (zzc != null) goto L20;
        boolean r2 = false;
        if (((Boolean) zzbgc.zzc.zze()).booleanValue() == false) goto L14;
        zzbeg r1 = zzbep.zzhM;     // Catch: Throwable -> L23
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L11;
    L12:
        r2 = true;
        goto L14
    L11:
        if (((Boolean) zzbgc.zza.zze()).booleanValue() == true) goto L12;
    L14:
        if (zzl() == false) goto L17;
        zzbwj r3 = new zzbwj(r5, r6);     // Catch: Throwable -> L23
        r3.zzk();     // Catch: Throwable -> L23
        r3.zzj();     // Catch: Throwable -> L23
    L16:
        zzc = r3;     // Catch: Throwable -> L23
        goto L20
    L17:
        if (r2 == false) goto L19;
        r3 = new zzbwj(r5, r6, true);     // Catch: Throwable -> L23
        r3.zzk();     // Catch: Throwable -> L23
        r3.zzj();     // Catch: Throwable -> L23
        goto L16
    L19:
        zzc = new zzbwk();     // Catch: Throwable -> L23
    L20:
        monitor-exit(r0);     // Catch: Throwable -> L23
        return zzc;
    }

    public static zzbwl zzc(Context r3) {
        Object r0 = zze;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (zzb != null) goto L12;
        zzbeg r1 = zzbep.zzhN;     // Catch: Throwable -> L15
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L11;
        zzbeg r2 = zzbep.zzhM;     // Catch: Throwable -> L15
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == true) goto L11;
        zzb = new zzbwj(r3, VersionInfoParcel.forPackage());     // Catch: Throwable -> L15
    L11:
        zzb = new zzbwk();     // Catch: Throwable -> L15
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return zzb;
    }

    public static zzbwl zzd(Context r3, VersionInfoParcel r4) {
        Object r0 = zze;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (zzb != null) goto L12;
        zzbeg r1 = zzbep.zzhN;     // Catch: Throwable -> L15
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L11;
        zzbeg r2 = zzbep.zzhM;     // Catch: Throwable -> L15
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == true) goto L11;
        zzb = new zzbwj(r3, r4);     // Catch: Throwable -> L15
    L11:
        zzb = new zzbwk();     // Catch: Throwable -> L15
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return zzb;
    }

    public static String zze(Throwable r2) {
        StringWriter r0 = new StringWriter();
        r2.printStackTrace(new PrintWriter(r0));
        return r0.toString();
    }

    public static String zzf(Throwable r0) {
        return zzfyv.zzc(com.google.android.gms.ads.internal.util.client.zzf.zzg(zze(r0)));
    }

    private final void zzj() {
        Thread.setDefaultUncaughtExceptionHandler(new zzbwh(this, Thread.getDefaultUncaughtExceptionHandler()));
    }

    private final void zzk() {
        Thread r0 = Looper.getMainLooper().getThread();
        if (r0 != null) goto L5;
        return;
    L5:
        Object r1 = this.zzf;
        monitor-enter(r1);
        this.zzh.put(r0, Boolean.TRUE);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        r0.setUncaughtExceptionHandler(new zzbwi(this, r0.getUncaughtExceptionHandler()));
        return;
    L11:
        th = move-exception;
        throw th;
    }

    private static boolean zzl() {
        zzbeg r0 = zzbep.zzmJ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L5;
        Object r1 = zze;
        monitor-enter(r1);
    L26:
        th = move-exception;
        throw th;
    L13:
        if (zzd != null) goto L19;
        int r3 = com.google.android.gms.ads.internal.client.zzay.zze().nextInt(100);     // Catch: Throwable -> L26
        zzbeg r4 = zzbep.zzmG;     // Catch: Throwable -> L26
        if (r3 >= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).intValue()) goto L17;
        boolean r5 = true;
    L18:
        zzd = Boolean.valueOf(r5);     // Catch: Throwable -> L26
        goto L19
    L17:
        r5 = false;
    L19:
        monitor-exit(r1);     // Catch: Throwable -> L26
        if (zzd.booleanValue() == false) goto L25;
        zzbeg r2 = zzbep.zzhM;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == true) goto L25;
        return true;
    L25:
        return false;
    L5:
        if (((Boolean) zzbgt.zze.zze()).booleanValue() == false) goto L9;
        zzbeg r6 = zzbep.zzhM;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue() == true) goto L9;
        return true;
    L9:
        return false;
    }

    protected final void zzg(Thread r9, Throwable r10) {
        if (r10 == null) goto L22;
        Throwable r0 = r10;
        boolean r1 = false;
        boolean r2 = false;
    L4:
        if (r0 == null) goto L9;
        StackTraceElement[] r3 = r0.getStackTrace();
        int r4 = r3.length;
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L8;
        StackTraceElement r6 = r3[r5];
        r1 = r1 | com.google.android.gms.ads.internal.util.client.zzf.zzp(r6.getClassName());
        r2 = r2 | zzbwj.class.getName().equals(r6.getClassName());
        r5 = r5 + 1;
        goto L6
    L8:
        r0 = r0.getCause();
        goto L4
    L9:
        if (r1 == false) goto L23;
        if (r2 == false) goto L12;
        return;
    L12:
        if (this.zzo == true) goto L15;
        zzh(r10, "");
    L15:
        if (this.zzn.getAndSet(true) == false) goto L17;
        return;
    L17:
        if (((Boolean) zzbgc.zzc.zze()).booleanValue() == false) goto L26;
        zzbdz.zzc(this.zzg);
        return;
    L26:
        return;
    L23:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbwl
    public final void zzh(Throwable r2, String r3) {
        if (this.zzo == false) goto L5;
        return;
    L5:
        zzi(r2, r3, 1.0f);
    }

    @Override // com.google.android.gms.internal.ads.zzbwl
    public final void zzi(Throwable r18, String r19, float r20) {
        if (this.zzo == true) goto L128;
        Handler r2 = com.google.android.gms.ads.internal.util.client.zzf.zza;
        boolean r4 = false;
        if (((Boolean) zzbgt.zzf.zze()).booleanValue() == false) goto L8;
        Throwable r6 = r18;
    L45:
        if (r6 == null) goto L109;
        String r3 = r18.getClass().getName();
        String r5 = zze(r18);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziP)).booleanValue() == false) goto L49;
        String r7 = zzf(r18);
    L50:
        double r8 = r20;
        double r10 = Math.random();
        if (r20 <= 0.0f) goto L53;
        int r9 = (int) (1.0f / r20);
    L55:
        if (r10 >= r8) goto L127;
        ArrayList r11 = new ArrayList();
        r4 = Wrappers.packageManager(this.zzg).isCallerInstantApp();     // Catch: Throwable -> L59
    L112:
        String r0 = this.zzg.getPackageName();     // Catch: Throwable -> L63
    L64:
        Uri.Builder r12 = new Uri.Builder().scheme("https").path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("is_aia", Boolean.toString(r4)).appendQueryParameter("id", "gmob-apps-report-exception").appendQueryParameter("os", Build.VERSION.RELEASE);
        int r13 = Build.VERSION.SDK_INT;
        Uri.Builder r14 = r12.appendQueryParameter("api", String.valueOf(r13));
        String r15 = Build.MANUFACTURER;
        String r16 = Build.MODEL;
        if (r16.startsWith(r15) == true) goto L68;
        r16 = r15 + " " + r16;
    L68:
        Uri.Builder r1 = r14.appendQueryParameter("device", r16).appendQueryParameter("js", this.zzj.afmaVersion).appendQueryParameter(HiAnalyticsConstant.HaKey.BI_KEY_APPID, r0).appendQueryParameter("exceptiontype", r3).appendQueryParameter("stacktrace", r5).appendQueryParameter("eids", TextUtils.join(",", com.google.android.gms.ads.internal.client.zzba.zza().zza())).appendQueryParameter("exceptionkey", r19).appendQueryParameter("cl", "636244245").appendQueryParameter("rc", "dev").appendQueryParameter("sampling_rate", Integer.toString(r9)).appendQueryParameter("pb_tm", String.valueOf(zzbgt.zzc.zze())).appendQueryParameter("gmscv", String.valueOf(GoogleApiAvailabilityLight.getInstance().getApkVersion(this.zzg)));
        String r17 = "0";
        if (true == this.zzj.isLiteSdk) goto L71;
        String r21 = "0";
    L72:
        Uri.Builder r22 = r1.appendQueryParameter("lite", r21);
        if (TextUtils.isEmpty(r7) == true) goto L76;
        r22.appendQueryParameter("hash", r7);
    L76:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzhR)).booleanValue() == false) goto L85;
        ActivityManager.MemoryInfo r23 = com.google.android.gms.ads.internal.util.client.zzf.zzc(this.zzg);
        if (r23 == null) goto L85;
        r22.appendQueryParameter("available_memory", Long.toString(r23.availMem));
        r22.appendQueryParameter("total_memory", Long.toString(r23.totalMem));
        if (true != r23.lowMemory) goto L83;
        r17 = "1";
    L83:
        r22.appendQueryParameter("is_low_memory", r17);
    L85:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzhQ)).booleanValue() == true) goto L87;
    L102:
        PackageInfo r24 = this.zzk;
        if (r24 == null) goto L105;
        r22.appendQueryParameter("appvc", String.valueOf(r24.versionCode));
        r22.appendQueryParameter("appvn", this.zzk.versionName);
    L105:
        r11.add(r22.toString());
        Iterator r25 = r11.iterator();
    L107:
        if (r25.hasNext() == false) goto L129;
        final String r26 = (String) r25.next();
        final com.google.android.gms.ads.internal.util.client.zzr r27 = new com.google.android.gms.ads.internal.util.client.zzr(null);
        this.zzi.execute(new zzbwg(r27, r26));
        goto L107
    L129:
        return;
    L87:
        if (TextUtils.isEmpty(this.zzl) == true) goto L90;
        r22.appendQueryParameter("countrycode", this.zzl);
    L90:
        if (TextUtils.isEmpty(this.zzm) == true) goto L92;
        r22.appendQueryParameter("psv", this.zzm);
    L92:
        Context r28 = this.zzg;
        if (r13 < 26) goto L95;
        PackageInfo r29 = androidx.webkit.internal.c.a();
    L100:
        if (r29 == null) goto L102;
        r22.appendQueryParameter("wvvc", Integer.toString(r29.versionCode));
        r22.appendQueryParameter("wvvn", r29.versionName);
        r22.appendQueryParameter("wvpn", r29.packageName);
        goto L102
    L95:
        if (r28 != null) goto L114;
    L96:
        r29 = null;
        goto L100
    L114:
        r29 = Wrappers.packageManager(r28).getPackageInfo("com.android.webview", TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L99
    L71:
        r21 = "1";
    L63:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Cannot obtain package name, proceeding.");
        r0 = "unknown";
    L59:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error fetching instant app info", th);
        goto L112
    L127:
        return;
    L53:
        r9 = 1;
        goto L55
    L49:
        r7 = "";
        goto L50
    L109:
        return;
    L8:
        LinkedList r30 = new LinkedList();
        Throwable r31 = r18;
    L9:
        if (r31 == null) goto L11;
        r30.push(r31);
        r31 = r31.getCause();
        goto L9
    L11:
        r6 = null;
    L13:
        if (r30.isEmpty() == true) goto L45;
        Throwable r32 = (Throwable) r30.pop();
        StackTraceElement[] r33 = r32.getStackTrace();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzcj)).booleanValue() == false) goto L22;
        if (r33 == null) goto L22;
        if (r33.length != 0) goto L22;
        if (com.google.android.gms.ads.internal.util.client.zzf.zzp(r32.getClass().getName()) == false) goto L22;
        boolean r34 = true;
    L23:
        ArrayList r110 = new ArrayList();
        r110.add(new StackTraceElement(r32.getClass().getName(), "<filtered>", "<filtered>", 1));
        int r111 = r33.length;
        int r112 = 0;
    L24:
        if (r112 >= r111) goto L39;
        StackTraceElement r113 = r33[r112];
        if (com.google.android.gms.ads.internal.util.client.zzf.zzp(r113.getClassName()) == false) goto L28;
        r110.add(r113);
        r34 = true;
    L38:
        r112 = r112 + 1;
        goto L24
    L28:
        String r114 = r113.getClassName();
        if (TextUtils.isEmpty(r114) == false) goto L32;
    L36:
        r110.add(new StackTraceElement("<filtered>", "<filtered>", "<filtered>", 1));
        goto L38
    L32:
        if (r114.startsWith("android.") == false) goto L34;
    L37:
        r110.add(r113);
        goto L38
    L34:
        if (r114.startsWith("java.") == false) goto L36;
    L39:
        if (r34 == false) goto L13;
        if (r6 != null) goto L43;
        Throwable r35 = new Throwable(r32.getMessage());
    L44:
        r6 = r35;
        r6.setStackTrace((StackTraceElement[]) r110.toArray(new StackTraceElement[0]));
        goto L13
    L43:
        r35 = new Throwable(r32.getMessage(), r6);
    L22:
        r34 = false;
        goto L23
    }
}
