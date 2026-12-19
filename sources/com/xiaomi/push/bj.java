package com.xiaomi.push;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
class bj {
    private static final boolean a = false;

    static {
        a = Log.isLoggable("BCompressed", 3);
    }

    static byte[] a(bi r4, byte[] r5) {
        byte[] r1 = bm.a.a(r5);     // Catch: Exception -> L9
        if (a == false) goto L8;
        com.xiaomi.channel.commonutils.logger.b.m190a("BCompressed", "decompress " + r5.length + " to " + r1.length + " for " + r4);     // Catch: Exception -> L9
        if (r4.f192a != 1) goto L8;
        com.xiaomi.channel.commonutils.logger.b.m190a("BCompressed", "decompress not support upStream");     // Catch: Exception -> L9
    L8:
        return r1;
    L9:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m190a("BCompressed", "decompress error " + e);
        return r5;
    }
}
