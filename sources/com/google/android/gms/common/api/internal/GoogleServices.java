package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.internal.zzah;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.live.party.R;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
@Deprecated
public final class GoogleServices {
    private static final Object zza = null;

    @Nullable
    @GuardedBy
    private static GoogleServices zzb;

    @Nullable
    private final String zzc;
    private final Status zzd;
    private final boolean zze;
    private final boolean zzf;

    static {
        zza = new Object();
    }

    @KeepForSdk
    @VisibleForTesting
    GoogleServices(Context r5) {
        Resources r0 = r5.getResources();
        int r1 = r0.getIdentifier("google_app_measurement_enable", "integer", r0.getResourcePackageName(R.string.common_google_play_services_unknown_issue));
        boolean r2 = true;
        if (r1 == 0) goto L12;
        int r3 = r0.getInteger(r1);
        if (r3 == 0) goto L7;
        boolean r4 = false;
    L8:
        if (r3 != 0) goto L11;
        r2 = false;
    L11:
        this.zzf = r4;
    L13:
        this.zze = r2;
        String r6 = zzah.zzb(r5);
        if (r6 != null) goto L17;
        r6 = new StringResourceValueReader(r5).getString("google_app_id");
    L17:
        if (TextUtils.isEmpty(r6) == false) goto L20;
        this.zzd = new Status(10, "Missing google app id value from from string resources with name google_app_id.");
        this.zzc = null;
        return;
    L20:
        this.zzc = r6;
        this.zzd = Status.RESULT_SUCCESS;
        return;
    L7:
        r4 = true;
        goto L8
    L12:
        this.zzf = false;
        goto L13
    }

    @KeepForSdk
    @VisibleForTesting
    GoogleServices(String r1, boolean r2) {
        this.zzc = r1;
        this.zzd = Status.RESULT_SUCCESS;
        this.zze = r2;
        this.zzf = !r2;
    }

    @KeepForSdk
    private static GoogleServices checkInitialized(String r4) {
        Object r0 = zza;
        monitor-enter(r0);
        GoogleServices r1 = zzb;     // Catch: Throwable -> L10
        if (r1 == null) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L9:
        throw new IllegalStateException("Initialize must be called before " + r4 + ".");     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    @VisibleForTesting
    static void clearInstanceForTest() {
        Object r0 = zza;
        monitor-enter(r0);
        zzb = null;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Nullable
    @KeepForSdk
    public static String getGoogleAppId() {
        return checkInitialized("getGoogleAppId").zzc;
    }

    @NonNull
    @KeepForSdk
    public static Status initialize(@NonNull Context r2) {
        Preconditions.checkNotNull(r2, "Context must not be null.");
        Object r0 = zza;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (zzb != null) goto L7;
        zzb = new GoogleServices(r2);     // Catch: Throwable -> L10
    L7:
        Status r3 = zzb.zzd;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r3;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public static Status initialize(@NonNull Context r1, @NonNull String r2, boolean r3) {
        Preconditions.checkNotNull(r1, "Context must not be null.");
        Preconditions.checkNotEmpty(r2, "App ID must be nonempty.");
        Object r4 = zza;
        monitor-enter(r4);
        GoogleServices r0 = zzb;     // Catch: Throwable -> L12
        if (r0 == null) goto L9;
        Status r5 = r0.checkGoogleAppId(r2);     // Catch: Throwable -> L12
        monitor-exit(r4);     // Catch: Throwable -> L12
        return r5;
    L9:
        GoogleServices r6 = new GoogleServices(r2, r3);     // Catch: Throwable -> L12
        zzb = r6;     // Catch: Throwable -> L12
        Status r7 = r6.zzd;     // Catch: Throwable -> L12
        monitor-exit(r4);     // Catch: Throwable -> L12
        return r7;
    L12:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    public static boolean isMeasurementEnabled() {
        GoogleServices r0 = checkInitialized("isMeasurementEnabled");
        if (r0.zzd.isSuccess() == true) goto L5;
        return false;
    L5:
        if (r0.zze == false) goto L10;
        return true;
    L10:
        return false;
    }

    @KeepForSdk
    public static boolean isMeasurementExplicitlyDisabled() {
        return checkInitialized("isMeasurementExplicitlyDisabled").zzf;
    }

    @KeepForSdk
    @VisibleForTesting
    Status checkGoogleAppId(String r5) {
        String r0 = this.zzc;
        if (r0 == null) goto L9;
        if (r0.equals(r5) == true) goto L9;
        return new Status(10, "Initialize was called with two different Google App IDs.  Only the first app ID will be used: '" + this.zzc + "'.");
    L9:
        return Status.RESULT_SUCCESS;
    }
}
