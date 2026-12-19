package com.snapchat.kit.sdk.creative;

import android.content.Context;
import com.snapchat.kit.sdk.SnapKitComponent;
import com.snapchat.kit.sdk.core.metrics.MetricQueue;
import com.snapchat.kit.sdk.core.metrics.business.KitEventBaseFactory;
import com.snapchat.kit.sdk.core.metrics.model.OpMetric;
import com.snapchat.kit.sdk.creative.api.SnapCreativeKitApi;
import com.snapchat.kit.sdk.creative.api.SnapCreativeKitApi_Factory;
import com.snapchat.kit.sdk.creative.b.c;
import com.snapchat.kit.sdk.creative.media.SnapMediaFactory;
import com.snapchat.kit.sdk.creative.media.SnapMediaFactory_Factory;
import dagger.internal.d;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements CreativeComponent {
    private SnapKitComponent a;
    private javax.inject.a<MetricQueue<OpMetric>> b;
    private javax.inject.a<c> c;

    /* JADX INFO: renamed from: com.snapchat.kit.sdk.creative.a$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: renamed from: com.snapchat.kit.sdk.creative.a$a, reason: collision with other inner class name */
    public static final class C0611a {
        private SnapKitComponent a;

        private C0611a() {
        }

        /* synthetic */ C0611a(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ SnapKitComponent a(C0611a r0) {
            return r0.a;
        }

        public CreativeComponent a() {
            if (this.a == null) goto L7;
            return new a(this, null);
        L7:
            throw new IllegalStateException(SnapKitComponent.class.getCanonicalName() + " must be set");
        }

        public C0611a a(SnapKitComponent r1) {
            this.a = (SnapKitComponent) d.a(r1);
            return this;
        }
    }

    private static class b implements javax.inject.a<MetricQueue<OpMetric>> {
        private final SnapKitComponent a;

        b(SnapKitComponent r1) {
            this.a = r1;
        }

        public MetricQueue<OpMetric> a() {
            return (MetricQueue) d.b(this.a.operationalMetricsQueue(), "Cannot return null from a non-@Nullable component method");
        }

        @Override // javax.inject.a
        public /* synthetic */ MetricQueue<OpMetric> get() {
            return a();
        }
    }

    private a(C0611a r1) {
        a(r1);
    }

    /* synthetic */ a(C0611a r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static C0611a a() {
        return new C0611a(null);
    }

    private void a(C0611a r2) {
        this.a = C0611a.a(r2);
        b r0 = new b(C0611a.a(r2));
        this.b = r0;
        this.c = dagger.internal.b.b(com.snapchat.kit.sdk.creative.b.d.a(r0));
    }

    private com.snapchat.kit.sdk.creative.b.a b() {
        return com.snapchat.kit.sdk.creative.b.b.a((KitEventBaseFactory) d.b(this.a.kitEventBaseFactory(), "Cannot return null from a non-@Nullable component method"));
    }

    @Override // com.snapchat.kit.sdk.creative.CreativeComponent
    public SnapCreativeKitApi getApi() {
        return SnapCreativeKitApi_Factory.newSnapCreativeKitApi((Context) d.b(this.a.context(), "Cannot return null from a non-@Nullable component method"), (String) d.b(this.a.clientId(), "Cannot return null from a non-@Nullable component method"), (String) d.b(this.a.redirectUrl(), "Cannot return null from a non-@Nullable component method"), this.c.get(), (MetricQueue) d.b(this.a.analyticsEventQueue(), "Cannot return null from a non-@Nullable component method"), b());
    }

    @Override // com.snapchat.kit.sdk.creative.CreativeComponent
    public SnapMediaFactory getMediaFactory() {
        return SnapMediaFactory_Factory.newSnapMediaFactory(this.c.get());
    }
}
