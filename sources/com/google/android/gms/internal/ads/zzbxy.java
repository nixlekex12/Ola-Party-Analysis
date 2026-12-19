package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.Locale;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbxy {
    private int zzA;
    private final String zzB;
    private boolean zzC;
    private int zza;
    private boolean zzb;
    private boolean zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private String zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;
    private int zzl;
    private double zzm;
    private boolean zzn;
    private String zzo;
    private String zzp;
    private final boolean zzq;
    private final boolean zzr;
    private final String zzs;
    private final boolean zzt;
    private final boolean zzu;
    private final boolean zzv;
    private final String zzw;
    private final String zzx;
    private float zzy;
    private int zzz;

    public zzbxy(Context r7) {
        PackageManager r0 = r7.getPackageManager();
        zzbep.zza(r7);
        zzc(r7);
        zze(r7);
        zzd(r7);
        Locale r1 = Locale.getDefault();
        boolean r3 = true;
        if (zzb(r0, "geo:0,0?q=donuts") == null) goto L5;
        boolean r2 = true;
    L6:
        this.zzq = r2;
        if (zzb(r0, "http://www.google.com") != null) goto L10;
        r3 = false;
    L10:
        this.zzr = r3;
        this.zzs = r1.getCountry();
        com.google.android.gms.ads.internal.zzu.zzp();
        com.google.android.gms.ads.internal.client.zzay.zzb();
        this.zzt = com.google.android.gms.ads.internal.util.client.zzf.zzs();
        this.zzu = DeviceProperties.isLatchsky(r7);
        this.zzv = DeviceProperties.isSidewinder(r7);
        this.zzw = r1.getLanguage();
        ResolveInfo r4 = zzb(r0, "market://details?id=com.google.android.gms.ads");
        String r5 = null;
        if (r4 != null) goto L13;
    L12:
        String r6 = null;
    L19:
        this.zzx = r6;
        PackageInfo r8 = Wrappers.packageManager(r7).getPackageInfo("com.android.vending", TJ.FLAG_FORCESSE3);     // Catch: Exception -> L24
        if (r8 == null) goto L25;
        r5 = r8.versionCode + "." + r8.packageName;     // Catch: Exception -> L24
    L25:
        this.zzB = r5;
        Resources r9 = r7.getResources();
        if (r9 == null) goto L38;
        DisplayMetrics r10 = r9.getDisplayMetrics();
        if (r10 == null) goto L37;
        this.zzy = r10.density;
        this.zzz = r10.widthPixels;
        this.zzA = r10.heightPixels;
        return;
    L37:
        return;
    L38:
        return;
    L13:
        ActivityInfo r11 = r4.activityInfo;
        if (r11 == null) goto L12;
        PackageInfo r12 = Wrappers.packageManager(r7).getPackageInfo(r11.packageName, 0);     // Catch: PackageManager.NameNotFoundException -> L32
        if (r12 == null) goto L12;
        r6 = r12.versionCode + "." + r11.packageName;     // Catch: PackageManager.NameNotFoundException -> L32
    L5:
        r2 = false;
        goto L6
    }

    public zzbxy(Context r2, zzbxz r3) {
        zzbep.zza(r2);
        zzc(r2);
        zze(r2);
        zzd(r2);
        this.zzo = Build.FINGERPRINT;
        this.zzp = Build.DEVICE;
        this.zzC = zzbfm.zzg(r2);
        this.zzq = r3.zza;
        this.zzr = r3.zzb;
        this.zzs = r3.zzd;
        this.zzt = r3.zze;
        this.zzu = r3.zzf;
        this.zzv = r3.zzg;
        this.zzw = r3.zzh;
        this.zzx = r3.zzi;
        this.zzB = r3.zzj;
        this.zzy = r3.zzm;
        this.zzz = r3.zzn;
        this.zzA = r3.zzo;
    }

    @Nullable
    private static ResolveInfo zzb(PackageManager r2, String r3) {
        return r2.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(r3)), 65536);
    L4:
        th = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(th, "DeviceInfo.getResolveInfo");
        return null;
    }

    private final void zzc(Context r4) {
        AudioManager r5 = (AudioManager) r4.getSystemService("audio");
        if (r5 != null) goto L10;
    L8:
        this.zza = -2;
        this.zzb = false;
        this.zzc = false;
        this.zzd = 0;
        this.zze = 2;
        this.zzf = 0;
        return;
    L10:
        this.zza = r5.getMode();     // Catch: Throwable -> L6
        this.zzb = r5.isMusicActive();     // Catch: Throwable -> L6
        this.zzc = r5.isSpeakerphoneOn();     // Catch: Throwable -> L6
        this.zzd = r5.getStreamVolume(3);     // Catch: Throwable -> L6
        this.zze = r5.getRingerMode();     // Catch: Throwable -> L6
        this.zzf = r5.getStreamVolume(2);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(th, "DeviceInfo.gatherAudioInfo");
        goto L8
    }

    @SuppressLint({"UnprotectedReceiver"})
    private final void zzd(Context r6) {
        IntentFilter r0 = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkW)).booleanValue() == true) goto L5;
    L7:
        Intent r7 = r6.registerReceiver(null, r0);
    L8:
        boolean r1 = false;
        if (r7 == null) goto L17;
        int r2 = r7.getIntExtra("status", -1);
        this.zzm = r7.getIntExtra("level", -1) / r7.getIntExtra("scale", -1);
        if (r2 != 2) goto L13;
    L14:
        r1 = true;
    L15:
        this.zzn = r1;
        return;
    L13:
        if (r2 != 5) goto L15;
    L17:
        this.zzm = -1.0d;
        this.zzn = false;
        return;
    L5:
        if (Build.VERSION.SDK_INT < 33) goto L7;
        r7 = com.android.billingclient.api.i1.a(r6, null, r0, 4);
        goto L8
    }

    private final void zze(Context r6) {
        TelephonyManager r0 = (TelephonyManager) r6.getSystemService("phone");
        ConnectivityManager r1 = (ConnectivityManager) r6.getSystemService("connectivity");
        this.zzg = r0.getNetworkOperator();
        if (PlatformVersion.isAtLeastR() == false) goto L7;
        zzbeg r2 = zzbep.zziF;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == false) goto L7;
        int r3 = 0;
    L8:
        this.zzi = r3;
        this.zzj = r0.getPhoneType();
        this.zzh = -2;
        this.zzk = false;
        this.zzl = -1;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (com.google.android.gms.ads.internal.util.zzt.zzA(r6, "android.permission.ACCESS_NETWORK_STATE") == false) goto L16;
        NetworkInfo r7 = r1.getActiveNetworkInfo();
        if (r7 == null) goto L13;
        this.zzh = r7.getType();
        this.zzl = r7.getDetailedState().ordinal();
    L14:
        this.zzk = r1.isActiveNetworkMetered();
        return;
    L13:
        this.zzh = -1;
        goto L14
    L16:
        return;
    L7:
        r3 = r0.getNetworkType();
        goto L8
    }

    public final zzbxz zza() {
        return new zzbxz(this.zza, this.zzq, this.zzr, this.zzg, this.zzs, this.zzt, this.zzu, this.zzv, this.zzb, this.zzc, this.zzw, this.zzx, this.zzB, this.zzd, this.zzh, this.zzi, this.zzj, this.zze, this.zzf, this.zzy, this.zzz, this.zzA, this.zzm, this.zzn, this.zzk, this.zzl, this.zzo, this.zzC, this.zzp);
    }
}
