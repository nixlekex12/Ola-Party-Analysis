package org.chromium.net;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
public abstract class g extends d {

    public static class a extends d.a {
        public a(Context r1) {
            super(r1);
        }

        public a(l r1) {
            super(r1);
        }

        public a l(String r1, int r2, int r3) {
            super.a(r1, r2, r3);
            return this;
        }

        public g m() {
            return this.a.build();
        }

        public a n(boolean r1) {
            super.d(r1);
            return this;
        }

        public a o(int r1, long r2) {
            super.e(r1, r2);
            return this;
        }

        public a p(boolean r2) {
            this.a.enableNetworkQualityEstimator(r2);
            return this;
        }

        public a q(boolean r1) {
            super.f(r1);
            return this;
        }

        public a r(int r2) {
            this.a.setConnectTimeout(r2);
            return this;
        }

        public a s(String r2) {
            this.a.setExperimentalOptions(r2);
            return this;
        }

        public a t(String r1) {
            super.j(r1);
            return this;
        }

        public a u(j r2) {
            this.a.setTrustVerifier(r2);
            return this;
        }

        public a v(boolean r2) {
            this.a.trustAllCert(r2);
            return this;
        }
    }

    public interface b {
        void onFinish();
    }

    public g() {
    }

    @Override // org.chromium.net.d
    public /* bridge */ /* synthetic */ d0.a e(String r1, d0.b r2, Executor r3) {
        return h(r1, r2, r3);
    }

    public void g(o r1) {
    }

    public abstract h.a h(String r1, d0.b r2, Executor r3);
}
