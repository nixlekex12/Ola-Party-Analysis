package com.yy.hiidostatis.defs.controller;

import android.content.Context;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiidostatis.inner.util.n;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class k {
    private com.yy.hiidostatis.defs.interf.d a;
    private com.yy.hiidostatis.defs.interf.b b;

    class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ long b;
        final /* synthetic */ k c;

        a(k r1, Context r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r2 = n.f("yyyyMMdd", System.currentTimeMillis());
            if (com.yy.hiidostatis.inner.util.c.b().d(this.a, "PREF_KEY_SDK_ANALYZE_REPORT_DATE", "").equals(r2) == false) goto L6;
            com.yy.hiidostatis.inner.util.log.c.b(k.class, "sdk Analyze is reported today[%s]，so not report again!", new Object[]{r2});
            return;
        L6:
            JSONObject r3 = k.a(this.c).a(this.a, true);
            if (r3 != null) goto L33;
        L15:
            boolean r0 = false;
        L16:
            com.yy.hiidostatis.inner.util.log.c.b(k.class, "sdkAnalyze enable is %b", new Object[]{Boolean.valueOf(r0)});
            if (r0 == false) goto L29;
            JSONArray r1 = null;
            r1 = r3.getJSONArray("sdkListConfig");     // Catch: JSONException -> L21
        L23:
            if (r1 != null) goto L25;
        L28:
            com.yy.hiidostatis.inner.util.log.c.b(k.class, "get sdkListJsonArray is null!", new Object[0]);
            goto L29
        L25:
            if (r1.length() == 0) goto L28;
            k.b(this.c, this.a, this.b, r1);
        L21:
            e = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(k.class, "get json.sdkListConfig exception: %s", new Object[]{e});
        L29:
            com.yy.hiidostatis.inner.util.c.b().h(this.a, "PREF_KEY_SDK_ANALYZE_REPORT_DATE", r2);
            return;
        L33:
        L13:
            e = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(k.class, "get json.enable exception: %s", new Object[]{e});
            goto L15
        L9:
            if (r3.has("enable") == false) goto L15;
            if ("1".equals(r3.get("enable") + "") == false) goto L15;
            r0 = true;
            goto L16
        }
    }

    public k(com.yy.hiidostatis.defs.interf.d r1, com.yy.hiidostatis.defs.interf.b r2) {
        this.a = r1;
        this.b = r2;
    }

    static /* synthetic */ com.yy.hiidostatis.defs.interf.b a(k r0) {
        return r0.b;
    }

    static /* synthetic */ void b(k r0, Context r1, long r2, JSONArray r4) {
        r0.f(r1, r2, r4);
    }

    private String c(Context r17, JSONArray r18) {
        StringBuffer r6 = new StringBuffer();
        int r8 = 0;
    L4:
        if (r8 >= r18.length()) goto L35;
        JSONObject r0 = r18.getJSONObject(r8);     // Catch: JSONException -> L30
        String r11 = r0.getString("sdkName");     // Catch: JSONException -> L30
        String r13 = null;
        if (r0.has("sdkFileName") == false) goto L9;
        String r12 = r0.getString("sdkFileName");     // Catch: JSONException -> L30
    L11:
        if (r0.has("sdkClassName") == false) goto L13;
        String r14 = r0.getString("sdkClassName");     // Catch: JSONException -> L30
    L15:
        if (r0.has("sdkConfigKey") == false) goto L18;
        r13 = r0.getString("sdkConfigKey");     // Catch: JSONException -> L30
    L18:
        if (n.c(com.yy.hiidostatis.inner.util.a.s(r17, r13)) == false) goto L26;
        if (n.i(r14) == true) goto L26;
        if (d(r17, r12) == true) goto L26;
    L33:
        r8 = r8 + 1;
    L28:
        e = e;
    L32:
        com.yy.hiidostatis.inner.util.log.c.c(k.class, "getSdkList exception: %s", new Object[]{e});
    L26:
        r6.append(r11);     // Catch: JSONException -> L28
        r6.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);     // Catch: JSONException -> L28
        goto L33
    L13:
        r14 = null;
        goto L15
    L9:
        r12 = null;
    L30:
        e = e;
        goto L32
    L35:
        if (r6.length() <= 0) goto L37;
        r6.setLength(r6.length() - 1);
    L37:
        com.yy.hiidostatis.inner.util.log.c.b(k.class, "sdklist length=%d,sdklist bypes length=%d", new Object[]{Integer.valueOf(r6.toString().length()), Integer.valueOf(r6.toString().getBytes().length)});
        com.yy.hiidostatis.inner.util.log.c.b(k.class, "sdklist=%s", new Object[]{r6.toString()});
        return r6.toString();
    }

    private boolean d(Context r5, String r6) {
        if (r5 != null) goto L5;
    L11:
        return false;
    L5:
        if (n.c(r6) == true) goto L11;
        String r7 = r6.replaceAll("%PACKAGE_NAME%", r5.getPackageName());     // Catch: Throwable -> L9
        boolean r1 = new File(r7).exists();     // Catch: Throwable -> L9
        com.yy.hiidostatis.inner.util.log.c.b(this, "fileName:%s,newFileName:%s,isExist:%b", new Object[]{r6, r7, Boolean.valueOf(r1)});     // Catch: Throwable -> L9
        return r1;
    L9:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
        goto L11
    }

    private void f(Context r1, long r2, JSONArray r4) {
        String r3 = c(r1, r4);
        this.a.i(r2, r3);
    }

    private void g(Context r2, long r3) {
        a r0 = new a(this, r2, r3);
        com.yy.hiidostatis.inner.util.l.d().b(r0, 16000);
    }

    public void e(Context r1, long r2) {
        g(r1, r2);
    }
}
