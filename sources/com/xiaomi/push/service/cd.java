package com.xiaomi.push.service;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
class cd extends Handler {
    final /* synthetic */ XMPushService a;

    cd(XMPushService r1) {
        this.a = r1;
    }

    @Override // android.os.Handler
    public void handleMessage(Message r5) {
        super.handleMessage(r5);
        if (r5 == null) goto L18;
        int r0 = r5.what;     // Catch: Throwable -> L14
        if (r0 != 17) goto L7;
        Object r6 = r5.obj;     // Catch: Throwable -> L14
        if (r6 == null) goto L15;
        XMPushService r1 = this.a;     // Catch: Throwable -> L14
        r1.onStart((Intent) r6, 1);     // Catch: Throwable -> L14
    L15:
        return;
    L7:
        if (r0 != 18) goto L15;
        Message r2 = Message.obtain(null, 0);     // Catch: Throwable -> L14
        r2.what = 18;     // Catch: Throwable -> L14
        Bundle r3 = new Bundle();     // Catch: Throwable -> L14
        r3.putString("xmsf_region", a.a(this.a.getApplicationContext()).a());     // Catch: Throwable -> L14
        r2.setData(r3);     // Catch: Throwable -> L14
        r5.replyTo.send(r2);     // Catch: Throwable -> L14
    L19:
        return;
    }
}
