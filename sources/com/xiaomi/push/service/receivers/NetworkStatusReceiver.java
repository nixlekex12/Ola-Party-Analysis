package com.xiaomi.push.service.receivers;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.xiaomi.channel.commonutils.android.g;
import com.xiaomi.channel.commonutils.logger.b;
import com.xiaomi.mipush.sdk.COSPushHelper;
import com.xiaomi.mipush.sdk.FTOSPushHelper;
import com.xiaomi.mipush.sdk.HWPushHelper;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.mipush.sdk.ag;
import com.xiaomi.mipush.sdk.am;
import com.xiaomi.mipush.sdk.x;
import com.xiaomi.push.cx;
import com.xiaomi.push.service.ServiceClient;
import com.xiaomi.push.y;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkStatusReceiver extends BroadcastReceiver {
    private static boolean a;
    private boolean b;

    static {
    }

    public NetworkStatusReceiver() {
        this.b = true;
    }

    public NetworkStatusReceiver(Object r1) {
        a = true;
    }

    private void a(Context r4) {
        if (ag.a(r4).m224a() == false) goto L5;
    L12:
        cx.m443a(r4);
        if (y.m704a(r4) == false) goto L18;
        if (ag.a(r4).m227b() == false) goto L18;
        ag.a(r4).m228c();
    L18:
        if (y.m704a(r4) == true) goto L20;
        return;
    L20:
        if ("syncing".equals(x.a(r4).a(am.a)) == false) goto L23;
        MiPushClient.disablePush(r4);
    L23:
        if ("syncing".equals(x.a(r4).a(am.b)) == false) goto L26;
        MiPushClient.enablePush(r4);
    L26:
        if ("syncing".equals(x.a(r4).a(am.c)) == false) goto L29;
        MiPushClient.syncAssemblePushToken(r4);
    L29:
        if ("syncing".equals(x.a(r4).a(am.d)) == false) goto L32;
        MiPushClient.syncAssembleFCMPushToken(r4);
    L32:
        if ("syncing".equals(x.a(r4).a(am.e)) == false) goto L35;
        MiPushClient.syncAssembleCOSPushToken(r4);
    L35:
        if ("syncing".equals(x.a(r4).a(am.f)) == false) goto L38;
        MiPushClient.syncAssembleFTOSPushToken(r4);
    L38:
        if (HWPushHelper.needConnect() == true) goto L40;
    L42:
        COSPushHelper.doInNetworkChange(r4);
        FTOSPushHelper.doInNetworkChange(r4);
        return;
    L40:
        if (HWPushHelper.shouldTryConnect(r4) == false) goto L42;
        HWPushHelper.setConnectTime(r4);
        HWPushHelper.registerHuaWeiAssemblePush(r4);
        goto L42
    L5:
        if (com.xiaomi.mipush.sdk.a.m195a(r4).m204c() == false) goto L12;
        if (com.xiaomi.mipush.sdk.a.m195a(r4).m207f() == true) goto L12;
        Intent r0 = new Intent();     // Catch: Exception -> L10
        r0.setComponent(new ComponentName(r4, "com.xiaomi.push.service.XMPushService"));     // Catch: Exception -> L10
        r0.setAction("com.xiaomi.push.network_status_changed");     // Catch: Exception -> L10
        ServiceClient.getInstance(r4).startServiceSafely(r0);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        b.a(e);
        goto L12
    }

    static /* synthetic */ void a(NetworkStatusReceiver r0, Context r1) {
        r0.a(r1);
    }

    public static boolean a() {
        return a;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r2, Intent r3) {
        if (this.b == false) goto L5;
        return;
    L5:
        g.a().post(new a(this, r2));
    }
}
