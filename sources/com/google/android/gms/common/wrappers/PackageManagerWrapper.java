package com.google.android.gms.common.wrappers;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Binder;
import android.os.Process;
import androidx.annotation.NonNull;
import androidx.core.util.d;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.huawei.hms.api.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class PackageManagerWrapper {

    @NonNull
    protected final Context zza;

    public PackageManagerWrapper(@NonNull Context r1) {
        this.zza = r1;
    }

    @KeepForSdk
    public int checkCallingOrSelfPermission(@NonNull String r2) {
        return this.zza.checkCallingOrSelfPermission(r2);
    }

    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public int checkPermission(@NonNull String r2, @NonNull String r3) {
        return this.zza.getPackageManager().checkPermission(r2, r3);
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public ApplicationInfo getApplicationInfo(@NonNull String r2, int r3) throws PackageManager.NameNotFoundException {
        return this.zza.getPackageManager().getApplicationInfo(r2, r3);
    }

    @NonNull
    @KeepForSdk
    public CharSequence getApplicationLabel(@NonNull String r4) throws PackageManager.NameNotFoundException {
        Context r0 = this.zza;
        return r0.getPackageManager().getApplicationLabel(r0.getPackageManager().getApplicationInfo(r4, 0));
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public d<CharSequence, Drawable> getApplicationLabelAndIcon(@NonNull String r3) throws PackageManager.NameNotFoundException {
        ApplicationInfo r4 = this.zza.getPackageManager().getApplicationInfo(r3, 0);
        return d.a(this.zza.getPackageManager().getApplicationLabel(r4), this.zza.getPackageManager().getApplicationIcon(r4));
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public PackageInfo getPackageInfo(@NonNull String r2, int r3) throws PackageManager.NameNotFoundException {
        return this.zza.getPackageManager().getPackageInfo(r2, r3);
    }

    @KeepForSdk
    public boolean isCallerInstantApp() {
        if (Binder.getCallingUid() != Process.myUid()) goto L7;
        return InstantApps.isInstantApp(this.zza);
    L7:
        if (PlatformVersion.isAtLeastO() == false) goto L12;
        String r0 = this.zza.getPackageManager().getNameForUid(Binder.getCallingUid());
        if (r0 != null) goto L11;
        return false;
    L11:
        return a.a(this.zza.getPackageManager(), r0);
    L12:
        return false;
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final boolean zza(int r5, @NonNull String r6) {
        if (PlatformVersion.isAtLeastKitKat() == true) goto L22;
        String[] r7 = this.zza.getPackageManager().getPackagesForUid(r5);
        if (r6 == null) goto L21;
        if (r7 == null) goto L21;
        int r0 = 0;
    L16:
        if (r0 >= r7.length) goto L21;
        if (r6.equals(r7[r0]) == true) goto L19;
        r0 = r0 + 1;
        goto L16
    L19:
        return true;
    L21:
        return false;
    L22:
        AppOpsManager r1 = (AppOpsManager) this.zza.getSystemService("appops");     // Catch: SecurityException -> L10
        if (r1 == null) goto L9;
        r1.checkPackage(r5, r6);     // Catch: SecurityException -> L10
        return true;
    L9:
        throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");     // Catch: SecurityException -> L10
    L10:
        return false;
    }
}
