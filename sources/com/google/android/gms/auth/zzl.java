package com.google.android.gms.auth;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.common.BlockingServiceConnection;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.internal.GmsClientSupervisor;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.internal.auth.zzbw;
import com.google.android.gms.internal.auth.zzby;
import com.google.android.gms.internal.auth.zzdc;
import com.google.android.gms.internal.auth.zzhs;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.huawei.hms.adapter.internal.AvailableCode;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
public class zzl {

    @ShowFirstParty
    public static final String[] zza = null;

    @ShowFirstParty
    @SuppressLint({"InlinedApi"})
    public static final String zzb = null;
    private static final ComponentName zzc = null;
    private static final Logger zzd = null;

    static {
        zza = new String[]{"com.google", "com.google.work", "cn.google"};
        zzb = "androidPackageName";
        zzc = new ComponentName("com.google.android.gms", "com.google.android.gms.auth.GetToken");
        zzd = zzd.zza(new String[]{"GoogleAuthUtil"});
    }

    zzl() {
    }

    public static void clearToken(Context r2, String r3) throws GoogleAuthException, IOException {
        zze(r2, r3, 0);
    }

    public static List<AccountChangeEvent> getAccountChangeEvents(Context r2, int r3, String r4) throws GoogleAuthException, IOException {
        Preconditions.checkNotEmpty(r4, "accountName must be provided");
        Preconditions.checkNotMainThread("Calling this from your main thread can lead to deadlock");
        zzk(r2, 8400000);
        AccountChangeEventsRequest r0 = new AccountChangeEventsRequest();
        r0.setAccountName(r4);
        r0.setEventIndex(r3);
        zzdc.zze(r2);
        if (zzhs.zzd() == true) goto L5;
    L11:
        zzi r5 = new zzi(r0);
        return (List) zzh(r2, zzc, r5, 0);
    L5:
        if (zzo(r2) == false) goto L11;
        AccountChangeEventsResponse r6 = (AccountChangeEventsResponse) zzi(com.google.android.gms.internal.auth.zzh.zza(r2).zzb(r0), "account change events retrieval");     // Catch: ApiException -> L9
        zzj(r6);     // Catch: ApiException -> L9
        return r6.getEvents();
    L9:
        e = move-exception;
        zzl(e, "account change events retrieval");
        goto L11
    }

    public static String getAccountId(Context r2, String r3) throws GoogleAuthException, IOException {
        Preconditions.checkNotEmpty(r3, "accountName must be provided");
        Preconditions.checkNotMainThread("Calling this from your main thread can lead to deadlock");
        zzk(r2, 8400000);
        return getToken(r2, r3, "^^_account_id_^^", new Bundle());
    }

    public static String getToken(Context r1, Account r2, String r3) throws IOException, UserRecoverableAuthException, GoogleAuthException {
        return getToken(r1, r2, r3, new Bundle());
    }

    public static String getToken(Context r0, Account r1, String r2, Bundle r3) throws IOException, UserRecoverableAuthException, GoogleAuthException {
        zzn(r1);
        return zza(r0, r1, r2, r3).zza();
    }

    @Deprecated
    public static String getToken(Context r2, String r3, String r4) throws IOException, UserRecoverableAuthException, GoogleAuthException {
        return getToken(r2, new Account(r3, "com.google"), r4);
    }

    @Deprecated
    public static String getToken(Context r2, String r3, String r4, Bundle r5) throws IOException, UserRecoverableAuthException, GoogleAuthException {
        return getToken(r2, new Account(r3, "com.google"), r4, r5);
    }

    @RequiresPermission
    @Deprecated
    public static void invalidateToken(Context r1, String r2) {
        AccountManager.get(r1).invalidateAuthToken("com.google", r2);
    }

