package org.chromium.base.compat;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Handler;
import com.huawei.hms.adapter.internal.AvailableCode;
import org.chromium.base.annotations.VerifiesOnO;

/* JADX INFO: loaded from: classes10.dex */
@VerifiesOnO
@TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
public final class i {
    public static Context a(Context r1, String r2) throws PackageManager.NameNotFoundException {
        org.chromium.base.n r0 = org.chromium.base.n.b();
        Context r3 = f.a(r1, r2);     // Catch: Throwable -> L7
        if (r0 == null) goto L6;
        r0.close();
    L6:
        return r3;
    L7:
        th = move-exception;
        if (r0 != null) goto L14;
    L13:
        throw th;
    L14:
        r0.close();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        th.addSuppressed(th);
        goto L13
    }

    public static String[] b(ApplicationInfo r0) {
        return r0.splitNames;
    }

    public static void c(ConnectivityManager r0, ConnectivityManager.NetworkCallback r1, Handler r2) {
        g.a(r0, r1, r2);
    }

    public static void d(ConnectivityManager r0, NetworkRequest r1, ConnectivityManager.NetworkCallback r2, Handler r3) {
        h.a(r0, r1, r2, r3);
    }
}
