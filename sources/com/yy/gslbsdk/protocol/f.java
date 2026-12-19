package com.yy.gslbsdk.protocol;

import java.net.InetAddress;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes5.dex */
public class f {
    public static b a(String r8) {
        LinkedList r0 = new LinkedList();
        InetAddress[] r2 = InetAddress.getAllByName(r8);     // Catch: Exception -> L14
        if (r2 == null) goto L17;
        int r3 = r2.length;     // Catch: Exception -> L14
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L17;
        InetAddress r5 = r2[r4];     // Catch: Exception -> L14
        byte[] r6 = r5.getAddress();     // Catch: Exception -> L14
        if (r6 == null) goto L13;
        if (r6.length != 4) goto L13;
        r0.add(r5.getHostAddress());     // Catch: Exception -> L14
    L13:
        r4 = r4 + 1;
    L17:
        if (r0.isEmpty() == false) goto L20;
        return null;
    L20:
        b r7 = new b();
        r7.u(r8);
        r7.w(r0);
        r7.E(0);
        return r7;
    L14:
        e = move-exception;
        com.yy.gslbsdk.util.e.b("LocalDNSProtocolMgr", "LocalDNSProtocolMgr.requestProtocol() exception:" + e.getMessage());
        goto L17
    }
}
