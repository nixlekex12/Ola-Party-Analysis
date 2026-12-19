package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class FTOSPushHelper {
    private static long a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static volatile boolean f28a;

    static {
    }

    public FTOSPushHelper() {
    }

    private static void a(Context r1) {
        AbstractPushManager r2 = d.a(r1).a(c.d);
        if (r2 == null) goto L6;
        com.xiaomi.channel.commonutils.logger.b.m189a("ASSEMBLE_PUSH :  register fun touch os when network change!");
        r2.register();
        return;
    }

    public static void doInNetworkChange(Context r7) {
        long r0 = SystemClock.elapsedRealtime();
        if (getNeedRegister() == false) goto L10;
        long r2 = a;
        if (r2 > 0) goto L7;
    L8:
        a = r0;
        a(r7);
        return;
    L7:
        if ((r2 + 300000) <= r0) goto L8;
        return;
    }

    public static boolean getNeedRegister() {
        return f28a;
    }

    public static boolean hasNetwork(Context r0) {
        return g.m238a(r0);
    }

    public static void notifyFTOSNotificationClicked(Context r3, Map<String, String> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.containsKey("pushMsg") == false) goto L18;
        String r5 = r4.get("pushMsg");
        if (TextUtils.isEmpty(r5) == true) goto L16;
        PushMessageReceiver r0 = g.a(r3);
        if (r0 == null) goto L17;
        MiPushMessage r6 = g.a(r5);
        if (r6.getExtra().containsKey("notify_effect") == false) goto L13;
        return;
    L13:
        r0.onNotificationMessageClicked(r3, r6);
        return;
    L17:
        return;
    L16:
        return;
    }

    public static void setNeedRegister(boolean r0) {
        f28a = r0;
    }

    public static void uploadToken(Context r1, String r2) {
        g.m237a(r1, c.d, r2);
    }
}
