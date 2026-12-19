package com.hiyo.grace.dns;

import com.hiyo.grace.v;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class HTTPHostResolver implements v {

    @NotNull
    public static final HTTPHostResolver a = null;

    @NotNull
    private static final kotlinx.atomicfu.e<com.hiyo.grace.dns.bridge.b> b = null;

    @NotNull
    private static final kotlinx.atomicfu.e<o> c = null;

    @NotNull
    private static final kotlin.j d = null;

    @NotNull
    private static final kotlin.j e = null;

    @NotNull
    private static final kotlin.j f = null;

    @NotNull
    private static final kotlin.j g = null;

    @NotNull
    private static final kotlin.j h = null;

    @NotNull
    private static final kotlin.j i = null;

    static {
        a = new HTTPHostResolver();
        b = kotlinx.atomicfu.b.g(null);
        c = kotlinx.atomicfu.b.g(null);
        d = kotlin.k.b(HTTPHostResolver$mDnsContext$2.INSTANCE);
        e = kotlin.k.b(HTTPHostResolver$mGSLBHostResolver$2.INSTANCE);
        f = kotlin.k.b(HTTPHostResolver$mRedirectHostResolver$2.INSTANCE);
        g = kotlin.k.b(HTTPHostResolver$mDefaultHostResolver$2.INSTANCE);
        h = kotlin.k.b(HTTPHostResolver$mQualityManager$2.INSTANCE);
        i = kotlin.k.b(HTTPHostResolver$mLookupLogic$2.INSTANCE);
    }

    private HTTPHostResolver() {
    }

    public static /* synthetic */ void d(String[] r0) {
        j(r0);
    }

    public static final /* synthetic */ e e(HTTPHostResolver r0) {
        return r0.k();
    }

    public static final /* synthetic */ kotlinx.atomicfu.e f() {
        return c;
    }

    public static final /* synthetic */ HTTPHostResolver$mDnsContext$2.AnonymousClass1 g(HTTPHostResolver r0) {
        return r0.m();
    }

    private static final void j(String[] r3) {
        Intrinsics.checkNotNullParameter(r3, "$hosts");
        HTTPHostResolver r0 = a;
        r0.n().c((String[]) Arrays.copyOf(r3, r3.length));
        r0.q().d((String[]) Arrays.copyOf(r3, r3.length));
    }

    private final e k() {
        o r0 = c.b();
        if (r0 == null) goto L7;
        e r1 = r0.getDnsConfig();
        if (r1 == null) goto L7;
        return r1;
    L7:
        return new e();
    }

    private final d l() {
        return (d) g.getValue();
    }

    private final HTTPHostResolver$mDnsContext$2.AnonymousClass1 m() {
        return (HTTPHostResolver$mDnsContext$2.AnonymousClass1) d.getValue();
    }

    private final l n() {
        return (l) e.getValue();
    }

    private final h o() {
        return (h) i.getValue();
    }

    private final DnsQualityManager p() {
        return (DnsQualityManager) h.getValue();
    }

    private final RedirectHostResolver q() {
        return (RedirectHostResolver) f.getValue();
    }

    private final void s(String r4, Exception r5, boolean r6) {
        String r7 = "[GSLB--" + r4 + ']';
        if (r5 != null) goto L5;
        com.hiyo.grace.dns.bridge.a.b("HttpHostResolver", r7, null, 4, null);
    L6:
        if (r6 == true) goto L11;
        if (r5 != null) goto L9;
        m().i("HttpHostResolver", r7);
        return;
    L9:
        m().e("HttpHostResolver", r7, r5);
        return;
    L11:
        return;
    L5:
        com.hiyo.grace.dns.bridge.a.a("HttpHostResolver", r7, r5);
        goto L6
    }

    static /* synthetic */ void t(HTTPHostResolver r0, String r1, Exception r2, boolean r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = false;
    L8:
        r0.s(r1, r2, r3);
    }

    private final void v(i r2) {
        if (r2 == null) goto L7;
        o r0 = c.b();
        if (r0 == null) goto L8;
        r0.onResultReport(r2);
        return;
    L8:
        return;
    }

    @Override // com.hiyo.grace.v
    public void a(@NotNull String r2, @Nullable String r3) {
        Intrinsics.checkNotNullParameter(r2, "host");
        p().e(r2, r3);
    }

    @Override // com.hiyo.grace.v
    public void b(@NotNull String r10, long r11, @NotNull String... r13) {
        Intrinsics.checkNotNullParameter(r10, "host");
        Intrinsics.checkNotNullParameter(r13, "ips");
        StringBuilder r0 = new StringBuilder();
        r0.append("addHost ");
        r0.append(r10);
        r0.append(" ttl: ");
        r0.append(r11);
        r0.append(", ips: ");
        String r1 = Arrays.toString(r13);
        Intrinsics.checkNotNullExpressionValue(r1, "toString(this)");
        r0.append(r1);
        t(this, r0.toString(), null, false, 6, null);
        q().g(r10, r11, (String[]) Arrays.copyOf(r13, r13.length));
    }

    @Override // com.hiyo.grace.v
    public void c(@NotNull String r2, @Nullable String r3) {
        Intrinsics.checkNotNullParameter(r2, "host");
        p().c(r2, r3);
    }

    public final void h(boolean r9) {
        t(this, "change to background: " + r9, null, false, 6, null);
        n().b(r9);
    }

    public final void i(@NotNull final String... r3) {
        Intrinsics.checkNotNullParameter(r3, "hosts");
        m().pool().execute(new n(r3));
    }

    @Override // com.hiyo.grace.v
    @NotNull
    public List<String> lookup(@Nullable String r1) {
        if (r1 == null) goto L4;
        i r2 = u(r1);
        if (r2 == null) goto L10;
        List<String> r3 = r2.d();
        if (r3 == null) goto L10;
        return r3;
    L10:
        return r.m();
    L4:
        return r.m();
    }

    public final void r(@NotNull com.hiyo.grace.dns.bridge.b r14, @NotNull o r15) {
        Intrinsics.checkNotNullParameter(r14, "setupData");
        Intrinsics.checkNotNullParameter(r15, "delegate");
        c.c(r15);
        if (k().c() == true) goto L5;
        t(this, "init gslb ignore, not enable", null, false, 6, null);
        return;
    L5:
        if (r14.f() == false) goto L11;
        kotlinx.atomicfu.e<com.hiyo.grace.dns.bridge.b> r16 = b;
        if (Intrinsics.c(r16.b(), r14) == false) goto L10;
        t(this, "init gslb ignore setupData is same", null, false, 6, null);
        return;
    L10:
        r16.c(r14);
        n().e(r14);
        t(this, "init setup data: " + r14, null, true, 2, null);
        return;
    L11:
        t(this, "init gslb ignore, setupData is not complete", null, false, 6, null);
        throw new IllegalArgumentException("setup data is not complete");
    }

    @Nullable
    public final i u(@NotNull String r9) {
        Intrinsics.checkNotNullParameter(r9, "hostname");
        i r0 = o().a(r9, new h.a[]{q(), n(), l()});     // Catch: Exception -> L5
    L7:
        if (r0 == null) goto L9;
        r0.g(p().d(r9, r0.d()), r0.a(), r0.e());
    L9:
        t(this, "main lookup result: " + r0, null, false, 6, null);
        v(r0);
        return r0;
    L5:
        e = move-exception;
        t(this, "main lookup host: " + r9 + " error", e, false, 4, null);
        r0 = null;
        goto L7
    }

    public final void w(boolean r2) {
        n().a(r2);
    }

    public final void x(@Nullable List<String> r9) {
        t(this, "setPreResolveHost host list: " + r9, null, false, 6, null);
        l r0 = n();
        if (r9 != null) goto L5;
        r9 = r.m();
    L5:
        r0.d(r9);
    }
}
