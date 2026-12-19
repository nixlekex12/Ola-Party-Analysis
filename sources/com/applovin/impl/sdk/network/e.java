package com.applovin.impl.sdk.network;

import com.applovin.impl.oj;
import com.applovin.impl.qi;
import com.applovin.impl.sdk.k;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e extends com.applovin.impl.sdk.network.a {
    private String s;
    private boolean t;

    public static class a extends com.applovin.impl.sdk.network.a.C0141a {
        private String r;
        private boolean s;

        public a(k r2) {
            super(r2);
            this.h = ((Integer) r2.a(oj.U2)).intValue();
            this.i = ((Integer) r2.a(oj.T2)).intValue();
            this.j = ((Integer) r2.a(oj.a3)).intValue();
        }

        static /* synthetic */ String a(a r0) {
            return r0.r;
        }

        static /* synthetic */ boolean b(a r0) {
            return r0.s;
        }

        @Override // com.applovin.impl.sdk.network.a.C0141a
        public /* bridge */ /* synthetic */ com.applovin.impl.sdk.network.a.C0141a a(int r1) {
            return d(r1);
        }

        @Override // com.applovin.impl.sdk.network.a.C0141a
        public /* bridge */ /* synthetic */ com.applovin.impl.sdk.network.a.C0141a a(qi.a r1) {
            return b(r1);
        }

        @Override // com.applovin.impl.sdk.network.a.C0141a
        public /* bridge */ /* synthetic */ com.applovin.impl.sdk.network.a.C0141a a(Object r1) {
            return b(r1);
        }

        @Override // com.applovin.impl.sdk.network.a.C0141a
        public /* bridge */ /* synthetic */ com.applovin.impl.sdk.network.a.C0141a a(String r1) {
            return d(r1);
        }

        @Override // com.applovin.impl.sdk.network.a.C0141a
        public /* bridge */ /* synthetic */ com.applovin.impl.sdk.network.a.C0141a a(Map r1) {
            return c(r1);
        }

        @Override // com.applovin.impl.sdk.network.a.C0141a
        public /* bridge */ /* synthetic */ com.applovin.impl.sdk.network.a.C0141a a(JSONObject r1) {
            return b(r1);
        }

        @Override // com.applovin.impl.sdk.network.a.C0141a
        public /* bridge */ /* synthetic */ com.applovin.impl.sdk.network.a.C0141a a(boolean r1) {
            return g(r1);
        }

        @Override // com.applovin.impl.sdk.network.a.C0141a
        public /* bridge */ /* synthetic */ com.applovin.impl.sdk.network.a a() {
            return b();
        }

        @Override // com.applovin.impl.sdk.network.a.C0141a
        public /* bridge */ /* synthetic */ com.applovin.impl.sdk.network.a.C0141a b(int r1) {
            return e(r1);
        }

        @Override // com.applovin.impl.sdk.network.a.C0141a
        public /* bridge */ /* synthetic */ com.applovin.impl.sdk.network.a.C0141a b(String r1) {
            return f(r1);
        }

        @Override // com.applovin.impl.sdk.network.a.C0141a
        public /* bridge */ /* synthetic */ com.applovin.impl.sdk.network.a.C0141a b(Map r1) {
            return d(r1);
        }

        @Override // com.applovin.impl.sdk.network.a.C0141a
        public /* bridge */ /* synthetic */ com.applovin.impl.sdk.network.a.C0141a b(boolean r1) {
            return i(r1);
        }

        public a b(qi.a r1) {
            this.q = r1;
            return this;
        }

        public a b(Object r1) {
            this.g = r1;
            return this;
        }

        public a b(JSONObject r1) {
            this.f = r1;
            return this;
        }

        public e b() {
            return new e(this);
        }

        @Override // com.applovin.impl.sdk.network.a.C0141a
        public /* bridge */ /* synthetic */ com.applovin.impl.sdk.network.a.C0141a c(int r1) {
            return f(r1);
        }

        @Override // com.applovin.impl.sdk.network.a.C0141a
        public /* bridge */ /* synthetic */ com.applovin.impl.sdk.network.a.C0141a c(String r1) {
            return g(r1);
        }

        public a c(Map r1) {
            this.e = r1;
            return this;
        }

        public a d(int r1) {
            this.h = r1;
            return this;
        }

        public a d(String r1) {
            this.c = r1;
            return this;
        }

        public a d(Map r1) {
            this.d = r1;
            return this;
        }

        public a e(int r1) {
            this.j = r1;
            return this;
        }

        public a e(String r1) {
            this.r = r1;
            return this;
        }

        public a f(int r1) {
            this.i = r1;
            return this;
        }

        public a f(String r1) {
            this.b = r1;
            return this;
        }

        public a g(String r1) {
            this.a = r1;
            return this;
        }

        public a g(boolean r1) {
            this.n = r1;
            return this;
        }

        public a h(boolean r1) {
            this.s = r1;
            return this;
        }

        public a i(boolean r1) {
            this.p = r1;
            return this;
        }
    }

    protected e(a r2) {
        super(r2);
        this.s = a.a(r2);
        this.t = a.b(r2);
    }

    public static a b(k r1) {
        return new a(r1);
    }

    public String s() {
        return this.s;
    }

    public boolean t() {
        if (this.s == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean u() {
        return this.t;
    }
}
