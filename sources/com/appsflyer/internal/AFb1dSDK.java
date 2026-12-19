package com.appsflyer.internal;

import android.content.pm.PackageItemInfo;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class AFb1dSDK {
    private static String valueOf = "252";
    private Bundle AFInAppEventParameterName;
    public final AFc1ySDK AFKeystoreWrapper;
    public final AFb1fSDK values;

    static {
    }

    public AFb1dSDK(AFc1ySDK r1, AFb1fSDK r2) {
        this.AFKeystoreWrapper = r1;
        this.values = r2;
    }

    public static String AFInAppEventType() {
        return AppsFlyerProperties.getInstance().getString("AppUserId");
    }

    @Nullable
    public static String AFKeystoreWrapper() {
        StringBuilder r0 = new StringBuilder("version: 6.11.2 (build ");
        r0.append(valueOf);
        r0.append(")");
        return r0.toString();
    }

    public final boolean AFInAppEventType(String r1) {
        String r2 = values(r1);
        if (r2 != null) goto L5;
        return false;
    L5:
        return Boolean.parseBoolean(r2);
    }

    public final String values() {
        String r0 = AppsFlyerProperties.getInstance().getString("channel");
        if (r0 != null) goto L5;
        r0 = values("CHANNEL");
    L5:
        if (r0 != null) goto L7;
        return r0;
    L7:
        if (r0.equals("") == false) goto L11;
        return null;
    L11:
        return r0;
    }

    @Nullable
    public final String values(String r5) {
    L13:
        th = move-exception;
        StringBuilder r1 = new StringBuilder("Could not load manifest metadata!");
        r1.append(th.getMessage());
        AFLogger.afErrorLog(r1.toString(), th);
        return null;
    L4:
        if (this.AFInAppEventParameterName != null) goto L6;
        this.AFInAppEventParameterName = ((PackageItemInfo) this.AFKeystoreWrapper.valueOf.getPackageManager().getApplicationInfo(this.AFKeystoreWrapper.valueOf.getPackageName(), TJ.FLAG_FORCESSE3)).metaData;     // Catch: Throwable -> L13
    L6:
        Bundle r2 = this.AFInAppEventParameterName;
        if (r2 == null) goto L12;
        Object r6 = r2.get(r5);
        if (r6 == null) goto L12;
        return r6.toString();
    L12:
        return null;
    }
}
