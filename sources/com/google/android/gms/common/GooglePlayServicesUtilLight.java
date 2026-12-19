package com.google.android.gms.common;

import android.annotation.TargetApi;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.UserManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.zzah;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.UidVerifier;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.errorprone.annotations.InlineMe;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
@KeepForSdk
public class GooglePlayServicesUtilLight {

    @NonNull
    @KeepForSdk
    @Deprecated
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";

    @KeepForSdk
    @Deprecated
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = 12451000;

    @KeepForSdk
    @Deprecated
    static final AtomicBoolean sCanceledAvailabilityNotification = null;

    @VisibleForTesting
    static boolean zza;
    private static boolean zzb;
    private static final AtomicBoolean zzc = null;

    static {
        sCanceledAvailabilityNotification = new AtomicBoolean();
        zzc = new AtomicBoolean();
    }

    @KeepForSdk
    GooglePlayServicesUtilLight() {
    }

    @KeepForSdk
    @Deprecated
    public static void cancelAvailabilityErrorNotifications(@NonNull Context r2) {
        if (sCanceledAvailabilityNotification.getAndSet(true) == true) goto L13;
        NotificationManager r3 = (NotificationManager) r2.getSystemService(RemoteMessageConst.NOTIFICATION);     // Catch: SecurityException -> L9
        if (r3 == null) goto L12;
        r3.cancel(10436);     // Catch: SecurityException -> L9
        return;
    L12:
        return;
    L14:
        return;
    }

    @ShowFirstParty
    @KeepForSdk
    public static void enableUsingApkIndependentContext() {
        zzc.set(true);
    }

