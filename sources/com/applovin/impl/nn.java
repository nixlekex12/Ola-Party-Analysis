package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Collections;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class nn extends jn {

    class a implements b4.e {
        final /* synthetic */ nn a;

        a(nn r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, int r2, String r3, Object r4) {
            a(r1, r2, r3, (JSONObject) r4);
        }

        public void a(String r3, int r4, String r5, JSONObject r6) {
            if (this.a.h() == false) goto L8;
            com.applovin.impl.sdk.t r7 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L13;
            nn r8 = this.a;
            r8.c.b(r8.b, "Reward validation failed with error code " + r4 + " but task was cancelled already");
            return;
        L13:
            return;
        L8:
            com.applovin.impl.sdk.t r9 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L11;
            nn r10 = this.a;
            r10.c.b(r10.b, "Reward validation failed with code " + r4 + " and error: " + r5);
        L11:
            this.a.a(r4);
        }

        @Override // com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, Object r2, int r3) {
            a(r1, (JSONObject) r2, r3);
        }

        public void a(String r4, JSONObject r5, int r6) {
            if (this.a.h() == false) goto L11;
            com.applovin.impl.sdk.t r7 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L7;
            nn r8 = this.a;
            r8.c.b(r8.b, "Reward validation succeeded with code " + r6 + " but task was cancelled already");
        L7:
            com.applovin.impl.sdk.t r9 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L16;
            nn r10 = this.a;
            r10.c.b(r10.b, "Response: " + r5);
            return;
        L16:
            return;
        L11:
            com.applovin.impl.sdk.t r11 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L14;
            nn r12 = this.a;
            r12.c.a(r12.b, "Reward validation succeeded with code " + r6 + " and response: " + r5);
        L14:
            nn.a(this.a, r5);
        }
    }

    protected nn(String r1, com.applovin.impl.sdk.k r2) {
        super(r1, r2);
    }

    static /* synthetic */ void a(nn r0, JSONObject r1) {
        r0.c(r1);
    }

    private ch b(JSONObject r4) {
        JSONObject r0 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(r4, "results", new JSONArray()), 0, new JSONObject());
        c4.c(r0, this.a);
        c4.b(r4, this.a);
        c4.a(r4, this.a);
        Map<String, String> r5 = JsonUtils.toStringMap((JSONObject) r0.get("params"));     // Catch: Throwable -> L5
    L13:
        String r1 = r0.getString("result");     // Catch: Throwable -> L8
    L10:
        return ch.a(r1, r5);
    L8:
        r1 = "network_timeout";
    L5:
        r5 = Collections.emptyMap();
        goto L13
    }

    private void c(JSONObject r5) {
        ch r6 = b(r5);
        a(r6);
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.a(this.b, "Pending reward handled: " + r6);
        return;
    }

    protected abstract void a(ch r1);

    @Override // com.applovin.impl.jn
    protected int g() {
        return ((Integer) this.a.a(oj.r1)).intValue();
    }

    protected abstract boolean h();

    @Override // java.lang.Runnable
    public void run() {
        a(e(), new a(this));
    }
}
