package com.joyy.hagorpc;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.joyy.hagorpc.birdge.ExecutorBridge;
import com.joyy.hagorpc.internal.RPCCore;
import com.joyy.hagorpc.internal.n0;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public abstract class BaseManager {

    @NotNull
    private final String a;

    @NotNull
    private final CopyOnWriteArrayList<o> b;

    @NotNull
    private final kotlin.j c;

    @Metadata
    public static final class a implements com.joyy.hagorpc.internal.j.a {
        final /* synthetic */ q a;

        a(q r1) {
            this.a = r1;
        }

        public static /* synthetic */ void f(q r0, s r1) {
            g(r0, r1);
        }

        private static final void g(q r1, s r2) {
            Intrinsics.checkNotNullParameter(r2, "$response");
            if (r1 == null) goto L6;
            r1.e(r2);
            return;
        }

        @Override // com.joyy.hagorpc.internal.j.a
        public long a() {
            q r0 = this.a;
            if (r0 != null) goto L7;
            return 10000;
        L7:
            return r0.a();
        }

        @Override // com.joyy.hagorpc.internal.j.a
        public void b(@NotNull r r2) {
            Intrinsics.checkNotNullParameter(r2, HiAnalyticsConstant.Direction.REQUEST);
            q r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r2);
            return;
        }

        @Override // com.joyy.hagorpc.internal.j.a
        public boolean c(@NotNull RPCCallException r3) {
            Intrinsics.checkNotNullParameter(r3, "error");
            q r0 = this.a;
            if (r0 == null) goto L5;
            boolean r1 = r0.c(r3);
        L6:
            if (r1 == true) goto L8;
            return false;
        L8:
            if (r3.canRetry() == false) goto L12;
            return true;
        L12:
            return false;
        L5:
            r1 = false;
            goto L6
        }

        @Override // com.joyy.hagorpc.internal.j.a
        public boolean d() {
            q r0 = this.a;
            if (r0 != null) goto L7;
            return false;
        L7:
            return r0.d();
        }

        @Override // com.joyy.hagorpc.internal.j.a
        public void e(@NotNull final s r4) {
            Intrinsics.checkNotNullParameter(r4, "response");
            q r0 = this.a;
            boolean r1 = false;
            if (r0 != null) goto L5;
        L7:
            if (r1 == true) goto L9;
            k r2 = ExecutorBridge.a.d();
            final q r3 = this.a;
            r2.execute(new b(r3, r4));
            return;
        L9:
            this.a.e(r4);
            return;
        L5:
            if (r0.f() == true) goto L7;
            r1 = true;
            goto L7
        }

        @Override // com.joyy.hagorpc.internal.j.a
        public boolean needToken() {
            q r0 = this.a;
            if (r0 != null) goto L7;
            return true;
        L7:
            return r0.needToken();
        }
    }

    public BaseManager() {
        this.a = "RPCManager";
        this.b = new CopyOnWriteArrayList();
        this.c = kotlin.k.b(new BaseManager$mConnectCallback$2(this));
    }

    public static /* synthetic */ void a(List r0, WsStatus r1, Integer r2, String r3) {
        c(r0, r1, r2, r3);
    }

    private static final void c(List r1, WsStatus r2, Integer r3, String r4) {
        Intrinsics.checkNotNullParameter(r1, "$listenerList");
        Intrinsics.checkNotNullParameter(r2, "$status");
        Iterator r5 = r1.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        ((o) r5.next()).a(r2, r3, r4);
        goto L4
    }

    private final com.joyy.hagorpc.internal.j.b i() {
        return (com.joyy.hagorpc.internal.j.b) this.c.getValue();
    }

    private final Long j(Object r3) {
        if ((r3 instanceof Long) == false) goto L6;
        return (Long) r3;
    L6:
        if ((r3 instanceof Integer) == true) goto L11;
        return null;
    L11:
        return Long.valueOf(((Number) r3).intValue());
    }

    private final com.joyy.hagorpc.internal.j.a x(q r2) {
        return new a(r2);
    }

    public void A(@NotNull String r4, @Nullable Object r5, @NotNull n r6) {
        Intrinsics.checkNotNullParameter(r4, "sname");
        Intrinsics.checkNotNullParameter(r6, "notify");
        RPCCore.a.A0(new n0(r4, j(r5), false), r6);
    }

    protected final void b(@NotNull final WsStatus r5, @Nullable final Integer r6, @Nullable final String r7) {
        Intrinsics.checkNotNullParameter(r5, "status");
        h().d(this.a, "update state: " + r5 + ", reasonCode: " + r6 + ", reasonInfo: " + r7);
        final List r0 = kotlin.collections.r.U0(this.b);
        ExecutorBridge.a.d().execute(new com.joyy.hagorpc.a(r0, r5, r6, r7));
    }

    public final void d(boolean r3) {
        RPCCore.a.v0(r3, i());
    }

    public final void e() {
        RPCCore.a.x0();
    }

    @NotNull
    public final String f() {
        return RPCCore.a.L();
    }

    @NotNull
    public final String g() {
        return RPCCore.a.q0();
    }

    @NotNull
    protected abstract e h();

    @NotNull
    public final WsStatus k() {
        return RPCCore.a.V();
    }

    @NotNull
    protected final String l() {
        return this.a;
    }

    @NotNull
    public final String m() {
        return RPCCore.a.W();
    }

    public final void n(@NotNull com.joyy.hagorpc.internal.k r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        RPCCore.a.c0(r2);
    }

    public void o(@NotNull o r4) {
        Intrinsics.checkNotNullParameter(r4, "listener");
        h().c(this.a, "listenStatus");
        if (this.b.contains(r4) == true) goto L5;
        this.b.add(r4);
    L5:
        e r5 = h();
        if (r5.isDebuggable() == false) goto L9;
        r5.c(this.a, "stateListenerList size: " + this.b.size());
        return;
    }

    @NotNull
    protected abstract b0 p(@NotNull String r1, @Nullable String r2, @Nullable String r3, @NotNull byte[] r4);

    @NotNull
    protected abstract b0 q(@NotNull byte[] r1);

    public void r(@NotNull String r4, @Nullable Object r5, @NotNull n r6) {
        Intrinsics.checkNotNullParameter(r4, "sname");
        Intrinsics.checkNotNullParameter(r6, "notify");
        RPCCore.a.n0(new n0(r4, j(r5), true), r6);
    }

    public void s(@NotNull String r4, @Nullable Object r5, @NotNull n r6) {
        Intrinsics.checkNotNullParameter(r4, "sname");
        Intrinsics.checkNotNullParameter(r6, "notify");
        RPCCore.a.n0(new n0(r4, j(r5), false), r6);
    }

    public void t(@NotNull o r4) {
        Intrinsics.checkNotNullParameter(r4, "listener");
        h().c(this.a, "removeListenStatus");
        this.b.remove(r4);
        e r5 = h();
        if (r5.isDebuggable() == false) goto L6;
        r5.c(this.a, "stateListenerList size: " + this.b.size());
        return;
    }

    public void u(@NotNull String r2, @Nullable String r3, @Nullable String r4, @NotNull byte[] r5, @Nullable q r6) {
        Intrinsics.checkNotNullParameter(r2, "sname");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        RPCCore.a.b(p(r2, r3, r4, r5), x(r6));
    }

    public void v(@NotNull String r3, @Nullable String r4, @NotNull byte[] r5, @Nullable q r6) {
        Intrinsics.checkNotNullParameter(r3, "sname");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        RPCCore.a.b(p(r3, r4, null, r5), x(r6));
    }

    public void w(@NotNull byte[] r2, @Nullable q r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        RPCCore.a.b(q(r2), x(r3));
    }

    public void y(@Nullable Integer r2) {
        RPCCore.a.z0(r2);
    }

    public void z(@NotNull String r4, @Nullable Object r5, @NotNull n r6) {
        Intrinsics.checkNotNullParameter(r4, "sname");
        Intrinsics.checkNotNullParameter(r6, "notify");
        RPCCore.a.A0(new n0(r4, j(r5), true), r6);
    }
}
