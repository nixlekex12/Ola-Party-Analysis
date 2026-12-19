package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.appsflyer.AFLogger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class AFb1tSDK {

    @Nullable
    private final PackageManager AFInAppEventParameterName;

    @NotNull
    private final Map<String, Object> AFKeystoreWrapper;

    @NotNull
    private final String values;

    public AFb1tSDK() {
    }

    public AFb1tSDK(AFc1ySDK r3, AFb1dSDK r4) {
        Intrinsics.checkNotNullParameter(r3, "");
        Intrinsics.checkNotNullParameter(r4, "");
        this.AFKeystoreWrapper = new LinkedHashMap();
        Context r5 = r3.valueOf;
        if (r5 == null) goto L5;
        PackageManager r6 = r5.getPackageManager();
    L6:
        this.AFInAppEventParameterName = r6;
        String r7 = r4.AFKeystoreWrapper.valueOf.getPackageName();
        Intrinsics.checkNotNullExpressionValue(r7, "");
        this.values = r7;
        return;
    L5:
        r6 = null;
        goto L6
    }

    public static boolean AFInAppEventType(@androidx.annotation.Nullable String r0) {
        if (r0 != null) goto L4;
        return true;
    L4:
        if (r0.trim().length() == 0) goto L10;
        return false;
    L10:
        return true;
    }

    public static boolean valueOf(@androidx.annotation.Nullable String r0) {
        if (r0 != null) goto L4;
        return true;
    L4:
        if (r0.length() == 0) goto L10;
        return false;
    L10:
        return true;
    }

    @NotNull
    public final Map<String, Object> AFKeystoreWrapper() {
        if (this.AFKeystoreWrapper.isEmpty() == false) goto L29;
        PackageManager r0 = this.AFInAppEventParameterName;     // Catch: Exception -> L10
        if (r0 == null) goto L13;
        String r1 = r0.getInstallerPackageName(this.values);     // Catch: Exception -> L10
        if (r1 == null) goto L13;
        this.AFKeystoreWrapper.put("installer_package", r1);     // Catch: Exception -> L10
    L13:
        if (Build.VERSION.SDK_INT < 30) goto L29;
        Map<String, Object> r2 = this.AFKeystoreWrapper;
        LinkedHashMap r3 = new LinkedHashMap();
        String r4 = this.values;
        PackageManager r5 = this.AFInAppEventParameterName;
        if (r5 == null) goto L27;
        InstallSourceInfo r6 = k.a(r5, r4);
        if (r6 == null) goto L27;
        Intrinsics.checkNotNullExpressionValue(r6, "");
        r3 = new LinkedHashMap();
        String r7 = l.a(r6);
        if (r7 == null) goto L21;
        r3.put("initiating_package", r7);
    L21:
        String r8 = m.a(r6);
        if (r8 == null) goto L24;
        r3.put("installing_package", r8);
    L24:
        String r9 = n.a(r6);
        if (r9 == null) goto L27;
        r3.put("originating_package", r9);
    L27:
        r2.put("install_source_info", r3);
    L10:
        e = move-exception;
        AFLogger.afErrorLog("Exception while getting the app's installer package. ", e);
    L29:
        return this.AFKeystoreWrapper;
    }
}
