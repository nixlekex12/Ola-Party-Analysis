package com.yy.gslbsdk.cache;

import android.content.Context;
import android.text.TextUtils;
import com.yy.gslbsdk.db.ResultTB;
import com.yy.gslbsdk.protocol.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final enum DataV6CacheMgr extends Enum<DataV6CacheMgr> {
    private static final /* synthetic */ DataV6CacheMgr[] $VALUES = null;
    public static final DataV6CacheMgr INSTANCE = null;
    private final ConcurrentHashMap<String, ResultTB> mHttpDNSCache;
    private final ConcurrentHashMap<String, com.yy.gslbsdk.protocol.b> mLocalDNSCache;

    static {
        DataV6CacheMgr r0 = new DataV6CacheMgr("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new DataV6CacheMgr[]{r0};
    }

    private DataV6CacheMgr(String r1, int r2) {
        super(r1, r2);
        this.mLocalDNSCache = new ConcurrentHashMap();
        this.mHttpDNSCache = new ConcurrentHashMap();
    }

    public static DataV6CacheMgr valueOf(String r1) {
        return (DataV6CacheMgr) Enum.valueOf(DataV6CacheMgr.class, r1);
    }

    public static DataV6CacheMgr[] values() {
        return (DataV6CacheMgr[]) $VALUES.clone();
    }

    public void deleteHttpDNSFromMemCache(String r6) {
        this.mHttpDNSCache.remove(r6);     // Catch: Exception -> L5
        com.yy.gslbsdk.util.e.d("DataV6CacheMgr", String.format(Locale.US, "deleteHttpDNSCache host = %s, total = %d", new Object[]{r6, Integer.valueOf(this.mHttpDNSCache.size())}));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.gslbsdk.util.e.g("DataV6CacheMgr", e);
    }

    public ConcurrentHashMap<String, com.yy.gslbsdk.protocol.b> getAllLocalDNSFromCache() {
        return this.mLocalDNSCache;
    }

    public int getHttpDNSFromCache(Context r5, String r6, String r7, com.yy.gslbsdk.protocol.b r8) {
        if (r8 == null) goto L15;
        ResultTB r0 = getHttpDNSFromMemCache(r6, r7);
        if (r0 != null) goto L10;
        List<ResultTB> r9 = com.yy.gslbsdk.db.a.u(r5).w(r6, r7);
        if (r9 == null) goto L10;
        if (r9.isEmpty() == true) goto L10;
        r0 = r9.get(0);
    L10:
        if (r0 == null) goto L13;
        r8.u(r0.getHost());
        r8.E(r0.getTtl());
        r8.v(r0.getIp());
        r8.s(r0.getCmd());
        r8.G(r0.getView());
        r8.F(r0.getUip());
        r8.z(r0.getServerId());
        r8.A(r0.getServerIp());
        r8.B(r0.getServerIpList());
        r8.t(r0.getEndTime());
        r8.y(r0.getUpdateTime() + ((long) ((int) ((r0.getTtl() * com.yy.gslbsdk.util.c.q) * 1000.0f))));
        return 0;
    L13:
        return 2;
    L15:
        return 5;
    }

    public ResultTB getHttpDNSFromMemCache(String r7, String r8) {
        ResultTB r1 = this.mHttpDNSCache.get(r8);     // Catch: Exception -> L10
        if (r1 != null) goto L6;
        return null;
    L6:
        if (Objects.equals(r7, r1.getNetwork()) == false) goto L8;
        return r1;
    L8:
        com.yy.gslbsdk.util.e.d("DataV6CacheMgr", String.format(Locale.US, "getHttpDNSFromMemCache not hit, host = %s, current network = %s, cache network = %s", new Object[]{r8, r7, r1.getNetwork()}));     // Catch: Exception -> L10
        return null;
    L10:
        e = move-exception;
        com.yy.gslbsdk.util.e.g("DataV6CacheMgr", e);
        return null;
    }

    public int getLocalDNSFromCache(String r7, com.yy.gslbsdk.protocol.b r8) {
        if (r8 != null) goto L4;
        return 5;
    L4:
        if (this.mLocalDNSCache.containsKey(r7) == false) goto L9;
        com.yy.gslbsdk.protocol.b r9 = this.mLocalDNSCache.get(r7);
        if (r9.d() <= System.currentTimeMillis()) goto L9;
        r8.a(r9);
        return 0;
    L9:
        return 2;
    }

    public int putHttpDNSIntoCache(Context r8, g r9) {
        if (r9.d() == null) goto L14;
        com.yy.gslbsdk.db.a r10 = com.yy.gslbsdk.db.a.u(r8);
        String r0 = r9.d().b();
        if (r9.b() == null) goto L14;
        ArrayList r1 = new ArrayList();
        Iterator<com.yy.gslbsdk.protocol.b> r11 = r9.b().values().iterator();
    L8:
        if (r11.hasNext() == false) goto L12;
        com.yy.gslbsdk.protocol.b r2 = r11.next();
        String r3 = r2.f();
        if (TextUtils.isEmpty(r3) == true) goto L8;
        ResultTB r4 = new ResultTB();
        r4.setNetwork(r0);
        r4.setHost(r2.e());
        r4.setTtl(r2.o());
        r4.setEndTime(r2.d());
        r4.setCmd(r2.c());
        r4.setUpdateTime(System.currentTimeMillis());
        r4.setView(r2.q());
        r4.setUip(r2.p());
        r4.setSource(r2.m());
        r4.setServerId(r2.j());
        r4.setServerIp(r2.k());
        r4.setServerIpList(r2.l());
        r4.setIp(r3);
        r1.add(r4);
        goto L8
    L12:
        r10.e(r1, true);
        putHttpDNSIntoMemCache(r1);
        return 0;
    L14:
        return 5;
    }

    public int putHttpDNSIntoMemCache(ResultTB r9) {
        if (r9 != null) goto L9;
    L8:
        return 0;
    L9:
        this.mHttpDNSCache.put(r9.getHost(), r9);     // Catch: Exception -> L6
        com.yy.gslbsdk.util.e.d("DataV6CacheMgr", String.format(Locale.US, "putHttpDNSCache, total = %d, host = %s, network = %s, updateTime = %d", new Object[]{Integer.valueOf(this.mHttpDNSCache.size()), r9.getHost(), r9.getNetwork(), Long.valueOf(r9.getUpdateTime())}));     // Catch: Exception -> L6
    L6:
        e = move-exception;
        com.yy.gslbsdk.util.e.g("DataV6CacheMgr", e);
        goto L8
    }

    public int putHttpDNSIntoMemCache(List<ResultTB> r2) {
        if (r2 != null) goto L4;
        return 0;
    L4:
        if (r2.size() <= 0) goto L12;
        Iterator<ResultTB> r3 = r2.iterator();
    L7:
        if (r3.hasNext() == false) goto L13;
        putHttpDNSIntoMemCache(r3.next());
        goto L7
    L13:
        return 0;
    L12:
        return 0;
    }

    public void putLocalDNSIntoCache(com.yy.gslbsdk.protocol.b r3) {
        if (r3 == null) goto L5;
        this.mLocalDNSCache.put(r3.e(), r3);
        return;
    }
}
