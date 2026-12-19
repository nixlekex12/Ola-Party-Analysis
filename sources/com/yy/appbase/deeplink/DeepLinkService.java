package com.yy.appbase.deeplink;

import android.content.Intent;
import android.net.Uri;
import androidx.lifecycle.u;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.yy.appbase.deeplink.data.DeepLinkBundle;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.y2;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.weight.extensions.k;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class DeepLinkService implements u<DeepLinkBundle>, t {

    @NotNull
    public static final DeepLinkService a = null;

    @NotNull
    private static final com.yy.appbase.safelivedata.a<DeepLinkBundle> b = null;

    @Nullable
    private static com.yy.appbase.deeplink.data.b c;

    @Nullable
    private static com.yy.appbase.deeplink.data.a d;

    @NotNull
    private static final CopyOnWriteArraySet<DeepLinkBundle> f = null;

    @Nullable
    private static String g;

    @NotNull
    private static ConcurrentHashMap<Uri, InnerIdentifyTask> h;

    @Nullable
    private static g i;

    private static final class InnerIdentifyTask {

        @NotNull
        private final g a;

        @NotNull
        private final Uri b;
        private final int c;

        @Nullable
        private final Object d;

        @Nullable
        private volatile com.yy.appbase.deeplink.data.b e;

        @NotNull
        private final CountDownLatch f;

        public InnerIdentifyTask(@NotNull g r2, @NotNull Uri r3, int r4, @Nullable Object r5) {
            Intrinsics.checkNotNullParameter(r2, "api");
            Intrinsics.checkNotNullParameter(r3, "uri");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = new CountDownLatch(1);
            com.yy.base.taskexecutor.u.q(new d(this));
        }

        public static /* synthetic */ void a(InnerIdentifyTask r0) {
            c(r0);
        }

        public static /* synthetic */ void b(InnerIdentifyTask r0, Function1 r1) {
            f(r0, r1);
        }

        private static final void c(InnerIdentifyTask r9) {
            Intrinsics.checkNotNullParameter(r9, "this$0");
            com.yy.appbase.deeplink.data.b r0 = r9.a.b(r9.b, r9.c, r9.d);
            if (r0 != null) goto L5;
        L9:
            r9.e = r0;
            r9.f.countDown();
            return;
        L5:
            if (r0.c() != null) goto L9;
            com.yy.appbase.deeplink.data.a r7 = r9.a.a(r0.a());
            if (r7 == null) goto L9;
            r0 = new com.yy.appbase.deeplink.data.b(r0.e(), r0.a(), r0.b(), r7, r0.d());
            goto L9
        }

        public static final /* synthetic */ com.yy.appbase.deeplink.data.b d(InnerIdentifyTask r0) {
            return r0.e;
        }

        private static final void f(final InnerIdentifyTask r1, final Function1 r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$callback");
            r1.f.await();
            k.w(r1, new DeepLinkService$InnerIdentifyTask$execute$2$1(r2, r1));
        }

        public final void e(@NotNull final Function1<? super com.yy.appbase.deeplink.data.b, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            if (this.e == null) goto L5;
            k.w(this, new DeepLinkService$InnerIdentifyTask$execute$1(r2, this));
            return;
        L5:
            com.yy.base.taskexecutor.u.q(new e(this, r2));
        }
    }

    private static final class a implements u<DeepLinkBundle> {

        @NotNull
        private final WeakReference<u<DeepLinkBundle>> a;

        public a(@NotNull u<DeepLinkBundle> r2) {
            Intrinsics.checkNotNullParameter(r2, "realObserver");
            this.a = new WeakReference(r2);
        }

        public void a(@Nullable DeepLinkBundle r2) {
            u<DeepLinkBundle> r0 = this.a.get();
            if (r0 == null) goto L6;
            r0.onChanged(r2);
            return;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if (r4 == null) goto L8;
            Class<?> r2 = r4.getClass();
        L10:
            if (Intrinsics.c(a.class, r2) == true) goto L12;
            return false;
        L12:
            Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.appbase.deeplink.DeepLinkService.InnerDeepLinkObserver");
            if (Intrinsics.c(this.a.get(), ((a) r4).a.get()) == true) goto L15;
            return false;
        L15:
            return true;
        L8:
            r2 = null;
            goto L10
        }

        public int hashCode() {
            u<DeepLinkBundle> r0 = this.a.get();
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.hashCode();
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(DeepLinkBundle r1) {
            a(r1);
        }
    }

    static {
        DeepLinkService r0 = new DeepLinkService();
        a = r0;
        b = new com.yy.appbase.safelivedata.a();
        f = new CopyOnWriteArraySet();
        h = new ConcurrentHashMap();
        k.w(r0, AnonymousClass1.INSTANCE);
    }

    private DeepLinkService() {
    }

    private final void A() {
        UnifyConfig.INSTANCE.registerListener(BssCode.DP_JUMP_OPT_CONFIG, new com.yy.appbase.deeplink.a());
    }

    private static final void B(y2 r2) {
        d = a.k(r2, c);
    }

    private static final void E(DeepLinkBundle r3) {
        a.v(r3.getUri(), null, DeepLinkService$onChanged$1$1.INSTANCE);
    }

    private static final void H(Uri r1) {
        f.g(r1, "6");
    }

    public static /* synthetic */ void a(y2 r0) {
        B(r0);
    }

    public static /* synthetic */ void b(DeepLinkBundle r0) {
        E(r0);
    }

    public static /* synthetic */ void c(Uri r0) {
        H(r0);
    }

    public static final /* synthetic */ com.yy.appbase.deeplink.data.a d(DeepLinkService r0, y2 r1, com.yy.appbase.deeplink.data.b r2) {
        return r0.k(r1, r2);
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a e() {
        return b;
    }

    public static final /* synthetic */ CopyOnWriteArraySet f() {
        return f;
    }

    public static final /* synthetic */ void g(DeepLinkService r0) {
        r0.A();
    }

    public static final /* synthetic */ void h(com.yy.appbase.deeplink.data.b r0) {
        c = r0;
    }

    public static final /* synthetic */ void i(com.yy.appbase.deeplink.data.a r0) {
        d = r0;
    }

    private final g j() {
        g r0 = r();
        if (r0 == null) goto L5;
    L9:
        return r0;
    L5:
        if (com.yy.base.g.f == false) goto L9;
        throw new RuntimeException("not set uri handle api");
    }

    private final com.yy.appbase.deeplink.data.a k(y2 r3, com.yy.appbase.deeplink.data.b r4) {
        if (r4 == null) goto L5;
        com.yy.appbase.deeplink.data.a r1 = r4.c();
    L6:
        if (r1 == null) goto L14;
        if (r3 != null) goto L11;
        return r4.c();
    L11:
        if (r3.a(r4.e()) == false) goto L14;
        return r4.c();
    L14:
        return null;
    L5:
        r1 = null;
        goto L6
    }

    private final int v(Uri r4, Object r5, final Function1<? super com.yy.appbase.deeplink.data.b, Unit> r6) {
        m.l("DeepLinkService", "consumeDeepLink: " + r4, new Object[0]);
        g r0 = j();
        int r1 = y(r4);
        if (r4 == null) goto L13;
        if (r0 == null) goto L13;
        if (r1 == (-1)) goto L13;
        if (r5 == null) goto L9;
        InnerIdentifyTask r2 = new InnerIdentifyTask(r0, r4, r1, r5);
    L12:
        r2.e(r6);
    L14:
        return r1;
    L9:
        r2 = h.get(r4);
        if (r2 != null) goto L12;
        r2 = new InnerIdentifyTask(r0, r4, r1, r5);
        h.put(r4, r2);
    L13:
        k.w(this, new DeepLinkService$innerConsumeDeepLink$1(r6));
        goto L14
    }

    private final void z(final DeepLinkBundle r2) {
        k.w(this, new DeepLinkService$notifyBundleChange$1(r2));
    }

    public final void C(@NotNull u<DeepLinkBundle> r3) {
        Intrinsics.checkNotNullParameter(r3, "observer");
        b.k(new a(r3));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        m.e("DeepLinkService", e);
    }

    public void D(@Nullable final DeepLinkBundle r4) {
        m.l("DeepLinkService", "receive new dp bundle: " + r4, new Object[0]);
        if (r4 == null) goto L6;
        f.add(r4);
        com.yy.base.taskexecutor.u.q(new b(r4));
        return;
    }

    public final void F(@NotNull DeepLinkBundle r4) {
        Intrinsics.checkNotNullParameter(r4, "bundle");
        m.l("DeepLinkService", "receive bundle: " + r4, new Object[0]);
        z(r4);
    }

    public final void G(@NotNull Intent r5) {
        String r0 = "";
        Intrinsics.checkNotNullParameter(r5, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        final Uri r6 = r5.getData();
        m.l("DeepLinkService", "receive intent uri: " + r6, new Object[0]);
        if (r6 == null) goto L14;
        String r1 = r6.getQueryParameter("media_source");     // Catch: Exception -> L8
        if (r1 == null) goto L10;
        r0 = r1;
    L10:
        DeepLinkBundle r2 = new DeepLinkBundle(DeeplinkSource.APP_INTENT, r6, r0);
        r2.setTarget(true);
        z(r2);
        com.yy.base.taskexecutor.u.q(new c(r6));
        return;
    L8:
        e = move-exception;
        m.e("DeepLinkService", e);
        goto L10
    }

    public final void I(@NotNull u<DeepLinkBundle> r3) {
        Intrinsics.checkNotNullParameter(r3, "observer");
        b.o(new a(r3));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        m.e("DeepLinkService", e);
    }

    public final void J(@Nullable String r6) {
        boolean r0 = true;
        if (r6 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
        return;
    L11:
        g = r6;
        m.l("DeepLinkService", "saveCampaign: " + r6, new Object[0]);
        String r3 = d1.p("key_dl_campaign_for_splash", null);
        if (r3 != null) goto L14;
    L19:
        r0 = false;
    L20:
        if (r0 == false) goto L22;
        return;
    L22:
        m.l("DeepLinkService", "saveCampaign for splash: " + r6, new Object[0]);
        d1.y("key_dl_campaign_for_splash", r6 + '`' + System.currentTimeMillis());
        return;
    L14:
        if (r3.length() <= 0) goto L16;
        boolean r4 = true;
    L17:
        if (r4 != true) goto L19;
    L16:
        r4 = false;
        goto L17
    L5:
        if (r6.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    public final synchronized void K(@NotNull g r4) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "api");     // Catch: Throwable -> L6
        m.l("DeepLinkService", "setHandleApi", new Object[0]);     // Catch: Throwable -> L6
        i = r4;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final int l(@Nullable Uri r2, @Nullable Object r3, @NotNull final Function1<? super com.yy.appbase.deeplink.data.b, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        return v(r2, r3, new DeepLinkService$consumeDeepLink$1(r4));
    }

    public final int m(@Nullable String r5, @Nullable Object r6, @NotNull final Function1<? super com.yy.appbase.deeplink.data.b, Unit> r7) {
        Intrinsics.checkNotNullParameter(r7, "callback");
        boolean r1 = false;
        m.l("DeepLinkService", "consumeDeepLinkString: " + r5, new Object[0]);
        if (r5 != null) goto L5;
    L6:
        r1 = true;
    L7:
        if (r1 == false) goto L9;
        k.w(this, new DeepLinkService$consumeDeepLinkString$1(r7));
        return -1;
    L9:
        return l(Uri.parse(r5), r6, r7);
    L5:
        if (r5.length() != 0) goto L7;
        goto L6
    }

    @Nullable
    public final String n() {
        return g;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        A();
        return;
    L10:
        if (r5 != null) goto L12;
    L14:
        r0 = false;
    L15:
        if (r0 == false) goto L31;
        Iterator<T> r6 = f.iterator();
    L18:
        if (r6.hasNext() == false) goto L22;
        Object r1 = r6.next();
        if (((DeepLinkBundle) r1).isTarget() == false) goto L18;
    L23:
        DeepLinkBundle r3 = (DeepLinkBundle) r1;
        g r7 = j();
        if (r7 == null) goto L32;
        r7.c(r3);
        return;
    L32:
        return;
    L22:
        r1 = null;
        goto L23
    L31:
        return;
    L12:
        if (r5.a != a0.w) goto L14;
    L5:
        if (r5.a != com.yy.framework.core.e.g) goto L7;
        r2 = true;
        goto L8
    }

    @Nullable
    public final Uri o() {
        Iterator<T> r0 = f.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (((DeepLinkBundle) r1).isTarget() == false) goto L4;
    L9:
        DeepLinkBundle r2 = (DeepLinkBundle) r1;
        if (r2 != null) goto L12;
        return null;
    L12:
        return r2.getUri();
    L8:
        r1 = null;
        goto L9
    }

    @Override // androidx.lifecycle.u
    public /* bridge */ /* synthetic */ void onChanged(DeepLinkBundle r1) {
        D(r1);
    }

    @Nullable
    public final DeepLinkBundle p() {
        Iterator<T> r0 = f.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (((DeepLinkBundle) r1).isTarget() == false) goto L4;
    L10:
        return (DeepLinkBundle) r1;
    L8:
        r1 = null;
        goto L10
    }

    @Nullable
    public final String q() {
        Uri r0 = o();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.toString();
    }

    @Nullable
    public final synchronized g r() {
        monitor-enter(this);
        g r0 = i;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final com.yy.appbase.deeplink.data.a s() {
        return d;
    }

    public final boolean t(@Nullable String r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        Iterator<T> r1 = f.iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        Object r2 = r1.next();
        if (Intrinsics.c(((DeepLinkBundle) r2).getMediaSource(), r5) == false) goto L7;
    L12:
        if (r2 == null) goto L18;
        return true;
    L18:
        return false;
    L11:
        r2 = null;
        goto L12
    }

    @Nullable
    public final com.yy.appbase.deeplink.data.b u() {
        return c;
    }

    public final boolean w(@Nullable Uri r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5.getBooleanQueryParameter("isDeepLink", false) == false) goto L9;
        return true;
    L9:
        if (Intrinsics.c("dp_hago", r5.getAuthority()) == false) goto L11;
    L12:
        return true;
    L11:
        if (Intrinsics.c("dp_hago", r5.getEncodedAuthority()) == true) goto L12;
        return false;
    }

    public final boolean x() {
        Iterator<DeepLinkBundle> r0 = f.iterator();
    L3:
        boolean r3 = true;
        if (r0.hasNext() == false) goto L13;
        DeepLinkBundle r1 = r0.next();
        if (r1.getMediaSource().length() > 0) goto L9;
        r3 = false;
    L9:
        if (r3 == false) goto L3;
        if (Intrinsics.c(r1.getMediaSource(), "Organic") == true) goto L3;
        return false;
    L13:
        return true;
    }

    public final int y(@Nullable Uri r2) {
        g r0 = r();
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.d(r2);
    }
}
