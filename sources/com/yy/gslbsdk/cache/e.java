package com.yy.gslbsdk.cache;

import android.content.Context;
import com.yy.gslbsdk.db.ServerV6TB;
import com.yy.gslbsdk.protocol.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes5.dex */
public class e extends a {
    public static final byte[][] j = null;
    public static final byte[][] k = null;
    public static final byte[][] l = null;
    public static final byte[][] m = null;
    public static final byte[][] n = null;
    public static final byte[][] o = null;
    public static final byte[][] p = null;
    private static final byte[][] q = null;
    private static final byte[][] r = null;
    private static final byte[][] s = null;
    private static final byte[][] t = null;
    private final ConcurrentMap<Integer, List<ServerV6TB>> i;

    static {
        j = new byte[0][];
        k = new byte[0][];
        l = new byte[0][];
        m = new byte[0][];
        n = new byte[][]{new byte[]{36, 11, 64, 1, 15, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 120}};
        o = new byte[][]{new byte[]{36, 11, 64, 1, 15, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 120}};
        p = new byte[][]{new byte[]{36, 11, 64, 1, 15, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 120}};
        q = new byte[][]{new byte[]{36, 11, 64, 1, 15, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 120}};
        r = new byte[][]{new byte[]{36, 11, 64, 1, 15, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 120}};
        s = new byte[][]{new byte[]{36, 11, 64, 1, 15, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 120}};
        t = new byte[][]{new byte[]{36, 11, 64, 1, 15, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 120}};
    }

    public e() {
        this.i = new ConcurrentHashMap();
    }

    private void D(Context r4, List<ServerV6TB> r5) {
        p();
        A(r4);     // Catch: Throwable -> L21
        com.yy.gslbsdk.db.a.u(r4).A(r5);     // Catch: Throwable -> L21
        Iterator<ServerV6TB> r6 = r5.iterator();     // Catch: Throwable -> L21
    L5:
        if (r6.hasNext() == false) goto L19;
        ServerV6TB r7 = r6.next();     // Catch: Throwable -> L21
        if (r7 == null) goto L5;
        List<ServerV6TB> r0 = this.i.get(Integer.valueOf(r7.getIsp()));     // Catch: Throwable -> L21
        if (r0 != null) goto L12;
        r0 = new ArrayList();     // Catch: Throwable -> L21
        this.i.put(Integer.valueOf(r7.getIsp()), r0);     // Catch: Throwable -> L21
    L12:
        monitor-enter(r0);     // Catch: Throwable -> L21
        r0.add(r7);     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L21
    L19:
        b();
        return;
    L21:
        th = move-exception;
        b();
        throw th;
    }

    public void A(Context r3) {
        com.yy.gslbsdk.util.e.d("ServerIPV6Mgr", "clear cache");
        com.yy.gslbsdk.db.a.u(r3).j();
        this.i.clear();
        g();
    }

    public int B(Context r3, int r4) {
        List<ServerV6TB> r5 = this.i.get(Integer.valueOf(r4));
        if (r5 != null) goto L5;
    L9:
        List<ServerV6TB> r6 = com.yy.gslbsdk.db.a.u(r3).s();
        if (r6 != null) goto L12;
    L14:
        return 0;
    L12:
        if (r6.isEmpty() == true) goto L14;
        ServerV6TB r7 = r6.get(0);
    L8:
        return r7.getVer();
    L5:
        if (r5.isEmpty() == true) goto L9;
        r7 = r5.get(0);
        goto L8
    }

    public void C(Context r9, Map<Integer, h> r10, com.yy.gslbsdk.statistic.c r11) {
        com.yy.gslbsdk.util.e.a("ServerIPV6Mgr", "update local server");
        ArrayList r0 = new ArrayList(r10.size());
        ArrayList r1 = new ArrayList();
        boolean r2 = y();
        Iterator<h> r12 = r10.values().iterator();
    L4:
        if (r12.hasNext() == false) goto L16;
        h r3 = r12.next();
        Iterator<String> r4 = r3.a().iterator();
    L7:
        if (r4.hasNext() == false) goto L4;
        String r5 = r4.next();
        ServerV6TB r6 = new ServerV6TB();
        r6.setIp(r5);
        r6.setIsp(r3.b());
        r6.setVer(r3.c());
        r0.add(r6);
        int r7 = r6.getIsp();
        if (r2 == true) goto L11;
        if (s(r7) == false) goto L7;
    L15:
        r1.add(r5);
        goto L7
    L11:
        if (t(r7) == false) goto L7;
    L16:
        r11.n(r1);
        if (r1.isEmpty() == false) goto L19;
        return;
    L19:
        D(r9, r0);
    }

