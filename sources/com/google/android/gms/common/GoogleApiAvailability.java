package com.google.android.gms.common;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.activity.result.IntentSenderRequest;
import androidx.annotation.GuardedBy;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.trusted.c;
import androidx.browser.trusted.d;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import com.google.android.gms.common.api.internal.zabw;
import com.google.android.gms.common.api.internal.zabx;
import com.google.android.gms.common.api.internal.zacc;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.zag;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.InstantApps;
import com.google.android.gms.internal.base.zae;
import com.google.android.gms.internal.base.zao;
import com.google.android.gms.internal.base.zap;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.errorprone.annotations.RestrictedInheritance;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@RestrictedInheritance(allowedOnPath = ".*java.*/com/google/android/gms.*", allowlistAnnotations = {com.google.android.gms.internal.base.zad.class, zae.class}, explanation = "Sub classing of GMS Core's APIs are restricted to GMS Core client libs and testing fakes.", link = "go/gmscore-restrictedinheritance")
public class GoogleApiAvailability extends GoogleApiAvailabilityLight {
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = 0;
    private static final Object zaa = null;
    private static final GoogleApiAvailability zab = null;

    @GuardedBy
    private String zac;

    static {
        zaa = new Object();
        zab = new GoogleApiAvailability();
        GOOGLE_PLAY_SERVICES_VERSION_CODE = GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
    }

    public GoogleApiAvailability() {
    }

    @NonNull
    public static GoogleApiAvailability getInstance() {
        return zab;
    }

    @NonNull
    public static final Task zai(@NonNull HasApiKey r4, @NonNull HasApiKey... r5) {
        Preconditions.checkNotNull(r4, "Requested API must not be null.");
        int r1 = r5.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        Preconditions.checkNotNull(r5[r2], "Requested API must not be null.");
        r2 = r2 + 1;
        goto L3
    L5:
        ArrayList r0 = new ArrayList(r5.length + 1);
        r0.add(r4);
        r0.addAll(Arrays.asList(r5));
        return GoogleApiManager.zaj().zam(r0);
    }

    @NonNull
    public Task<Void> checkApiAvailability(@NonNull GoogleApi<?> r1, @NonNull GoogleApi<?>... r2) {
        return zai(r1, r2).onSuccessTask(zab.zaa);
    }

