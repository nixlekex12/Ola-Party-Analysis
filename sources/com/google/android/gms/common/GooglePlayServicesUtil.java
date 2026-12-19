package com.google.android.gms.common;

import android.app.Activity;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.internal.zag;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: loaded from: classes2.dex */
public final class GooglePlayServicesUtil extends GooglePlayServicesUtilLight {

    @NonNull
    @Deprecated
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";

    @Deprecated
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = 0;

    static {
        GOOGLE_PLAY_SERVICES_VERSION_CODE = GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
    }

    private GooglePlayServicesUtil() {
    }

    @Nullable
    @Deprecated
    public static Dialog getErrorDialog(int r1, @NonNull Activity r2, int r3) {
        return getErrorDialog(r1, r2, r3, null);
    }

    @Nullable
    @Deprecated
    public static Dialog getErrorDialog(int r2, @NonNull Activity r3, int r4, @Nullable DialogInterface.OnCancelListener r5) {
        if (true != GooglePlayServicesUtilLight.isPlayServicesPossiblyUpdating(r3, r2)) goto L6;
        r2 = 18;
    L6:
        return GoogleApiAvailability.getInstance().getErrorDialog(r3, r2, r4, r5);
    }

    @NonNull
    @Deprecated
    public static PendingIntent getErrorPendingIntent(int r0, @NonNull Context r1, int r2) {
        return GooglePlayServicesUtilLight.getErrorPendingIntent(r0, r1, r2);
    }

    @NonNull
    @VisibleForTesting
    @Deprecated
    public static String getErrorString(int r0) {
        return GooglePlayServicesUtilLight.getErrorString(r0);
    }

    @NonNull
    public static Context getRemoteContext(@NonNull Context r0) {
        return GooglePlayServicesUtilLight.getRemoteContext(r0);
    }

    @NonNull
    public static Resources getRemoteResource(@NonNull Context r0) {
        return GooglePlayServicesUtilLight.getRemoteResource(r0);
    }

    @ResultIgnorabilityUnspecified
    @HideFirstParty
    @Deprecated
    public static int isGooglePlayServicesAvailable(@NonNull Context r0) {
        return GooglePlayServicesUtilLight.isGooglePlayServicesAvailable(r0);
    }

    @KeepForSdk
    @Deprecated
    public static int isGooglePlayServicesAvailable(@NonNull Context r0, int r1) {
        return GooglePlayServicesUtilLight.isGooglePlayServicesAvailable(r0, r1);
    }

    @Deprecated
    public static boolean isUserRecoverableError(int r0) {
        return GooglePlayServicesUtilLight.isUserRecoverableError(r0);
    }

    @ResultIgnorabilityUnspecified
    @Deprecated
    public static boolean showErrorDialogFragment(int r1, @NonNull Activity r2, int r3) {
        return showErrorDialogFragment(r1, r2, r3, null);
    }

    @ResultIgnorabilityUnspecified
    @Deprecated
    public static boolean showErrorDialogFragment(int r1, @NonNull Activity r2, int r3, @Nullable DialogInterface.OnCancelListener r4) {
        return showErrorDialogFragment(r1, r2, null, r3, r4);
    }

    @ResultIgnorabilityUnspecified
    public static boolean showErrorDialogFragment(int r8, @NonNull Activity r9, @Nullable Fragment r10, int r11, @Nullable DialogInterface.OnCancelListener r12) {
        if (true != GooglePlayServicesUtilLight.isPlayServicesPossiblyUpdating(r9, r8)) goto L5;
        int r4 = 18;
    L6:
        GoogleApiAvailability r13 = GoogleApiAvailability.getInstance();
        if (r10 == null) goto L9;
        Dialog r14 = r13.zaa(r9, r4, zag.zac(r10, GoogleApiAvailability.getInstance().getErrorResolutionIntent(r9, r4, "d"), r11), r12, null);
        if (r14 != null) goto L14;
        return false;
    L14:
        r13.zad(r9, r14, "GooglePlayServicesErrorDialog", r12);
        return true;
    L9:
        return r13.showErrorDialogFragment(r9, r4, r11, r12);
    L5:
        r4 = r8;
        goto L6
    }

    @Deprecated
    public static void showErrorNotification(int r2, @NonNull Context r3) {
        GoogleApiAvailability r0 = GoogleApiAvailability.getInstance();
        if (GooglePlayServicesUtilLight.isPlayServicesPossiblyUpdating(r3, r2) == false) goto L5;
    L9:
        r0.zaf(r3);
        return;
    L5:
        if (GooglePlayServicesUtilLight.isPlayStorePossiblyUpdating(r3, r2) == true) goto L9;
        r0.showErrorNotification(r3, r2);
    }
}
