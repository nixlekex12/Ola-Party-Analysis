package com.snapchat.kit.sdk.login;

import android.content.Context;
import android.content.SharedPreferences;
import com.snap.kit.sdk.model.SnapKitStorySnapView;
import com.snapchat.kit.sdk.SnapKitComponent;
import com.snapchat.kit.sdk.core.controller.LoginStateController;
import com.snapchat.kit.sdk.core.metrics.MetricQueue;
import com.snapchat.kit.sdk.core.metrics.business.KitEventBaseFactory;
import com.snapchat.kit.sdk.core.metrics.model.OpMetric;
import com.snapchat.kit.sdk.core.metrics.model.ServerEvent;
import com.snapchat.kit.sdk.core.networking.AuthTokenManager;
import com.snapchat.kit.sdk.core.networking.ClientFactory;
import com.snapchat.kit.sdk.login.networking.LoginClient;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements LoginComponent {
    private SnapKitComponent a;
    private javax.inject.a<AuthTokenManager> b;
    private javax.inject.a<LoginStateController> c;
    private javax.inject.a<MetricQueue<OpMetric>> d;
    private javax.inject.a<com.snapchat.kit.sdk.login.a.a> e;
    private javax.inject.a<com.snapchat.kit.sdk.login.b.a> f;
    private javax.inject.a<ClientFactory> g;
    private javax.inject.a<LoginClient> h;
    private javax.inject.a<com.snapchat.kit.sdk.login.networking.a> i;

    /* JADX INFO: renamed from: com.snapchat.kit.sdk.login.a$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: renamed from: com.snapchat.kit.sdk.login.a$a, reason: collision with other inner class name */
    public static final class C0613a {
        private com.snapchat.kit.sdk.login.b a;
        private SnapKitComponent b;

        private C0613a() {
        }

        /* synthetic */ C0613a(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ SnapKitComponent a(C0613a r0) {
            return r0.b;
        }

        static /* synthetic */ com.snapchat.kit.sdk.login.b b(C0613a r0) {
            return r0.a;
        }

        public LoginComponent a() {
            if (this.a != null) goto L6;
            this.a = new com.snapchat.kit.sdk.login.b();
        L6:
            if (this.b == null) goto L10;
            return new a(this, null);
        L10:
            throw new IllegalStateException(SnapKitComponent.class.getCanonicalName() + " must be set");
        }

        public C0613a a(SnapKitComponent r1) {
            this.b = (SnapKitComponent) dagger.internal.d.a(r1);
            return this;
        }
    }

    private static class b implements javax.inject.a<ClientFactory> {
        private final SnapKitComponent a;

        b(SnapKitComponent r1) {
            this.a = r1;
        }

        public ClientFactory a() {
            return (ClientFactory) dagger.internal.d.b(this.a.apiFactory(), "Cannot return null from a non-@Nullable component method");
        }

        @Override // javax.inject.a
        public /* synthetic */ ClientFactory get() {
            return a();
        }
    }

    private static class c implements javax.inject.a<AuthTokenManager> {
        private final SnapKitComponent a;

        c(SnapKitComponent r1) {
            this.a = r1;
        }

        public AuthTokenManager a() {
            return (AuthTokenManager) dagger.internal.d.b(this.a.authTokenManager(), "Cannot return null from a non-@Nullable component method");
        }

        @Override // javax.inject.a
        public /* synthetic */ AuthTokenManager get() {
            return a();
        }
    }

    private static class d implements javax.inject.a<LoginStateController> {
        private final SnapKitComponent a;

        d(SnapKitComponent r1) {
            this.a = r1;
        }

        public LoginStateController a() {
            return (LoginStateController) dagger.internal.d.b(this.a.logoutController(), "Cannot return null from a non-@Nullable component method");
        }

        @Override // javax.inject.a
        public /* synthetic */ LoginStateController get() {
            return a();
        }
    }

    private static class e implements javax.inject.a<MetricQueue<OpMetric>> {
        private final SnapKitComponent a;

        e(SnapKitComponent r1) {
            this.a = r1;
        }

        public MetricQueue<OpMetric> a() {
            return (MetricQueue) dagger.internal.d.b(this.a.operationalMetricsQueue(), "Cannot return null from a non-@Nullable component method");
        }

        @Override // javax.inject.a
        public /* synthetic */ MetricQueue<OpMetric> get() {
            return a();
        }
    }

    private a(C0613a r1) {
        a(r1);
    }

    /* synthetic */ a(C0613a r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static C0613a a() {
        return new C0613a(null);
    }

    private void a(C0613a r4) {
        this.a = C0613a.a(r4);
        this.b = new c(C0613a.a(r4));
        this.c = new d(C0613a.a(r4));
        e r0 = new e(C0613a.a(r4));
        this.d = r0;
        dagger.internal.c<com.snapchat.kit.sdk.login.a.a> r1 = com.snapchat.kit.sdk.login.a.b.a(r0);
        this.e = r1;
        this.f = dagger.internal.b.b(com.snapchat.kit.sdk.login.b.b.a(this.b, this.c, r1));
        this.g = new b(C0613a.a(r4));
        javax.inject.a<LoginClient> r5 = dagger.internal.b.b(com.snapchat.kit.sdk.login.c.a(C0613a.b(r4), this.g));
        this.h = r5;
        this.i = dagger.internal.b.b(com.snapchat.kit.sdk.login.networking.b.a(r5, this.e));
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public MetricQueue<ServerEvent> analyticsEventQueue() {
        return (MetricQueue) dagger.internal.d.b(this.a.analyticsEventQueue(), "Cannot return null from a non-@Nullable component method");
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public ClientFactory apiFactory() {
        return (ClientFactory) dagger.internal.d.b(this.a.apiFactory(), "Cannot return null from a non-@Nullable component method");
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public AuthTokenManager authTokenManager() {
        return (AuthTokenManager) dagger.internal.d.b(this.a.authTokenManager(), "Cannot return null from a non-@Nullable component method");
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public String clientId() {
        return (String) dagger.internal.d.b(this.a.clientId(), "Cannot return null from a non-@Nullable component method");
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public Context context() {
        return (Context) dagger.internal.d.b(this.a.context(), "Cannot return null from a non-@Nullable component method");
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public com.google.gson.e gson() {
        return (com.google.gson.e) dagger.internal.d.b(this.a.gson(), "Cannot return null from a non-@Nullable component method");
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public KitEventBaseFactory kitEventBaseFactory() {
        return (KitEventBaseFactory) dagger.internal.d.b(this.a.kitEventBaseFactory(), "Cannot return null from a non-@Nullable component method");
    }

    @Override // com.snapchat.kit.sdk.login.LoginComponent
    public com.snapchat.kit.sdk.login.b.a loginButtonController() {
        return this.f.get();
    }

    @Override // com.snapchat.kit.sdk.login.LoginComponent
    public LoginClient loginClient() {
        return this.h.get();
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public LoginStateController logoutController() {
        return (LoginStateController) dagger.internal.d.b(this.a.logoutController(), "Cannot return null from a non-@Nullable component method");
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public MetricQueue<OpMetric> operationalMetricsQueue() {
        return (MetricQueue) dagger.internal.d.b(this.a.operationalMetricsQueue(), "Cannot return null from a non-@Nullable component method");
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public String redirectUrl() {
        return (String) dagger.internal.d.b(this.a.redirectUrl(), "Cannot return null from a non-@Nullable component method");
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public SharedPreferences sharedPreferences() {
        return (SharedPreferences) dagger.internal.d.b(this.a.sharedPreferences(), "Cannot return null from a non-@Nullable component method");
    }

    @Override // com.snapchat.kit.sdk.login.LoginComponent
    public com.snapchat.kit.sdk.login.networking.a snapLoginClient() {
        return this.i.get();
    }

    @Override // com.snapchat.kit.sdk.SnapKitProvidingComponent
    public MetricQueue<SnapKitStorySnapView> snapViewEventQueue() {
        return (MetricQueue) dagger.internal.d.b(this.a.snapViewEventQueue(), "Cannot return null from a non-@Nullable component method");
    }
}
