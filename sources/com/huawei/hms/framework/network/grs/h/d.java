package com.huawei.hms.framework.network.grs.h;

import android.os.SystemClock;
import com.huawei.hms.framework.common.Logger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    private static final Map<String, a> a = null;

    public static class a {
        private final long a;
        private final long b;

        public a(long r1, long r3) {
            this.a = r1;
            this.b = r3;
        }

        public boolean a() {
            if ((SystemClock.elapsedRealtime() - this.b) > this.a) goto L5;
            return true;
        L5:
            return false;
        }
    }

    static {
        a = new ConcurrentHashMap(16);
    }

    public static a a(String r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("map size of get is before:");
        Map<String, a> r1 = a;
        r0.append(r1.size());
        Logger.v("RequestUtil", r0.toString());
        a r5 = r1.get(r4);
        Logger.v("RequestUtil", "map size of get is after:" + r1.size());
        return r5;
    }

    public static void a(String r3, a r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("map size of put is before:");
        Map<String, a> r1 = a;
        r0.append(r1.size());
        Logger.v("RequestUtil", r0.toString());
        r1.put(r3, r4);
        Logger.v("RequestUtil", "map size of put is after:" + r1.size());
    }
}