    @KeepForSdk
    @Deprecated
    public static void ensurePlayServicesAvailable(@NonNull Context r2, int r3) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        int r4 = GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(r2, r3);
        if (r4 == 0) goto L10;
        Intent r5 = GoogleApiAvailabilityLight.getInstance().getErrorResolutionIntent(r2, r4, "e");
        Log.e("GooglePlayServicesUtil", "GooglePlayServices not available due to error " + r4);
        if (r5 != null) goto L9;
        throw new GooglePlayServicesNotAvailableException(r4);
    L9:
        throw new GooglePlayServicesRepairableException(r4, "Google Play Services not available", r5);
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    public static int getApkVersion(@NonNull Context r2) {
        return r2.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
    L6:
        Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
        return 0;
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    public static int getClientVersion(@NonNull Context r1) {
        Preconditions.checkState(true);
        return ClientLibraryUtils.getClientVersion(r1, r1.getPackageName());
    }

    @Deprecated
    @Nullable
    @InlineMe
    @KeepForSdk
    public static PendingIntent getErrorPendingIntent(int r1, @NonNull Context r2, int r3) {
        return GoogleApiAvailabilityLight.getInstance().getErrorResolutionPendingIntent(r2, r1, r3);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static String getErrorString(int r0) {
        return ConnectionResult.zza(r0);
    }

    @Deprecated
    @Nullable
    @ShowFirstParty
    @InlineMe
    @KeepForSdk
    public static Intent getGooglePlayServicesAvailabilityRecoveryIntent(int r2) {
        return GoogleApiAvailabilityLight.getInstance().getErrorResolutionIntent(null, r2, null);
    }

    @Nullable
    @KeepForSdk
    public static Context getRemoteContext(@NonNull Context r2) {
        return r2.createPackageContext("com.google.android.gms", 3);
    L4:
        return null;
    }

    @Nullable
    @KeepForSdk
    public static Resources getRemoteResource(@NonNull Context r1) {
        return r1.getPackageManager().getResourcesForApplication("com.google.android.gms");
    L4:
        return null;
    }

    @ShowFirstParty
    @KeepForSdk
    public static boolean honorsDebugCertificates(@NonNull Context r5) {
        if (zza == true) goto L21;
        PackageInfo r0 = Wrappers.packageManager(r5).getPackageInfo("com.google.android.gms", 64);     // Catch: Throwable -> L13 PackageManager.NameNotFoundException -> L15
        GoogleSignatureVerifier.getInstance(r5);     // Catch: Throwable -> L13 PackageManager.NameNotFoundException -> L15
        if (r0 != null) goto L7;
    L11:
        zzb = false;     // Catch: Throwable -> L13 PackageManager.NameNotFoundException -> L15
    L29:
    L17:
        zza = true;
        goto L21
    L7:
        if (GoogleSignatureVerifier.zzb(r0, false) == true) goto L11;
        if (GoogleSignatureVerifier.zzb(r0, true) == false) goto L11;
        zzb = true;     // Catch: Throwable -> L13 PackageManager.NameNotFoundException -> L15
    L15:
        e = move-exception;
        Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e);     // Catch: Throwable -> L13
    L21:
        if (zzb == false) goto L23;
    L26:
        return true;
    L23:
        if (DeviceProperties.isUserBuild() == false) goto L26;
        return false;
    L13:
        th = move-exception;
        zza = true;
        throw th;
    }

    @ResultIgnorabilityUnspecified
    @Deprecated
    @HideFirstParty
    @KeepForSdk
    public static int isGooglePlayServicesAvailable(@NonNull Context r1) {
        return isGooglePlayServicesAvailable(r1, GOOGLE_PLAY_SERVICES_VERSION_CODE);
    }

    @KeepForSdk
    @Deprecated
    public static int isGooglePlayServicesAvailable(@NonNull Context r10, int r11) {
        r10.getResources().getString(R.string.common_google_play_services_unknown_issue);     // Catch: Throwable -> L5
    L7:
        if ("com.google.android.gms".equals(r10.getPackageName()) == true) goto L21;
        if (zzc.get() == true) goto L21;
        int r1 = zzah.zza(r10);
        if (r1 == 0) goto L19;
        if (r1 == GOOGLE_PLAY_SERVICES_VERSION_CODE) goto L21;
        throw new GooglePlayServicesIncorrectManifestValueException(r1);
    L19:
        throw new GooglePlayServicesMissingManifestValueException();
    L21:
        if (DeviceProperties.isWearableWithoutPlayStore(r10) == false) goto L23;
    L25:
        boolean r2 = false;
    L26:
        if (r11 < 0) goto L28;
        boolean r5 = true;
    L29:
        Preconditions.checkArgument(r5);
        String r6 = r10.getPackageName();
        PackageManager r7 = r10.getPackageManager();
        if (r2 == true) goto L71;
        PackageInfo r8 = null;
    L65:
        PackageInfo r9 = r7.getPackageInfo("com.google.android.gms", 64);     // Catch: PackageManager.NameNotFoundException -> L63
        GoogleSignatureVerifier.getInstance(r10);
        if (GoogleSignatureVerifier.zzb(r9, true) == true) goto L41;
        String r12 = String.valueOf(r6);
        String r13 = " requires Google Play services, but their signature is invalid.";
    L34:
        Log.w("GooglePlayServicesUtil", r12.concat(r13));
        return 9;
    L41:
        if (r2 == false) goto L45;
        Preconditions.checkNotNull(r8);
        if (GoogleSignatureVerifier.zzb(r8, true) == true) goto L45;
        r12 = String.valueOf(r6);
        r13 = " requires Google Play Store, but its signature is invalid.";
    L45:
        if (r2 == false) goto L51;
        if (r8 == null) goto L51;
        if (r8.signatures[0].equals(r9.signatures[0]) == true) goto L51;
        r12 = String.valueOf(r6);
        r13 = " requires Google Play Store, but its signature doesn't match that of Google Play services.";
    L51:
        if (com.google.android.gms.common.util.zza.zza(r9.versionCode) >= com.google.android.gms.common.util.zza.zza(r11)) goto L53;
        Log.w("GooglePlayServicesUtil", "Google Play services out of date for " + r6 + ".  Requires " + r11 + " but found " + r9.versionCode);
        return 2;
    L53:
        ApplicationInfo r14 = r9.applicationInfo;
        if (r14 != null) goto L60;
        r14 = r7.getApplicationInfo("com.google.android.gms", 0);     // Catch: PackageManager.NameNotFoundException -> L57
    L57:
        e = move-exception;
        Log.wtf("GooglePlayServicesUtil", String.valueOf(r6).concat(" requires Google Play services, but they're missing when getting application info."), e);
        return 1;
    L60:
        if (r14.enabled == true) goto L62;
        return 3;
    L62:
        return 0;
    L63:
        Log.w("GooglePlayServicesUtil", String.valueOf(r6).concat(" requires Google Play services, but they are missing."));
        return 1;
    L71:
        r8 = r7.getPackageInfo("com.android.vending", 8256);     // Catch: PackageManager.NameNotFoundException -> L33
    L33:
        r12 = String.valueOf(r6);
        r13 = " requires the Google Play Store, but it is missing.";
        goto L34
    L28:
        r5 = false;
        goto L29
    L23:
        if (DeviceProperties.zzb(r10) == true) goto L25;
        r2 = true;
    L5:
        Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        goto L7
    }

    @InlineMe
    @KeepForSdk
    @Deprecated
    public static boolean isGooglePlayServicesUid(@NonNull Context r0, int r1) {
        return UidVerifier.isGooglePlayServicesUid(r0, r1);
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    public static boolean isPlayServicesPossiblyUpdating(@NonNull Context r2, int r3) {
        if (r3 != 18) goto L5;
        return true;
    L5:
        if (r3 == 1) goto L7;
        return false;
    L7:
        return zza(r2, "com.google.android.gms");
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    public static boolean isPlayStorePossiblyUpdating(@NonNull Context r1, int r2) {
        if (r2 == 9) goto L5;
        return false;
    L5:
        return zza(r1, "com.android.vending");
    }

    @KeepForSdk
    @TargetApi(18)
    public static boolean isRestrictedUserProfile(@NonNull Context r1) {
        if (PlatformVersion.isAtLeastJellyBeanMR2() == false) goto L10;
        Object r0 = r1.getSystemService("user");
        Preconditions.checkNotNull(r0);
        Bundle r2 = ((UserManager) r0).getApplicationRestrictions(r1.getPackageName());
        if (r2 != null) goto L7;
        return false;
    L7:
        if ("true".equals(r2.getString("restricted_profile")) == false) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    @Deprecated
    @ShowFirstParty
    @InlineMe
    @KeepForSdk
    public static boolean isSidewinderDevice(@NonNull Context r0) {
        return DeviceProperties.isSidewinder(r0);
    }

    @KeepForSdk
    @Deprecated
    public static boolean isUserRecoverableError(int r2) {
        if (r2 != 1) goto L5;
    L12:
        return true;
    L5:
        if (r2 == 2) goto L12;
        if (r2 == 3) goto L12;
        if (r2 == 9) goto L12;
        return false;
    }

    @Deprecated
    @InlineMe
    @KeepForSdk
    @TargetApi(com.huawei.hms.api.ConnectionResult.SERVICE_MISSING_PERMISSION)
    public static boolean uidHasPackageName(@NonNull Context r0, int r1, @NonNull String r2) {
        return UidVerifier.uidHasPackageName(r0, r1, r2);
    }

    @TargetApi(21)
    static boolean zza(Context r5, String r6) {
        boolean r0 = r6.equals("com.google.android.gms");
        if (PlatformVersion.isAtLeastLollipop() == false) goto L24;
        Iterator<PackageInstaller.SessionInfo> r1 = r5.getPackageManager().getPackageInstaller().getAllSessions().iterator();
    L7:
        if (r1.hasNext() == false) goto L24;
        if (r6.equals(r1.next().getAppPackageName()) == false) goto L7;
        return true;
    L11:
        return false;
    L24:
        ApplicationInfo r7 = r5.getPackageManager().getApplicationInfo(r6, Segment.SIZE);     // Catch: PackageManager.NameNotFoundException -> L23
        if (r0 == false) goto L18;
        return r7.enabled;
    L18:
        if (r7.enabled == false) goto L22;
        if (isRestrictedUserProfile(r5) == true) goto L22;
        return true;
    L22:
        return false;
    }
}
