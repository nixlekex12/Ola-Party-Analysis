package com.facebook.ads;

import androidx.annotation.Keep;
import com.facebook.infer.annotation.Nullsafe;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class AdSDKNotificationManager {
    private static final List<AdSDKNotificationListener> sNotificationListeners = null;

    static {
        sNotificationListeners = Collections.synchronizedList(new ArrayList());
    }

    public AdSDKNotificationManager() {
    }

    public static void addSDKNotificationListener(AdSDKNotificationListener r1) {
        List<AdSDKNotificationListener> r0 = sNotificationListeners;
        monitor-enter(r0);
        r0.add(r1);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static List<AdSDKNotificationListener> getNotificationListeners() {
        return sNotificationListeners;
    }

    public static void removeSDKNotificationListener(AdSDKNotificationListener r1) {
        List<AdSDKNotificationListener> r0 = sNotificationListeners;
        monitor-enter(r0);
        r0.remove(r1);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
