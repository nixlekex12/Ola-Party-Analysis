package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h4 {
    protected final com.applovin.impl.sdk.k a;
    protected final JSONObject b;

    public static final enum a extends Enum {
        public static final a a = null;
        public static final a b = null;
        private static final /* synthetic */ a[] c = null;

        static {
            a = new a("NONE", 0);
            b = new a("IS_AL_GDPR", 1);
            c = a();
        }

        private a(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b};
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) c.clone();
        }
    }

    public static final enum b extends Enum {
        public static final b a = null;
        public static final b b = null;
        public static final b c = null;
        public static final b d = null;
        public static final b f = null;
        public static final b g = null;
        public static final b h = null;
        public static final b i = null;
        private static final /* synthetic */ b[] j = null;

        static {
            a = new b("ALERT", 0);
            b = new b("EVENT", 1);
            c = new b("HAS_USER_CONSENT", 2);
            d = new b("REINIT", 3);
            f = new b("CMP_LOAD", 4);
            g = new b("CMP_SHOW", 5);
            h = new b("DECISION", 6);
            i = new b("TERMS_FLOW", 7);
            j = a();
        }

        private b(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b, c, d, f, g, h, i};
        }

        public static b valueOf(String r1) {
            return (b) Enum.valueOf(b.class, r1);
        }

        public static b[] values() {
            return (b[]) j.clone();
        }
    }

    public h4(JSONObject r1, com.applovin.impl.sdk.k r2) {
        this.a = r2;
        this.b = r1;
    }

    private static a a(String r1) {
        if ("is_al_gdpr".equalsIgnoreCase(r1) == false) goto L7;
        return a.b;
    L7:
        return a.a;
    }

    public static h4 a(JSONObject r2, com.applovin.impl.sdk.k r3) {
        b r0 = c(JsonUtils.getString(r2, "type", null));
        if (r0 != b.a) goto L7;
        return new i4(r2, r3);
    L7:
        if (r0 != b.b) goto L11;
        return new k4(r2, r3);
    L11:
        return new h4(r2, r3);
    }

    private static b c(String r3) {
        if ("alert".equalsIgnoreCase(r3) == false) goto L7;
        return b.a;
    L7:
        if ("event".equalsIgnoreCase(r3) == false) goto L11;
        return b.b;
    L11:
        if ("cmp_load".equalsIgnoreCase(r3) == false) goto L15;
        return b.f;
    L15:
        if ("cmp_show".equalsIgnoreCase(r3) == false) goto L19;
        return b.g;
    L19:
        if ("decision".equalsIgnoreCase(r3) == false) goto L23;
        return b.h;
    L23:
        if ("terms_flow".equalsIgnoreCase(r3) == false) goto L27;
        return b.i;
    L27:
        if ("huc".equalsIgnoreCase(r3) == false) goto L31;
        return b.c;
    L31:
        if ("reinit".equalsIgnoreCase(r3) == false) goto L35;
        return b.d;
    L35:
        throw new IllegalArgumentException("Invalid type provided: " + r3);
    }

    public a a() {
        return a(JsonUtils.getString(this.b, "decision_type", null));
    }

    public String a(Boolean r4) {
        String r0 = JsonUtils.getString(this.b, "destination_state_id", null);
        if (StringUtils.isValidString(r0) == false) goto L5;
        return r0;
    L5:
        if (r4 == null) goto L13;
        if (r4.booleanValue() == false) goto L9;
        JSONObject r5 = this.b;
        String r1 = "destination_state_id_true";
    L11:
        return JsonUtils.getString(r5, r1, null);
    L9:
        r5 = this.b;
        r1 = "destination_state_id_false";
        goto L11
    L13:
        throw new IllegalStateException("Decision needed for state: " + r0);
    }

    public String b() {
        return JsonUtils.getString(this.b, "id", null);
    }

    protected String b(String r7) {
        JSONObject r8 = JsonUtils.getJSONObject(this.b, r7, null);
        JSONArray r0 = JsonUtils.getJSONArray(r8, "replacements", new JSONArray());
        ArrayList r2 = new ArrayList();
        int r3 = 0;
    L4:
        if (r3 >= r0.length()) goto L17;
        String r4 = JsonUtils.getObjectAtIndex(r0, r3, "").toString();
        if ("<APP_NAME>".equalsIgnoreCase(r4) == false) goto L15;
        if (this.a.y() == null) goto L10;
        r4 = this.a.z().g().e();
    L12:
        if (StringUtils.isValidString(r4) == true) goto L15;
        r4 = com.applovin.impl.sdk.k.a("THIS_APP");
        goto L15
    L10:
        r4 = (String) this.a.x().F().get("app_name");
    L15:
        r2.add(r4);
        r3 = r3 + 1;
        goto L4
    L17:
        return com.applovin.impl.sdk.k.a(JsonUtils.getString(r8, "key", null), r2);
    }

    public b c() {
        return c(JsonUtils.getString(this.b, "type", null));
    }

    public boolean d() {
        return JsonUtils.getBoolean(this.b, "is_initial_state", Boolean.FALSE).booleanValue();
    }

    public String toString() {
        return "ConsentFlowState{id=" + b() + "type=" + c() + "isInitialState=" + d() + "}";
    }
}
