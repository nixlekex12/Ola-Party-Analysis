package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import androidx.annotation.GuardedBy;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.firebase.FirebaseApp;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class Metadata {

    @GuardedBy
    private String appVersionCode;

    @GuardedBy
    private String appVersionName;
    private final Context context;

    @GuardedBy
    private int gmsVersionCode;

    @GuardedBy
    private int iidImplementation;

    Metadata(Context r1) {
        this.context = r1;
    }

    static String getDefaultSenderId(FirebaseApp r3) {
        String r0 = r3.getOptions().getGcmSenderId();
        if (r0 == null) goto L5;
        return r0;
    L5:
        String r4 = r3.getOptions().getApplicationId();
        if (r4.startsWith("1:") == true) goto L8;
        return r4;
    L8:
        String[] r5 = r4.split(":");
        if (r5.length >= 2) goto L11;
        return null;
    L11:
        String r6 = r5[1];
        if (r6.isEmpty() == false) goto L14;
        return null;
    L14:
        return r6;
    }

    private PackageInfo getPackageInfo(String r3) {
        return this.context.getPackageManager().getPackageInfo(r3, 0);
    L4:
        e = move-exception;
        Log.w("FirebaseMessaging", "Failed to find package " + e);
        return null;
    }

    private synchronized void populateAppVersionInfo() {
        monitor-enter(this);
        PackageInfo r0 = getPackageInfo(this.context.getPackageName());     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        this.appVersionCode = Integer.toString(r0.versionCode);     // Catch: Throwable -> L8
        this.appVersionName = r0.versionName;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    synchronized String getAppVersionCode() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.appVersionCode != null) goto L6;
        populateAppVersionInfo();     // Catch: Throwable -> L9
    L6:
        String r0 = this.appVersionCode;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    synchronized String getAppVersionName() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.appVersionName != null) goto L6;
        populateAppVersionInfo();     // Catch: Throwable -> L9
    L6:
        String r0 = this.appVersionName;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    synchronized int getGmsVersionCode() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.gmsVersionCode != 0) goto L8;
        PackageInfo r0 = getPackageInfo("com.google.android.gms");     // Catch: Throwable -> L11
        if (r0 == null) goto L8;
        this.gmsVersionCode = r0.versionCode;     // Catch: Throwable -> L11
    L8:
        int r1 = this.gmsVersionCode;     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    }

    synchronized int getIidImplementation() {
        monitor-enter(this);
        int r0 = this.iidImplementation;     // Catch: Throwable -> L35
        if (r0 == 0) goto L7;
        monitor-exit(this);
        return r0;
    L7:
        PackageManager r1 = this.context.getPackageManager();     // Catch: Throwable -> L35
        if (r1.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") != (-1)) goto L13;
        Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");     // Catch: Throwable -> L35
        monitor-exit(this);
        return 0;
    L13:
        if (PlatformVersion.isAtLeastO() == true) goto L21;
        Intent r2 = new Intent("com.google.android.c2dm.intent.REGISTER");     // Catch: Throwable -> L35
        r2.setPackage("com.google.android.gms");     // Catch: Throwable -> L35
        List<ResolveInfo> r3 = r1.queryIntentServices(r2, 0);     // Catch: Throwable -> L35
        if (r3 == null) goto L21;
        if (r3.size() <= 0) goto L21;
        this.iidImplementation = 1;     // Catch: Throwable -> L35
        monitor-exit(this);
        return 1;
    L21:
        Intent r4 = new Intent("com.google.iid.TOKEN_REQUEST");     // Catch: Throwable -> L35
        r4.setPackage("com.google.android.gms");     // Catch: Throwable -> L35
        List<ResolveInfo> r5 = r1.queryBroadcastReceivers(r4, 0);     // Catch: Throwable -> L35
        if (r5 != null) goto L24;
    L28:
        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");     // Catch: Throwable -> L35
        if (PlatformVersion.isAtLeastO() == false) goto L31;
        this.iidImplementation = 2;     // Catch: Throwable -> L35
    L32:
        int r6 = this.iidImplementation;     // Catch: Throwable -> L35
        monitor-exit(this);
        return r6;
    L31:
        this.iidImplementation = 1;     // Catch: Throwable -> L35
        goto L32
    L24:
        if (r5.size() <= 0) goto L28;
        this.iidImplementation = 2;     // Catch: Throwable -> L35
        monitor-exit(this);
        return 2;
    L35:
        th = move-exception;
        throw th;
    }

    boolean isGmscorePresent() {
        if (getIidImplementation() == 0) goto L5;
        return true;
    L5:
        return false;
    }
}