    @Override // com.yy.gslbsdk.cache.a
    protected void h(Context r12) {
        if (this.i.isEmpty() == false) goto L21;
        List<ServerV6TB> r0 = com.yy.gslbsdk.db.a.u(r12).s();
        if (r0 == null) goto L21;
        if (r0.isEmpty() == true) goto L21;
        Iterator<ServerV6TB> r1 = r0.iterator();
    L10:
        if (r1.hasNext() == false) goto L21;
        ServerV6TB r2 = r1.next();
        List<ServerV6TB> r3 = this.i.get(Integer.valueOf(r2.getIsp()));
        if (r3 != null) goto L14;
        r3 = new ArrayList();
        this.i.put(Integer.valueOf(r2.getIsp()), r3);
    L14:
        monitor-enter(r3);
        r3.add(r2);     // Catch: Throwable -> L18
        monitor-exit(r3);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L21:
        boolean r4 = this.i.isEmpty();
        if (B(r12, 0) >= 38) goto L24;
        r4 = true;
    L24:
        if (r4 == false) goto L47;
        com.yy.gslbsdk.util.e.d("ServerIPV6Mgr", "init from hardcode");
        HashMap r5 = new HashMap();
        if (com.yy.gslbsdk.c.e == true) goto L28;
        r5.put(5, a(n));
        r5.put(7, a(o));
        r5.put(1, a(j));
        r5.put(2, a(k));
        r5.put(3, a(l));
        r5.put(4, a(m));
        r5.put(6, a(p));
    L29:
        ArrayList r6 = new ArrayList();
        Iterator r7 = r5.entrySet().iterator();
    L31:
        if (r7.hasNext() == false) goto L37;
        Map.Entry r8 = (Map.Entry) r7.next();
        int r9 = ((Integer) r8.getKey()).intValue();
        String[] r10 = (String[]) r8.getValue();
        if (r10 == null) goto L31;
        int r11 = r10.length;
        int r13 = 0;
    L35:
        if (r13 >= r11) goto L31;
        String r14 = r10[r13];
        ServerV6TB r15 = new ServerV6TB();
        r15.setIp(r14);
        r15.setIsp(r9);
        r15.setVer(0);
        r6.add(r15);
        r13 = r13 + 1;
        goto L35
    L37:
        Collections.shuffle(r6);
        D(r12, r6);
        return;
    L28:
        byte[][] r16 = t;
        r5.put(0, a(r16));
        r5.put(6, a(r16));
        r5.put(5, a(r16));
        r5.put(7, a(r16));
        r5.put(1, a(q));
        r5.put(2, a(r));
        r5.put(3, a(s));
        goto L29
    }

    @Override // com.yy.gslbsdk.cache.a
    public List<String> k(int r4) {
        ArrayList r0 = new ArrayList();
        if (this.i.containsKey(Integer.valueOf(r4)) == false) goto L26;
        List<ServerV6TB> r5 = this.i.get(Integer.valueOf(r4));
        if (r5 == null) goto L26;
        if (r5.isEmpty() == true) goto L26;
        monitor-enter(r5);
        ArrayList r1 = new ArrayList(r5);     // Catch: Throwable -> L23
        monitor-exit(r5);     // Catch: Throwable -> L23
        int r6 = 0;
    L14:
        if (r6 >= r1.size()) goto L26;
        ServerV6TB r2 = (ServerV6TB) r1.get(r6);
        if (r2 == null) goto L22;
        String r3 = r2.getIp();
        if (r3 == null) goto L22;
        r0.add(r3);
    L22:
        r6 = r6 + 1;
    L23:
        th = move-exception;
        throw th;
    L26:
        return r0;
    }

    @Override // com.yy.gslbsdk.cache.a
    public List<String> l(Context r3, int r4) {
        ArrayList r0 = new ArrayList();
        List<ServerV6TB> r5 = com.yy.gslbsdk.db.a.u(r3).y(r4);
        if (r5 != null) goto L5;
    L17:
        return r0;
    L5:
        if (r5.isEmpty() == true) goto L17;
        int r6 = 0;
    L8:
        if (r6 >= r5.size()) goto L17;
        ServerV6TB r1 = r5.get(r6);
        if (r1 == null) goto L16;
        String r2 = r1.getIp();
        if (r2 == null) goto L16;
        r0.add(r2);
    L16:
        r6 = r6 + 1;
        goto L8
    }

    @Override // com.yy.gslbsdk.cache.a
    protected String v() {
        return "ServerIPV6Mgr";
    }
}
