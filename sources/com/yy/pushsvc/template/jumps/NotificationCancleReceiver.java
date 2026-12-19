package com.yy.pushsvc.template.jumps;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.pushsvc.NotificationCounter;
import com.yy.pushsvc.grouping.GroupingManager;
import com.yy.pushsvc.repush.RepushManager;
import com.yy.pushsvc.util.NotificationUtil;
import com.yy.pushsvc.util.PushLog;

/* JADX INFO: loaded from: classes10.dex */
public class NotificationCancleReceiver extends BroadcastReceiver {
    public NotificationCancleReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r3, Intent r4) {
        long r5 = r4.getLongExtra(RemoteMessageConst.MSGID, 0);     // Catch: Throwable -> L4
        GroupingManager.removePush(NotificationUtil.createNotificationId(r5) + "");     // Catch: Throwable -> L4
        NotificationCounter.getInstance().onCancelNotification(NotificationUtil.createNotificationId(r5));     // Catch: Throwable -> L4
        RepushManager.getInstance().removeAll();     // Catch: Throwable -> L4
        PushLog.inst().log("NotificationCancleReceiver");     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        PushLog.inst().log("NotificationCancleReceiver,erro = " + th);
    }
}
