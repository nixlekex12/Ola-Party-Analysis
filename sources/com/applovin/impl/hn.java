package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class hn extends jn {

    class a implements b4.e {
        final /* synthetic */ hn a;

        a(hn r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, int r2, String r3, Object r4) {
            a(r1, r2, r3, (JSONObject) r4);
        }

        public void a(String r1, int r2, String r3, JSONObject r4) {
            this.a.a(r2);
        }

        @Override // com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, Object r2, int r3) {
            a(r1, (JSONObject) r2, r3);
        }

        public void a(String r1, JSONObject r2, int r3) {
            this.a.b(r2);
        }
    }

    protected hn(String r1, com.applovin.impl.sdk.k r2) {
        super(r1, r2);
    }

    private JSONObject a(ch r4) {
        JSONObject r0 = e();
        JsonUtils.putString(r0, "result", r4.b());
        Map r5 = r4.a();
        if (r5 == null) goto L5;
        JsonUtils.putJSONObject(r0, "params", new JSONObject(r5));
    L5:
        return r0;
    }

    protected abstract void b(JSONObject r1);

    @Override // com.applovin.impl.jn
    protected int g() {
        return ((Integer) this.a.a(oj.s1)).intValue();
    }

    protected abstract ch h();

    protected abstract void i();

    @Override // java.lang.Runnable
    public void run() {
        ch r0 = h();
        if (r0 == null) goto L9;
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.a(this.b, "Reporting pending reward: " + r0 + "...");
    L7:
        a(a(r0), new a(this));
        return;
    L9:
        if (com.applovin.impl.sdk.t.a() == false) goto L11;
        this.c.b(this.b, "Pending reward not found");
    L11:
        i();
    }
}
