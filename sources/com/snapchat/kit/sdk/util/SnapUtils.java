package com.snapchat.kit.sdk.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class SnapUtils {
    public SnapUtils() {
    }

    private static boolean a(int r1) {
        if (r1 < 1729) goto L5;
        return true;
    L5:
        return false;
    }

    public static String getFileProviderAuthority(@NonNull Context r1) {
        return r1.getPackageName() + ".fileprovider";
    }

    @Nullable
    public static Uri getFileProviderUri(@NonNull Context r1, @Nullable File r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        return FileProvider.f(r1, getFileProviderAuthority(r1), r2);
    }

    public static boolean isSnapchatInstalled(PackageManager r2, String r3) {
        ApplicationInfo r1 = r2.getApplicationInfo(r3, 0);     // Catch: PackageManager.NameNotFoundException -> L9
        PackageInfo r4 = r2.getPackageInfo(r3, 0);     // Catch: PackageManager.NameNotFoundException -> L9
        if (r1.enabled == false) goto L12;
        if (a(r4.versionCode) == false) goto L13;
        return true;
    L13:
        return false;
    L12:
        return false;
    L14:
        return false;
    }

    public static boolean isUiThread() {
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return a.a(Looper.getMainLooper());
    L7:
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) goto L9;
        return true;
    L9:
        return false;
    }
}
