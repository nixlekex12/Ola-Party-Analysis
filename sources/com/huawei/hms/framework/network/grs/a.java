package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.g.h;
import com.huawei.hms.framework.network.grs.local.model.CountryCodeBean;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static final String e = "a";
    private final GrsBaseInfo a;
    private com.huawei.hms.framework.network.grs.e.a b;
    private h c;
    private com.huawei.hms.framework.network.grs.e.c d;

    /* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.a$a, reason: collision with other inner class name */
    private static class C0534a implements com.huawei.hms.framework.network.grs.b {
        String a;
        Map<String, String> b;
        IQueryUrlsCallBack c;
        Context d;
        GrsBaseInfo e;
        com.huawei.hms.framework.network.grs.e.a f;

        C0534a(String r1, Map<String, String> r2, IQueryUrlsCallBack r3, Context r4, GrsBaseInfo r5, com.huawei.hms.framework.network.grs.e.a r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        @Override // com.huawei.hms.framework.network.grs.b
        public void a() {
            Map<String, String> r0 = this.b;
            if (r0 == null) goto L8;
            if (r0.isEmpty() == true) goto L8;
            Logger.i(a.a(), "get expired cache localUrls");
            this.c.onCallBackSuccess(this.b);
            return;
        L8:
            if (this.b != null) goto L10;
            Logger.i(a.a(), "access local config for return a domain.");
            Map<String, String> r1 = com.huawei.hms.framework.network.grs.f.b.a(this.d.getPackageName(), this.e).a(this.d, this.f, this.e, this.a, true);
            this.c.onCallBackSuccess(r1);
            return;
        L10:
            this.c.onCallBackFail(-3);
        }

        @Override // com.huawei.hms.framework.network.grs.b
        public void a(com.huawei.hms.framework.network.grs.g.d r8) {
            Map<String, String> r9 = a.a(r8.j(), this.a);
            if (r9.isEmpty() == true) goto L6;
            Logger.i(a.a(), "get url is from remote server");
        L5:
            this.c.onCallBackSuccess(r9);
            return;
        L6:
            Map<String, String> r10 = this.b;
            if (r10 == null) goto L12;
            if (r10.isEmpty() == true) goto L12;
            Logger.i(a.a(), "get expired cache localUrls");
            this.c.onCallBackSuccess(this.b);
            return;
        L12:
            if (this.b != null) goto L14;
            Logger.i(a.a(), "access local config for return a domain.");
            r9 = com.huawei.hms.framework.network.grs.f.b.a(this.d.getPackageName(), this.e).a(this.d, this.f, this.e, this.a, true);
            goto L5
        L14:
            this.c.onCallBackFail(-5);
        }
    }

    private static class b implements com.huawei.hms.framework.network.grs.b {
        String a;
        String b;
        IQueryUrlCallBack c;
        String d;
        Context e;
        GrsBaseInfo f;
        com.huawei.hms.framework.network.grs.e.a g;

        b(String r1, String r2, IQueryUrlCallBack r3, String r4, Context r5, GrsBaseInfo r6, com.huawei.hms.framework.network.grs.e.a r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = r7;
        }

        @Override // com.huawei.hms.framework.network.grs.b
        public void a() {
            if (TextUtils.isEmpty(this.d) == true) goto L6;
            Logger.i(a.a(), "get expired cache localUrl");
            this.c.onCallBackSuccess(this.d);
            return;
        L6:
            if (TextUtils.isEmpty(this.d) == false) goto L8;
            Logger.i(a.a(), "access local config for return a domain.");
            String r0 = com.huawei.hms.framework.network.grs.f.b.a(this.e.getPackageName(), this.f).a(this.e, this.g, this.f, this.a, this.b, true);
            this.c.onCallBackSuccess(r0);
            return;
        L8:
            this.c.onCallBackFail(-3);
        }

        @Override // com.huawei.hms.framework.network.grs.b
        public void a(com.huawei.hms.framework.network.grs.g.d r9) {
            Map<String, String> r10 = a.a(r9.j(), this.a);
            if (r10.containsKey(this.b) == false) goto L7;
            Logger.i(a.a(), "get url is from remote server");
            IQueryUrlCallBack r0 = this.c;
            String r11 = r10.get(this.b);
        L5:
            r0.onCallBackSuccess(r11);
            return;
        L7:
            if (TextUtils.isEmpty(this.d) == true) goto L10;
            Logger.i(a.a(), "get expired cache localUrl");
            this.c.onCallBackSuccess(this.d);
            return;
        L10:
            if (TextUtils.isEmpty(this.d) == false) goto L12;
            Logger.i(a.a(), "access local config for return a domain.");
            r11 = com.huawei.hms.framework.network.grs.f.b.a(this.e.getPackageName(), this.f).a(this.e, this.g, this.f, this.a, this.b, true);
            r0 = this.c;
            goto L5
        L12:
            this.c.onCallBackFail(-5);
        }
    }

    public a(GrsBaseInfo r1, com.huawei.hms.framework.network.grs.e.a r2, h r3, com.huawei.hms.framework.network.grs.e.c r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public static CountryCodeBean a(Context r1, boolean r2) {
        return new CountryCodeBean(r1, r2);
    }

    static /* synthetic */ String a() {
        return e;
    }

    public static Map<String, Map<String, String>> a(String r5) {
        ConcurrentHashMap r0 = new ConcurrentHashMap(16);
        if (TextUtils.isEmpty(r5) == false) goto L17;
        Logger.v(e, "isSpExpire jsonValue is null.");
        return r0;
    L17:
        JSONObject r1 = new JSONObject(r5);     // Catch: JSONException -> L14
        Iterator<String> r6 = r1.keys();     // Catch: JSONException -> L14
    L8:
        if (r6.hasNext() == false) goto L13;
        String r2 = r6.next();     // Catch: JSONException -> L14
        JSONObject r3 = r1.getJSONObject(r2);     // Catch: JSONException -> L14
        if (TextUtils.isEmpty(r2) == true) goto L8;
        r0.put(r2, a(r3));     // Catch: JSONException -> L14
        goto L8
    L13:
        return r0;
    L14:
        e = move-exception;
        Logger.w(e, "getServicesUrlsMap occur a JSONException: %s", new Object[]{StringUtils.anonymizeMessage(e.getMessage())});
        return r0;
    }

    private Map<String, String> a(String r8, com.huawei.hms.framework.network.grs.e.b r9, Context r10) {
        Map<String, String> r11 = this.b.a(this.a, r8, r9, r10);
        if (r11 != null) goto L5;
    L8:
        Map<String, String> r12 = com.huawei.hms.framework.network.grs.f.b.a(r10.getPackageName(), this.a).a(r10, this.b, this.a, r8, false);
        if (r12 == null) goto L12;
        return r12;
    L12:
        return new HashMap();
    L5:
        if (r11.isEmpty() == true) goto L8;
        com.huawei.hms.framework.network.grs.f.b.a(r10, this.a);
        return r11;
    }

    public static Map<String, String> a(String r5, String r6) {
        HashMap r0 = new HashMap();
        if (TextUtils.isEmpty(r5) == false) goto L25;
        Logger.w(e, "isSpExpire jsonValue from server is null.");
        return r0;
    L25:
        JSONObject r3 = new JSONObject(r5);     // Catch: JSONException -> L22
        if (r3.has(r6) == false) goto L10;
        JSONObject r7 = r3.getJSONObject(r6);     // Catch: JSONException -> L22
    L11:
        if (r7 == null) goto L14;
        Iterator<String> r8 = r7.keys();     // Catch: JSONException -> L22
    L18:
        if (r8.hasNext() == false) goto L21;
        String r4 = r8.next();     // Catch: JSONException -> L22
        r0.put(r4, r7.get(r4).toString());     // Catch: JSONException -> L22
        goto L18
    L21:
        return r0;
    L14:
        Logger.w(e, "getServiceNameUrls: paser null from server json data by {%s}.", new Object[]{r6});     // Catch: JSONException -> L22
        return r0;
    L10:
        r7 = null;
    L22:
        e = move-exception;
        Logger.w(e, "Method{getServiceNameUrls} query url from SP occur an JSONException: %s", new Object[]{StringUtils.anonymizeMessage(e.getMessage())});
        return r0;
    }

    public static Map<String, String> a(JSONObject r5) {
        ConcurrentHashMap r0 = new ConcurrentHashMap(16);
        Iterator<String> r1 = r5.keys();     // Catch: JSONException -> L13
    L5:
        if (r1.hasNext() == false) goto L12;
        String r2 = r1.next();     // Catch: JSONException -> L13
        String r3 = r5.get(r2).toString();     // Catch: JSONException -> L13
        if (TextUtils.isEmpty(r2) == true) goto L5;
        if (TextUtils.isEmpty(r3) == true) goto L5;
        r0.put(r2, r3);     // Catch: JSONException -> L13
        goto L5
    L12:
        return r0;
    L13:
        e = move-exception;
        Logger.w(e, "getServiceUrls occur a JSONException: %s", new Object[]{StringUtils.anonymizeMessage(e.getMessage())});
        return r0;
    }

    public String a(Context r4, String r5) {
        com.huawei.hms.framework.network.grs.g.d r6 = this.c.a(new com.huawei.hms.framework.network.grs.g.k.c(this.a, r4), r5, this.d);
        if (r6 != null) goto L6;
        return "";
    L6:
        if (r6.m() == false) goto L10;
        return this.b.a().a(this.a.getGrsParasKey(true, true, r4), "");
    L10:
        return r6.j();
    }

    public String a(String r12, String r13, Context r14) {
        com.huawei.hms.framework.network.grs.e.b r0 = new com.huawei.hms.framework.network.grs.e.b();
        String r1 = a(r12, r0, r14).get(r13);
        if (r0.a() == true) goto L5;
    L8:
        String r2 = a(a(r14, r12), r12).get(r13);
        if (TextUtils.isEmpty(r2) == true) goto L13;
        Logger.i(e, "get url is from remote server");
        com.huawei.hms.framework.network.grs.f.b.a(r14, this.a);
        return r2;
    L13:
        if (TextUtils.isEmpty(r1) == false) goto L15;
        Logger.i(e, "access local config for return a domain.");
        r1 = com.huawei.hms.framework.network.grs.f.b.a(r14.getPackageName(), this.a).a(r14, this.b, this.a, r12, r13, true);
    L16:
        Logger.i(e, "synGetGrsUrl: %s", new Object[]{StringUtils.anonymizeMessage(r1)});
        return r1;
    L15:
        Logger.i(e, "get expired cache localUrl");
        goto L16
    L5:
        if (TextUtils.isEmpty(r1) == true) goto L8;
        Logger.i(e, "get unexpired cache localUrl: %s", new Object[]{StringUtils.anonymizeMessage(r1)});
        com.huawei.hms.framework.network.grs.f.b.a(r14, this.a);
        return r1;
    }

    public Map<String, String> a(String r11, Context r12) {
        com.huawei.hms.framework.network.grs.e.b r0 = new com.huawei.hms.framework.network.grs.e.b();
        Map<String, String> r1 = a(r11, r0, r12);
        if (r0.a() == true) goto L5;
    L8:
        Map<String, String> r2 = a(a(r12, r11), r11);
        if (r2.isEmpty() == true) goto L13;
        Logger.i(e, "get url is from remote server");
        com.huawei.hms.framework.network.grs.f.b.a(r12, this.a);
        return r2;
    L13:
        if (r1.isEmpty() == false) goto L15;
        Logger.i(e, "access local config for return a domain.");
        r1 = com.huawei.hms.framework.network.grs.f.b.a(r12.getPackageName(), this.a).a(r12, this.b, this.a, r11, true);
    L16:
        String r13 = e;
        Object[] r14 = new Object[1];
        if (r1 == null) goto L19;
        String r3 = new JSONObject(r1).toString();
    L20:
        r14[0] = StringUtils.anonymizeMessage(r3);
        Logger.i(r13, "synGetGrsUrls: %s", r14);
        return r1;
    L19:
        r3 = "";
        goto L20
    L15:
        Logger.i(e, "get expired cache localUrls");
        goto L16
    L5:
        if (r1.isEmpty() == true) goto L8;
        Logger.i(e, "get unexpired cache localUrls: %s", new Object[]{StringUtils.anonymizeMessage(new JSONObject(r1).toString())});
        com.huawei.hms.framework.network.grs.f.b.a(r12, this.a);
        return r1;
    }

    public void a(String r11, IQueryUrlsCallBack r12, Context r13) {
        com.huawei.hms.framework.network.grs.e.b r0 = new com.huawei.hms.framework.network.grs.e.b();
        Map<String, String> r3 = a(r11, r0, r13);
        if (r0.a() == false) goto L9;
        String r14 = e;
        Logger.i(r14, "get unexpired cache localUrls");
        if (r3.isEmpty() == false) goto L7;
        r12.onCallBackFail(-5);
        return;
    L7:
        com.huawei.hms.framework.network.grs.f.b.a(r13, this.a);
        Logger.i(r14, "ayncGetGrsUrls: %s", new Object[]{StringUtils.anonymizeMessage(new JSONObject(r3).toString())});
        r12.onCallBackSuccess(r3);
        return;
    L9:
        this.c.a(new com.huawei.hms.framework.network.grs.g.k.c(this.a, r13), new C0534a(r11, r3, r12, r13, this.a, this.b), r11, this.d);
    }

    public void a(String r12, String r13, IQueryUrlCallBack r14, Context r15) {
        com.huawei.hms.framework.network.grs.e.b r0 = new com.huawei.hms.framework.network.grs.e.b();
        String r6 = a(r12, r0, r15).get(r13);
        if (r0.a() == false) goto L9;
        String r16 = e;
        Logger.i(r16, "get unexpired cache localUrl");
        if (TextUtils.isEmpty(r6) == false) goto L7;
        r14.onCallBackFail(-5);
        return;
    L7:
        com.huawei.hms.framework.network.grs.f.b.a(r15, this.a);
        Logger.i(r16, "ayncGetGrsUrl: %s", new Object[]{StringUtils.anonymizeMessage(r6)});
        r14.onCallBackSuccess(r6);
        return;
    L9:
        this.c.a(new com.huawei.hms.framework.network.grs.g.k.c(this.a, r15), new b(r12, r13, r14, r6, r15, this.a, this.b), r12, this.d);
    }
}
