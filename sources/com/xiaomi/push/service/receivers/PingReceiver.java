package com.xiaomi.push.service.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.b;
import com.xiaomi.push.bc;
import com.xiaomi.push.service.ServiceClient;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.bd;

/* JADX INFO: loaded from: classes4.dex */
public class PingReceiver extends BroadcastReceiver {
    public PingReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r4, Intent r5) {
        b.c(r5.getPackage() + " is the package name");
        if (XMPushService.m602f() == false) goto L6;
        return;
    L6:
        if (bd.q.equals(r5.getAction()) == true) goto L8;
        b.m189a("cancel the old ping timer");
        bc.a();
        return;
    L8:
        if (TextUtils.equals(r4.getPackageName(), r5.getPackage()) == false) goto L18;
        b.c("Ping XMChannelService on timer");
        Intent r6 = new Intent(r4, XMPushService.class);     // Catch: Exception -> L12
        r6.putExtra("time_stamp", System.currentTimeMillis());     // Catch: Exception -> L12
        r6.setAction("com.xiaomi.push.timer");     // Catch: Exception -> L12
        ServiceClient.getInstance(r4).startServiceSafely(r6);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        b.a(e);
        return;
    }
}
