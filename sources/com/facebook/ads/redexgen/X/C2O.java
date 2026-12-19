package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.facebook.ads.AdSDKNotificationListener;
import com.facebook.ads.AdSDKNotificationManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2O, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C2O {
    public static void A00(final String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        List<AdSDKNotificationListener> r2 = AdSDKNotificationManager.getNotificationListeners();
        monitor-enter(r2);
        final ArrayList r0 = new ArrayList(AdSDKNotificationManager.getNotificationListeners());     // Catch: Throwable -> L11
        monitor-exit(r2);     // Catch: Throwable -> L11
        ExecutorC3441Li.A00(new C2N(r0, r3));
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
