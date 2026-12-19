package com.yy.hiyo.module.unifyconfig;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class d {
    private static final String[] a = null;
    private static final ConcurrentHashMap<String, b> b = null;
    private static final Runnable c = null;
    private static final ConcurrentHashMap<String, Boolean> d = null;

    static /* synthetic */ class a {
    }

    private static class b {
        boolean a;
        String b;

        private b() {
            this.b = "{}";
        }

        /* synthetic */ b(a r1) {
            this();
        }
    }

    static {
        a = new String[]{"in", "id", "sg", "ua"};
        b = new ConcurrentHashMap();
        c = new c();
        d = new ConcurrentHashMap();
    }

    public static /* synthetic */ void a() {
        g();
    }

    private static String b() {
        String r0 = com.yy.appbase.account.b.v();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        r0 = SystemUtils.e();
    L5:
        if (r0 != null) goto L9;
        return "";
    L9:
        return r0.toUpperCase(Locale.US);
    }

    private static String c(b r4, String r5) {
        if (r4 == null) goto L5;
        JSONObject r2 = com.yy.base.utils.json.a.f(r4.b);     // Catch: JSONException -> L23
        if (r2.has(RemoteMessageConst.DATA) == false) goto L26;
        JSONObject r3 = r2.getJSONObject(RemoteMessageConst.DATA);     // Catch: JSONException -> L23
        if (r3.has(r5) == false) goto L16;
        return h(r3, r5);
    L16:
        if (r4.a == true) goto L26;
        JSONObject r6 = com.yy.base.utils.json.a.f(j().b);     // Catch: JSONException -> L23
        if (r6.has(RemoteMessageConst.DATA) == false) goto L26;
        JSONObject r7 = r6.getJSONObject(RemoteMessageConst.DATA);     // Catch: JSONException -> L23
        if (r7.has(r5) == false) goto L26;
        return h(r7, r5);
    L26:
        return "";
    L23:
        e = move-exception;
        e.printStackTrace();
        if (g.f == false) goto L26;
        throw new RuntimeException("Parse default config json fail！！！，please check assets json format");
    L5:
        if (g.f == true) goto L8;
        return "";
    L8:
        throw new RuntimeException("get default error!!!!");
    }

    @Nullable
    public static String d(String r3) {
        Runnable r0 = c;
        u.Z(r0);
        u.r(r0, 180000);
        m.m("DefaultConfig", "get default config code " + r3, new Object[0]);
        return c(e(), r3);
    }

    private static b e() {
        String r0 = b();
        if (p1.G(r0) == true) goto L5;
    L7:
        String r1 = "ibigboss/common/config.bat";
    L8:
        m.m("DefaultConfig", "get default config country " + r0, new Object[0]);
        ConcurrentHashMap<String, b> r2 = b;
        if (r2.containsKey(r1) == true) goto L11;
        Boolean r3 = Boolean.TRUE;
        ConcurrentHashMap<String, Boolean> r5 = d;
        if (r3.equals(r5.get(r1)) == true) goto L20;
        byte[] r6 = w1.r0(r1);
        m.m("DefaultConfig", "path " + r1 + " bytes " + r6, new Object[0]);
        if (r6 == null) goto L18;
        b r4 = i(r1, p1.a(r6));
        r2.put(r1, r4);
        m.m("DefaultConfig", "path " + r1 + " jsonConfig " + r4.b, new Object[0]);
        return r4;
    L18:
        r5.put(r1, r3);
    L20:
        return j();
    L11:
        return r2.get(r1);
    L5:
        if (f(r0) == false) goto L7;
        r1 = p1.o("ibigboss/%s/config.bat", new Object[]{r0.toLowerCase()});
        goto L8
    }

    private static boolean f(String r5) {
        String[] r0 = a;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (p1.n(r0[r3], r5) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private static /* synthetic */ void g() {
        b.clear();
    }

    private static String h(JSONObject r2, String r3) {
        JSONObject r4 = r2.optJSONObject(r3);
        if (r4 != null) goto L5;
    L7:
        return "";
    L5:
        if (r4.has("value") == false) goto L7;
        String r5 = r4.optString("value");
        m.m("DefaultConfig", "config = " + r5, new Object[0]);
        return r5;
    }

    private static b i(String r2, String r3) {
        b r0 = new b(null);
        r0.a = p1.n(r2, "ibigboss/common/config.bat");
        r0.b = r3;
        return r0;
    }

    private static b j() {
        ConcurrentHashMap<String, b> r0 = b;
        if (r0.containsKey("ibigboss/common/config.bat") == true) goto L5;
        b r2 = i("ibigboss/common/config.bat", p1.a(w1.r0("ibigboss/common/config.bat")));
        r0.put("ibigboss/common/config.bat", r2);
        return r2;
    L5:
        return r0.get("ibigboss/common/config.bat");
    }
}
