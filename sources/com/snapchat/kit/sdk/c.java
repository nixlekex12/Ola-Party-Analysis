package com.snapchat.kit.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import com.snap.kit.sdk.model.SnapKitStorySnapView;
import com.snapchat.kit.sdk.core.controller.LoginStateController;
import com.snapchat.kit.sdk.core.metrics.MetricQueue;
import com.snapchat.kit.sdk.core.metrics.MetricsClient;
import com.snapchat.kit.sdk.core.metrics.business.KitEventBaseFactory;
import com.snapchat.kit.sdk.core.metrics.model.OpMetric;
import com.snapchat.kit.sdk.core.metrics.model.ServerEvent;
import com.snapchat.kit.sdk.core.networking.AuthTokenManager;
import com.snapchat.kit.sdk.core.networking.ClientFactory;
import com.snapchat.kit.sdk.core.security.Fingerprint;
import java.util.concurrent.ScheduledExecutorService;
import okhttp3.Cache;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements SnapKitComponent {
    private g A;
    private javax.inject.a<com.snapchat.kit.sdk.core.metrics.l> B;
    private javax.inject.a<Context> a;
    private javax.inject.a<com.google.gson.e> b;
    private javax.inject.a<SharedPreferences> c;
    private javax.inject.a<com.snapchat.kit.sdk.core.security.g> d;
    private javax.inject.a<Handler> e;
    private javax.inject.a<com.snapchat.kit.sdk.core.controller.a> f;
    private javax.inject.a<OkHttpClient> g;
    private javax.inject.a<com.snapchat.kit.sdk.core.metrics.business.h> h;
    private javax.inject.a<Cache> i;
    private javax.inject.a<String> j;
    private javax.inject.a<com.snapchat.kit.sdk.core.networking.e> k;
    private javax.inject.a<Fingerprint> l;
    private javax.inject.a<com.snapchat.kit.sdk.core.networking.c> m;
    private javax.inject.a<ClientFactory> n;
    private javax.inject.a<MetricsClient> o;
    private javax.inject.a<com.snapchat.kit.sdk.core.metrics.b.a> p;
    private javax.inject.a<com.snapchat.kit.sdk.core.metrics.business.a> q;
    private javax.inject.a<ScheduledExecutorService> r;
    private javax.inject.a s;
    private javax.inject.a<com.snapchat.kit.sdk.core.metrics.a<ServerEvent>> t;
    private javax.inject.a<com.snapchat.kit.sdk.core.metrics.business.c> u;
    private javax.inject.a<KitEventBaseFactory> v;
    private javax.inject.a<com.snapchat.kit.sdk.core.metrics.business.e> w;
    private javax.inject.a<com.snapchat.kit.sdk.core.metrics.a.a> x;
    private javax.inject.a<MetricQueue<OpMetric>> y;
    private javax.inject.a<d> z;

    /* JADX INFO: renamed from: com.snapchat.kit.sdk.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class a {
        private g a;

        private a() {
        }

        /* synthetic */ a(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ g a(a r0) {
            return r0.a;
        }

        public SnapKitComponent a() {
            if (this.a == null) goto L7;
            return new c(this, null);
        L7:
            throw new IllegalStateException(g.class.getCanonicalName() + " must be set");
        }

        public a a(g r1) {
            this.a = (g) dagger.internal.d.a(r1);
            return this;
        }
    }

    private c(a r1) {
        a(r1);
    }

    /* synthetic */ c(a r1, AnonymousClass1 r2) {
        this(r1);
    }

    private SnapCFSActivity a(SnapCFSActivity r2) {
        e.a(r2, this.z.get());
        e.a(r2, logoutController());
        return r2;
    }

    private SnapKitActivity a(SnapKitActivity r2) {
        f.a(r2, this.z.get());
        return r2;
    }

    public static a a() {
        return new a(null);
    }

    private void a(a r10) {
        this.a = dagger.internal.b.b(j.a(a.a(r10)));
        this.b = dagger.internal.b.b(k.a(a.a(r10)));
        this.c = dagger.internal.b.b(o.a(a.a(r10)));
        this.d = dagger.internal.b.b(n.a(a.a(r10), this.b, this.c));
        dagger.internal.c<Handler> r0 = p.a(a.a(r10));
        this.e = r0;
        this.f = dagger.internal.b.b(com.snapchat.kit.sdk.core.controller.b.a(r0));
        this.g = dagger.internal.b.b(m.a(a.a(r10)));
        this.h = com.snapchat.kit.sdk.core.metrics.k.a(this.c);
        this.i = dagger.internal.b.b(h.a(a.a(r10)));
        this.z = new dagger.internal.a();
        dagger.internal.c<String> r1 = i.a(a.a(r10));
        this.j = r1;
        this.k = dagger.internal.b.b(com.snapchat.kit.sdk.core.networking.f.a(this.z, this.f, r1));
        dagger.internal.c<Fingerprint> r2 = com.snapchat.kit.sdk.core.security.b.a(this.a);
        this.l = r2;
        dagger.internal.c<com.snapchat.kit.sdk.core.networking.c> r3 = com.snapchat.kit.sdk.core.networking.d.a(this.z, this.f, this.j, r2);
        this.m = r3;
        javax.inject.a<ClientFactory> r4 = dagger.internal.b.b(com.snapchat.kit.sdk.core.networking.a.a(this.i, this.b, this.k, r3));
        this.n = r4;
        this.o = dagger.internal.b.b(com.snapchat.kit.sdk.core.metrics.g.a(r4));
        dagger.internal.c<com.snapchat.kit.sdk.core.metrics.b.a> r5 = com.snapchat.kit.sdk.core.metrics.b.b.a(this.b);
        this.p = r5;
        this.q = dagger.internal.b.b(com.snapchat.kit.sdk.core.metrics.business.b.a(this.c, this.h, this.o, r5));
        javax.inject.a<ScheduledExecutorService> r6 = dagger.internal.b.b(com.snapchat.kit.sdk.core.metrics.j.b());
        this.r = r6;
        javax.inject.a r7 = dagger.internal.b.b(com.snapchat.kit.sdk.core.metrics.h.a(this.a, r6));
        this.s = r7;
        dagger.internal.c<com.snapchat.kit.sdk.core.metrics.a<ServerEvent>> r8 = com.snapchat.kit.sdk.core.metrics.e.a(this.q, this.r, r7);
        this.t = r8;
        this.u = dagger.internal.b.b(com.snapchat.kit.sdk.core.metrics.business.d.a(this.h, r8));
        dagger.internal.c<KitEventBaseFactory> r9 = com.snapchat.kit.sdk.core.metrics.business.g.a(this.j);
        this.v = r9;
        this.w = com.snapchat.kit.sdk.core.metrics.business.f.a(r9);
        javax.inject.a<com.snapchat.kit.sdk.core.metrics.a.a> r11 = dagger.internal.b.b(com.snapchat.kit.sdk.core.metrics.a.b.a(this.c, this.o, this.p));
        this.x = r11;
        this.y = dagger.internal.b.b(com.snapchat.kit.sdk.core.metrics.i.a(r11, this.r, this.s));
        dagger.internal.a r12 = (dagger.internal.a) this.z;
        javax.inject.a<d> r13 = dagger.internal.b.b(l.a(a.a(r10), this.d, this.f, this.g, this.b, this.u, this.w, this.y));
        this.z = r13;
        r12.a(r13);
        this.A = a.a(r10);
        this.B = dagger.internal.b.b(com.snapchat.kit.sdk.core.metrics.m.a(this.c, this.o, this.p, this.j));
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public MetricQueue<ServerEvent> analyticsEventQueue() {
        return this.u.get();
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public ClientFactory apiFactory() {
        return this.n.get();
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public AuthTokenManager authTokenManager() {
        return (AuthTokenManager) dagger.internal.d.b(this.A.a(this.z.get()), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public String clientId() {
        return (String) dagger.internal.d.b(this.A.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public Context context() {
        return this.a.get();
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public com.google.gson.e gson() {
        return this.b.get();
    }

    @Override // com.snapchat.kit.sdk.SnapKitComponent
    public void inject(SnapCFSActivity r1) {
        a(r1);
    }

    @Override // com.snapchat.kit.sdk.SnapKitComponent
    public void inject(SnapKitActivity r1) {
        a(r1);
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public KitEventBaseFactory kitEventBaseFactory() {
        return com.snapchat.kit.sdk.core.metrics.business.g.a(clientId());
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public LoginStateController logoutController() {
        return (LoginStateController) dagger.internal.d.b(this.A.a(this.f.get()), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public MetricQueue<OpMetric> operationalMetricsQueue() {
        return this.y.get();
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public String redirectUrl() {
        return (String) dagger.internal.d.b(this.A.c(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public SharedPreferences sharedPreferences() {
        return this.c.get();
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public MetricQueue<SnapKitStorySnapView> snapViewEventQueue() {
        return (MetricQueue) dagger.internal.d.b(com.snapchat.kit.sdk.core.metrics.f.a(this.B.get(), this.r.get(), this.s.get()), "Cannot return null from a non-@Nullable @Provides method");
    }
}