    @NonNull
    public Task<Void> checkApiAvailability(@NonNull HasApiKey<?> r1, @NonNull HasApiKey<?>... r2) {
        return zai(r1, r2).onSuccessTask(zaa.zaa);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    @ShowFirstParty
    @KeepForSdk
    public int getClientVersion(@NonNull Context r1) {
        return super.getClientVersion(r1);
    }

    @Nullable
    public Dialog getErrorDialog(@NonNull Activity r2, int r3, int r4) {
        return getErrorDialog(r2, r3, r4, null);
    }

    @Nullable
    public Dialog getErrorDialog(@NonNull Activity r8, int r9, int r10, @Nullable DialogInterface.OnCancelListener r11) {
        return zaa(r8, r9, zag.zab(r8, getErrorResolutionIntent(r8, r9, "d"), r10), r11, null);
    }

    @Nullable
    public Dialog getErrorDialog(@NonNull Fragment r2, int r3, int r4) {
        return getErrorDialog(r2, r3, r4, null);
    }

    @Nullable
    public Dialog getErrorDialog(@NonNull Fragment r8, int r9, int r10, @Nullable DialogInterface.OnCancelListener r11) {
        Intent r0 = getErrorResolutionIntent(r8.requireContext(), r9, "d");
        return zaa(r8.requireContext(), r9, zag.zac(r8, r0, r10), r11, null);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    @Nullable
    @ShowFirstParty
    @KeepForSdk
    public Intent getErrorResolutionIntent(@Nullable Context r1, int r2, @Nullable String r3) {
        return super.getErrorResolutionIntent(r1, r2, r3);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    @Nullable
    public PendingIntent getErrorResolutionPendingIntent(@NonNull Context r1, int r2, int r3) {
        return super.getErrorResolutionPendingIntent(r1, r2, r3);
    }

    @Nullable
    public PendingIntent getErrorResolutionPendingIntent(@NonNull Context r2, @NonNull ConnectionResult r3) {
        if (r3.hasResolution() == false) goto L7;
        return r3.getResolution();
    L7:
        return getErrorResolutionPendingIntent(r2, r3.getErrorCode(), 0);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    @NonNull
    public final String getErrorString(int r1) {
        return super.getErrorString(r1);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    @ResultIgnorabilityUnspecified
    @HideFirstParty
    public int isGooglePlayServicesAvailable(@NonNull Context r1) {
        return super.isGooglePlayServicesAvailable(r1);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    @ShowFirstParty
    @KeepForSdk
    public int isGooglePlayServicesAvailable(@NonNull Context r1, int r2) {
        return super.isGooglePlayServicesAvailable(r1, r2);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    public final boolean isUserResolvableError(int r1) {
        return super.isUserResolvableError(r1);
    }

    @NonNull
    @MainThread
    public Task<Void> makeGooglePlayServicesAvailable(@NonNull Activity r4) {
        int r0 = GOOGLE_PLAY_SERVICES_VERSION_CODE;
        Preconditions.checkMainThread("makeGooglePlayServicesAvailable must be called from the main thread");
        int r1 = isGooglePlayServicesAvailable(r4, r0);
        if (r1 == 0) goto L7;
        zacc r5 = zacc.zaa(r4);
        r5.zah(new ConnectionResult(r1, null), 0);
        return r5.zad();
    L7:
        return Tasks.forResult(null);
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    public void setDefaultNotificationChannelId(@NonNull Context r2, @NonNull String r3) {
        if (PlatformVersion.isAtLeastO() == false) goto L5;
        Preconditions.checkNotNull(d.a((NotificationManager) Preconditions.checkNotNull(r2.getSystemService(RemoteMessageConst.NOTIFICATION)), r3));
    L5:
        Object r4 = zaa;
        monitor-enter(r4);
        this.zac = r3;     // Catch: Throwable -> L10
        monitor-exit(r4);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @ResultIgnorabilityUnspecified
    public boolean showErrorDialogFragment(@NonNull Activity r2, int r3, int r4) {
        return showErrorDialogFragment(r2, r3, r4, null);
    }

    @ResultIgnorabilityUnspecified
    public boolean showErrorDialogFragment(@NonNull Activity r1, int r2, int r3, @Nullable DialogInterface.OnCancelListener r4) {
        Dialog r5 = getErrorDialog(r1, r2, r3, r4);
        if (r5 != null) goto L6;
        return false;
    L6:
        zad(r1, r5, "GooglePlayServicesErrorDialog", r4);
        return true;
    }

    public boolean showErrorDialogFragment(@NonNull Activity r7, int r8, @NonNull androidx.activity.result.b<IntentSenderRequest> r9, @Nullable DialogInterface.OnCancelListener r10) {
        Dialog r11 = zaa(r7, r8, null, r10, new zac(this, r7, r8, r9));
        if (r11 != null) goto L6;
        return false;
    L6:
        zad(r7, r11, "GooglePlayServicesErrorDialog", r10);
        return true;
    }

    public void showErrorNotification(@NonNull Context r3, int r4) {
        zae(r3, r4, null, getErrorResolutionPendingIntent(r3, r4, 0, "n"));
    }

    public void showErrorNotification(@NonNull Context r3, @NonNull ConnectionResult r4) {
        PendingIntent r0 = getErrorResolutionPendingIntent(r3, r4);
        zae(r3, r4.getErrorCode(), null, r0);
    }

    @Nullable
    final Dialog zaa(@NonNull Context r6, int r7, @Nullable zag r8, @Nullable DialogInterface.OnCancelListener r9, @Nullable DialogInterface.OnClickListener r10) {
        AlertDialog.Builder r0 = null;
        if (r7 != 0) goto L5;
        return null;
    L5:
        TypedValue r1 = new TypedValue();
        r6.getTheme().resolveAttribute(R.attr.alertDialogTheme, r1, true);
        if ("Theme.Dialog.Alert".equals(r6.getResources().getResourceEntryName(r1.resourceId)) == false) goto L8;
        r0 = new AlertDialog.Builder(r6, 5);
    L8:
        if (r0 != null) goto L10;
        r0 = new AlertDialog.Builder(r6);
    L10:
        r0.setMessage(com.google.android.gms.common.internal.zac.zad(r6, r7));
        if (r9 == null) goto L13;
        r0.setOnCancelListener(r9);
    L13:
        String r11 = com.google.android.gms.common.internal.zac.zac(r6, r7);
        DialogInterface.OnClickListener r12 = r8;
        if (r11 == null) goto L18;
        if (r8 != null) goto L17;
        r12 = r10;
    L17:
        r0.setPositiveButton(r11, r12);
    L18:
        String r13 = com.google.android.gms.common.internal.zac.zag(r6, r7);
        if (r13 == null) goto L21;
        r0.setTitle(r13);
    L21:
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", new Object[]{Integer.valueOf(r7)}), new IllegalArgumentException());
        return r0.create();
    }

    @NonNull
    public final Dialog zab(@NonNull Activity r4, @NonNull DialogInterface.OnCancelListener r5) {
        ProgressBar r0 = new ProgressBar(r4, null, R.attr.progressBarStyleLarge);
        r0.setIndeterminate(true);
        r0.setVisibility(0);
        AlertDialog.Builder r2 = new AlertDialog.Builder(r4);
        r2.setView(r0);
        r2.setMessage(com.google.android.gms.common.internal.zac.zad(r4, 18));
        r2.setPositiveButton("", null);
        AlertDialog r1 = r2.create();
        zad(r4, r1, "GooglePlayServicesUpdatingDialog", r5);
        return r1;
    }

    @Nullable
    @ResultIgnorabilityUnspecified
    public final zabx zac(Context r3, zabw r4) {
        IntentFilter r0 = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        r0.addDataScheme("package");
        zabx r1 = new zabx(r4);
        zao.zaa(r3, r1, r0);
        r1.zaa(r3);
        if (isUninstalledAppPossiblyUpdating(r3, "com.google.android.gms") == true) goto L6;
        r4.zaa();
        r1.zab();
        return null;
    L6:
        return r1;
    }

    final void zad(Activity r2, Dialog r3, String r4, @Nullable DialogInterface.OnCancelListener r5) {
        if ((r2 instanceof FragmentActivity) == false) goto L6;
        FragmentManager r6 = ((FragmentActivity) r2).getSupportFragmentManager();
        SupportErrorDialogFragment.newInstance(r3, r5).show(r6, r4);
        return;
    L6:
        android.app.FragmentManager r7 = r2.getFragmentManager();
        ErrorDialogFragment.newInstance(r3, r5).show(r7, r4);
    }

    @TargetApi(20)
    final void zae(Context r9, int r10, @Nullable String r11, @Nullable PendingIntent r12) {
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", new Object[]{Integer.valueOf(r10), null}), new IllegalArgumentException());
        if (r10 != 18) goto L6;
        zaf(r9);
        return;
    L6:
        if (r12 == null) goto L8;
        String r0 = com.google.android.gms.common.internal.zac.zaf(r9, r10);
        String r1 = com.google.android.gms.common.internal.zac.zae(r9, r10);
        Resources r4 = r9.getResources();
        NotificationManager r5 = (NotificationManager) Preconditions.checkNotNull(r9.getSystemService(RemoteMessageConst.NOTIFICATION));
        NotificationCompat.d r2 = new NotificationCompat.d(r9).C(true).l(true).r(r0).K(new NotificationCompat.b().q(r1));
        if (DeviceProperties.isWearable(r9) == false) goto L17;
        Preconditions.checkState(PlatformVersion.isAtLeastKitKatWatch());
        r2.I(r9.getApplicationInfo().icon).F(2);
        if (DeviceProperties.isWearableWithoutPlayStore(r9) == false) goto L16;
        r2.a(com.live.party.R.drawable.common_full_open_on_phone, r4.getString(com.live.party.R.string.common_open_on_phone), r12);
    L19:
        if (PlatformVersion.isAtLeastO() == false) goto L33;
        Preconditions.checkState(PlatformVersion.isAtLeastO());
        Object r13 = zaa;
        monitor-enter(r13);
        String r3 = this.zac;     // Catch: Throwable -> L42
        monitor-exit(r13);     // Catch: Throwable -> L42
        if (r3 != null) goto L32;
        r3 = "com.google.android.gms.availability";
        NotificationChannel r14 = d.a(r5, "com.google.android.gms.availability");
        String r15 = com.google.android.gms.common.internal.zac.zab(r9);
        if (r14 != null) goto L30;
        c.a(r5, new NotificationChannel("com.google.android.gms.availability", r15, 4));
        goto L32
    L30:
        if (r15.contentEquals(a.a(r14)) == true) goto L32;
        b.a(r14, r15);
        c.a(r5, r14);
    L32:
        r2.n(r3);
    L42:
        th = move-exception;
        throw th;
    L33:
        Notification r16 = r2.b();
        if (r10 == 1) goto L39;
        if (r10 == 2) goto L39;
        if (r10 == 3) goto L39;
        int r17 = 39789;
    L40:
        r5.notify(r17, r16);
        return;
    L39:
        GooglePlayServicesUtilLight.sCanceledAvailabilityNotification.set(false);
        r17 = 10436;
        goto L40
    L16:
        r2.p(r12);
        goto L19
    L17:
        r2.I(R.drawable.stat_sys_warning).L(r4.getString(com.live.party.R.string.common_google_play_services_notification_ticker)).O(System.currentTimeMillis()).p(r12).q(r1);
        goto L19
    L8:
        if (r10 != 6) goto L47;
        Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
        return;
    }

    final void zaf(Context r4) {
        new zad(this, r4).sendEmptyMessageDelayed(1, 120000);
    }

    @ResultIgnorabilityUnspecified
    public final boolean zag(@NonNull Activity r8, @NonNull LifecycleFragment r9, int r10, int r11, @Nullable DialogInterface.OnCancelListener r12) {
        Dialog r13 = zaa(r8, r10, zag.zad(r9, getErrorResolutionIntent(r8, r10, "d"), 2), r12, null);
        if (r13 != null) goto L6;
        return false;
    L6:
        zad(r8, r13, "GooglePlayServicesErrorDialog", r12);
        return true;
    }

    public final boolean zah(@NonNull Context r6, @NonNull ConnectionResult r7, int r8) {
        if (InstantApps.isInstantApp(r6) == false) goto L5;
        return false;
    L5:
        PendingIntent r0 = getErrorResolutionPendingIntent(r6, r7);
        if (r0 == null) goto L9;
        zae(r6, r7.getErrorCode(), null, PendingIntent.getActivity(r6, 0, GoogleApiActivity.zaa(r6, r0, r8, true), zap.zaa | 134217728));
        return true;
    L9:
        return false;
    }
}
