package com.yy.pushsvc.template;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.pushsvc.report.PushReporter;
import com.yy.pushsvc.util.NotificationUtil;
import com.yy.pushsvc.util.PushLog;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class NotificationHandler {
    AtomicInteger complateCount;
    Context context;
    private ConcurrentHashMap<Integer, Notification> delayNotificationMap;
    private Handler mainHandler;
    public int maxImgCount;
    Notification notification;
    int notificationId;

    public NotificationHandler(Context r3, int r4, int r5, Notification r6) {
        this.complateCount = new AtomicInteger();
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.delayNotificationMap = new ConcurrentHashMap();
        this.notificationId = r5;
        this.maxImgCount = r4;
        this.notification = r6;
        this.context = r3;
    }

    static /* synthetic */ ConcurrentHashMap access$000(NotificationHandler r0) {
        return r0.delayNotificationMap;
    }

    static /* synthetic */ void access$100(NotificationHandler r0, String r1, String r2, String r3) {
        r0.reportTemplate(r1, r2, r3);
    }

    private void reportTemplate(String r3, String r4, String r5) {
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L4
        r0.put("pushid", r4);     // Catch: Throwable -> L4
        r0.put("channeltype", r5);     // Catch: Throwable -> L4
        PushReporter.getInstance().reportEvent(this.context, r3, r0.toString());     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        PushLog.inst().log("NotificationHandler," + th);
    }

    public void addComplate(boolean r9, String r10, String r11) {
        int r0 = this.complateCount.incrementAndGet();     // Catch: Throwable -> L6
        PushLog.inst().log("NotificationHandler//addComplate(),count=" + r0 + ",maxImgCount=" + this.maxImgCount + ",url=" + r10 + ",issuccess=" + r9);     // Catch: Throwable -> L6
        if (r0 != this.maxImgCount) goto L11;
        showNotificationDelay(this.notificationId, this.notification, 0, true, r11);     // Catch: Throwable -> L6
        return;
    L11:
        return;
    L6:
        th = move-exception;
        PushLog.inst().log("NotificationHandler//addComplate(),erro = " + th.toString());
    }

    public void showNotificationDelay(final int r5, Notification r6, long r7, boolean r9, final String r10) {
        PushLog.inst().log("NotificationHandler//showNotificationDelay//notificationId=" + r5 + ",delayMillis=" + r7 + ",showCurrent = " + r9);     // Catch: Throwable -> L10
        if (r9 == false) goto L6;
        NotificationUtil.cancelNotification(this.context, r5);     // Catch: Throwable -> L10
        this.delayNotificationMap.remove(Integer.valueOf(r5));     // Catch: Throwable -> L10
        ((NotificationManager) this.context.getSystemService(RemoteMessageConst.NOTIFICATION)).notify(r5, r6);     // Catch: Throwable -> L10
        reportTemplate("report_send_template_all_image", r10, "fcm");     // Catch: Throwable -> L10
    L13:
        return;
    L6:
        PushLog.inst().log("NotificationHandler//containsKey=" + this.delayNotificationMap.containsKey(Integer.valueOf(r5)));     // Catch: Throwable -> L10
        if (this.delayNotificationMap.containsKey(Integer.valueOf(r5)) == true) goto L13;
        this.delayNotificationMap.put(Integer.valueOf(r5), r6);     // Catch: Throwable -> L10
        this.mainHandler.postDelayed(new AnonymousClass1(this, r5, r10), r7);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        PushLog.inst().log("NotificationHandler//showNotificationDelay//notificationId=" + r5 + ",erro=" + th.toString());
    }
}
