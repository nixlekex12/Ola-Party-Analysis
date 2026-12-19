package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.wrappers.Wrappers;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class ClientLibraryUtils {
    private ClientLibraryUtils() {
    }

    @KeepForSdk
    public static int getClientVersion(@NonNull Context r1, @NonNull String r2) {
        PackageInfo r3 = getPackageInfo(r1, r2);
        if (r3 == null) goto L11;
        ApplicationInfo r4 = r3.applicationInfo;
        if (r4 == null) goto L11;
        Bundle r5 = r4.metaData;
        if (r5 == null) goto L11;
        return r5.getInt("com.google.android.gms.version", -1);
    L11:
        return -1;
    }

    @Nullable
    @KeepForSdk
    public static PackageInfo getPackageInfo(@NonNull Context r1, @NonNull String r2) {
        return Wrappers.packageManager(r1).getPackageInfo(r2, TJ.FLAG_FORCESSE3);
    L4:
        return null;
    }

    @KeepForSdk
    public static boolean isPackageSide() {
        return false;
    }
}
