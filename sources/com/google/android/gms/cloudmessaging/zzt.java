package com.google.android.gms.cloudmessaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.List;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public final class zzt {
    private final Context zza;

    @GuardedBy
    private int zzb;

    @GuardedBy
    private int zzc;

    public zzt(Context r1) {
        this.zza = r1;
    }

    public final synchronized int zza() {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.zzb == 0) goto L18;
    L12:
        int r0 = this.zzb;     // Catch: Throwable -> L15
        monitor-exit(this);
        return r0;
    L18:
        PackageInfo r1 = Wrappers.packageManager(this.zza).getPackageInfo("com.google.android.gms", 0);     // Catch: PackageManager.NameNotFoundException -> L8 Throwable -> L15
    L10:
        if (r1 == null) goto L12;
        this.zzb = r1.versionCode;     // Catch: Throwable -> L15
        goto L12
    L8:
        e = move-exception;
        String r2 = String.valueOf(e);     // Catch: Throwable -> L15
        StringBuilder r3 = new StringBuilder(r2.length() + 23);     // Catch: Throwable -> L15
        r3.append("Failed to find package ");     // Catch: Throwable -> L15
        r3.append(r2);     // Catch: Throwable -> L15
        Log.w("Metadata", r3.toString());     // Catch: Throwable -> L15
        r1 = null;
        goto L10
    }

    public final synchronized int zzb() {
        monitor-enter(this);
        int r0 = this.zzc;     // Catch: Throwable -> L36
        if (r0 == 0) goto L7;
        monitor-exit(this);
        return r0;
    L7:
        PackageManager r1 = this.zza.getPackageManager();     // Catch: Throwable -> L36
        if (Wrappers.packageManager(this.zza).checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") != (-1)) goto L12;
        Log.e("Metadata", "Google Play services missing or without correct permission.");     // Catch: Throwable -> L36
        monitor-exit(this);
        return 0;
    L12:
        int r2 = 1;
        if (PlatformVersion.isAtLeastO() == true) goto L22;
        Intent r3 = new Intent("com.google.android.c2dm.intent.REGISTER");     // Catch: Throwable -> L36
        r3.setPackage("com.google.android.gms");     // Catch: Throwable -> L36
        List<ResolveInfo> r4 = r1.queryIntentServices(r3, 0);     // Catch: Throwable -> L36
        if (r4 == null) goto L22;
        if (r4.size() <= 0) goto L22;
        this.zzc = 1;     // Catch: Throwable -> L36
        monitor-exit(this);
        return 1;
    L22:
        Intent r5 = new Intent("com.google.iid.TOKEN_REQUEST");     // Catch: Throwable -> L36
        r5.setPackage("com.google.android.gms");     // Catch: Throwable -> L36
        List<ResolveInfo> r6 = r1.queryBroadcastReceivers(r5, 0);     // Catch: Throwable -> L36
        if (r6 != null) goto L25;
    L30:
        Log.w("Metadata", "Failed to resolve IID implementation package, falling back");     // Catch: Throwable -> L36
        if (PlatformVersion.isAtLeastO() == false) goto L33;
        this.zzc = 2;     // Catch: Throwable -> L36
        r2 = 2;
    L34:
        monitor-exit(this);
        return r2;
    L33:
        this.zzc = 1;     // Catch: Throwable -> L36
        goto L34
    L25:
        if (r6.size() <= 0) goto L30;
        this.zzc = 2;     // Catch: Throwable -> L36
        monitor-exit(this);
        return 2;
    L36:
        th = move-exception;
        throw th;
    }
}
