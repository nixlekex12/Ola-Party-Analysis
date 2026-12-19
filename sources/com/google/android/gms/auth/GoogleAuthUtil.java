package com.google.android.gms.auth;

import android.accounts.Account;
import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.Preconditions;
import com.huawei.hms.adapter.internal.AvailableCode;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class GoogleAuthUtil extends zzl {
    private GoogleAuthUtil() {
    }

    public static void clearToken(@NonNull Context r0, @NonNull String r1) throws GooglePlayServicesAvailabilityException, GoogleAuthException, IOException {
        zzl.clearToken(r0, r1);
    }

    @NonNull
    public static List<AccountChangeEvent> getAccountChangeEvents(@NonNull Context r0, int r1, @NonNull String r2) throws GoogleAuthException, IOException {
        return zzl.getAccountChangeEvents(r0, r1, r2);
    }

    @NonNull
    public static String getAccountId(@NonNull Context r0, @NonNull String r1) throws GoogleAuthException, IOException {
        return zzl.getAccountId(r0, r1);
    }

    @NonNull
    public static String getToken(@NonNull Context r0, @NonNull Account r1, @NonNull String r2) throws IOException, UserRecoverableAuthException, GoogleAuthException {
        return zzl.getToken(r0, r1, r2);
    }

    @NonNull
    public static String getToken(@NonNull Context r0, @NonNull Account r1, @NonNull String r2, @NonNull Bundle r3) throws IOException, UserRecoverableAuthException, GoogleAuthException {
        return zzl.getToken(r0, r1, r2, r3);
    }

    @NonNull
    @Deprecated
    public static String getToken(@NonNull Context r0, @NonNull String r1, @NonNull String r2) throws IOException, UserRecoverableAuthException, GoogleAuthException {
        return zzl.getToken(r0, r1, r2);
    }

    @NonNull
    @Deprecated
    public static String getToken(@NonNull Context r0, @NonNull String r1, @NonNull String r2, @NonNull Bundle r3) throws IOException, UserRecoverableAuthException, GoogleAuthException {
        return zzl.getToken(r0, r1, r2, r3);
    }

    @NonNull
    public static String getTokenWithNotification(@NonNull Context r2, @NonNull Account r3, @NonNull String r4, @NonNull Bundle r5) throws IOException, UserRecoverableNotifiedException, GoogleAuthException {
        if (r5 != null) goto L4;
        r5 = new Bundle();
    L4:
        r5.putBoolean("handle_notification", true);
        return zzg(r2, r3, r4, r5).zza();
    }

    @NonNull
    public static String getTokenWithNotification(@NonNull Context r1, @NonNull Account r2, @NonNull String r3, @NonNull Bundle r4, @NonNull Intent r5) throws IOException, UserRecoverableNotifiedException, GoogleAuthException {
        zzl.zzf(r5);
        if (r4 != null) goto L5;
        r4 = new Bundle();
    L5:
        r4.putParcelable("callback_intent", r5);
        r4.putBoolean("handle_notification", true);
        return zzg(r1, r2, r3, r4).zza();
    }

    @NonNull
    public static String getTokenWithNotification(@NonNull Context r1, @NonNull Account r2, @NonNull String r3, @NonNull Bundle r4, @NonNull String r5, @NonNull Bundle r6) throws IOException, UserRecoverableNotifiedException, GoogleAuthException {
        Preconditions.checkNotEmpty(r5, "Authority cannot be empty or null.");
        if (r4 != null) goto L5;
        r4 = new Bundle();
    L5:
        if (r6 != null) goto L7;
        r6 = new Bundle();
    L7:
        ContentResolver.validateSyncExtrasBundle(r6);
        r4.putString("authority", r5);
        r4.putBundle("sync_extras", r6);
        r4.putBoolean("handle_notification", true);
        return zzg(r1, r2, r3, r4).zza();
    }

    @NonNull
    @Deprecated
    public static String getTokenWithNotification(@NonNull Context r2, @NonNull String r3, @NonNull String r4, @NonNull Bundle r5) throws IOException, UserRecoverableNotifiedException, GoogleAuthException {
        return getTokenWithNotification(r2, new Account(r3, "com.google"), r4, r5);
    }

    @NonNull
    @Deprecated
    public static String getTokenWithNotification(@NonNull Context r2, @NonNull String r3, @NonNull String r4, @NonNull Bundle r5, @NonNull Intent r6) throws IOException, UserRecoverableNotifiedException, GoogleAuthException {
        return getTokenWithNotification(r2, new Account(r3, "com.google"), r4, r5, r6);
    }

    @NonNull
    @Deprecated
    public static String getTokenWithNotification(@NonNull Context r6, @NonNull String r7, @NonNull String r8, @NonNull Bundle r9, @NonNull String r10, @NonNull Bundle r11) throws IOException, UserRecoverableNotifiedException, GoogleAuthException {
        return getTokenWithNotification(r6, new Account(r7, "com.google"), r8, r9, r10, r11);
    }

    @RequiresPermission
    @Deprecated
    public static void invalidateToken(@NonNull Context r0, @NonNull String r1) {
        zzl.invalidateToken(r0, r1);
    }

    @NonNull
    @TargetApi(23)
    public static Bundle removeAccount(@NonNull Context r0, @NonNull Account r1) throws GoogleAuthException, IOException {
        return zzl.removeAccount(r0, r1);
    }

    @NonNull
    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    public static Boolean requestGoogleAccountsAccess(@NonNull Context r0) throws GoogleAuthException, IOException {
        return zzl.requestGoogleAccountsAccess(r0);
    }

    private static TokenData zzg(Context r3, Account r4, String r5, Bundle r6) throws IOException, GoogleAuthException {
        TokenData r7 = zzl.zza(r3, r4, r5, r6);     // Catch: UserRecoverableAuthException -> L5 GooglePlayServicesAvailabilityException -> L8
        GooglePlayServicesUtilLight.cancelAvailabilityErrorNotifications(r3);     // Catch: UserRecoverableAuthException -> L5 GooglePlayServicesAvailabilityException -> L8
        return r7;
    L8:
        e = move-exception;
        GooglePlayServicesUtil.showErrorNotification(e.getConnectionStatusCode(), r3);
        Log.w("GoogleAuthUtil", "Error when getting token", e);
        throw new UserRecoverableNotifiedException("User intervention required. Notification has been pushed.", e);
    L5:
        e = move-exception;
        GooglePlayServicesUtilLight.cancelAvailabilityErrorNotifications(r3);
        Log.w("GoogleAuthUtil", "Error when getting token", e);
        throw new UserRecoverableNotifiedException("User intervention required. Notification has been pushed.", e);
    }
}
