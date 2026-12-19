package com.yy.gslbsdk.statistic;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    private c a;
    private final ScheduledThreadPoolExecutor b;
    private final Map<String, com.yy.gslbsdk.statistic.b> c;

    static /* synthetic */ class a {
    }

    private static final class b {
        private static final d a = null;

        static {
            a = new d(null);
        }

        static /* synthetic */ d a() {
            return a;
        }
    }

    public interface c {
        void a(String r1, Map<String, String> r2);
    }

    private d() {
        this.b = new com.yy.base.taskexecutor.hook.c(1, "\u200bcom.yy.gslbsdk.statistic.StatisticMgr", "com.yy.gslbsdk.statistic.StatisticMgr#<init>");
        this.c = new ConcurrentHashMap();
    }

    /* synthetic */ d(a r1) {
        this();
    }

    public static d b() {
        return b.a();
    }

    public void a(com.yy.gslbsdk.thread.a r2) {
        this.b.execute(r2);
    }

    public Map<String, com.yy.gslbsdk.statistic.b> c() {
        return this.c;
    }

    public c d() {
        return this.a;
    }

    public com.yy.gslbsdk.statistic.b e(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        com.yy.gslbsdk.statistic.b r0 = c().get(r2);
        if (r0 == null) goto L9;
        return r0;
    L9:
        return new com.yy.gslbsdk.statistic.b(r2);
    L5:
        return new com.yy.gslbsdk.statistic.b(r2);
    }

    public void f(String r2, Map<String, String> r3) {
        c r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.a(r2, r3);
    }

    public void g(String r2) {
        c().remove(r2);
    }

    public void h(c r1) {
        this.a = r1;
    }

    public boolean i(String r3, com.yy.gslbsdk.statistic.b r4) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return false;
    L6:
        if (c().containsKey(r3) == false) goto L8;
        return false;
    L8:
        c().put(r3, r4);
        return true;
    }
}
