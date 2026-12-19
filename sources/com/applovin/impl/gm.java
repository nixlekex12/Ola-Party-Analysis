package com.applovin.impl;

import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.adapter.MaxAdapterError;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class gm extends xl {
    protected final h0 h;
    private final String i;

    class a extends en {
        final /* synthetic */ gm n;

        a(gm r1, com.applovin.impl.sdk.network.a r2, com.applovin.impl.sdk.k r3) {
            this.n = r1;
            super(r2, r3);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, int r2, String r3, Object r4) {
            a(r1, r2, r3, (JSONObject) r4);
        }

        public void a(String r2, int r3, String r4, JSONObject r5) {
            this.n.a(r3, r4);
            HashMap<String, String> r6 = CollectionUtils.hashMap("error_message", r4);
            this.a.B().a("fetchAd", r2, r3, r6);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, Object r2, int r3) {
            a(r1, (JSONObject) r2, r3);
        }

        public void a(String r3, JSONObject r4, int r5) {
            if (r5 != 200) goto L5;
            JsonUtils.putLong(r4, "ad_fetch_latency_millis", this.m.a());
            JsonUtils.putLong(r4, "ad_fetch_response_size", this.m.b());
            this.n.b(r4);
            return;
        L5:
            this.n.a(r5, MaxAdapterError.NO_FILL.getErrorMessage());
            this.a.B().a("fetchAd", r3, r5);
        }
    }

    public gm(h0 r1, String r2, com.applovin.impl.sdk.k r3) {
        super(r2, r3);
        this.h = r1;
        this.i = r3.b();
    }

    private void a(ba r9) {
        aa r0 = aa.g;
        long r1 = r9.b(r0);
        long r3 = System.currentTimeMillis();
        if ((r3 - r1) <= TimeUnit.MINUTES.toMillis(((Integer) this.a.a(oj.B3)).intValue())) goto L6;
        r9.b(r0, r3);
        r9.a(aa.h);
        r9.a(aa.i);
        return;
    }

    private Map g() {
        HashMap r0 = new HashMap(3);
        r0.put("AppLovin-Zone-Id", this.h.e());
        if (this.h.f() == null) goto L6;
        r0.put("AppLovin-Ad-Size", this.h.f().getLabel());
    L6:
        if (this.h.g() == null) goto L8;
        r0.put("AppLovin-Ad-Type", this.h.g().getLabel());
    L8:
        return r0;
    }

    protected abstract xl a(JSONObject r1);

    protected void a(int r4, String r5) {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.b(this.b, "Unable to fetch " + this.h + " ad: server returned " + r4);
    L6:
        if (r4 != (-800)) goto L9;
        this.a.F().c(aa.m);
        return;
    }

    protected void b(JSONObject r2) {
        c4.c(r2, this.a);
        c4.b(r2, this.a);
        c4.a(r2, this.a);
        h0.a(r2);
        this.a.l0().a(a(r2));
    }

    protected abstract String e();

    protected abstract String f();

    protected Map h() {
        HashMap r0 = new HashMap(4);
        r0.put("zone_id", this.h.e());
        if (this.h.f() == null) goto L6;
        r0.put("size", this.h.f().getLabel());
    L6:
        if (this.h.g() == null) goto L8;
        r0.put("require", this.h.g().getLabel());
    L8:
        return r0;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.a(this.b, "Fetching next ad of zone: " + this.h);
    L6:
        if (((Boolean) this.a.a(oj.b4)).booleanValue() == true) goto L8;
    L12:
        ba r0 = this.a.F();
        r0.c(aa.d);
        aa r1 = aa.g;
        if (r0.b(r1) != 0) goto L15;
        r0.b(r1, System.currentTimeMillis());
    L15:
        JSONObject r2 = null;
        JSONObject r3 = this.a.i().getAndResetCustomPostBody();     // Catch: Throwable -> L52
        String r5 = "POST";
        if (((Boolean) this.a.a(oj.q3)).booleanValue() == false) goto L32;
        qi.a r4 = qi.a.a(((Integer) this.a.a(oj.r5)).intValue());     // Catch: Throwable -> L52
        if (this.a.y() == null) goto L22;
        Map r6 = this.a.y().a(h(), false, true);     // Catch: Throwable -> L52
    L23:
        JSONObject r7 = new JSONObject(r6);     // Catch: Throwable -> L52
        Map r8 = new HashMap();     // Catch: Throwable -> L52
        if (((Boolean) this.a.a(oj.A5)).booleanValue() == true) goto L29;
        if (((Boolean) this.a.a(oj.w5)).booleanValue() == true) goto L29;
        r8.put("rid", UUID.randomUUID().toString());     // Catch: Throwable -> L52
    L29:
        if (((Boolean) this.a.a(oj.j5)).booleanValue() == true) goto L31;
        r8.put("sdk_key", this.a.d0());     // Catch: Throwable -> L52
    L31:
        JsonUtils.putAll(r7, r3);     // Catch: Throwable -> L52
        qi.a r9 = r4;
        r2 = r7;
    L42:
        if (zp.f(a()) == false) goto L45;
        r8.putAll(this.a.i().getAndResetCustomQueryParams());     // Catch: Throwable -> L52
    L45:
        if (StringUtils.isValidString(this.i) == false) goto L47;
        r8.put("sts", this.i);     // Catch: Throwable -> L52
    L47:
        a(r0);     // Catch: Throwable -> L52
        com.applovin.impl.sdk.network.a.C0141a r10 = com.applovin.impl.sdk.network.a.a(this.a).b(f()).a(e()).b(r8).c(r5).a(g()).a(new JSONObject()).a(((Integer) this.a.a(oj.f3)).intValue()).c(((Boolean) this.a.a(oj.g3)).booleanValue()).d(((Boolean) this.a.a(oj.h3)).booleanValue()).c(((Integer) this.a.a(oj.e3)).intValue()).a(r9).f(true);     // Catch: Throwable -> L52
        if (r2 == null) goto L50;
        r10.a(r2);     // Catch: Throwable -> L52
        r10.b(((Boolean) this.a.a(oj.K5)).booleanValue());     // Catch: Throwable -> L52
    L50:
        a r11 = new a(this, r10.a(), this.a);     // Catch: Throwable -> L52
        r11.c(oj.I0);     // Catch: Throwable -> L52
        r11.b(oj.J0);     // Catch: Throwable -> L52
        this.a.l0().a(r11);     // Catch: Throwable -> L52
        return;
    L22:
        r6 = this.a.x().a(h(), false, true);     // Catch: Throwable -> L52
        goto L23
    L32:
        r9 = qi.a.a(((Integer) this.a.a(oj.s5)).intValue());     // Catch: Throwable -> L52
        if (this.a.y() == null) goto L35;
        Map r12 = this.a.y().a(h(), false, false);     // Catch: Throwable -> L52
    L36:
        Map r13 = zp.a(r12);     // Catch: Throwable -> L52
        if (r3 == null) goto L39;
        r2 = r3;
    L40:
        r8 = r13;
        goto L42
    L39:
        r5 = "GET";
        goto L40
    L35:
        r12 = this.a.x().a(h(), false, false);     // Catch: Throwable -> L52
    L52:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L56;
        this.c.a(this.b, "Unable to fetch ad " + this.h, th);
    L56:
        a(0, th.getMessage());
        return;
    L8:
        if (zp.j() == false) goto L12;
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        this.c.a(this.b, "User is connected to a VPN");
        goto L12
    }
}
