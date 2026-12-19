package com.applovin.impl.sdk.network;

import com.applovin.impl.qi;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private String a;
    private String b;
    private String c;
    private String d;
    private Map e;
    private Map f;
    private Map g;
    private qi.a h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private String m;
    private int n;

    static /* synthetic */ class a {
    }

    public static class b {
        private String a;
        private String b;
        private String c;
        private String d;
        private Map e;
        private Map f;
        private Map g;
        private qi.a h;
        private boolean i;
        private boolean j;
        private boolean k;
        private boolean l;

        public b() {
        }

        static /* synthetic */ String a(b r0) {
            return r0.b;
        }

        static /* synthetic */ String b(b r0) {
            return r0.c;
        }

        static /* synthetic */ boolean c(b r0) {
            return r0.l;
        }

        static /* synthetic */ String d(b r0) {
            return r0.a;
        }

        static /* synthetic */ String e(b r0) {
            return r0.d;
        }

        static /* synthetic */ Map f(b r0) {
            return r0.e;
        }

        static /* synthetic */ Map g(b r0) {
            return r0.f;
        }

        static /* synthetic */ Map h(b r0) {
            return r0.g;
        }

        static /* synthetic */ qi.a i(b r0) {
            return r0.h;
        }

        static /* synthetic */ boolean j(b r0) {
            return r0.i;
        }

        static /* synthetic */ boolean k(b r0) {
            return r0.j;
        }

        static /* synthetic */ boolean l(b r0) {
            return r0.k;
        }

        public b a(qi.a r1) {
            this.h = r1;
            return this;
        }

        public b a(String r1) {
            this.d = r1;
            return this;
        }

        public b a(Map r1) {
            this.f = r1;
            return this;
        }

        public b a(boolean r1) {
            this.i = r1;
            return this;
        }

        public d a() {
            return new d(this, null);
        }

        public b b(String r1) {
            this.a = r1;
            return this;
        }

        public b b(Map r1) {
            this.e = r1;
            return this;
        }

        public b b(boolean r1) {
            this.l = r1;
            return this;
        }

        public b c(String r1) {
            this.b = r1;
            return this;
        }

        public b c(Map r1) {
            this.g = r1;
            return this;
        }

        public b c(boolean r1) {
            this.j = r1;
            return this;
        }

        public b d(String r1) {
            this.c = r1;
            return this;
        }

        public b d(boolean r1) {
            this.k = r1;
            return this;
        }
    }

    private d(b r2) {
        this.a = UUID.randomUUID().toString();
        this.b = b.a(r2);
        this.c = b.b(r2);
        this.d = b.e(r2);
        this.e = b.f(r2);
        this.f = b.g(r2);
        this.g = b.h(r2);
        this.h = b.i(r2);
        this.i = b.j(r2);
        this.j = b.k(r2);
        this.k = b.l(r2);
        this.l = b.c(r2);
        this.m = b.d(r2);
        this.n = 0;
    }

    /* synthetic */ d(b r1, a r2) {
        this(r1);
    }

    d(JSONObject r10, k r11) {
        String r12 = JsonUtils.getString(r10, "uniqueId", UUID.randomUUID().toString());
        String r0 = JsonUtils.getString(r10, "communicatorRequestId", "");
        String r2 = JsonUtils.getString(r10, "httpMethod", "");
        String r3 = r10.getString("targetUrl");
        String r1 = JsonUtils.getString(r10, "backupUrl", "");
        int r4 = r10.getInt("attemptNumber");
        if (JsonUtils.valueExists(r10, "parameters") == false) goto L5;
        Map r5 = Collections.synchronizedMap(JsonUtils.toStringMap(r10.getJSONObject("parameters")));
    L7:
        if (JsonUtils.valueExists(r10, "httpHeaders") == false) goto L9;
        Map r6 = Collections.synchronizedMap(JsonUtils.toStringMap(r10.getJSONObject("httpHeaders")));
    L11:
        if (JsonUtils.valueExists(r10, "requestBody") == false) goto L13;
        Map r7 = Collections.synchronizedMap(JsonUtils.toStringObjectMap(r10.getJSONObject("requestBody")));
    L14:
        this.a = r12;
        this.b = r2;
        this.m = r0;
        this.c = r3;
        this.d = r1;
        this.e = r5;
        this.f = r6;
        this.g = r7;
        this.h = qi.a.a(r10.optInt("encodingType", qi.a.c.b()));
        this.i = r10.optBoolean("isEncodingEnabled", false);
        this.j = r10.optBoolean("gzipBodyEncoding", false);
        this.k = r10.optBoolean("isAllowedPreInitEvent", false);
        this.l = r10.optBoolean("shouldFireInWebView", false);
        this.n = r4;
        return;
    L13:
        r7 = new HashMap();
        goto L14
    L9:
        r6 = new HashMap();
        goto L11
    L5:
        r5 = new HashMap();
        goto L7
    }

    public static b b() {
        return new b();
    }

    void a() {
        Map r0 = CollectionUtils.map(this.e);
        r0.put("postback_ts", String.valueOf(System.currentTimeMillis()));
        this.e = r0;
    }

    int c() {
        return this.n;
    }

    String d() {
        return this.d;
    }

    String e() {
        return this.m;
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (getClass() == r3.getClass()) goto L10;
        return false;
    L10:
        return this.a.equals(((d) r3).a);
    }

    qi.a f() {
        return this.h;
    }

    Map g() {
        return this.f;
    }

    String h() {
        return this.b;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    Map i() {
        return this.e;
    }

    Map j() {
        return this.g;
    }

    String k() {
        return this.c;
    }

    void l() {
        this.n++;
    }

    public boolean m() {
        return this.k;
    }

    boolean n() {
        return this.i;
    }

    boolean o() {
        return this.j;
    }

    boolean p() {
        return this.l;
    }

    JSONObject q() {
        JSONObject r0 = new JSONObject();
        r0.put("uniqueId", this.a);
        r0.put("communicatorRequestId", this.m);
        r0.put("httpMethod", this.b);
        r0.put("targetUrl", this.c);
        r0.put("backupUrl", this.d);
        r0.put("encodingType", this.h);
        r0.put("isEncodingEnabled", this.i);
        r0.put("gzipBodyEncoding", this.j);
        r0.put("isAllowedPreInitEvent", this.k);
        r0.put("attemptNumber", this.n);
        if (this.e == null) goto L6;
        r0.put("parameters", new JSONObject(this.e));
    L6:
        if (this.f == null) goto L9;
        r0.put("httpHeaders", new JSONObject(this.f));
    L9:
        if (this.g == null) goto L11;
        r0.put("requestBody", new JSONObject(this.g));
    L11:
        return r0;
    }

    public String toString() {
        return "PostbackRequest{uniqueId='" + this.a + "', communicatorRequestId='" + this.m + "', httpMethod='" + this.b + "', targetUrl='" + this.c + "', backupUrl='" + this.d + "', attemptNumber=" + this.n + ", isEncodingEnabled=" + this.i + ", isGzipBodyEncoding=" + this.j + ", isAllowedPreInitEvent=" + this.k + ", shouldFireInWebView=" + this.l + '}';
    }
}
