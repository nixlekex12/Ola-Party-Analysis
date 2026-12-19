package com.applovin.impl;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class t3 extends xl {
    private final String h;
    private final com.applovin.impl.sdk.network.a i;

    class a extends en {
        final /* synthetic */ t3 n;

        a(t3 r1, com.applovin.impl.sdk.network.a r2, com.applovin.impl.sdk.k r3, boolean r4) {
            this.n = r1;
            super(r2, r3, r4);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, int r2, String r3, Object r4) {
            a(r1, r2, r3, (JSONObject) r4);
        }

        public void a(String r8, int r9, String r10, JSONObject r11) {
            this.a.o().a(t3.a(this.n), t3.b(this.n).f(), r9, r11, r10, false);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, Object r2, int r3) {
            a(r1, (JSONObject) r2, r3);
        }

        public void a(String r8, JSONObject r9, int r10) {
            this.a.o().a(t3.a(this.n), t3.b(this.n).f(), r10, r9, null, true);
        }
    }

    public t3(String r2, com.applovin.impl.sdk.network.a r3, com.applovin.impl.sdk.k r4) {
        super("CommunicatorRequestTask", r4, r2);
        this.h = r2;
        this.i = r3;
    }

    static /* synthetic */ String a(t3 r0) {
        return r0.h;
    }

    static /* synthetic */ com.applovin.impl.sdk.network.a b(t3 r0) {
        return r0.i;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.l0().a(new a(this, this.i, this.a, d()));
    }
}
