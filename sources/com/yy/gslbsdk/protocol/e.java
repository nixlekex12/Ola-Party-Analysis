package com.yy.gslbsdk.protocol;

import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.gslbsdk.cache.DataCacheMgr;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    class a implements com.yy.gslbsdk.thread.a.b {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.yy.gslbsdk.thread.a.b
        public void a(String r3) {
            String[] r4 = e.a(this.a);     // Catch: Throwable -> L8
            if (r4 != null) goto L6;
            com.yy.gslbsdk.control.c.b().a(1);     // Catch: Throwable -> L8
            return;
        L6:
            e.b(this.a, r4[1]);     // Catch: Throwable -> L8
            return;
        }
    }

    private static final class b {
        private static final e a = null;

        static {
            a = new e(null);
        }

        static /* synthetic */ e a() {
            return a;
        }
    }

    private e() {
    }

    /* synthetic */ e(a r1) {
        this();
    }

    static /* synthetic */ String[] a(e r0) {
        return r0.e();
    }

    static /* synthetic */ int b(e r0, String r1) {
        return r0.g(r1);
    }

    public static e c() {
        return b.a();
    }

    private String d() {
        List<String> r0 = com.yy.gslbsdk.control.a.l().o(com.yy.gslbsdk.util.c.a);
        if (r0.isEmpty() == false) goto L6;
        return null;
    L6:
        String r1 = r0.get(0);
        if (com.yy.gslbsdk.control.a.v(r1) == 6) goto L9;
        return r1;
    L9:
        return "[" + r1 + "]";
    }

    private String[] e() {
        long r0 = SystemClock.uptimeMillis();
        String[] r2 = f();
        long r3 = SystemClock.uptimeMillis() - r0;     // Catch: Throwable -> L9
        if (r2 == null) goto L6;
        String r1 = r2[0];     // Catch: Throwable -> L9
    L7:
        com.yy.gslbsdk.util.a.g(r3, r1);     // Catch: Throwable -> L9
        goto L8
    L6:
        r1 = String.valueOf(-999);     // Catch: Throwable -> L9
    L8:
        return r2;
    }

    private String[] f() {
        String r1 = "";
        if (com.yy.gslbsdk.util.c.b != null) goto L5;
        String r0 = "";
    L7:
        if (com.yy.gslbsdk.util.c.c != null) goto L9;
        String r2 = "";
    L11:
        if (com.yy.gslbsdk.util.c.d == null) goto L14;
        r1 = com.yy.gslbsdk.util.c.d;
    L14:
        String r3 = DataCacheMgr.INSTANCE.getIdentity(com.yy.gslbsdk.util.c.a);
        HashMap r4 = new HashMap();
        r4.put("host", com.yy.gslbsdk.util.c.D);
        r4.put("p", "a");
        r4.put("platform", "andr");
        r4.put("devid", r2);
        r4.put("gslbid", r3);
        r4.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, r0);
        r4.put("version", "3.5.2-duowan-abroad");
        String r5 = d();
        if (TextUtils.isEmpty(r5) == false) goto L18;
        r5 = com.yy.gslbsdk.util.c.D;
    L18:
        return com.yy.gslbsdk.network.a.g("https://" + r5 + "/https_level?appid=" + r0 + "&usercfg=" + r1, com.yy.gslbsdk.util.c.D, null, r4);
    L9:
        r2 = com.yy.gslbsdk.util.c.c;
        goto L11
    L5:
        r0 = com.yy.gslbsdk.util.c.b;
        goto L7
    }

    private int g(String r4) {
        if (r4 != null) goto L4;
        return 5;
    L4:
        if (r4.length() >= 1) goto L25;
        return 5;
    L25:
        JSONObject r2 = new JSONObject(r4);     // Catch: Exception -> L20
        if (r2.optInt("s") == 0) goto L11;
        com.yy.gslbsdk.control.c.b().a(1);     // Catch: Exception -> L20
        return 3;
    L11:
        int r5 = r2.getInt("level");     // Catch: Exception -> L20
        com.yy.gslbsdk.control.c.b().a(r5);     // Catch: Exception -> L20
        if (r5 >= 0) goto L14;
    L19:
        return 3;
    L14:
        if (2 < r5) goto L19;
        h(r5);     // Catch: Exception -> L20
        return 0;
    L20:
        e = move-exception;
        com.yy.gslbsdk.util.e.g("HttpsLevelMgr", e);
        return 3;
    }

    public void h(int r2) {
        if (r2 >= 0) goto L4;
        return;
    L4:
        if (r2 <= 2) goto L7;
        return;
    L7:
        if (r2 > com.yy.gslbsdk.util.c.N) goto L9;
        return;
    L9:
        com.yy.gslbsdk.util.c.N = r2;
    }

    public int i() {
        com.yy.gslbsdk.thread.a r0 = new com.yy.gslbsdk.thread.a("HttpsLevelUpdate");
        r0.c(new a(this));
        com.yy.gslbsdk.thread.b.f().b(r0);
        return 0;
    }
}
