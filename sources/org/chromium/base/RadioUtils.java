package org.chromium.base;

import android.annotation.TargetApi;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Process;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import com.huawei.hms.adapter.internal.AvailableCode;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
public class RadioUtils {
    private static Boolean a;
    private static Boolean b;

    static {
    }

    private RadioUtils() {
    }

    private static boolean a() {
        if (a != null) goto L10;
        if (a.a(c.d(), "android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) != 0) goto L7;
        boolean r0 = true;
    L8:
        a = Boolean.valueOf(r0);
        goto L10
    L7:
        r0 = false;
    L10:
        return a.booleanValue();
    }

    private static boolean b() {
        if (b != null) goto L10;
        if (a.a(c.d(), "android.permission.ACCESS_WIFI_STATE", Process.myPid(), Process.myUid()) != 0) goto L7;
        boolean r0 = true;
    L8:
        b = Boolean.valueOf(r0);
        goto L10
    L7:
        r0 = false;
    L10:
        return b.booleanValue();
    }

    @TargetApi(AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    @CalledByNative
    private static int getCellDataActivity() {
        return ((TelephonyManager) c.d().getSystemService("phone")).getDataActivity();
    L5:
        return -1;
    }

    @TargetApi(AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    @CalledByNative
    private static int getCellSignalLevel() {
        SignalStrength r0 = org.chromium.base.compat.l.c((TelephonyManager) c.d().getSystemService("phone"));     // Catch: SecurityException -> L8
        if (r0 == null) goto L11;
        return m.a(r0);
    L11:
        return -1;
    L12:
        return -1;
    }

    @CalledByNative
    private static boolean isSupported() {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
    L9:
        return false;
    L5:
        if (a() == false) goto L9;
        if (b() == false) goto L9;
        return true;
    }

    @TargetApi(AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    @CalledByNative
    private static boolean isWifiConnected() {
        ConnectivityManager r0 = (ConnectivityManager) c.d().getSystemService("connectivity");
        Network r1 = org.chromium.base.compat.d.a(r0);
        if (r1 != null) goto L5;
        return false;
    L5:
        NetworkCapabilities r2 = r0.getNetworkCapabilities(r1);
        if (r2 != null) goto L9;
        return false;
    L9:
        return r2.hasTransport(1);
    }
}
