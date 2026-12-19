package com.xiaomi.mipush.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public class PushServiceReceiver extends BroadcastReceiver {
    public PushServiceReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r3, Intent r4) {
        Intent r0 = new Intent(r3, PushMessageHandler.class);
        r0.putExtras(r4);
        r0.setAction(r4.getAction());
        PushMessageHandler.a(r3, r0);
    }
}
