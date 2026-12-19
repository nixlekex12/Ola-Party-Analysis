package com.vungle.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.VisibleForTesting;
import com.vungle.ads.internal.bidding.BidTokenEncoder;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class ServiceLocator {

    @NotNull
    public static final Companion Companion = null;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private static volatile ServiceLocator INSTANCE;

    @NotNull
    private final Map<Class<?>, Object> cache;

    @NotNull
    private final Map<Class<?>, a<?>> creators;

    @NotNull
    private final Context ctx;

    @Keep
    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getINSTANCE$vungle_ads_release$annotations() {
        }

        public final synchronized void deInit() {
            monitor-enter(this);
            setINSTANCE$vungle_ads_release(null);     // Catch: Throwable -> L7
            monitor-exit(this);
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Nullable
        public final ServiceLocator getINSTANCE$vungle_ads_release() {
            return ServiceLocator.access$getINSTANCE$cp();
        }

        @NotNull
        public final ServiceLocator getInstance(@NotNull Context r4) {
            Intrinsics.checkNotNullParameter(r4, "context");
            ServiceLocator r0 = getINSTANCE$vungle_ads_release();
            if (r0 != null) goto L14;
            monitor-enter(this);
            Companion r1 = ServiceLocator.Companion;     // Catch: Throwable -> L11
            ServiceLocator r2 = r1.getINSTANCE$vungle_ads_release();     // Catch: Throwable -> L11
            if (r2 != null) goto L8;
            r2 = new ServiceLocator(r4, null);     // Catch: Throwable -> L11
            r1.setINSTANCE$vungle_ads_release(r2);     // Catch: Throwable -> L11
        L8:
            r0 = r2;
            monitor-exit(this);
        L11:
            th = move-exception;
            throw th;
        L14:
            return r0;
        }

        public final /* synthetic */ <T> kotlin.j<T> inject(final Context r3) {
            Intrinsics.checkNotNullParameter(r3, "context");
            LazyThreadSafetyMode r0 = LazyThreadSafetyMode.SYNCHRONIZED;
            Intrinsics.k();
            return kotlin.k.a(r0, new ServiceLocator$Companion$inject$1(r3));
        }

        public final void setINSTANCE$vungle_ads_release(@Nullable ServiceLocator r1) {
            ServiceLocator.access$setINSTANCE$cp(r1);
        }
    }

    @Metadata
    private abstract class a<T> {
        private final boolean isSingleton;
        final /* synthetic */ ServiceLocator this$0;

        public a(ServiceLocator r1, boolean r2) {
            this.this$0 = r1;
            this.isSingleton = r2;
        }

        public /* synthetic */ a(ServiceLocator r1, boolean r2, int r3, DefaultConstructorMarker r4) {
            if ((r3 & 1) == 0) goto L5;
            r2 = true;
        L5:
            this(r1, r2);
        }

        public abstract T create();

        public final boolean isSingleton() {
            return this.isSingleton;
        }
    }

    @Metadata
    public static final class b extends a<BidTokenEncoder> {
        final /* synthetic */ ServiceLocator this$0;

        b(ServiceLocator r4) {
            this.this$0 = r4;
            super(r4, false, 1, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.vungle.ads.ServiceLocator.a
        @NotNull
        public BidTokenEncoder create() {
            return new BidTokenEncoder(ServiceLocator.access$getCtx$p(this.this$0));
        }

        @Override // com.vungle.ads.ServiceLocator.a
        public /* bridge */ /* synthetic */ BidTokenEncoder create() {
            return create();
        }
    }

    @Metadata
    public static final class c extends a<com.vungle.ads.internal.util.p> {
        final /* synthetic */ ServiceLocator this$0;

        c(ServiceLocator r4) {
            this.this$0 = r4;
            super(r4, false, 1, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.vungle.ads.ServiceLocator.a
        @NotNull
        public com.vungle.ads.internal.util.p create() {
            return new com.vungle.ads.internal.util.p(ServiceLocator.access$getCtx$p(this.this$0));
        }

        @Override // com.vungle.ads.ServiceLocator.a
        public /* bridge */ /* synthetic */ com.vungle.ads.internal.util.p create() {
            return create();
        }
    }

    @Metadata
    public static final class d extends a<Downloader> {
        final /* synthetic */ ServiceLocator this$0;

        d(ServiceLocator r2) {
            this.this$0 = r2;
            super(r2, false);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.vungle.ads.ServiceLocator.a
        @NotNull
        public Downloader create() {
            return new com.vungle.ads.internal.downloader.b(((com.vungle.ads.internal.executor.a) ServiceLocator.access$getOrBuild(this.this$0, com.vungle.ads.internal.executor.a.class)).getDownloaderExecutor(), (com.vungle.ads.internal.util.p) ServiceLocator.access$getOrBuild(this.this$0, com.vungle.ads.internal.util.p.class));
        }

        @Override // com.vungle.ads.ServiceLocator.a
        public /* bridge */ /* synthetic */ Downloader create() {
            return create();
        }
    }

    @Metadata
    public static final class e extends a<com.vungle.ads.internal.util.d> {
        e(ServiceLocator r4) {
            super(r4, false, 1, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.vungle.ads.ServiceLocator.a
        @NotNull
        public com.vungle.ads.internal.util.d create() {
            return new com.vungle.ads.internal.util.d();
        }

        @Override // com.vungle.ads.ServiceLocator.a
        public /* bridge */ /* synthetic */ com.vungle.ads.internal.util.d create() {
            return create();
        }
    }

    @Metadata
    public static final class f extends a<SignalManager> {
        final /* synthetic */ ServiceLocator this$0;

        f(ServiceLocator r4) {
            this.this$0 = r4;
            super(r4, false, 1, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.vungle.ads.ServiceLocator.a
        @NotNull
        public SignalManager create() {
            return new SignalManager(ServiceLocator.access$getCtx$p(this.this$0));
        }

        @Override // com.vungle.ads.ServiceLocator.a
        public /* bridge */ /* synthetic */ SignalManager create() {
            return create();
        }
    }

    @Metadata
    public static final class g extends a<com.vungle.ads.internal.task.a> {
        final /* synthetic */ ServiceLocator this$0;

        g(ServiceLocator r4) {
            this.this$0 = r4;
            super(r4, false, 1, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.vungle.ads.ServiceLocator.a
        @NotNull
        public com.vungle.ads.internal.task.a create() {
            return new com.vungle.ads.internal.task.g(ServiceLocator.access$getCtx$p(this.this$0), (com.vungle.ads.internal.util.p) ServiceLocator.access$getOrBuild(this.this$0, com.vungle.ads.internal.util.p.class));
        }

        @Override // com.vungle.ads.ServiceLocator.a
        public /* bridge */ /* synthetic */ com.vungle.ads.internal.task.a create() {
            return create();
        }
    }

    @Metadata
    public static final class h extends a<com.vungle.ads.internal.task.c> {
        final /* synthetic */ ServiceLocator this$0;

        h(ServiceLocator r4) {
            this.this$0 = r4;
            super(r4, false, 1, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.vungle.ads.ServiceLocator.a
        @NotNull
        public com.vungle.ads.internal.task.c create() {
            return new com.vungle.ads.internal.task.h((com.vungle.ads.internal.task.a) ServiceLocator.access$getOrBuild(this.this$0, com.vungle.ads.internal.task.a.class), ((com.vungle.ads.internal.executor.a) ServiceLocator.access$getOrBuild(this.this$0, com.vungle.ads.internal.executor.a.class)).getJobExecutor(), new com.vungle.ads.internal.task.d());
        }

        @Override // com.vungle.ads.ServiceLocator.a
        public /* bridge */ /* synthetic */ com.vungle.ads.internal.task.c create() {
            return create();
        }
    }

    @Metadata
    public static final class i extends a<VungleApiClient> {
        final /* synthetic */ ServiceLocator this$0;

        i(ServiceLocator r4) {
            this.this$0 = r4;
            super(r4, false, 1, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.vungle.ads.ServiceLocator.a
        @NotNull
        public VungleApiClient create() {
            return new VungleApiClient(ServiceLocator.access$getCtx$p(this.this$0), (com.vungle.ads.internal.platform.d) ServiceLocator.access$getOrBuild(this.this$0, com.vungle.ads.internal.platform.d.class), (com.vungle.ads.internal.persistence.b) ServiceLocator.access$getOrBuild(this.this$0, com.vungle.ads.internal.persistence.b.class));
        }

        @Override // com.vungle.ads.ServiceLocator.a
        public /* bridge */ /* synthetic */ VungleApiClient create() {
            return create();
        }
    }

    @Metadata
    public static final class j extends a<com.vungle.ads.internal.platform.d> {
        final /* synthetic */ ServiceLocator this$0;

        j(ServiceLocator r4) {
            this.this$0 = r4;
            super(r4, false, 1, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.vungle.ads.ServiceLocator.a
        @NotNull
        public com.vungle.ads.internal.platform.d create() {
            com.vungle.ads.internal.executor.a r0 = (com.vungle.ads.internal.executor.a) ServiceLocator.access$getOrBuild(this.this$0, com.vungle.ads.internal.executor.a.class);
            return new com.vungle.ads.internal.platform.c(ServiceLocator.access$getCtx$p(this.this$0), r0.getUaExecutor());
        }

        @Override // com.vungle.ads.ServiceLocator.a
        public /* bridge */ /* synthetic */ com.vungle.ads.internal.platform.d create() {
            return create();
        }
    }

    @Metadata
    public static final class k extends a<com.vungle.ads.internal.executor.a> {
        k(ServiceLocator r4) {
            super(r4, false, 1, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.vungle.ads.ServiceLocator.a
        @NotNull
        public com.vungle.ads.internal.executor.a create() {
            return new com.vungle.ads.internal.executor.d();
        }

        @Override // com.vungle.ads.ServiceLocator.a
        public /* bridge */ /* synthetic */ com.vungle.ads.internal.executor.a create() {
            return create();
        }
    }

    @Metadata
    public static final class l extends a<com.vungle.ads.internal.omsdk.b> {
        final /* synthetic */ ServiceLocator this$0;

        l(ServiceLocator r4) {
            this.this$0 = r4;
            super(r4, false, 1, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.vungle.ads.ServiceLocator.a
        @NotNull
        public com.vungle.ads.internal.omsdk.b create() {
            return new com.vungle.ads.internal.omsdk.b(ServiceLocator.access$getCtx$p(this.this$0));
        }

        @Override // com.vungle.ads.ServiceLocator.a
        public /* bridge */ /* synthetic */ com.vungle.ads.internal.omsdk.b create() {
            return create();
        }
    }

    @Metadata
    public static final class m extends a<com.vungle.ads.internal.omsdk.c.b> {
        m(ServiceLocator r4) {
            super(r4, false, 1, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.vungle.ads.ServiceLocator.a
        @NotNull
        public com.vungle.ads.internal.omsdk.c.b create() {
            return new com.vungle.ads.internal.omsdk.c.b();
        }

        @Override // com.vungle.ads.ServiceLocator.a
        public /* bridge */ /* synthetic */ com.vungle.ads.internal.omsdk.c.b create() {
            return create();
        }
    }

    @Metadata
    public static final class n extends a<com.vungle.ads.internal.persistence.b> {
        final /* synthetic */ ServiceLocator this$0;

        n(ServiceLocator r4) {
            this.this$0 = r4;
            super(r4, false, 1, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.vungle.ads.ServiceLocator.a
        @NotNull
        public com.vungle.ads.internal.persistence.b create() {
            return com.vungle.ads.internal.persistence.b.a.get$default(com.vungle.ads.internal.persistence.b.Companion, ((com.vungle.ads.internal.executor.a) ServiceLocator.access$getOrBuild(this.this$0, com.vungle.ads.internal.executor.a.class)).getIoExecutor(), (com.vungle.ads.internal.util.p) ServiceLocator.access$getOrBuild(this.this$0, com.vungle.ads.internal.util.p.class), null, 4, null);
        }

        @Override // com.vungle.ads.ServiceLocator.a
        public /* bridge */ /* synthetic */ com.vungle.ads.internal.persistence.b create() {
            return create();
        }
    }

    @Metadata
    public static final class o extends a<com.vungle.ads.internal.locale.a> {
        o(ServiceLocator r4) {
            super(r4, false, 1, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.vungle.ads.ServiceLocator.a
        @NotNull
        public com.vungle.ads.internal.locale.a create() {
            return new com.vungle.ads.internal.locale.b();
        }

        @Override // com.vungle.ads.ServiceLocator.a
        public /* bridge */ /* synthetic */ com.vungle.ads.internal.locale.a create() {
            return create();
        }
    }

    static {
        Companion = new Companion(null);
    }

    private ServiceLocator(Context r2) {
        Context r3 = r2.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context.applicationContext");
        this.ctx = r3;
        this.creators = new HashMap();
        this.cache = new HashMap();
        buildCreators();
    }

    public /* synthetic */ ServiceLocator(Context r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static final /* synthetic */ Context access$getCtx$p(ServiceLocator r0) {
        return r0.ctx;
    }

    public static final /* synthetic */ ServiceLocator access$getINSTANCE$cp() {
        return INSTANCE;
    }

    public static final /* synthetic */ Object access$getOrBuild(ServiceLocator r0, Class r1) {
        return r0.getOrBuild(r1);
    }

    public static final /* synthetic */ void access$setINSTANCE$cp(ServiceLocator r0) {
        INSTANCE = r0;
    }

    private final void buildCreators() {
        this.creators.put(com.vungle.ads.internal.task.a.class, new g(this));
        this.creators.put(com.vungle.ads.internal.task.c.class, new h(this));
        this.creators.put(VungleApiClient.class, new i(this));
        this.creators.put(com.vungle.ads.internal.platform.d.class, new j(this));
        this.creators.put(com.vungle.ads.internal.executor.a.class, new k(this));
        this.creators.put(com.vungle.ads.internal.omsdk.b.class, new l(this));
        this.creators.put(com.vungle.ads.internal.omsdk.c.b.class, new m(this));
        this.creators.put(com.vungle.ads.internal.persistence.b.class, new n(this));
        this.creators.put(com.vungle.ads.internal.locale.a.class, new o(this));
        this.creators.put(BidTokenEncoder.class, new b(this));
        this.creators.put(com.vungle.ads.internal.util.p.class, new c(this));
        this.creators.put(Downloader.class, new d(this));
        this.creators.put(com.vungle.ads.internal.util.d.class, new e(this));
        this.creators.put(SignalManager.class, new f(this));
    }

    private final <T> T getOrBuild(Class<T> r3) {
        Class<?> r4 = getServiceClass(r3);
        T r0 = (T) this.cache.get(r4);
        if (r0 != null) goto L12;
        a<?> r1 = this.creators.get(r4);
        if (r1 == null) goto L11;
        T r2 = (T) r1.create();
        if (r1.isSingleton() == false) goto L13;
        this.cache.put(r4, r2);
    L13:
        return r2;
    L11:
        throw new IllegalArgumentException("Unknown class");
    L12:
        return r0;
    }

    private final Class<?> getServiceClass(Class<?> r4) {
        Iterator<Class<?>> r0 = this.creators.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        Class<?> r1 = r0.next();
        if (r1.isAssignableFrom(r4) == false) goto L4;
        return r1;
    L9:
        throw new IllegalArgumentException("Unknown dependency for " + r4);
    }

    @VisibleForTesting
    public final <T> void bindService$vungle_ads_release(@NotNull Class<?> r2, T r3) {
        Intrinsics.checkNotNullParameter(r2, "serviceClass");
        this.cache.put(r2, r3);
    }

    public final synchronized <T> T getService(@NotNull Class<T> r2) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "serviceClass");     // Catch: Throwable -> L6
        T r3 = (T) getOrBuild(r2);
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized <T> boolean isCreated(@NotNull Class<T> r2) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "serviceClass");     // Catch: Throwable -> L6
        boolean r3 = this.cache.containsKey(getServiceClass(r2));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }
}
