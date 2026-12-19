package com.applovin.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.preference.PreferenceManager;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class vi {
    private static JSONObject d;
    protected final com.applovin.impl.sdk.k a;
    protected final String b;
    protected final SharedPreferences c;

    public static class a {
        private final JSONObject a;
        private final JSONObject b;
        private final JSONObject c;
        private final JSONObject d;
        private final JSONObject e;
        private final JSONObject f;
        private final JSONObject g;

        /* JADX INFO: renamed from: com.applovin.impl.vi$a$a, reason: collision with other inner class name */
        public static class C0144a {
            private JSONObject a;
            private JSONObject b;
            private JSONObject c;
            private JSONObject d;
            private JSONObject e;
            private JSONObject f;
            private JSONObject g;

            C0144a() {
            }

            public C0144a a(JSONObject r1) {
                this.a = r1;
                return this;
            }

            public a a() {
                return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
            }

            public C0144a b(JSONObject r1) {
                this.b = r1;
                return this;
            }

            public C0144a c(JSONObject r1) {
                this.g = r1;
                return this;
            }

            public C0144a d(JSONObject r1) {
                this.e = r1;
                return this;
            }

            public String toString() {
                return "S2SApiService.Extensions.Builder(bidRequestExtObject=" + this.a + ", impExtObject=" + this.b + ", appExtObject=" + this.c + ", deviceExtObject=" + this.d + ", userExtObject=" + this.e + ", sourceExtObject=" + this.f + ", regsExtObject=" + this.g + ")";
            }
        }

        a(JSONObject r1, JSONObject r2, JSONObject r3, JSONObject r4, JSONObject r5, JSONObject r6, JSONObject r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = r7;
        }

        public static C0144a a() {
            return new C0144a();
        }

        static /* synthetic */ JSONObject a(a r0) {
            return r0.b;
        }

        static /* synthetic */ JSONObject b(a r0) {
            return r0.c;
        }

        static /* synthetic */ JSONObject c(a r0) {
            return r0.d;
        }

        static /* synthetic */ JSONObject d(a r0) {
            return r0.e;
        }

        static /* synthetic */ JSONObject e(a r0) {
            return r0.f;
        }

        static /* synthetic */ JSONObject f(a r0) {
            return r0.g;
        }

        static /* synthetic */ JSONObject g(a r0) {
            return r0.a;
        }
    }

    protected vi(String r1, com.applovin.impl.sdk.k r2) {
        this.b = r1;
        this.a = r2;
        this.c = PreferenceManager.getDefaultSharedPreferences(com.applovin.impl.sdk.k.k());
    }

    private JSONArray a(Bundle r6, MaxAdFormat r7, JSONObject r8) {
        JSONArray r0 = new JSONArray();
        JSONObject r1 = new JSONObject();
        JsonUtils.putDouble(r1, "bidfloor", r6.getDouble("bidfloor", 0.0d));
        if (r7.isAdViewAd() == false) goto L5;
        JSONObject r2 = new JSONObject();
        JsonUtils.putInt(r2, "w", r6.getInt("width", r7.getSize().getWidth()));
        JsonUtils.putInt(r2, "h", r6.getInt("height", r7.getSize().getHeight()));
        JSONArray r9 = new JSONArray();
        r9.put(3);
        r9.put(5);
        r9.put(6);
        JsonUtils.putJsonArray(r2, "api", r9);
        JsonUtils.putJSONObject(r1, "banner", r2);
    L5:
        JsonUtils.putJSONObjectIfValid(r1, "ext", r8);
        r0.put(r1);
        return r0;
    }

    private static JSONObject a(Context r4) {
        JSONObject r0 = d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        PackageManager r1 = r4.getPackageManager();
        ApplicationInfo r2 = r4.getApplicationInfo();
        PackageInfo r3 = null;
        r3 = r1.getPackageInfo(r4.getPackageName(), 0);     // Catch: Throwable -> L8
    L9:
        JSONObject r5 = new JSONObject();
        JsonUtils.putString(r5, "name", r1.getApplicationLabel(r2).toString());
        JsonUtils.putString(r5, "bundle", r2.packageName);
        if (r3 == null) goto L12;
        String r6 = r3.versionName;
    L13:
        JsonUtils.putString(r5, "ver", r6);
        d = r5;
        return r5;
    L12:
        r6 = "";
        goto L13
    }

    private JSONObject a(Bundle r4, JSONObject r5, Context r6) {
        JSONObject r7 = a(r6);
        JsonUtils.putString(r7, "domain", r4.getString("domain", ""));
        JsonUtils.putString(r7, "storeurl", r4.getString("storeurl", ""));
        JsonUtils.putJSONObjectIfValid(r7, "ext", r5);
        return r7;
    }

    private JSONObject a(Map r4) {
        JSONObject r0 = new JSONObject();
        JsonUtils.putInt(r0, "w", ((Integer) r4.get("dx")).intValue());
        JsonUtils.putInt(r0, "h", ((Integer) r4.get("dy")).intValue());
        return r0;
    }

    private JSONObject a(JSONObject r3) {
        JSONObject r0 = new JSONObject();
        JsonUtils.putJSONObjectIfValid(r0, "ext", r3);
        return r0;
    }

    private JSONObject a(JSONObject r3, Context r4) {
        JSONObject r0 = new JSONObject();
        Boolean r5 = y3.c().b(r4);
        if (r5 == null) goto L5;
        JsonUtils.putBoolean(r0, "coppa", r5.booleanValue());
    L5:
        JsonUtils.putJSONObjectIfValid(r0, "ext", r3);
        return r0;
    }

    private JSONObject a(JSONObject r4, Map r5, com.applovin.impl.sdk.k r6) {
        JSONObject r0 = new JSONObject();
        JsonUtils.putString(r0, "ua", String.valueOf(r5.get("ua")));
        JsonUtils.putBoolean(r0, "dnt", ((Boolean) r5.get("dnt")).booleanValue());
        JsonUtils.putBoolean(r0, "lmt", ((Boolean) r5.get("dnt")).booleanValue());
        JsonUtils.putString(r0, "ifa", String.valueOf(r5.get("idfa")));
        JsonUtils.putString(r0, "make", String.valueOf(r5.get("brand_name")));
        JsonUtils.putString(r0, "model", String.valueOf(r5.get("model")));
        JsonUtils.putString(r0, "os", "android");
        JsonUtils.putString(r0, "osv", String.valueOf(r5.get("os")));
        JsonUtils.putInt(r0, "devicetype", 1);
        JsonUtils.putInt(r0, "connectiontype", c4.h(r6));
        JsonUtils.putInt(r0, "w", ((Integer) r5.get("dx")).intValue());
        JsonUtils.putInt(r0, "h", ((Integer) r5.get("dy")).intValue());
        JsonUtils.putJSONObjectIfValid(r0, "ext", r4);
        return r0;
    }

    private JSONObject b(JSONObject r3) {
        JSONObject r0 = new JSONObject();
        JsonUtils.putJSONObjectIfValid(r0, "ext", r3);
        return r0;
    }

    public com.applovin.impl.sdk.network.a a(String r7, String r8, MaxAdapterResponseParameters r9, MaxAdFormat r10, a r11, Map r12, boolean r13, com.applovin.impl.sdk.k r14) {
        r14.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        r14.L().a(this.b, "Creating OpenRTB request with " + r8);
    L5:
        Bundle r0 = r9.getCustomParameters();
        Context r1 = com.applovin.impl.sdk.k.k();
        if (r14.y() == null) goto L8;
        Map r2 = r14.y().d();
    L9:
        JSONObject r4 = new JSONObject();
        JsonUtils.putString(r4, "id", r8);
        JsonUtils.putBoolean(r4, "test", r9.isTesting());
        JsonUtils.putJsonArrayIfValid(r4, "imp", a(r0, r10, a.a(r11)));
        JsonUtils.putJSONObjectIfValid(r4, "app", a(r0, a.b(r11), r1));
        JsonUtils.putJSONObjectIfValid(r4, "device", a(a.c(r11), r2, r14));
        JsonUtils.putJSONObjectIfValid(r4, "user", b(a.d(r11)));
        JsonUtils.putJSONObjectIfValid(r4, "source", a(a.e(r11)));
        JsonUtils.putJSONObjectIfValid(r4, "regs", a(a.f(r11), r1));
        JsonUtils.putJSONObjectIfValid(r4, "format", a(r2));
        JsonUtils.putJSONObjectIfValid(r4, "ext", a.g(r11));
        return com.applovin.impl.sdk.network.a.a(r14).b(r7).c("POST").a(r12).a(r4).a(new JSONObject()).a(false).b(r13).a();
    L8:
        r2 = r14.x().a(false);
        goto L9
    }

    protected JSONObject a() {
        JSONObject r0 = new JSONObject();
        if (this.a.y() == null) goto L5;
        Map r1 = this.a.y().b();
    L6:
        JsonUtils.putObject(r0, "gdpr", r1.get("IABTCF_gdprApplies"));
        Boolean r2 = y3.a().b(com.applovin.impl.sdk.k.k());
        if (r2 != null) goto L9;
    L13:
        return r0;
    L9:
        if (r2.booleanValue() == false) goto L11;
        String r3 = "1YY-";
    L12:
        JsonUtils.putString(r0, "us_privacy", r3);
        goto L13
    L11:
        r3 = "1YN-";
        goto L12
    L5:
        r1 = this.a.x().A();
        goto L6
    }

    protected JSONObject b() {
        JSONObject r0 = new JSONObject();
        Boolean r1 = c();
        if (r1 != null) goto L5;
    L7:
        return r0;
    L5:
        if (r1.booleanValue() == false) goto L7;
        JsonUtils.putBoolean(r0, "did_consent", y3.b().b(com.applovin.impl.sdk.k.k()).booleanValue());
        JsonUtils.putString(r0, "consent", this.a.m0().k());
        goto L7
    }

    protected Boolean c() {
        SharedPreferences r0 = PreferenceManager.getDefaultSharedPreferences(com.applovin.impl.sdk.k.k());
        String r1 = qj.r.a();
        if (r0.contains(r1) == true) goto L6;
        return null;
    L6:
        boolean r4 = false;
        String r2 = (String) sj.a(r1, "", String.class, r0, false);
        if (StringUtils.isValidString(r2) == true) goto L9;
        Integer r3 = (Integer) sj.a(r1, Integer.MAX_VALUE, Integer.class, r0, false);
        if (r3 != null) goto L18;
    L24:
        Long r6 = (Long) sj.a(r1, Long.MAX_VALUE, Long.class, r0, false);
        if (r6 == null) goto L34;
        if (r6.longValue() == Long.MAX_VALUE) goto L34;
        if (r6.longValue() <= 0) goto L32;
        r4 = true;
    L32:
        return Boolean.valueOf(r4);
    L34:
        return (Boolean) sj.a(r1, Boolean.FALSE, Boolean.class, r0, false);
    L18:
        if (r3.intValue() == Integer.MAX_VALUE) goto L24;
        if (r3.intValue() <= 0) goto L23;
        r4 = true;
    L23:
        return Boolean.valueOf(r4);
    L9:
        if (r2.equals("1") == false) goto L11;
    L12:
        r4 = true;
    L14:
        return Boolean.valueOf(r4);
    L11:
        if (r2.equalsIgnoreCase("true") == false) goto L14;
        goto L12
    }
}
