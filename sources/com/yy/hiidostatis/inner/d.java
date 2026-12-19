package com.yy.hiidostatis.inner;

import android.content.Context;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiidostatis.inner.util.n;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    private static com.yy.hiidostatis.inner.util.g d;
    private String a;
    private a b;
    private Context c;

    static {
        d = new com.yy.hiidostatis.inner.util.g("hdcommon_config_cache_pref", true);
    }

    public d(Context r1, a r2) {
        this.c = r1;
        this.b = r2;
        this.a = r2.e();
    }

    private void a(String r3, Map<String, String> r4) throws JSONException {
        if (n.c(r3) == true) goto L12;
        JSONObject r0 = new JSONObject(r3);
        if (r0.has("lastModifiedTime") == false) goto L13;
        String r1 = r0.get("lastModifiedTime") + "";
        if (n.c(r1) == true) goto L14;
        if (r4 != null) goto L10;
        r4 = new HashMap();
    L10:
        r4.put("lastModifiedTime", r1);
        return;
    L14:
        return;
    L13:
        return;
    }

    private String b(String r4, Map<String, String> r5) throws Exception {
        StringBuffer r0 = new StringBuffer();
        r0.append(this.a);
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        r0.append(r4);
        r0.append("?");
        if (r5 == null) goto L14;
        if (r5.size() <= 0) goto L14;
        Iterator r6 = new TreeSet(r5.keySet()).iterator();
    L11:
        if (r6.hasNext() == false) goto L14;
        String r1 = (String) r6.next();
        r0.append(r1);
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(r5.get(r1));
        r0.append(ContainerUtils.FIELD_DELIMITER);
    L14:
        return com.yy.hiidostatis.inner.util.cipher.c.h(r0.toString());
    }

    private String c(String r3) {
        String r0 = this.a;
        if (r3 != null) goto L5;
        return r0;
    L5:
        return r0 + r3;
    }

    private String h(JSONObject r6, boolean r7) throws Exception {
        if ("1".equals(r6.getString("code")) == false) goto L10;
        String r1 = r6.getString(RemoteMessageConst.DATA);
        if (n.c(r1) == true) goto L12;
        if (r7 == false) goto L8;
        String r8 = r6.getString(CrashHianalyticsData.TIME);
        i(r8);
        String r9 = com.yy.hiidostatis.inner.util.cipher.c.h(r8 + "HiidoData").toLowerCase().substring(0, 8);
        com.yy.hiidostatis.inner.util.log.c.x(d.class, "key is %s", new Object[]{r9});
        com.yy.hiidostatis.inner.util.log.c.x(d.class, "data before decrypt  is %s", new Object[]{r1});
        String r2 = com.yy.hiidostatis.inner.util.cipher.c.d(r1, r9);
        com.yy.hiidostatis.inner.util.log.c.x(d.class, "data after decrypt  is %s", new Object[]{r2});
        return r2;
    L8:
        com.yy.hiidostatis.inner.util.log.c.x(d.class, "data without decrypt  is %s", new Object[]{r1});
        return r1;
    L12:
        return r1;
    L10:
        com.yy.hiidostatis.inner.util.log.c.c(d.class, "http get fail! code is %s,msg is %s", new Object[]{r6.getString("code"), r6.getString(RemoteMessageConst.MessageBody.MSG)});
        return null;
    }

    public String d(String r11, Map<String, String> r12, Context r13, boolean r14) {
        String r2 = c(r11);
        String r15 = b(r11, r12);     // Catch: Throwable -> L11
        String r6 = d.d(r13, r15, null);     // Catch: Throwable -> L9
        a(r6, r12);     // Catch: Throwable -> L7
    L14:
        String r16 = com.yy.hiidostatis.inner.util.http.e.c(r2, r12);     // Catch: Throwable -> L25
        JSONObject r7 = new JSONObject(r16);     // Catch: Throwable -> L25
        String r8 = r7.getString("code");     // Catch: Throwable -> L25
        if (r7.has(CrashHianalyticsData.TIME) == false) goto L18;
        i(r7.getString(CrashHianalyticsData.TIME));     // Catch: Throwable -> L25
    L18:
        if ("1".equals(r8) == false) goto L21;
        com.yy.hiidostatis.inner.util.log.c.x(d.class, "data is modified", new Object[0]);     // Catch: Throwable -> L25
        d.h(r13, r15, r16);     // Catch: Throwable -> L25
    L23:
        return h(r7, r14);
    L25:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(d.class, "http get [%s] error! %s", new Object[]{r2, th});
        com.yy.hiidostatis.inner.util.log.c.c(d.class, "exception:%s", new Object[]{th});
        return null;
    L21:
        if ("2".equals(r8) == false) goto L23;
        com.yy.hiidostatis.inner.util.log.c.x(d.class, "data is not modified,so get the cache data [%s]", new Object[]{r6});     // Catch: Throwable -> L25
        r7 = new JSONObject(r6);     // Catch: Throwable -> L25
    L7:
        th = th;
    L28:
        com.yy.hiidostatis.inner.util.log.c.c(d.class, "get cache exception %s", new Object[]{th});     // Catch: Throwable -> L25
    L9:
        th = th;
        r6 = null;
    L11:
        th = th;
        r15 = null;
        r6 = null;
        goto L28
    }

    public String e(String r17, Map<String, String> r18, Context r19, boolean r20) throws Exception {
        String r2 = "";
        long r3 = System.currentTimeMillis();
        String r5 = b(r17, r18);
        String r6 = "prefKeyTime_" + r5;
        String r7 = "prefKeyData_" + r5;
        monitor-enter(r5);
        long r8 = d.c(r19, r6, 0);     // Catch: Throwable -> L16
        String r10 = d.d(r19, r7, "");     // Catch: Throwable -> L16
        com.yy.hiidostatis.inner.util.log.c.a("prefKeyTime:%s", new Object[]{Long.valueOf(r8)});     // Catch: Throwable -> L16
        com.yy.hiidostatis.inner.util.log.c.a("prefKeyData:%s", new Object[]{r10});     // Catch: Throwable -> L16
        if ((r3 - r8) > 86400000) goto L8;
        com.yy.hiidostatis.inner.util.log.c.x(d.class, "get cache success,result is %s", new Object[]{r10});     // Catch: Throwable -> L16
        r2 = r10;
    L8:
        if (n.c(r2) == false) goto L13;
        r2 = d(r17, r18, r19, r20);     // Catch: Throwable -> L16
        if (r2 == null) goto L12;
        com.yy.hiidostatis.inner.util.log.c.b(d.class, "get remote success,result is %s", new Object[]{r2});     // Catch: Throwable -> L16
        d.g(r19, r6, r3);     // Catch: Throwable -> L16
        d.h(r19, r7, r2);     // Catch: Throwable -> L16
        goto L13
    L12:
        com.yy.hiidostatis.inner.util.log.c.x(d.class, "get cache because get remote is null", new Object[]{r2});     // Catch: Throwable -> L16
    L14:
        monitor-exit(r5);     // Catch: Throwable -> L16
        return r10;
    L13:
        r10 = r2;
    L16:
        th = move-exception;
        throw th;
    }

    public a f() {
        return this.b;
    }

    public String g() {
        return com.yy.hiidostatis.inner.util.c.b().d(this.c, "PRFKEY_SRV_TM", null);
    L8:
        return null;
    }

    public void i(String r6) {
        String r0 = g();     // Catch: Throwable -> L9
        if (r0 == null) goto L7;
        if (r6 != null) goto L6;
        return;
    L6:
        if (Long.parseLong(r6) > Long.parseLong(r0)) goto L7;
        return;
    L7:
        com.yy.hiidostatis.inner.util.c.b().h(this.c, "PRFKEY_SRV_TM", r6);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
    }
}
