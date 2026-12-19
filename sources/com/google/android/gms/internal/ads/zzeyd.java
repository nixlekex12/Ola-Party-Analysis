package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
final class zzeyd implements zzexw {
    private final zzgge zza;
    private final Context zzb;

    public zzeyd(zzgge r1, Context r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Nullable
    private static ResolveInfo zzd(PackageManager r2, String r3) {
        return r2.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(r3)), 65536);
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 38;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzeyc(this);
        return this.zza.zzb(r0);
    }

    final /* synthetic */ zzeyb zzc() throws Exception {
        PackageManager r2 = this.zzb.getPackageManager();
        Locale r3 = Locale.getDefault();
        ResolveInfo r4 = zzd(r2, "geo:0,0?q=donuts");
        ResolveInfo r5 = zzd(r2, "http://www.google.com");
        String r9 = r3.getCountry();
        com.google.android.gms.ads.internal.zzu.zzp();
        com.google.android.gms.ads.internal.client.zzay.zzb();
        boolean r10 = com.google.android.gms.ads.internal.util.client.zzf.zzs();
        Context r6 = this.zzb;
        boolean r11 = DeviceProperties.isLatchsky(r6);
        boolean r12 = DeviceProperties.isSidewinder(r6);
        String r13 = r3.getLanguage();
        ArrayList r14 = new ArrayList();
        if (Build.VERSION.SDK_INT < 24) goto L8;
        LocaleList r7 = androidx.core.os.e.a();
        int r8 = 0;
    L6:
        if (r8 >= androidx.browser.customtabs.f.a(r7)) goto L8;
        r14.add(androidx.browser.customtabs.g.a(r7, r8).getLanguage());
        r8 = r8 + 1;
    L8:
        Context r15 = this.zzb;
        ResolveInfo r16 = zzd(r2, "market://details?id=com.google.android.gms.ads");
        if (r16 != null) goto L11;
    L10:
        String r17 = null;
    L70:
        PackageInfo r18 = Wrappers.packageManager(this.zzb).getPackageInfo("com.android.vending", TJ.FLAG_FORCESSE3);     // Catch: Exception -> L23
        if (r18 == null) goto L24;
        String r19 = r18.versionCode + "." + r18.packageName;     // Catch: Exception -> L23
    L25:
        Context r20 = this.zzb;
        String r21 = Build.FINGERPRINT;
        if (r2 != null) goto L29;
        String r22 = r19;
    L28:
        boolean r23 = false;
    L39:
        com.google.android.gms.ads.internal.zzu.zzp();
        long r24 = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / 1024;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzlq)).booleanValue() == false) goto L44;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (com.google.android.gms.ads.internal.util.zzt.zzB(this.zzb) == false) goto L44;
        boolean r25 = true;
    L46:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzlu)).booleanValue() == false) goto L56;
        Context r26 = this.zzb;
        Bundle r27 = Wrappers.packageManager(r26).getApplicationInfo(r26.getPackageName(), TJ.FLAG_FORCESSE3).metaData;     // Catch: PackageManager.NameNotFoundException -> L54
        if (r27 == null) goto L55;
        if (r27.containsKey("com.google.unity.ads.UNITY_VERSION") == false) goto L55;
        String r1 = r27.getString("com.google.unity.ads.UNITY_VERSION");     // Catch: PackageManager.NameNotFoundException -> L54
    L57:
        if (r5 == null) goto L59;
        boolean r28 = true;
    L60:
        if (r4 == null) goto L62;
        boolean r29 = true;
    L64:
        return new zzeyb(r29, r28, r9, r10, r11, r12, r13, r14, r17, r22, r21, r23, Build.MODEL, r24, r25, r1, Build.VERSION.SDK_INT);
    L62:
        r29 = false;
        goto L64
    L59:
        r28 = false;
    L55:
        r1 = null;
        goto L57
    L56:
        r1 = "";
    L44:
        r25 = false;
        goto L46
    L29:
        r22 = r19;
        Intent r30 = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
        ResolveInfo r31 = r2.resolveActivity(r30, 0);
        List<ResolveInfo> r32 = r2.queryIntentActivities(r30, 65536);
        if (r32 == null) goto L28;
        if (r31 == null) goto L28;
        int r33 = 0;
    L34:
        if (r33 >= r32.size()) goto L28;
        List<ResolveInfo> r110 = r32;
        if (r31.activityInfo.name.equals(r32.get(r33).activityInfo.name) == true) goto L37;
        r33 = r33 + 1;
        r32 = r110;
        goto L34
    L37:
        r23 = r31.activityInfo.packageName.equals(zzhlh.zza(r20));
    L24:
        r19 = null;
        goto L25
    L11:
        ActivityInfo r34 = r16.activityInfo;
        if (r34 == null) goto L10;
        PackageInfo r35 = Wrappers.packageManager(r15).getPackageInfo(r34.packageName, 0);     // Catch: PackageManager.NameNotFoundException -> L65
        if (r35 == null) goto L10;
        r17 = r35.versionCode + "." + r34.packageName;     // Catch: PackageManager.NameNotFoundException -> L65
        goto L70
    }
}
