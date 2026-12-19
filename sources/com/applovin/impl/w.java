package com.applovin.impl;

import android.text.TextUtils;
import android.util.Base64;
import com.applovin.impl.sdk.utils.StringUtils;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class w {
    private final com.applovin.impl.sdk.k a;
    private final String b;

    public static final enum a extends Enum {
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        private static final /* synthetic */ a[] f = null;
        private final String a;

        static {
            b = new a("UNSPECIFIED", 0, "UNSPECIFIED");
            c = new a("REGULAR", 1, "REGULAR");
            d = new a("AD_RESPONSE_JSON", 2, "AD_RESPONSE_JSON");
            f = a();
        }

        private a(String r1, int r2, String r3) {
            super(r1, r2);
            this.a = r3;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{b, c, d};
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) f.clone();
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.a;
        }
    }

    public w(String r2, com.applovin.impl.sdk.k r3) {
        if (TextUtils.isEmpty(r2) == true) goto L10;
        if (r3 == null) goto L8;
        this.b = r2;
        this.a = r3;
        return;
    L8:
        throw new IllegalArgumentException("No sdk specified");
    L10:
        throw new IllegalArgumentException("Identifier is empty");
    }

    private String a(oj r3) {
        Iterator r4 = this.a.c(r3).iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        String r0 = (String) r4.next();
        if (this.b.startsWith(r0) == false) goto L4;
        return r0;
    L8:
        return null;
    }

    public JSONObject a() {
        if (c() != a.d) goto L25;
    L15:
        e = move-exception;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L19;
        this.a.L().a("AdToken", "Unable to process ad response from token '" + this.b + "'", e);
    L19:
        this.a.B().a("AdToken", "decodeFullAdResponse", e);
        return null;
    L23:
        JSONObject r1 = new JSONObject(new String(Base64.decode(this.b.substring(d().length()), 0), "UTF-8"));     // Catch: JSONException -> L9 UnsupportedEncodingException -> L15
        this.a.L();     // Catch: JSONException -> L9 UnsupportedEncodingException -> L15
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.a.L().a("AdToken", "Decoded token into ad response: " + r1);     // Catch: JSONException -> L9 UnsupportedEncodingException -> L15
    L8:
        return r1;
    L9:
        e = move-exception;
        this.a.L();     // Catch: UnsupportedEncodingException -> L15
        if (com.applovin.impl.sdk.t.a() == false) goto L13;
        this.a.L().a("AdToken", "Unable to decode token '" + this.b + "' into JSON", e);     // Catch: UnsupportedEncodingException -> L15
    L13:
        this.a.B().a("AdToken", "decodeFullAdResponseStr", e);     // Catch: UnsupportedEncodingException -> L15
        return null;
    L25:
        return null;
    }

    public String b() {
        return this.b;
    }

    public a c() {
        if (a(oj.O0) == null) goto L7;
        return a.c;
    L7:
        if (a(oj.P0) == null) goto L11;
        return a.d;
    L11:
        return a.b;
    }

    public String d() {
        String r0 = a(oj.O0);
        if (TextUtils.isEmpty(r0) == true) goto L5;
        return r0;
    L5:
        String r1 = a(oj.P0);
        if (TextUtils.isEmpty(r1) == true) goto L8;
        return r1;
    L8:
        return null;
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof w) == true) goto L8;
        return false;
    L8:
        String r1 = this.b;
        String r5 = ((w) r4).b;
        if (r1 != null) goto L15;
        if (r5 == null) goto L16;
        return false;
    L16:
        return true;
    L15:
        return r1.equals(r5);
    }

    public int hashCode() {
        String r0 = this.b;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.hashCode();
    }

    public String toString() {
        return "AdToken{id=" + StringUtils.prefixToIndex(32, this.b) + ", type=" + c() + '}';
    }
}