    @ShowFirstParty
    @TargetApi(23)
    public static Bundle removeAccount(Context r3, final Account r4) throws GoogleAuthException, IOException {
        Preconditions.checkNotNull(r3);
        zzn(r4);
        zzk(r3, 8400000);
        zzdc.zze(r3);
        if (zzhs.zze() == true) goto L5;
    L11:
        zzk r0 = new zzg(r4);
        return (Bundle) zzh(r3, zzc, r0, 0);
    L5:
        if (zzo(r3) == false) goto L11;
        Bundle r1 = (Bundle) zzi(com.google.android.gms.internal.auth.zzh.zza(r3).zzd(r4), "account removal");     // Catch: ApiException -> L9
        zzj(r1);     // Catch: ApiException -> L9
        return r1;
    L9:
        e = move-exception;
        zzl(e, "account removal");
        goto L11
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    public static Boolean requestGoogleAccountsAccess(Context r8) throws GoogleAuthException, IOException {
        Preconditions.checkNotNull(r8);
        zzk(r8, 11400000);
        String r0 = r8.getApplicationInfo().packageName;
        zzdc.zze(r8);
        if (zzhs.zze() == false) goto L20;
        if (zzo(r8) == false) goto L20;
        Bundle r1 = (Bundle) zzi(com.google.android.gms.internal.auth.zzh.zza(r8).zze(r0), "google accounts access request");     // Catch: ApiException -> L17
        String r3 = r1.getString("Error");     // Catch: ApiException -> L17
        Intent r2 = (Intent) r1.getParcelable("userRecoveryIntent");     // Catch: ApiException -> L17
        zzby r4 = zzby.zza(r3);     // Catch: ApiException -> L17
        if (zzby.zzc.equals(r4) == false) goto L12;
        return Boolean.TRUE;
    L12:
        if (zzby.zzb(r4) == false) goto L16;
        zzd.w("isUserRecoverableError status: " + String.valueOf(r4), new Object[0]);     // Catch: ApiException -> L17
        throw new UserRecoverableAuthException(r3, r2);     // Catch: ApiException -> L17
    L16:
        throw new GoogleAuthException(r3);     // Catch: ApiException -> L17
    L17:
        e = move-exception;
        zzl(e, "google accounts access request");
    L20:
        return (Boolean) zzh(r8, zzc, new zzj(r0), 0);
    }

    public static TokenData zza(Context r2, final Account r3, final String r4, Bundle r5) throws IOException, UserRecoverableAuthException, GoogleAuthException {
        Preconditions.checkNotMainThread("Calling this from your main thread can lead to deadlock");
        Preconditions.checkNotEmpty(r4, "Scope cannot be empty or null.");
        zzn(r3);
        zzk(r2, 8400000);
        if (r5 != null) goto L5;
        final Bundle r6 = new Bundle();
    L6:
        zzm(r2, r6);
        zzdc.zze(r2);
        if (zzhs.zze() == true) goto L9;
    L15:
        zzk r0 = new zzf(r3, r4, r6);
        return (TokenData) zzh(r2, zzc, r0, 0);
    L9:
        if (zzo(r2) == false) goto L15;
        Bundle r1 = (Bundle) zzi(com.google.android.gms.internal.auth.zzh.zza(r2).zzc(r3, r4, r6), "token retrieval");     // Catch: ApiException -> L13
        zzj(r1);     // Catch: ApiException -> L13
        return zzg(r1);
    L13:
        e = move-exception;
        zzl(e, "token retrieval");
        goto L15
    L5:
        r6 = new Bundle(r5);
        goto L6
    }

    static /* synthetic */ TokenData zzb(Account r0, String r1, Bundle r2, IBinder r3) throws RemoteException, IOException, GoogleAuthException {
        Bundle r4 = com.google.android.gms.internal.auth.zze.zzb(r3).zze(r0, r1, r2);
        if (r4 == null) goto L7;
        return zzg(r4);
    L7:
        throw new IOException("Service call returned null");
    }

    static /* bridge */ /* synthetic */ Logger zzc() {
        return zzd;
    }

    static /* bridge */ /* synthetic */ Object zzd(Object r0) {
        zzj(r0);
        return r0;
    }

    @ShowFirstParty
    public static void zze(Context r2, String r3, long r4) throws GoogleAuthException, IOException {
        Preconditions.checkNotMainThread("Calling this from your main thread can lead to deadlock");
        zzk(r2, 8400000);
        Bundle r5 = new Bundle();
        zzm(r2, r5);
        zzdc.zze(r2);
        if (zzhs.zze() == true) goto L5;
    L11:
        zzh r6 = new zzh(r3, r5);
        zzh(r2, zzc, r6, 0);
        return;
    L5:
        if (zzo(r2) == false) goto L11;
        com.google.android.gms.internal.auth.zzg r7 = com.google.android.gms.internal.auth.zzh.zza(r2);
        zzbw r0 = new zzbw();
        r0.zza(r3);
        zzi(r7.zza(r0), "clear token");     // Catch: ApiException -> L9
        return;
    L9:
        e = move-exception;
        zzl(e, "clear token");
        goto L11
    }

    static void zzf(Intent r1) {
        if (r1 == null) goto L9;
        Intent.parseUri(r1.toUri(1), 1);     // Catch: URISyntaxException -> L6
        return;
    L7:
        throw new IllegalArgumentException("Parameter callback contains invalid data. It must be serializable using toUri() and parseUri().");
    L9:
        throw new IllegalArgumentException("Callback cannot be null.");
    }

    private static TokenData zzg(Bundle r4) throws GoogleAuthException, IOException {
        Parcelable.Creator<TokenData> r0 = TokenData.CREATOR;
        ClassLoader r1 = TokenData.class.getClassLoader();
        if (r1 == null) goto L5;
        r4.setClassLoader(r1);
    L5:
        Bundle r2 = r4.getBundle("tokenDetails");
        if (r2 != null) goto L8;
        TokenData r3 = null;
    L11:
        if (r3 == null) goto L13;
        return r3;
    L13:
        String r5 = r4.getString("Error");
        Preconditions.checkNotNull(r5);
        Intent r6 = (Intent) r4.getParcelable("userRecoveryIntent");
        zzby r7 = zzby.zza(r5);
        if (zzby.zzb(r7) == false) goto L16;
        zzd.w("isUserRecoverableError status: ".concat(String.valueOf(r7)), new Object[0]);
        throw new UserRecoverableAuthException(r5, r6);
    L16:
        if (zzby.zze.equals(r7) == true) goto L29;
        if (zzby.zzf.equals(r7) == true) goto L29;
        if (zzby.zzg.equals(r7) == true) goto L29;
        if (zzby.zzaf.equals(r7) == true) goto L29;
        if (zzby.zzah.equals(r7) == true) goto L29;
        throw new GoogleAuthException(r5);
    L29:
        throw new IOException(r5);
    L8:
        if (r1 == null) goto L10;
        r2.setClassLoader(r1);
    L10:
        r3 = (TokenData) r2.getParcelable("TokenData");
        goto L11
    }

    private static Object zzh(Context r2, ComponentName r3, zzk r4, long r5) throws IOException, GoogleAuthException {
        BlockingServiceConnection r0 = new BlockingServiceConnection();
        GmsClientSupervisor r6 = GmsClientSupervisor.getInstance(r2);
        if (r6.bindService(r3, r0, "GoogleAuthUtil") == false) goto L20;
        Object r7 = r4.zza(r0.getService());     // Catch: Throwable -> L8 Throwable -> L10 RemoteException -> L12 TimeoutException -> L14
        r6.unbindService(r3, r0, "GoogleAuthUtil");
        return r7;
    L10:
        e = move-exception;
        Log.i("GoogleAuthUtil", "Error on service connection.", e);     // Catch: Throwable -> L8
        throw new IOException("Error on service connection.", e);     // Catch: Throwable -> L8
    L20:
        throw new IOException("Could not bind to service.");
    L8:
        th = move-exception;
        r6.unbindService(r3, r0, "GoogleAuthUtil");
        throw th;
    L21:
        e = move-exception;
        Log.w("GoogleAuthUtil", String.format("SecurityException while bind to auth service: %s", new Object[]{e.getMessage()}));
        throw new IOException("SecurityException while binding to Auth service.", e);
    }

    private static Object zzi(Task r4, String r5) throws IOException, ApiException {
        return Tasks.await(r4);
    L8:
        e = move-exception;
        String r6 = String.format("Interrupted while waiting for the task of %s to finish.", new Object[]{r5});
        zzd.w(r6, new Object[0]);
        throw new IOException(r6, e);
    L5:
        e = move-exception;
        String r7 = String.format("Canceled while waiting for the task of %s to finish.", new Object[]{r5});
        zzd.w(r7, new Object[0]);
        throw new IOException(r7, e);
    L11:
        e = move-exception;
        Throwable r2 = e.getCause();
        if ((r2 instanceof ApiException) == true) goto L15;
        String r8 = String.format("Unable to get a result for %s due to ExecutionException.", new Object[]{r5});
        zzd.w(r8, new Object[0]);
        throw new IOException(r8, e);
    L15:
        throw ((ApiException) r2);
    }

    private static Object zzj(Object r2) throws IOException {
        if (r2 == null) goto L4;
        return r2;
    L4:
        zzd.w("Service call returned null.", new Object[0]);
        throw new IOException("Service unavailable.");
    }

    private static void zzk(Context r2, int r3) throws GoogleAuthException {
        GooglePlayServicesUtilLight.ensurePlayServicesAvailable(r2.getApplicationContext(), r3);     // Catch: GooglePlayServicesIncorrectManifestValueException -> L4 GooglePlayServicesNotAvailableException -> L6 GooglePlayServicesRepairableException -> L9
        return;
    L4:
        e = e;
    L8:
        throw new GoogleAuthException(e.getMessage(), e);
    L6:
        e = e;
    L9:
        e = move-exception;
        throw new GooglePlayServicesAvailabilityException(e.getConnectionStatusCode(), e.getMessage(), e.getIntent());
    }

    private static void zzl(ApiException r3, String r4) {
        zzd.w("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", new Object[]{r4, Log.getStackTraceString(r3)});
    }

    private static void zzm(Context r2, Bundle r3) {
        String r4 = r2.getApplicationInfo().packageName;
        r3.putString("clientPackageName", r4);
        String r0 = zzb;
        if (TextUtils.isEmpty(r3.getString(r0)) == false) goto L5;
        r3.putString(r0, r4);
    L5:
        r3.putLong("service_connection_start_time_millis", SystemClock.elapsedRealtime());
    }

    private static void zzn(Account r4) {
        if (r4 == null) goto L17;
        if (TextUtils.isEmpty(r4.name) == true) goto L15;
        String[] r0 = zza;
        int r1 = 0;
    L7:
        if (r1 >= 3) goto L13;
        if (r0[r1].equals(r4.type) == true) goto L10;
        r1 = r1 + 1;
        goto L7
    L10:
        return;
    L13:
        throw new IllegalArgumentException("Account type not supported");
    L15:
        throw new IllegalArgumentException("Account name cannot be empty!");
    L17:
        throw new IllegalArgumentException("Account cannot be null");
    }

    private static boolean zzo(Context r3) {
        if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(r3, 17895000) == 0) goto L5;
        return false;
    L5:
        List r0 = zzhs.zzb().zzl();
        String r4 = r3.getApplicationInfo().packageName;
        Iterator r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        if (((String) r1.next()).equals(r4) == false) goto L7;
        return false;
    L11:
        return true;
    }
}
