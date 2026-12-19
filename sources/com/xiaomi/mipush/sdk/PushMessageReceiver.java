package com.xiaomi.mipush.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PushMessageReceiver extends BroadcastReceiver {
    public PushMessageReceiver() {
    }

    public void onCommandResult(Context r1, MiPushCommandMessage r2) {
    }

    public void onNotificationMessageArrived(Context r1, MiPushMessage r2) {
    }

    public void onNotificationMessageClicked(Context r1, MiPushMessage r2) {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r3, Intent r4) {
        if (r4 == null) goto L4;
        com.xiaomi.channel.commonutils.logger.b.e("[CRcv] receive a msg broadcast: " + r4.getAction());
    L4:
        MessageHandleService.addJob(r3.getApplicationContext(), new MessageHandleService.a(r4, this));
        r4.getIntExtra("eventMessageType", -1);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("meet error in PushMessageReceiver. " + e);
    }

    @Deprecated
    public void onReceiveMessage(Context r1, MiPushMessage r2) {
    }

    public void onReceivePassThroughMessage(Context r1, MiPushMessage r2) {
    }

    public void onReceiveRegisterResult(Context r1, MiPushCommandMessage r2) {
    }

    public void onRequirePermissions(Context r1, String[] r2) {
    }
}
