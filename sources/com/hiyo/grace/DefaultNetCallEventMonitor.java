package com.hiyo.grace;

import com.hiyo.grace.exception.UnknownException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class DefaultNetCallEventMonitor implements n0 {

    @NotNull
    public static final a d = null;

    @NotNull
    private final com.hago.kmmbase.k a;

    @NotNull
    private final List<com.hago.kmmbase.p<n0.a>> b;

    @NotNull
    private final List<com.hago.kmmbase.p<n0.b>> c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public DefaultNetCallEventMonitor(@NotNull a0 r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this.a = new com.hago.kmmbase.k();
        this.b = new ArrayList();
        this.c = new ArrayList();
        com.hago.kmmbase.g r4 = r3.logger();
        if (r4 == null) goto L6;
        r4.d("DefaultNetCallMonitor", "new instance");
        return;
    }

    public static /* synthetic */ void i(Request r0, DefaultNetCallEventMonitor r1, a0 r2, Throwable r3, long r4) {
        p(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void j(Request r0, DefaultNetCallEventMonitor r1, a0 r2, String r3) {
        t(r0, r1, r2, r3);
    }

    public static /* synthetic */ void k(Request r0, DefaultNetCallEventMonitor r1, a0 r2, String r3, boolean r4, long r5, String r7) {
        r(r0, r1, r2, r3, r4, r5, r7);
    }

    public static /* synthetic */ void l(Request r0, DefaultNetCallEventMonitor r1, a0 r2) {
        q(r0, r1, r2);
    }

    public static /* synthetic */ void m(Request r0, DefaultNetCallEventMonitor r1, a0 r2, String r3, boolean r4, Throwable r5, long r6) {
        s(r0, r1, r2, r3, r4, r5, r6);
    }

    public static final /* synthetic */ List n(DefaultNetCallEventMonitor r0) {
        return r0.b;
    }

    public static final /* synthetic */ List o(DefaultNetCallEventMonitor r0) {
        return r0.c;
    }

    private static final void p(Request r8, final DefaultNetCallEventMonitor r9, a0 r10, Throwable r11, long r12) {
        Intrinsics.checkNotNullParameter(r8, "$request");
        Intrinsics.checkNotNullParameter(r9, "this$0");
        Intrinsics.checkNotNullParameter(r10, "$context");
        String r13 = r8.M();
        String r0 = com.hiyo.grace.bridge.d.d(r13);
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L19;
        Iterator r14 = ((List) com.hago.kmmbase.l.d(r9.a, null, new DefaultNetCallEventMonitor$onHttpFailure$1$list$1(r9), 1, null)).iterator();
    L12:
        if (r14.hasNext() == false) goto L25;
        n0.a r1 = (n0.a) ((com.hago.kmmbase.p) r14.next()).a();
        if (r1 == null) goto L12;
        if (r11 != null) goto L17;
        Throwable r5 = new UnknownException(r11);
    L18:
        r1.m(r10, r13, r0, r5, r12);
        goto L12
    L17:
        r5 = r11;
        goto L18
    L25:
        return;
    L19:
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    private static final void q(Request r4, final DefaultNetCallEventMonitor r5, a0 r6) {
        Intrinsics.checkNotNullParameter(r4, "$request");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$context");
        String r7 = r4.M();
        String r0 = com.hiyo.grace.bridge.d.d(r7);
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L16;
        Iterator r8 = ((List) com.hago.kmmbase.l.d(r5.a, null, new DefaultNetCallEventMonitor$onHttpResponse$1$list$1(r5), 1, null)).iterator();
    L12:
        if (r8.hasNext() == false) goto L22;
        n0.a r1 = (n0.a) ((com.hago.kmmbase.p) r8.next()).a();
        if (r1 == null) goto L12;
        r1.b(r6, r7, r0);
        goto L12
    L22:
        return;
    L16:
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    private static final void r(Request r14, final DefaultNetCallEventMonitor r15, a0 r16, String r17, boolean r18, long r19, String r21) {
        Intrinsics.checkNotNullParameter(r14, "$request");
        Intrinsics.checkNotNullParameter(r15, "this$0");
        Intrinsics.checkNotNullParameter(r16, "$context");
        Intrinsics.checkNotNullParameter(r17, "$netLib");
        String r1 = r14.M();
        String r13 = com.hiyo.grace.bridge.d.d(r1);
        if (r13 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L16;
        Iterator r0 = ((List) com.hago.kmmbase.l.d(r15.a, null, new DefaultNetCallEventMonitor$onWsClose$1$list$1(r15), 1, null)).iterator();
    L12:
        if (r0.hasNext() == false) goto L22;
        n0.b r2 = (n0.b) ((com.hago.kmmbase.p) r0.next()).a();
        if (r2 == null) goto L12;
        r2.l(r16, r17, r13, r1, r18, r19, r21);
        goto L12
    L22:
        return;
    L16:
        return;
    L5:
        if (r13.length() == 0) goto L8;
        r3 = false;
        goto L9
    }

    private static final void s(Request r14, final DefaultNetCallEventMonitor r15, a0 r16, String r17, boolean r18, Throwable r19, long r20) {
        Intrinsics.checkNotNullParameter(r14, "$request");
        Intrinsics.checkNotNullParameter(r15, "this$0");
        Intrinsics.checkNotNullParameter(r16, "$context");
        Intrinsics.checkNotNullParameter(r17, "$netLib");
        String r1 = r14.M();
        String r13 = com.hiyo.grace.bridge.d.d(r1);
        if (r13 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L16;
        Iterator r0 = ((List) com.hago.kmmbase.l.d(r15.a, null, new DefaultNetCallEventMonitor$onWsFailure$1$list$1(r15), 1, null)).iterator();
    L12:
        if (r0.hasNext() == false) goto L22;
        n0.b r2 = (n0.b) ((com.hago.kmmbase.p) r0.next()).a();
        if (r2 == null) goto L12;
        r2.c(r16, r17, r13, r1, r18, r19, r20);
        goto L12
    L22:
        return;
    L16:
        return;
    L5:
        if (r13.length() == 0) goto L8;
        r3 = false;
        goto L9
    }

    private static final void t(Request r4, final DefaultNetCallEventMonitor r5, a0 r6, String r7) {
        Intrinsics.checkNotNullParameter(r4, "$request");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$context");
        Intrinsics.checkNotNullParameter(r7, "$netLib");
        String r8 = r4.M();
        String r0 = com.hiyo.grace.bridge.d.d(r8);
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L16;
        Iterator r9 = ((List) com.hago.kmmbase.l.d(r5.a, null, new DefaultNetCallEventMonitor$onWsOpen$1$list$1(r5), 1, null)).iterator();
    L12:
        if (r9.hasNext() == false) goto L22;
        n0.b r1 = (n0.b) ((com.hago.kmmbase.p) r9.next()).a();
        if (r1 == null) goto L12;
        r1.i(r6, r7, r0, r8);
        goto L12
    L22:
        return;
    L16:
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    @Override // com.hiyo.grace.n0
    public void a(@NotNull final a0 r9, @NotNull String r10, @NotNull final Request<?> r11, final long r12, @Nullable final Throwable r14) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "netLib");
        Intrinsics.checkNotNullParameter(r11, "request");
        c0 r13 = r9.queue();
        if (r13 == null) goto L6;
        r13.execute(new l(r11, this, r9, r14, r12));
        return;
    }

    @Override // com.hiyo.grace.n0
    public void b(@NotNull final a0 r3, @NotNull final n0.a r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "watcher");
        com.hago.kmmbase.l.b(this.a, null, new DefaultNetCallEventMonitor$unregisterWatcher$1(this, r4, r3), 1, null);
    }

    @Override // com.hiyo.grace.n0
    public void c(@NotNull final a0 r2, @NotNull String r3, @NotNull final Request<?> r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "netLib");
        Intrinsics.checkNotNullParameter(r4, "request");
        c0 r5 = r2.queue();
        if (r5 == null) goto L6;
        r5.execute(new m(r4, this, r2));
        return;
    }

    @Override // com.hiyo.grace.n0
    public void d(@NotNull final a0 r3, @NotNull final String r4, @NotNull final Request<?> r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "netLib");
        Intrinsics.checkNotNullParameter(r5, "request");
        c0 r0 = r3.queue();
        if (r0 == null) goto L6;
        r0.execute(new o(r5, this, r3, r4));
        return;
    }

    @Override // com.hiyo.grace.n0
    public void e(@NotNull final a0 r12, @NotNull final String r13, final boolean r14, @NotNull final Request<?> r15, final long r16, @Nullable final String r18) {
        Intrinsics.checkNotNullParameter(r12, "context");
        Intrinsics.checkNotNullParameter(r13, "netLib");
        Intrinsics.checkNotNullParameter(r15, "request");
        c0 r0 = r12.queue();
        if (r0 == null) goto L6;
        r0.execute(new p(r15, this, r12, r13, r14, r16, r18));
        return;
    }

    @Override // com.hiyo.grace.n0
    public void f(@NotNull final a0 r3, @NotNull final n0.a r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "watcher");
        com.hago.kmmbase.l.b(this.a, null, new DefaultNetCallEventMonitor$registerWatcher$1(this, r4, r3), 1, null);
    }

    @Override // com.hiyo.grace.n0
    public void g(@NotNull final a0 r3, @NotNull final n0.b r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "watcher");
        com.hago.kmmbase.l.b(this.a, null, new DefaultNetCallEventMonitor$registerWatcher$2(this, r4, r3), 1, null);
    }

    @Override // com.hiyo.grace.n0
    public void h(@NotNull final a0 r12, @NotNull final String r13, final boolean r14, @NotNull final Request<?> r15, final long r16, @Nullable final Throwable r18) {
        Intrinsics.checkNotNullParameter(r12, "context");
        Intrinsics.checkNotNullParameter(r13, "netLib");
        Intrinsics.checkNotNullParameter(r15, "request");
        c0 r0 = r12.queue();
        if (r0 == null) goto L6;
        r0.execute(new n(r15, this, r12, r13, r14, r18, r16));
        return;
    }
}
