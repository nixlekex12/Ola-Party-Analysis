package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class sn {
    private final a a;
    private final Integer b;
    private final String c;
    private final String d;
    private Boolean e;

    public static final enum a extends Enum {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        private static final /* synthetic */ a[] d = null;

        static {
            a = new a("TCF_VENDOR", 0);
            b = new a("ATP_NETWORK", 1);
            c = new a("OTHER", 2);
            d = a();
        }

        private a(String r1, int r2) {
            super(r1, r2);
        }

        static /* synthetic */ a a(int r0) {
            return b(r0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c};
        }

        private static a b(int r1) {
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L8;
            return c;
        L8:
            return b;
        L10:
            return a;
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) d.clone();
        }
    }

    public sn(JSONObject r2, String r3) {
        this.d = r3;
        this.a = a.a(JsonUtils.getInt(r2, "type", a.c.ordinal()));
        this.b = JsonUtils.getInteger(r2, "id", null);
        this.c = JsonUtils.getString(r2, "name", null);
    }

    public Boolean a() {
        return this.e;
    }

    public void a(Boolean r1) {
        this.e = r1;
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.c;
    }

    public Integer d() {
        return this.b;
    }

    public String e() {
        Boolean r0 = this.e;
        if (r0 == null) goto L5;
        String r1 = String.valueOf(r0);
    L7:
        return "\n" + this.d + " - " + r1;
    L5:
        r1 = y3.b().a(com.applovin.impl.sdk.k.k());
        goto L7
    }

    public a f() {
        return this.a;
    }
}
