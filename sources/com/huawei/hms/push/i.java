package com.huawei.hms.push;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.push.utils.PluginUtil;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class i {
    public static void a(Context r4, Intent r5) {
        if (r4 == null) goto L33;
        if (r5 == null) goto L33;
        String r1 = r5.getAction();     // Catch: Exception -> L35 RuntimeException -> L36
        if ("com.huawei.intent.action.PUSH".equals(r1) == true) goto L17;
        if ("com.huawei.push.msg.NOTIFY_MSG".equals(r1) == true) goto L17;
        if ("com.huawei.intent.action.PUSH_DELAY_NOTIFY".equals(r1) == true) goto L17;
        return;
    L17:
        byte[] r2 = r5.getByteArrayExtra("selfshow_info");     // Catch: Exception -> L35 RuntimeException -> L36
        byte[] r3 = r5.getByteArrayExtra("selfshow_token");     // Catch: Exception -> L35 RuntimeException -> L36
        if (r2 == null) goto L30;
        if (r3 == null) goto L30;
        if (r2.length == 0) goto L30;
        if (r3.length == 0) goto L30;
        a(r4, r5, r2, r3);     // Catch: Exception -> L35 RuntimeException -> L36
        return;
    L30:
        HMSLog.i("PushSelfShowLog", "self show info or token is null.");     // Catch: Exception -> L35 RuntimeException -> L36
        return;
    L33:
        HMSLog.d("PushSelfShowLog", "enter SelfShowReceiver receiver, context or intent is null");     // Catch: Exception -> L35 RuntimeException -> L36
        return;
    L36:
        e = move-exception;
        HMSLog.e("PushSelfShowLog", "onReceive RuntimeException.", e);
        return;
    L35:
        HMSLog.d("PushSelfShowLog", "onReceive Exception.");
    }

    public static void a(Context r6, Intent r7, k r8) {
        HMSLog.i("PushSelfShowLog", "receive a selfshow message, the cmd type is " + r8.i());
        if (j.a(r8.i()) == true) goto L5;
        return;
    L5:
        long r2 = q.a(r8.c());
        if (r2 != 0) goto L8;
        com.yy.base.taskexecutor.hook.f.h(new p(r6, r8), "\u200bcom.huawei.hms.push.i").start();
        return;
    L8:
        HMSLog.d("PushSelfShowLog", "waiting...");
        r7.setPackage(r6.getPackageName());
        q.a(r6, r7, r2);
    }

    public static void a(Context r2, Intent r3, String r4, k r5, int r6) {
        HMSLog.d("PushSelfShowLog", "receive a selfshow user handle message eventId = " + r4);
        if ("-1".equals(r4) == true) goto L5;
        q.a(r2, r3);
    L7:
        if ("1".equals(r4) == false) goto L10;
        new j(r2, r5).c();
        PluginUtil.onNotificationClicked(r2, r5.p(), r5.b());
        return;
    L10:
        if ("2".equals(r4) == false) goto L12;
        e.a(r2, r5.p(), r5.b(), "2");
        return;
    L12:
        HMSLog.d("PushSelfShowLog", "other event");
        return;
    L5:
        q.a(r2, r6);
        goto L7
    }

    public static void a(Context r4, Intent r5, byte[] r6, byte[] r7) {
        String r0 = r5.getStringExtra("selfshow_event_id");
        int r1 = r5.getIntExtra("selfshow_notify_id", 0);
        HMSLog.i("PushSelfShowLog", "get notifyId:" + r1);
        k r2 = new k(r6, r7);
        if (r2.z() == true) goto L6;
        HMSLog.d("PushSelfShowLog", "parseMessage failed");
        return;
    L6:
        HMSLog.i("PushSelfShowLog", "onReceive the msg id = " + r2.p() + ",and cmd is " + r2.i() + ",and the eventId is " + r0);
        if (r0 != null) goto L9;
        a(r4, r5, r2);
        return;
    L9:
        a(r4, r5, r0, r2, r1);
    }
}
