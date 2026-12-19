package com.yy.hiyo.proto;

import android.content.Context;
import android.util.Log;
import com.hiyo.grace.Grace;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.joyy.hagorpc.RPCManager;
import com.joyy.hagorpc.WsStatus;
import com.squareup.wire.AndroidMessage;
import com.yy.base.utils.d1;
import com.yy.hiyo.proto.kmm.GraceNetworkClient;
import com.yy.hiyo.proto.notify.INotifyInterceptor;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class RPCManagerWrapper implements m0.b {

    @NotNull
    private static final kotlin.j A = null;

    @NotNull
    public static final RPCManagerWrapper a = null;

    @Nullable
    private static String b;

    @NotNull
    private static kotlinx.atomicfu.d c;

    @NotNull
    private static kotlinx.atomicfu.e<String> d;

    @NotNull
    private static kotlinx.atomicfu.e<String> e;

    @NotNull
    private static AtomicBoolean f;

    @NotNull
    private static kotlinx.atomicfu.e<com.yy.base.okhttp.websocket.a> g;

    @NotNull
    private static final kotlin.j h = null;

    @Nullable
    private static String i;

    @NotNull
    private static kotlinx.atomicfu.d j;

    @NotNull
    private static kotlinx.atomicfu.d k;

    @NotNull
    private static kotlinx.atomicfu.d l;

    @NotNull
    private static final AtomicBoolean m = null;

    @NotNull
    private static final AtomicInteger n = null;

    @NotNull
    private static final kotlin.j o = null;

    @Nullable
    private static GlobalBanInterface p;

    @NotNull
    private static final HashMap<com.yy.hiyo.proto.callback.h, a> q = null;

    @NotNull
    private static final HashMap<com.yy.hiyo.proto.notify.b<?>, com.joyy.hagorpc.n> r = null;

    @NotNull
    private static final CopyOnWriteArrayList<com.joyy.hagorpc.f> s = null;

    @NotNull
    private static final CopyOnWriteArrayList<WeakReference<INotifyInterceptor>> t = null;

    @NotNull
    private static final kotlin.j u = null;

    @NotNull
    private static final kotlin.j v = null;

    @NotNull
    private static final kotlin.j w = null;

    @NotNull
    private static final kotlin.j x = null;

    @NotNull
    private static final kotlin.j y = null;

    @NotNull
    private static final kotlin.j z = null;

    private static final class a implements com.joyy.hagorpc.o {

        @NotNull
        private final com.yy.hiyo.proto.callback.h a;

        public a(@NotNull com.yy.hiyo.proto.callback.h r2) {
            Intrinsics.checkNotNullParameter(r2, "actualListener");
            this.a = r2;
        }

        @Override // com.joyy.hagorpc.o
        public void a(@NotNull WsStatus r3, @Nullable Integer r4, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r3, "status");
            com.yy.hiyo.proto.callback.h r0 = this.a;
            String r1 = r.o().i();
            if (r4 == null) goto L5;
            int r6 = r4.intValue();
        L6:
            if (r5 != null) goto L8;
            r5 = "";
        L8:
            r0.a(r3, r1, r6, r5);
            return;
        L5:
            r6 = 0;
            goto L6
        }
    }

    public static final class b implements com.joyy.hagorpc.o {
        b() {
        }

        @Override // com.joyy.hagorpc.o
        public void a(@NotNull WsStatus r1, @Nullable Integer r2, @Nullable String r3) {
            Intrinsics.checkNotNullParameter(r1, "status");
            RPCManagerWrapper r4 = RPCManagerWrapper.a;
            if (r1 == WsStatus.CONNECT_FAIL) goto L6;
            r3 = null;
        L6:
            RPCManagerWrapper.x(r3);
        }
    }

    static {
        a = new RPCManagerWrapper();
        c = kotlinx.atomicfu.b.e(-1);
        d = kotlinx.atomicfu.b.g(null);
        e = kotlinx.atomicfu.b.g(null);
        f = new AtomicBoolean(false);
        g = kotlinx.atomicfu.b.g(null);
        h = kotlin.k.b(RPCManagerWrapper$mNotifyMonitor$2.INSTANCE);
        j = kotlinx.atomicfu.b.e(15000);
        k = kotlinx.atomicfu.b.e(0);
        l = kotlinx.atomicfu.b.e(0);
        m = new AtomicBoolean(false);
        n = new AtomicInteger(0);
        o = kotlin.k.b(RPCManagerWrapper$mHeartBeatMonitor$2.INSTANCE);
        q = new HashMap();
        r = new HashMap();
        s = new CopyOnWriteArrayList();
        t = new CopyOnWriteArrayList();
        u = kotlin.k.b(RPCManagerWrapper$mDataProvider$2.INSTANCE);
        v = kotlin.k.b(RPCManagerWrapper$mNetworkDelegate$2.INSTANCE);
        w = kotlin.k.b(RPCManagerWrapper$mMemoryDelegate$2.INSTANCE);
        x = kotlin.k.b(RPCManagerWrapper$mNotifyFrequencyDelegate$2.INSTANCE);
        y = kotlin.k.b(RPCManagerWrapper$mEventListener$2.INSTANCE);
        z = kotlin.k.b(RPCManagerWrapper$mRPCLogger$2.INSTANCE);
        A = kotlin.k.b(RPCManagerWrapper$mInternalQueueExecutor$2.INSTANCE);
    }

    private RPCManagerWrapper() {
    }

    private static final void A(com.yy.hiyo.proto.callback.h r3) {
        Intrinsics.checkNotNullParameter(r3, "$listener");
        a.F();
        HashMap<com.yy.hiyo.proto.callback.h, a> r0 = q;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (r0.containsKey(r3) == false) goto L8;
        monitor-exit(r0);
        return;
    L8:
        a r1 = new a(r3);     // Catch: Throwable -> L11
        RPCManager.d.o(r1);     // Catch: Throwable -> L11
        r0.put(r3, r1);     // Catch: Throwable -> L11
        Unit r4 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(r0);
    }

    @JvmStatic
    public static final void A0(long r1, @Nullable String r3) {
        e.c(r3);
        c.d(r1);
    }

    @JvmStatic
    public static final void B() {
        a.Q().execute(new e0());
    }

    @JvmStatic
    public static final void B0(@Nullable String r0) {
        i = r0;
    }

    private static final void C() {
        a.F();
        com.yy.base.logger.m.l("RPC", "changeToBackground", new Object[0]);
        RPCManager.d.D();
    }

    @JvmStatic
    public static final void C0(@Nullable String r1) {
        d.c(r1);
    }

    @JvmStatic
    public static final void D() {
        a.Q().execute(new v());
    }

    private static final void E() {
        a.F();
        com.yy.base.logger.m.l("RPC", "changeToForeground", new Object[0]);
        RPCManager.d.E();
    }

    private final void F() {
        if (f.compareAndSet(false, true) == false) goto L9;
        com.yy.base.logger.m.l("RPC", "init", new Object[0]);
        v0(GlobalBanInterface.f);
        Context r3 = com.yy.base.g.b;
        Grace r5 = com.yy.base.okhttp.g.r();
        Intrinsics.checkNotNullExpressionValue(r5, "getGrace()");
        com.joyy.hagorpc.u r0 = new com.joyy.hagorpc.u(r3, new GraceNetworkClient(r5));
        r0.w(3);
        r0.y(d1.g("wsclientgzip", true));
        r0.v(d1.g("reliable_broadcast", false));
        r0.x(d1.g("wsrequestresend", true));
        r0.t(S());
        r0.s(R());
        r0.u(T());
        r0.q(O());
        r0.r(a.V());
        r0.p(d1.g("key_rpc_backoff_switch", true));
        int r1 = d1.l("key_rpc_backoff_time", 0);
        if (r1 == 0) goto L7;
        r0.o(r1);
    L7:
        b r2 = new b();
        RPCManager r4 = RPCManager.d;
        r4.H(N(), r0);
        r4.o(r2);
        return;
    }

    private final WeakReference<INotifyInterceptor> G(INotifyInterceptor r6) {
        Iterator<WeakReference<INotifyInterceptor>> r0 = t.iterator();
        ArrayList r1 = null;
        WeakReference<INotifyInterceptor> r2 = null;
    L4:
        if (r0.hasNext() == false) goto L15;
        WeakReference<INotifyInterceptor> r3 = r0.next();
        if (r3 == null) goto L4;
        if (r3.get() == null) goto L9;
        if (r6 != r3.get()) goto L4;
        r2 = r3;
        goto L4
    L9:
        if (r1 != null) goto L11;
        r1 = new ArrayList();
    L11:
        r1.add(r3);
        goto L4
    L15:
        if (r1 == null) goto L17;
        t.removeAll(r1);
    L17:
        return r2;
    }

    @JvmStatic
    public static final void H(final boolean r2) {
        a.Q().execute(new u(r2));
    }

    private static final void I(boolean r3) {
        a.F();
        com.yy.base.logger.m.l("RPC", "connect", new Object[0]);
        RPCManager.d.d(r3);
    }

    @JvmStatic
    public static final void J() {
        a.Q().execute(new f0());
    }

    private static final void K() {
        a.F();
        com.yy.base.logger.m.l("RPC", "disconnect", new Object[0]);
        RPCManager.d.e();
    }

    @JvmStatic
    public static final long L() {
        return l.b();
    }

    @JvmStatic
    @NotNull
    public static final String M() {
        String r0 = b;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    private final com.joyy.hagorpc.i N() {
        return (com.joyy.hagorpc.i) u.getValue();
    }

    private final com.joyy.hagorpc.j O() {
        return (com.joyy.hagorpc.j) y.getValue();
    }

    private final com.yy.hiyo.proto.metric.a P() {
        return (com.yy.hiyo.proto.metric.a) o.getValue();
    }

    private final com.yy.base.taskexecutor.j Q() {
        return (com.yy.base.taskexecutor.j) A.getValue();
    }

    private final com.joyy.hagorpc.l R() {
        return (com.joyy.hagorpc.l) w.getValue();
    }

    private final com.joyy.hagorpc.m S() {
        return (com.joyy.hagorpc.m) v.getValue();
    }

    private final com.joyy.hagorpc.h T() {
        return (com.joyy.hagorpc.h) x.getValue();
    }

    private final com.yy.hiyo.proto.metric.b U() {
        return (com.yy.hiyo.proto.metric.b) h.getValue();
    }

    private final com.joyy.hagorpc.e V() {
        return (com.joyy.hagorpc.e) z.getValue();
    }

    @JvmStatic
    @Nullable
    public static final String W() {
        return d.b();
    }

    @JvmStatic
    @NotNull
    public static final String X() {
        return RPCManager.d.f();
    }

    @JvmStatic
    @Nullable
    public static final String Y() {
        return RPCManager.d.g();
    L4:
        return null;
    }

    @JvmStatic
    public static final long Z() {
        return k.b();
    }

    @JvmStatic
    @NotNull
    public static final WsStatus a0() {
        return RPCManager.d.k();
    }

    public static /* synthetic */ void b() {
        E();
    }

    @JvmStatic
    @Nullable
    public static final String b0() {
        return e.b();
    }

    public static /* synthetic */ void c(com.yy.hiyo.proto.callback.h r0) {
        m0(r0);
    }

    @JvmStatic
    public static final long c0() {
        return c.b();
    }

    public static /* synthetic */ void d() {
        K();
    }

    @JvmStatic
    public static final long d0() {
        return com.joyy.hagorpc.internal.f0.a.e();
    }

    public static /* synthetic */ void e(AndroidMessage r0, com.yy.hiyo.proto.callback.a r1) {
        q0(r0, r1);
    }

    @JvmStatic
    public static final int e0() {
        return n.get();
    }

    public static /* synthetic */ void f(com.yy.hiyo.proto.callback.h r0) {
        A(r0);
    }

    @JvmStatic
    @NotNull
    public static final String f0() {
        return RPCManager.d.m();
    L4:
        th = move-exception;
        com.yy.base.logger.m.d("RPC", "getWsUrl fail: " + Log.getStackTraceString(th), new Object[0]);
        return "";
    }

    public static /* synthetic */ void g(com.yy.hiyo.proto.notify.b r0) {
        j0(r0);
    }

    @JvmStatic
    public static final boolean g0() {
        return true;
    }

    public static /* synthetic */ void h(boolean r0) {
        I(r0);
    }

    @JvmStatic
    public static final void h0() {
        Iterator<T> r0 = s.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.joyy.hagorpc.f) r0.next()).onLowMemory();
        goto L4
    }

    public static /* synthetic */ void i(com.yy.hiyo.proto.notify.b r0) {
        z0(r0);
    }

    @JvmStatic
    public static final <T> void i0(@Nullable final com.yy.hiyo.proto.notify.b<T> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        a.Q().execute(new d0(r2));
    }

    public static /* synthetic */ void j(Integer r0) {
        x0(r0);
    }

    private static final void j0(com.yy.hiyo.proto.notify.b r8) {
        com.yy.base.logger.m.l("RPC", "registerNotify: fullMatch = " + r8.od(), new Object[0]);
        RPCManagerWrapper r0 = a;
        r0.F();
        HashMap<com.yy.hiyo.proto.notify.b<?>, com.joyy.hagorpc.n> r1 = r;
        monitor-enter(r1);
    L19:
        th = move-exception;
        throw th;
    L5:
        if (r1.containsKey(r8) == false) goto L9;
        com.yy.base.logger.m.w("RPC", "registerNotify notify: " + r8.h1() + " ignore, already register", new Object[0]);     // Catch: Throwable -> L19
        monitor-exit(r1);
        return;
    L9:
        m0 r2 = new m0(r8, r0);     // Catch: Throwable -> L19
        Long r3 = Long.valueOf(r8.Yz());     // Catch: Throwable -> L19
        if (r3.longValue() != 0) goto L13;
        r3 = null;
    L13:
        if (r8.od() == true) goto L15;
        RPCManager r4 = RPCManager.d;     // Catch: Throwable -> L19
        String r5 = r8.h1();     // Catch: Throwable -> L19
        Intrinsics.checkNotNullExpressionValue(r5, "notify.serviceName()");     // Catch: Throwable -> L19
        r4.s(r5, r3, r2);     // Catch: Throwable -> L19
    L16:
        r1.put(r8, r2);     // Catch: Throwable -> L19
        Unit r9 = Unit.a;     // Catch: Throwable -> L19
        monitor-exit(r1);
        return;
    L15:
        RPCManager r6 = RPCManager.d;     // Catch: Throwable -> L19
        String r7 = r8.h1();     // Catch: Throwable -> L19
        Intrinsics.checkNotNullExpressionValue(r7, "notify.serviceName()");     // Catch: Throwable -> L19
        r6.r(r7, r3, r2);     // Catch: Throwable -> L19
        goto L16
    }

    public static /* synthetic */ void k(byte[] r0, com.yy.hiyo.proto.callback.a r1, String r2, String r3) {
        r0(r0, r1, r2, r3);
    }

    @JvmStatic
    public static final void k0(@Nullable INotifyInterceptor r2) {
        if (r2 == null) goto L8;
        WeakReference<INotifyInterceptor> r3 = a.G(r2);
        if (r3 == null) goto L6;
        t.remove(r3);
    L6:
        com.yy.base.logger.m.b("RPC", "removeNotifyInterceptor current size: " + t.size(), new Object[0]);
        return;
    }

    public static /* synthetic */ void l(AndroidMessage r0, com.yy.hiyo.proto.rpc.a r1, com.yy.hiyo.proto.callback.a r2, boolean r3, String r4) {
        s0(r0, r1, r2, r3, r4);
    }

    @JvmStatic
    public static final void l0(@NotNull final com.yy.hiyo.proto.callback.h r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        a.Q().execute(new x(r2));
    }

    public static /* synthetic */ void m() {
        C();
    }

    private static final void m0(com.yy.hiyo.proto.callback.h r3) {
        Intrinsics.checkNotNullParameter(r3, "$listener");
        a.F();
        HashMap<com.yy.hiyo.proto.callback.h, a> r0 = q;
        monitor-enter(r0);
        a r4 = r0.remove(r3);     // Catch: Throwable -> L10
        if (r4 == null) goto L7;
        RPCManager r1 = RPCManager.d;     // Catch: Throwable -> L10
        Intrinsics.checkNotNullExpressionValue(r4, "it");     // Catch: Throwable -> L10
        r1.t(r4);     // Catch: Throwable -> L10
    L7:
        Unit r5 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(r0);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public static final /* synthetic */ kotlinx.atomicfu.d n() {
        return l;
    }

    @JvmStatic
    public static final <RES extends AndroidMessage<RES, ?>> void n0(@Nullable final RES r2, @NotNull final com.yy.hiyo.proto.callback.a<RES> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        a.Q().execute(new z(r2, r3));
    }

    public static final /* synthetic */ kotlinx.atomicfu.e o() {
        return g;
    }

    @JvmStatic
    public static final <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void o0(@Nullable final String r8, @Nullable final REQ r9, @NotNull final com.yy.hiyo.proto.rpc.a<REQ, RES> r10, @NotNull final com.yy.hiyo.proto.callback.a<RES> r11, final boolean r12) {
        Intrinsics.checkNotNullParameter(r10, "method");
        Intrinsics.checkNotNullParameter(r11, "callback");
        a.Q().execute(new y(r9, r10, r11, r12, r8));
    }

    public static final /* synthetic */ kotlinx.atomicfu.d p() {
        return j;
    }

    @JvmStatic
    public static final void p0(@NotNull final String r2, @NotNull final String r3, @Nullable final byte[] r4, @NotNull final com.yy.hiyo.proto.callback.a<byte[]> r5) {
        Intrinsics.checkNotNullParameter(r2, "sname");
        Intrinsics.checkNotNullParameter(r3, "method");
        Intrinsics.checkNotNullParameter(r5, "callback");
        a.Q().execute(new b0(r4, r5, r2, r3));
    }

    public static final /* synthetic */ com.yy.hiyo.proto.metric.a q(RPCManagerWrapper r0) {
        return r0.P();
    }

    private static final void q0(AndroidMessage r2, com.yy.hiyo.proto.callback.a r3) {
        Intrinsics.checkNotNullParameter(r3, "$callback");
        a.F();
        if (r2 == null) goto L8;
        k0 r0 = new k0(r2, r3);     // Catch: Exception -> L5
        RPCManager.d.w(r2.encode(), r0);     // Catch: Exception -> L5
        return;
    L8:
        throw new Exception("request proto is null");     // Catch: Exception -> L5
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("RPC", e);
        r3.f(false, "send to RPCManager error", 86);
    }

    public static final /* synthetic */ AtomicBoolean r() {
        return m;
    }

    private static final void r0(byte[] r2, com.yy.hiyo.proto.callback.a r3, String r4, String r5) {
        Intrinsics.checkNotNullParameter(r3, "$callback");
        Intrinsics.checkNotNullParameter(r4, "$sname");
        Intrinsics.checkNotNullParameter(r5, "$method");
        a.F();
        if (r2 == null) goto L8;
        o0 r0 = new o0(r2, r3);     // Catch: Exception -> L5
        RPCManager.d.v(r4, r5, r2, r0);     // Catch: Exception -> L5
        return;
    L8:
        throw new Exception("request bytes is null");     // Catch: Exception -> L5
    L5:
        e = move-exception;
        com.yy.base.logger.m.c("RPC", "send to RPCManager error", e, new Object[0]);
        r3.f(false, "request send error", 86);
    }

    public static final /* synthetic */ CopyOnWriteArrayList s() {
        return s;
    }

    private static final void s0(AndroidMessage r7, com.yy.hiyo.proto.rpc.a r8, com.yy.hiyo.proto.callback.a r9, boolean r10, String r11) {
        Intrinsics.checkNotNullParameter(r8, "$method");
        Intrinsics.checkNotNullParameter(r9, "$callback");
        a.F();
        if (r7 == null) goto L8;
        n0 r0 = new n0(r8, r7, r9, r10, p);     // Catch: Exception -> L5
        RPCManager r1 = RPCManager.d;     // Catch: Exception -> L5
        String r2 = r8.a;     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "method.sName");     // Catch: Exception -> L5
        r1.u(r2, r8.b(), r11, r7.encode(), r0);     // Catch: Exception -> L5
        return;
    L8:
        throw new Exception("request proto is null");     // Catch: Exception -> L5
    L5:
        e = move-exception;
        com.yy.base.logger.m.c("RPC", "send to RPCManager error", e, new Object[0]);
        r9.f(false, "request send error", 86);
    }

    public static final /* synthetic */ com.yy.hiyo.proto.metric.b t(RPCManagerWrapper r0) {
        return r0.U();
    }

    @JvmStatic
    public static final void t0(@NotNull com.yy.base.okhttp.websocket.a r1) {
        Intrinsics.checkNotNullParameter(r1, "delegate");
        g.c(r1);
    }

    public static final /* synthetic */ String u() {
        return i;
    }

    @JvmStatic
    public static final void u0(boolean r1) {
        m.set(r1);
    }

    public static final /* synthetic */ kotlinx.atomicfu.d v() {
        return k;
    }

    public static final /* synthetic */ AtomicInteger w() {
        return n;
    }

    @JvmStatic
    public static final void w0(@Nullable final Integer r2) {
        a.Q().execute(new w(r2));
    }

    public static final /* synthetic */ void x(String r0) {
        b = r0;
    }

    private static final void x0(Integer r3) {
        a.F();
        com.yy.base.logger.m.l("RPC", "triggerHeartbeat", new Object[0]);
        RPCManager.d.y(r3);
    }

    @JvmStatic
    public static final void y(@Nullable INotifyInterceptor r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (com.yy.base.g.f == false) goto L11;
        if (r2.getClass().isAnonymousClass() == false) goto L11;
        throw new RuntimeException("notify 拦截器不能是匿名类");
    L11:
        if (a.G(r2) != null) goto L13;
        t.add(new WeakReference(r2));
    L13:
        com.yy.base.logger.m.b("RPC", "addNotifyInterceptor current size: " + t.size(), new Object[0]);
    }

    @JvmStatic
    public static final <T> void y0(@Nullable final com.yy.hiyo.proto.notify.b<T> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        a.Q().execute(new c0(r2));
    }

    @JvmStatic
    public static final void z(@NotNull final com.yy.hiyo.proto.callback.h r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        a.Q().execute(new a0(r2));
    }

    private static final void z0(com.yy.hiyo.proto.notify.b r8) {
        a.F();
        HashMap<com.yy.hiyo.proto.notify.b<?>, com.joyy.hagorpc.n> r0 = r;
        monitor-enter(r0);
        com.joyy.hagorpc.n r1 = r0.remove(r8);     // Catch: Throwable -> L16
        if (r1 == null) goto L13;
        Long r2 = Long.valueOf(r8.Yz());     // Catch: Throwable -> L16
        if (r2.longValue() != 0) goto L10;
        r2 = null;
    L10:
        if (r8.od() == true) goto L12;
        RPCManager r3 = RPCManager.d;     // Catch: Throwable -> L16
        String r9 = r8.h1();     // Catch: Throwable -> L16
        Intrinsics.checkNotNullExpressionValue(r9, "notify.serviceName()");     // Catch: Throwable -> L16
        Intrinsics.checkNotNullExpressionValue(r1, "it");     // Catch: Throwable -> L16
        r3.A(r9, r2, r1);     // Catch: Throwable -> L16
        goto L13
    L12:
        RPCManager r4 = RPCManager.d;     // Catch: Throwable -> L16
        String r10 = r8.h1();     // Catch: Throwable -> L16
        Intrinsics.checkNotNullExpressionValue(r10, "notify.serviceName()");     // Catch: Throwable -> L16
        Intrinsics.checkNotNullExpressionValue(r1, "it");     // Catch: Throwable -> L16
        r4.z(r10, r2, r1);     // Catch: Throwable -> L16
    L13:
        Unit r11 = Unit.a;     // Catch: Throwable -> L16
        monitor-exit(r0);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.proto.m0.b
    public boolean a(@NotNull Object r9, @Nullable com.joyy.hagorpc.a0 r10, @NotNull INotifyInterceptor.a r11) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r11, "notifyReplay");
        if ((r9 instanceof AndroidMessage) == true) goto L5;
        return false;
    L5:
        Iterator<WeakReference<INotifyInterceptor>> r0 = t.iterator();
        ArrayList r3 = null;
        ArrayList r4 = null;
    L7:
        if (r0.hasNext() == false) goto L24;
        WeakReference<INotifyInterceptor> r5 = r0.next();
        if (r5 == null) goto L11;
        INotifyInterceptor r6 = r5.get();
    L12:
        if (r6 == null) goto L7;
        INotifyInterceptor.Opt r7 = r6.H7(r10, (AndroidMessage) r9, r11);
        if (r7 == INotifyInterceptor.Opt.INTERCEPT) goto L15;
        if (r7 != INotifyInterceptor.Opt.NON_INTERCEPT) goto L7;
        if (r4 != null) goto L22;
        r4 = new ArrayList();
    L22:
        r4.add(r6);
        goto L7
    L15:
        if (r3 != null) goto L17;
        r3 = new ArrayList();
    L17:
        r3.add(r6);
        goto L7
    L11:
        r6 = null;
        goto L12
    L24:
        if (r3 != null) goto L26;
    L29:
        boolean r12 = true;
    L30:
        if (r12 == true) goto L48;
        if (r4 != null) goto L33;
    L36:
        boolean r13 = true;
    L37:
        if (r13 == true) goto L48;
        StringBuilder r14 = new StringBuilder("不同的拦截器处理结果不一致，请检查!!! ");
        r14.append("拦截：");
        Iterator r15 = r3.iterator();
    L40:
        if (r15.hasNext() == false) goto L42;
        r14.append(((INotifyInterceptor) r15.next()).getClass().getName());
        r14.append(";");
        goto L40
    L42:
        r14.append(" 不拦截：");
        Iterator r16 = r4.iterator();
    L44:
        if (r16.hasNext() == false) goto L46;
        r14.append(((INotifyInterceptor) r16.next()).getClass().getName());
        r14.append(";");
        goto L44
    L46:
        com.yy.base.logger.m.d("RPC", r14.toString(), new Object[0]);
        return true;
    L33:
        if (r4.isEmpty() == true) goto L36;
        r13 = false;
    L48:
        if (r3 != null) goto L50;
    L53:
        boolean r17 = true;
    L54:
        if (r17 == true) goto L56;
        return true;
    L56:
        return false;
    L50:
        if (r3.isEmpty() == true) goto L53;
        r17 = false;
        goto L54
    L26:
        if (r3.isEmpty() == true) goto L29;
        r12 = false;
        goto L30
    }

    public final void v0(@Nullable GlobalBanInterface r1) {
        p = r1;
    }
}
