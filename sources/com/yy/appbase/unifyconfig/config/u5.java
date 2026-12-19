package com.yy.appbase.unifyconfig.config;

import com.hiyo.grace.components.dispatcher.BizScenc;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class u5 extends a {
    private static final ArrayList<com.hiyo.grace.s0.a.C0498a> a = null;
    private static final ArrayList<com.hiyo.grace.s0.a.C0498a> b = null;
    private static final ArrayList<com.hiyo.grace.s0.a.C0498a> c = null;

    static {
        a = new ArrayList();
        b = new ArrayList();
        c = new ArrayList();
    }

    public u5() {
    }

    public static List<com.hiyo.grace.s0.a.C0498a> a() {
        return new CopyOnWriteArrayList(b);
    }

    public static List<com.hiyo.grace.s0.a.C0498a> b() {
        return new CopyOnWriteArrayList(a);
    }

    public static List<com.hiyo.grace.s0.a.C0498a> c() {
        return new CopyOnWriteArrayList(c);
    }

    private void d(HostPreConnectConfigData.a r5, ArrayList<com.hiyo.grace.s0.a.C0498a> r6) {
        if (r5 == null) goto L15;
        ArrayList<HostPreConnectConfigData.b> r0 = r5.a;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.size() <= 0) goto L20;
        Iterator<HostPreConnectConfigData.b> r7 = r5.a.iterator();
    L9:
        if (r7.hasNext() == false) goto L21;
        HostPreConnectConfigData.b r1 = r7.next();
        String r2 = r1.a;
        if (com.yy.base.utils.p1.E(r1.b) == false) goto L13;
        BizScenc r3 = null;
    L14:
        r6.add(new com.hiyo.grace.s0.a.C0498a(r2, r3, r1.c));
        goto L9
    L13:
        r3 = BizScenc.valueOf(r1.b);
        goto L14
    L21:
        return;
    L20:
        return;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.PRE_CONNECT;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r5) {
        monitor-enter(this);
        ArrayList<com.hiyo.grace.s0.a.C0498a> r0 = a;     // Catch: Throwable -> L8
        r0.clear();     // Catch: Throwable -> L8
        ArrayList<com.hiyo.grace.s0.a.C0498a> r1 = b;     // Catch: Throwable -> L8
        r1.clear();     // Catch: Throwable -> L8
        ArrayList<com.hiyo.grace.s0.a.C0498a> r2 = c;     // Catch: Throwable -> L8
        r2.clear();     // Catch: Throwable -> L8
        HostPreConnectConfigData r6 = (HostPreConnectConfigData) com.yy.base.utils.json.a.j(r5, HostPreConnectConfigData.class);     // Catch: Throwable -> L8
        if (r6 == null) goto L6;
        d(r6.loginHostPreConnectConfig, r0);     // Catch: Throwable -> L8
        d(r6.channelHostPreConnectConfig, r1);     // Catch: Throwable -> L8
        d(r6.rechargeHostPreConnectConfig, r2);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
