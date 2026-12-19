package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.apps.common.proguard.SideEffectFree;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.huawei.hms.adapter.internal.AvailableCode;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class DeviceProperties {

    @Nullable
    private static Boolean zza;

    @Nullable
    private static Boolean zzb;

    @Nullable
    private static Boolean zzc;

    @Nullable
    private static Boolean zzd;

    @Nullable
    private static Boolean zze;

    @Nullable
    private static Boolean zzf;

    @Nullable
    private static Boolean zzg;

    @Nullable
    private static Boolean zzh;

    @Nullable
    private static Boolean zzi;

    @Nullable
    private static Boolean zzj;

    @Nullable
    private static Boolean zzk;

    @Nullable
    private static Boolean zzl;

    @Nullable
    private static Boolean zzm;

    @Nullable
    private static Boolean zzn;

    private DeviceProperties() {
    }

    @KeepForSdk
    public static boolean isAuto(@NonNull Context r2) {
        PackageManager r3 = r2.getPackageManager();
        if (zzj != null) goto L11;
        boolean r1 = false;
        if (PlatformVersion.isAtLeastO() == true) goto L7;
    L9:
        zzj = Boolean.valueOf(r1);
        goto L11
    L7:
        if (r3.hasSystemFeature("android.hardware.type.automotive") == false) goto L9;
        r1 = true;
    L11:
        return zzj.booleanValue();
    }

    @KeepForSdk
    public static boolean isBstar(@NonNull Context r2) {
        if (zzm != null) goto L11;
        boolean r1 = false;
        if (PlatformVersion.isAtLeastR() == true) goto L7;
    L9:
        zzm = Boolean.valueOf(r1);
        goto L11
    L7:
        if (r2.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE") == false) goto L9;
        r1 = true;
    L11:
        return zzm.booleanValue();
    }

    @KeepForSdk
    public static boolean isFoldable(@NonNull Context r2) {
        if (zzc != null) goto L12;
        SensorManager r3 = (SensorManager) r2.getSystemService("sensor");
        boolean r1 = false;
        if (PlatformVersion.isAtLeastR() == false) goto L10;
        if (r3 == null) goto L10;
        if (r3.getDefaultSensor(36) == null) goto L10;
        r1 = true;
    L10:
        zzc = Boolean.valueOf(r1);
    L12:
        return zzc.booleanValue();
    }

    @KeepForSdk
    public static boolean isLatchsky(@NonNull Context r2) {
        if (zzg != null) goto L11;
        PackageManager r3 = r2.getPackageManager();
        boolean r1 = false;
        if (r3.hasSystemFeature("com.google.android.feature.services_updater") == true) goto L7;
    L9:
        zzg = Boolean.valueOf(r1);
        goto L11
    L7:
        if (r3.hasSystemFeature("cn.google.services") == false) goto L9;
        r1 = true;
    L11:
        return zzg.booleanValue();
    }

    @KeepForSdk
    public static boolean isPhone(@NonNull Context r4) {
        if (zza != null) goto L34;
        boolean r1 = true;
        if (isFoldable(r4) == false) goto L7;
    L32:
        zza = Boolean.valueOf(r1);
        goto L34
    L7:
        if (isTablet(r4) == false) goto L9;
    L31:
        r1 = false;
        goto L32
    L9:
        if (isWearable(r4) == true) goto L31;
        if (zzb(r4) == true) goto L31;
        if (zzi != null) goto L16;
        zzi = Boolean.valueOf(r4.getPackageManager().hasSystemFeature("org.chromium.arc"));
    L16:
        if (zzi.booleanValue() == true) goto L31;
        if (isAuto(r4) == true) goto L31;
        if (isTv(r4) == true) goto L31;
        if (zzl != null) goto L25;
        zzl = Boolean.valueOf(r4.getPackageManager().hasSystemFeature("com.google.android.feature.AMATI_EXPERIENCE"));
    L25:
        if (zzl.booleanValue() == true) goto L31;
        if (isBstar(r4) == true) goto L31;
        if (isXr(r4) == true) goto L31;
    L34:
        return zza.booleanValue();
    }

    @KeepForSdk
    public static boolean isSevenInchTablet(@NonNull Context r0) {
        return zzc(r0.getResources());
    }

    @KeepForSdk
    @TargetApi(21)
    public static boolean isSidewinder(@NonNull Context r0) {
        return zza(r0);
    }

    @KeepForSdk
    public static boolean isTablet(@NonNull Context r0) {
        return isTablet(r0.getResources());
    }

    @KeepForSdk
    public static boolean isTablet(@NonNull Resources r4) {
        boolean r0 = false;
        if (r4 != null) goto L6;
        return false;
    L6:
        if (zzb != null) goto L15;
        if ((r4.getConfiguration().screenLayout & 15) <= 3) goto L11;
    L9:
        r0 = true;
    L13:
        zzb = Boolean.valueOf(r0);
        goto L15
    L11:
        if (zzc(r4) == false) goto L13;
    L15:
        return zzb.booleanValue();
    }

    @KeepForSdk
    public static boolean isTv(@NonNull Context r2) {
        PackageManager r3 = r2.getPackageManager();
        if (zzk != null) goto L14;
        boolean r1 = true;
        if (r3.hasSystemFeature("com.google.android.tv") == false) goto L7;
    L12:
        zzk = Boolean.valueOf(r1);
        goto L14
    L7:
        if (r3.hasSystemFeature("android.hardware.type.television") == true) goto L12;
        if (r3.hasSystemFeature("android.software.leanback") == true) goto L12;
        r1 = false;
    L14:
        return zzk.booleanValue();
    }

    @KeepForSdk
    public static boolean isUserBuild() {
        int r0 = GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        return "user".equals(Build.TYPE);
    }

    @SideEffectFree
    @KeepForSdk
    @TargetApi(20)
    public static boolean isWearable(@NonNull Context r0) {
        return zzd(r0.getPackageManager());
    }

    @KeepForSdk
    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    public static boolean isWearableWithoutPlayStore(@NonNull Context r1) {
        if (isWearable(r1) == false) goto L7;
        if (PlatformVersion.isAtLeastN() == true) goto L7;
        return true;
    L7:
        if (zza(r1) == true) goto L9;
        return false;
    L9:
        if (PlatformVersion.isAtLeastO() == true) goto L11;
        return true;
    L11:
        if (PlatformVersion.isAtLeastR() == false) goto L18;
        return true;
    L18:
        return false;
    }

    @KeepForSdk
    public static boolean isXr(@NonNull Context r1) {
        PackageManager r2 = r1.getPackageManager();
        if (zzn != null) goto L6;
        zzn = Boolean.valueOf(r2.hasSystemFeature("android.software.xr.immersive"));
    L6:
        return zzn.booleanValue();
    }

    @TargetApi(21)
    public static boolean zza(@NonNull Context r2) {
        if (zzf != null) goto L11;
        boolean r1 = false;
        if (PlatformVersion.isAtLeastLollipop() == true) goto L7;
    L9:
        zzf = Boolean.valueOf(r1);
        goto L11
    L7:
        if (r2.getPackageManager().hasSystemFeature("cn.google") == false) goto L9;
        r1 = true;
    L11:
        return zzf.booleanValue();
    }

    public static boolean zzb(@NonNull Context r2) {
        if (zzh != null) goto L12;
        boolean r1 = true;
        if (r2.getPackageManager().hasSystemFeature("android.hardware.type.iot") == false) goto L7;
    L10:
        zzh = Boolean.valueOf(r1);
        goto L12
    L7:
        if (r2.getPackageManager().hasSystemFeature("android.hardware.type.embedded") == true) goto L10;
        r1 = false;
    L12:
        return zzh.booleanValue();
    }

    public static boolean zzc(@NonNull Resources r3) {
        boolean r0 = false;
        if (r3 != null) goto L6;
        return false;
    L6:
        if (zzd != null) goto L14;
        Configuration r4 = r3.getConfiguration();
        if ((r4.screenLayout & 15) <= 3) goto L10;
    L12:
        zzd = Boolean.valueOf(r0);
        goto L14
    L10:
        if (r4.smallestScreenWidthDp < 600) goto L12;
        r0 = true;
    L14:
        return zzd.booleanValue();
    }

    @SideEffectFree
    @TargetApi(20)
    public static boolean zzd(@NonNull PackageManager r2) {
        if (zze != null) goto L11;
        boolean r1 = false;
        if (PlatformVersion.isAtLeastKitKatWatch() == true) goto L7;
    L9:
        zze = Boolean.valueOf(r1);
        goto L11
    L7:
        if (r2.hasSystemFeature("android.hardware.type.watch") == false) goto L9;
        r1 = true;
    L11:
        return zze.booleanValue();
    }
}
