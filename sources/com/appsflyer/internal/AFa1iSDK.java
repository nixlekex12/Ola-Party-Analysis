package com.appsflyer.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;

/* JADX INFO: loaded from: classes.dex */
public class AFa1iSDK {

    static final class AFa1ySDK {
        final String AFInAppEventParameterName;
        final String AFInAppEventType;
        final String AFKeystoreWrapper;

        AFa1ySDK(@NonNull String r1, @Nullable String r2, @Nullable String r3) {
            this.AFKeystoreWrapper = r1;
            this.AFInAppEventType = r2;
            this.AFInAppEventParameterName = r3;
        }
    }

    public AFa1iSDK() {
    }

    private static boolean AFKeystoreWrapper(NetworkInfo r0) {
        if (r0 != null) goto L4;
        return false;
    L4:
        if (r0.isConnectedOrConnecting() == false) goto L9;
        return true;
    L9:
        return false;
    }

    public final AFa1ySDK AFInAppEventParameterName(@NonNull Context r10) {
        String r0 = "unknown";
        String r1 = null;
        ConnectivityManager r2 = (ConnectivityManager) r10.getSystemService("connectivity");     // Catch: Throwable -> L27
        if (r2 == null) goto L16;
        Network[] r3 = r2.getAllNetworks();     // Catch: Throwable -> L27
        int r4 = r3.length;     // Catch: Throwable -> L27
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L16;
        NetworkInfo r6 = r2.getNetworkInfo(r3[r5]);     // Catch: Throwable -> L27
        if (AFKeystoreWrapper(r6) == true) goto L10;
        r5 = r5 + 1;     // Catch: Throwable -> L27
        goto L6
    L10:
        if (1 != r6.getType()) goto L13;
        r0 = "WIFI";
        goto L16
    L13:
        if (r6.getType() != 0) goto L16;
        r0 = "MOBILE";
    L16:
        TelephonyManager r11 = (TelephonyManager) r10.getSystemService("phone");     // Catch: Throwable -> L27
        String r7 = r11.getSimOperatorName();     // Catch: Throwable -> L27
        r1 = r11.getNetworkOperatorName();     // Catch: Throwable -> L25
        if (r1 != null) goto L20;
    L21:
        if (2 != r11.getPhoneType()) goto L31;
        r1 = "CDMA";
    L31:
        return new AFa1ySDK(r0, r1, r7);
    L20:
        if (r1.isEmpty() == false) goto L31;
    L25:
        th = th;
        String r8 = r1;
        r1 = r7;
    L29:
        AFLogger.afErrorLog("Exception while collecting network info. ", th);
        String r9 = r8;
        r7 = r1;
        r1 = r9;
    L27:
        th = th;
        r8 = null;
        goto L29
    }
}
