package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class jn extends xl {

    class a extends en {
        final /* synthetic */ b4.e n;
        final /* synthetic */ jn o;

        a(jn r1, com.applovin.impl.sdk.network.a r2, com.applovin.impl.sdk.k r3, b4.e r4) {
            this.o = r1;
            this.n = r4;
            super(r2, r3);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, int r2, String r3, Object r4) {
            a(r1, r2, r3, (JSONObject) r4);
        }

        public void a(String r2, int r3, String r4, JSONObject r5) {
            this.n.a(r2, r3, r4, r5);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, Object r2, int r3) {
            a(r1, (JSONObject) r2, r3);
        }

        public void a(String r2, JSONObject r3, int r4) {
            this.n.a(r2, r3, r4);
        }
    }

    protected jn(String r1, com.applovin.impl.sdk.k r2) {
        super(r1, r2);
    }

    protected void a(int r2) {
        c4.a(r2, this.a);
    }

    protected abstract void a(JSONObject r1);

    void a(JSONObject r5, b4.e r6) {
        Map r0 = c4.c(this.a);
        if (((Boolean) this.a.a(oj.D5)).booleanValue() == false) goto L5;
    L6:
        JsonUtils.putAll(r5, r0);
        r0 = null;
    L7:
        a r1 = new a(this, com.applovin.impl.sdk.network.a.a(this.a).b(c4.b(f(), this.a)).a(c4.a(f(), this.a)).b(r0).a(r5).c("POST").b(((Boolean) this.a.a(oj.M5)).booleanValue()).a(new JSONObject()).a(g()).a(qi.a.a(((Integer) this.a.a(oj.v5)).intValue())).a(), this.a, r6);
        r1.c(oj.K0);
        r1.b(oj.L0);
        this.a.l0().a(r1);
        return;
    L5:
        if (((Boolean) this.a.a(oj.w5)).booleanValue() == false) goto L7;
        goto L6
    }

    protected JSONObject e() {
        JSONObject r0 = new JSONObject();
        String r1 = this.a.t0().c();
        if (((Boolean) this.a.a(oj.L3)).booleanValue() == false) goto L8;
        if (StringUtils.isValidString(r1) == false) goto L8;
        JsonUtils.putString(r0, "cuid", r1);
    L8:
        if (((Boolean) this.a.a(oj.N3)).booleanValue() == false) goto L11;
        JsonUtils.putString(r0, "compass_random_token", this.a.p());
    L11:
        if (((Boolean) this.a.a(oj.P3)).booleanValue() == false) goto L13;
        JsonUtils.putString(r0, "applovin_random_token", this.a.c0());
    L13:
        a(r0);
        return r0;
    }

    protected abstract String f();

    protected abstract int g();
}
