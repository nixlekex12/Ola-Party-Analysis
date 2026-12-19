package com.yy.appbase.ui.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.yy.base.logger.m;
import com.yy.framework.core.a0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;

/* JADX INFO: loaded from: classes5.dex */
public class NotificationBroadcastReceiver extends BroadcastReceiver {
    public NotificationBroadcastReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r3, Intent r4) {
        String r5 = r4.getAction();
        if (r5 != null) goto L6;
        return;
    L6:
        if (r5.equals("com.yy.hiyo.del_notification_aciton") == false) goto L11;
        m.l("NotificationBroadcastRe", "NOTIFICATION_DELETED_ACTION", new Object[0]);
        if (r4.getIntExtra("notification_id", -1) != 10000) goto L12;
        y r6 = y.a(a0.E);
        r6.b = r4;
        z.i().l(r6);
        return;
    L12:
        return;
    }
}
