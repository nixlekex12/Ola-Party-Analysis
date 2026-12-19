package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ha extends com.yy.appbase.unifyconfig.config.a {
    private static b b;
    private b a;

    static /* synthetic */ class a {
    }

    private static class b {

        @SerializedName("defaultBucket")
        @Deprecated
        public String a;

        @SerializedName("defaultInfo")
        public c b;

        @SerializedName("routeList")
        public List<c> c;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }
    }

    public static class c {

        @SerializedName("country")
        private String a;

        @SerializedName("bucket")
        private String b;

        @SerializedName("backup")
        private String c;

        public c(String r2, String r3, String r4) {
            this.a = "";
            this.b = "";
            this.c = "";
            if (r2 != null) goto L5;
            r2 = "";
        L5:
            this.a = r2;
            if (r3 != null) goto L8;
            r3 = "";
        L8:
            this.b = r3;
            if (r4 != null) goto L11;
            r4 = "";
        L11:
            this.c = r4;
        }

        public String a() {
            String r0 = this.b;
            if (r0 != null) goto L6;
            return "";
        L6:
            return r0;
        }

        public String b() {
            String r0 = this.a;
            if (r0 != null) goto L6;
            return "";
        L6:
            return r0;
        }
    }

    static {
        b r0 = new b(null);
        b = r0;
        r0.a = "yjd";
        r0.b = new c("ID", "yjd", "yjd-proxy-turnover.olaparty.com");
        b r1 = b;
        r1.c = new ArrayList(6);
        b.c.add(new c("ID", "yjd", "yjd-proxy-turnover.olaparty.com"));
        b.c.add(new c("IN", "mm", "mm-proxy-turnover.olaparty.com"));
        b.c.add(new c("SG", "jlp", "jlb-proxy-turnover.olaparty.com"));
        b.c.add(new c("US", "gg", ""));
        b.c.add(new c("AE", "db", ""));
        b.c.add(new c("BR", "sbl", ""));
    }

    public ha() {
    }

    private String a(b r2, String r3) {
        if (com.yy.base.utils.r.f(r2.c) == true) goto L5;
        String r4 = b(r2.c, r3);
    L7:
        if (TextUtils.isEmpty(r4) == true) goto L9;
        return r4;
    L9:
        return r2.b.a();
    L5:
        r4 = "";
        goto L7
    }

    private String b(List<c> r1, String r2) {
        c r3 = c(r1, r2);
        if (r3 != null) goto L6;
        return "";
    L6:
        return r3.a();
    }

    private c c(List<c> r4, String r5) {
        if (com.yy.base.utils.r.f(r4) == false) goto L5;
        return null;
    L5:
        Iterator<c> r6 = r4.iterator();
    L7:
        if (r6.hasNext() == false) goto L11;
        c r0 = r6.next();
        if (com.yy.base.utils.p1.n(r5, r0.b()) == false) goto L7;
        return r0;
    L11:
        return null;
    }

    public String d(String r3) {
        b r0 = this.a;
        if (r0 == null) goto L5;
        String r1 = a(r0, r3);
    L7:
        if (TextUtils.isEmpty(r1) == false) goto L10;
        r1 = a(b, r3);
    L10:
        if (TextUtils.isEmpty(r1) == true) goto L12;
        return r1;
    L12:
        return b.b.a();
    L5:
        r1 = "";
        goto L7
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.REVENUE_DOMAIN_ROUTE;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r3) {
        com.yy.base.logger.m.l("RevenueDomainConfig", r3, new Object[0]);
        this.a = (b) com.yy.base.utils.json.a.j(r3, b.class);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public boolean parseDefault() {
        com.yy.base.logger.m.l("RevenueDomainConfig", "parseDefault", new Object[0]);
        this.a = b;
        return true;
    }
}
