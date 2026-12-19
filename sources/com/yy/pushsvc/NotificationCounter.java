package com.yy.pushsvc;

import android.content.Context;
import com.yy.pushsvc.util.NotificationUtil;
import com.yy.pushsvc.util.PushLog;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes10.dex */
public class NotificationCounter {
    private static volatile NotificationCounter instance;
    private int mMaxCount;
    private ConcurrentLinkedQueue<String> notificationCache;

    public NotificationCounter() {
        this.notificationCache = new ConcurrentLinkedQueue();
        this.mMaxCount = 3;
    }

    public static NotificationCounter getInstance() {
        if (instance != null) goto L15;
        monitor-enter(NotificationCounter.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new NotificationCounter();     // Catch: Throwable -> L11
    L9:
        monitor-exit(NotificationCounter.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    public void addNotificationCache(Context r2, int r3, int r4) {
        if (r4 >= 1) goto L6;
        r4 = this.mMaxCount;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        PushLog.inst().log("NotificationCounter,addNotificationCache,erro" + th);
        return;
    L6:
        if (this.notificationCache.size() != r4) goto L8;
        NotificationUtil.cancelNotification(r2, Integer.valueOf(this.notificationCache.poll()).intValue());     // Catch: Throwable -> L10
    L8:
        this.notificationCache.add(r3 + "");     // Catch: Throwable -> L10
    }

    public void onCancelNotification(int r4) {
        this.notificationCache.remove(r4 + "");     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        PushLog.inst().log("NotificationCounter,addNotificationCache,erro" + th);
    }
}
