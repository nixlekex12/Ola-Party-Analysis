package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class j4 {
    private final com.applovin.impl.sdk.k a;
    private final JSONObject b;

    public static final enum a extends Enum {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        private static final /* synthetic */ a[] d = null;

        static {
            a = new a("NEUTRAL", 0);
            b = new a("POSITIVE", 1);
            c = new a("NEGATIVE", 2);
            d = a();
        }

        private a(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c};
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) d.clone();
        }
    }

    private j4(JSONObject r1, com.applovin.impl.sdk.k r2) {
        this.a = r2;
        this.b = r1;
    }

    public static j4 a(JSONObject r3, com.applovin.impl.sdk.k r4) {
        String r0 = JsonUtils.getString(JsonUtils.getJSONObject(r3, "title", null), "key", null);
        if ("TOS".equalsIgnoreCase(r0) == false) goto L8;
        if (r4.t().i() != null) goto L8;
        return null;
    L8:
        if ("PP".equalsIgnoreCase(r0) == false) goto L13;
        if (r4.t().h() != null) goto L13;
        return null;
    L13:
        return new j4(r3, r4);
    }

    public String a() {
        return JsonUtils.getString(this.b, "destination_state_id", null);
    }

    public String b() {
        return JsonUtils.getString(this.b, "event", null);
    }

    public a c() {
        String r0 = JsonUtils.getString(this.b, "style", null);
        if ("default".equalsIgnoreCase(r0) == false) goto L7;
        return a.b;
    L7:
        if ("destructive".equalsIgnoreCase(r0) == true) goto L14;
        if ("cancel".equalsIgnoreCase(r0) == true) goto L14;
        return a.a;
    L14:
        return a.c;
    }

    public String d() {
        JSONObject r0 = JsonUtils.getJSONObject(this.b, "title", null);
        JSONArray r1 = JsonUtils.getJSONArray(r0, "replacements", null);
        return com.applovin.impl.sdk.k.a(JsonUtils.getString(r0, "key", ""), JsonUtils.optList(r1, null));
    }

    public String toString() {
        return "ConsentFlowStateAlertAction{title=" + d() + "destinationStateId=" + a() + "event=" + b() + "}";
    }
}
