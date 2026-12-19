package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.firebase.FirebaseApp;
import java.util.List;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class Metadata {

    @GuardedBy
    private String appVersionCode;

    @GuardedBy
    private String appVersionName;
    private final Context context;

    @GuardedBy
    private int gmsVersionCode;

    @GuardedBy
    private int iidImplementation;

    public Metadata(Context r1) {
        this.context = r1;
    }

    public static String getDefaultSenderId(FirebaseApp r3) {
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
        String r4 = String.valueOf(e);
        StringBuilder r1 = new StringBuilder(r4.length() + 23);
        r1.append("Failed to find package ");
        r1.append(r4);
        Log.w("FirebaseInstanceId", r1.toString());
        return null;
    }

    private synchronized void populateAppVersionInfo() {
        monitor-enter(this);
        PackageInfo r0 = getPackageInfo(this.context.getPackageName());     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        this.appVersionCode = Integer.toString(r0.versionCode);     // Catch: Throwable -> L10
        this.appVersionName = r0.versionName;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized String getAppVersionCode() {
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

    public synchronized String getAppVersionName() {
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

    public synchronized int getGmsVersionCode() {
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

    public synchronized int getIidImplementation() {
        monitor-enter(this);
        int r0 = this.iidImplementation;     // Catch: Throwable -> L36
        if (r0 == 0) goto L7;
        monitor-exit(this);
        return r0;
    L7:
        PackageManager r1 = this.context.getPackageManager();     // Catch: Throwable -> L36
        if (r1.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") != (-1)) goto L12;
        Log.e("FirebaseInstanceId", "Google Play services missing or without correct permission.");     // Catch: Throwable -> L36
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
        this.iidImplementation = 1;     // Catch: Throwable -> L36
        monitor-exit(this);
        return 1;
    L22:
        Intent r5 = new Intent("com.google.iid.TOKEN_REQUEST");     // Catch: Throwable -> L36
        r5.setPackage("com.google.android.gms");     // Catch: Throwable -> L36
        List<ResolveInfo> r6 = r1.queryBroadcastReceivers(r5, 0);     // Catch: Throwable -> L36
        if (r6 != null) goto L25;
    L30:
        Log.w("FirebaseInstanceId", "Failed to resolve IID implementation package, falling back");     // Catch: Throwable -> L36
        if (PlatformVersion.isAtLeastO() == false) goto L33;
        this.iidImplementation = 2;     // Catch: Throwable -> L36
        r2 = 2;
    L34:
        monitor-exit(this);
        return r2;
    L33:
        this.iidImplementation = 1;     // Catch: Throwable -> L36
        goto L34
    L25:
        if (r6.size() <= 0) goto L30;
        this.iidImplementation = 2;     // Catch: Throwable -> L36
        monitor-exit(this);
        return 2;
    L36:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    public boolean isGmscorePresent() {
        if (getIidImplementation() == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
