package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
@KeepForSdk
public class GoogleApiAvailabilityLight {

    @KeepForSdk
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = 0;
    private static final GoogleApiAvailabilityLight zza = null;

    static {
        GOOGLE_PLAY_SERVICES_VERSION_CODE = GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        zza = new GoogleApiAvailabilityLight();
    }

    @KeepForSdk
    GoogleApiAvailabilityLight() {
    }

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static GoogleApiAvailabilityLight getInstance() {
        return zza;
    }

    @KeepForSdk
    public void cancelAvailabilityErrorNotifications(@NonNull Context r1) {
        GooglePlayServicesUtilLight.cancelAvailabilityErrorNotifications(r1);
    }

    @ShowFirstParty
    @KeepForSdk
    public int getApkVersion(@NonNull Context r1) {
        return GooglePlayServicesUtilLight.getApkVersion(r1);
    }

    @ShowFirstParty
    @KeepForSdk
    public int getClientVersion(@NonNull Context r1) {
        return GooglePlayServicesUtilLight.getClientVersion(r1);
    }

    @Deprecated
    @Nullable
    @ShowFirstParty
    @KeepForSdk
    public Intent getErrorResolutionIntent(int r2) {
        return getErrorResolutionIntent(null, r2, null);
    }

    @Nullable
    @ShowFirstParty
    @KeepForSdk
    public Intent getErrorResolutionIntent(@Nullable Context r4, int r5, @Nullable String r6) {
        if (r5 != 1) goto L5;
    L11:
        if (r4 != null) goto L13;
    L17:
        StringBuilder r7 = new StringBuilder();
        r7.append("gcore_");
        r7.append(GOOGLE_PLAY_SERVICES_VERSION_CODE);
        r7.append("-");
        if (TextUtils.isEmpty(r6) == true) goto L20;
        r7.append(r6);
    L20:
        r7.append("-");
        if (r4 == null) goto L23;
        r7.append(r4.getPackageName());
    L23:
        r7.append("-");
        if (r4 != null) goto L33;
    L28:
        String r8 = r7.toString();
        Intent r9 = new Intent("android.intent.action.VIEW");
        Uri.Builder r10 = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (TextUtils.isEmpty(r8) == true) goto L31;
        r10.appendQueryParameter("pcampaignid", r8);
    L31:
        r9.setData(r10.build());
        r9.setPackage("com.android.vending");
        r9.addFlags(524288);
        return r9;
    L33:
        r7.append(Wrappers.packageManager(r4).getPackageInfo(r4.getPackageName(), 0).versionCode);     // Catch: PackageManager.NameNotFoundException -> L27
        goto L28
    L13:
        if (DeviceProperties.isWearableWithoutPlayStore(r4) == false) goto L17;
        Intent r11 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
        r11.setPackage("com.google.android.wearable.app");
        return r11;
    L5:
        if (r5 == 2) goto L11;
        if (r5 == 3) goto L9;
        return null;
    L9:
        Uri r12 = Uri.fromParts("package", "com.google.android.gms", null);
        Intent r13 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        r13.setData(r12);
        return r13;
    }

    @Nullable
    @KeepForSdk
    public PendingIntent getErrorResolutionPendingIntent(@NonNull Context r2, int r3, int r4) {
        return getErrorResolutionPendingIntent(r2, r3, r4, null);
    }

    @Nullable
    @ShowFirstParty
    @KeepForSdk
    public PendingIntent getErrorResolutionPendingIntent(@NonNull Context r2, int r3, int r4, @Nullable String r5) {
        Intent r6 = getErrorResolutionIntent(r2, r3, r5);
        if (r6 != null) goto L7;
        return null;
    L7:
        return PendingIntent.getActivity(r2, r4, r6, com.google.android.gms.internal.common.zzd.zza | 134217728);
    }

    @NonNull
    @KeepForSdk
    public String getErrorString(int r1) {
        return GooglePlayServicesUtilLight.getErrorString(r1);
    }

    @ResultIgnorabilityUnspecified
    @HideFirstParty
    @KeepForSdk
    public int isGooglePlayServicesAvailable(@NonNull Context r2) {
        return isGooglePlayServicesAvailable(r2, GOOGLE_PLAY_SERVICES_VERSION_CODE);
    }

    @KeepForSdk
    public int isGooglePlayServicesAvailable(@NonNull Context r1, int r2) {
        int r3 = GooglePlayServicesUtilLight.isGooglePlayServicesAvailable(r1, r2);
        if (GooglePlayServicesUtilLight.isPlayServicesPossiblyUpdating(r1, r3) == false) goto L6;
        return 18;
    L6:
        return r3;
    }

    @ShowFirstParty
    @KeepForSdk
    public boolean isPlayServicesPossiblyUpdating(@NonNull Context r1, int r2) {
        return GooglePlayServicesUtilLight.isPlayServicesPossiblyUpdating(r1, r2);
    }

    @ShowFirstParty
    @KeepForSdk
    public boolean isPlayStorePossiblyUpdating(@NonNull Context r1, int r2) {
        return GooglePlayServicesUtilLight.isPlayStorePossiblyUpdating(r1, r2);
    }

    @KeepForSdk
    public boolean isUninstalledAppPossiblyUpdating(@NonNull Context r1, @NonNull String r2) {
        return GooglePlayServicesUtilLight.zza(r1, r2);
    }

    @KeepForSdk
    public boolean isUserResolvableError(int r1) {
        return GooglePlayServicesUtilLight.isUserRecoverableError(r1);
    }

    @KeepForSdk
    public void verifyGooglePlayServicesIsAvailable(@NonNull Context r1, int r2) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        GooglePlayServicesUtilLight.ensurePlayServicesAvailable(r1, r2);
    }
}
