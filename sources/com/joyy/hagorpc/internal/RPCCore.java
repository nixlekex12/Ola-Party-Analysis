package com.joyy.hagorpc.internal;

import com.joyy.hagorpc.INetworkClient;
import com.joyy.hagorpc.MSGTYPE;
import com.joyy.hagorpc.RPCCallException;
import com.joyy.hagorpc.RPCPacketV2;
import com.joyy.hagorpc.WsStatus;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class RPCCore implements j, com.joyy.hagorpc.g {

    @NotNull
    private static final kotlin.j A = null;

    @Nullable
    private static String B;

    @NotNull
    private static final kotlin.j C = null;

    @NotNull
    public static final RPCCore a = null;

    @NotNull
    private static final long[] b = null;

    @NotNull
    private static final kotlinx.atomicfu.d c = null;
    private static k d;

    @NotNull
    private static final kotlin.j e = null;

    @NotNull
    private static final kotlin.j f = null;

    @NotNull
    private static final com.hago.kmmbase.k g = null;

    @Nullable
    private static INetworkClient.a h;

    @NotNull
    private static final kotlinx.atomicfu.e<WsStatus> i = null;

    @NotNull
    private static final kotlinx.atomicfu.a j = null;

    @NotNull
    private static final kotlinx.atomicfu.a k = null;

    @NotNull
    private static final kotlinx.atomicfu.a l = null;

    @NotNull
    private static final kotlinx.atomicfu.d m = null;

    @NotNull
    private static final kotlinx.atomicfu.d n = null;

    @NotNull
    private static final kotlinx.atomicfu.c o = null;

    @NotNull
    private static final kotlinx.atomicfu.e<String> p = null;

    @NotNull
    private static final kotlinx.atomicfu.e<String> q = null;

    @NotNull
    private static final kotlinx.atomicfu.e<String> r = null;

    @NotNull
    private static final kotlin.j s = null;

    @NotNull
    private static final kotlinx.atomicfu.c t = null;

    @NotNull
    private static final LinkedHashMap<Long, RPCRequest> u = null;

    @NotNull
    private static final kotlinx.atomicfu.e<String> v = null;

    @NotNull
    private static final kotlinx.atomicfu.a w = null;

    @NotNull
    private static final Runnable x = null;

    @Nullable
    private static j0 y;

    @NotNull
    private static final kotlin.j z = null;

    static {
        a = new RPCCore();
        b = new long[]{500, 1000, 3000, 5000, 8000, 12000};
        c = kotlinx.atomicfu.b.e(0);
        e = kotlin.k.b(RPCCore$mWsCallbackProxy$2.INSTANCE);
        f = kotlin.k.b(RPCCore$mRequestInterceptor$2.INSTANCE);
        g = new com.hago.kmmbase.k();
        i = kotlinx.atomicfu.b.g(WsStatus.CONNECT_NONE);
        j = kotlinx.atomicfu.b.a(false);
        k = kotlinx.atomicfu.b.a(false);
        l = kotlinx.atomicfu.b.a(false);
        m = kotlinx.atomicfu.b.e(-1);
        n = kotlinx.atomicfu.b.e(com.hago.kmmbase.o.a.a());
        o = kotlinx.atomicfu.b.c(0);
        p = kotlinx.atomicfu.b.g(null);
        q = kotlinx.atomicfu.b.g(null);
        r = kotlinx.atomicfu.b.g(null);
        s = kotlin.k.b(RPCCore$mReconnectTask$2.INSTANCE);
        t = kotlinx.atomicfu.b.c(0);
        u = new LinkedHashMap();
        v = kotlinx.atomicfu.b.g("");
        w = kotlinx.atomicfu.b.a(false);
        x = new s();
        z = kotlin.k.b(RPCCore$mStatWebSocketListener$2.INSTANCE);
        A = kotlin.k.b(RPCCore$mHeartBeatTask$2.INSTANCE);
        C = kotlin.k.b(RPCCore$mRequestAction$2.INSTANCE);
    }

    private RPCCore() {
    }

    public static final /* synthetic */ long A(RPCCore r2) {
        return r2.k0();
    }

    public static final /* synthetic */ void B(String r0) {
        B = r0;
    }

    public static final /* synthetic */ void C(j0 r0) {
        y = r0;
    }

    public static final /* synthetic */ void D(INetworkClient.a r0) {
        h = r0;
    }

    private final void E() {
        P().cancel();
    }

    private final boolean H() {
        return ((Boolean) com.hago.kmmbase.l.d(g, null, RPCCore$checkConnected$1.INSTANCE, 1, null)).booleanValue();
    }

    private final boolean I() {
        if (l.c() == false) goto L15;
        String r0 = v.b();
        k r2 = d;
        if (r2 != null) goto L9;
        Intrinsics.x("mContext");
        r2 = null;
    L9:
        if (Intrinsics.c(r0, r2.c()) == false) goto L11;
    L13:
        return false;
    L11:
        if (i.b() != WsStatus.CONNECT_FAIL) goto L13;
        return true;
    L15:
        return true;
    }

    private final void J(long r6, String r8) {
        k r0 = d;
        k r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mContext");
        r0 = null;
    L5:
        int r2 = r0.m();
        k r3 = d;
        if (r3 != null) goto L8;
        Intrinsics.x("mContext");
    L9:
        String r4 = r1.c();
        if (r2 == (-1)) goto L18;
        kotlinx.atomicfu.c r5 = t;
        if (r5.e() < r2) goto L18;
        if (r2 <= 0) goto L16;
        T().b(r4);
        com.joyy.hagorpc.birdge.b r7 = com.joyy.hagorpc.birdge.b.a;
        StringBuilder r9 = new StringBuilder();
        r9.append("connect failed after try max times: ");
        r9.append(r5);
    L17:
        r7.c("RPCCore", r9.toString());
        return;
    L16:
        r7 = com.joyy.hagorpc.birdge.b.a;
        r9 = new StringBuilder();
        r9.append("tryReconnect failed, the status wrong ");
        r9.append(i);
    L18:
        com.joyy.hagorpc.birdge.b.a.c("RPCCore", "tryReconnect url: " + r4 + ", delay: " + r6);
        K(r8, r6);
        return;
    L8:
        r1 = r3;
        goto L9
    }

    private final void K(String r2, long r3) {
        r.c(r2);
        P().cancel();
        P().a(r3);
    }

    private final HeartBeatTask N() {
        return (HeartBeatTask) A.getValue();
    }

    private final INetworkClient O() {
        k r0 = d;
        if (r0 != null) goto L5;
        Intrinsics.x("mContext");
        r0 = null;
    L5:
        INetworkClient r1 = r0.e();
        if (r1 == null) goto L9;
        return r1;
    L9:
        throw new RuntimeException("please provider network client");
    }

    private final l P() {
        return (l) s.getValue();
    }

    private final m Q() {
        return (m) C.getValue();
    }

    private final com.joyy.hagorpc.e0 R() {
        return (com.joyy.hagorpc.e0) f.getValue();
    }

    private final k0 S() {
        return (k0) z.getValue();
    }

    private final WsCallbackProxy T() {
        return (WsCallbackProxy) e.getValue();
    }

    private final void X() {
        if (l.a(true, false) == false) goto L17;
        N().m();
        o0();
        E();
        kotlinx.atomicfu.e<WsStatus> r0 = i;
        if (r0.b() != WsStatus.CONNECTING) goto L7;
    L8:
        r0.c(WsStatus.CONNECT_NONE);
    L9:
        kotlinx.atomicfu.c r1 = o;
        r1.a(0, 1000);
        kotlinx.atomicfu.e<String> r2 = p;
        r2.a(null, "close by myself");
        t0("销毁连接");
        WsCallbackProxy r4 = T();
        k r5 = d;
        if (r5 != null) goto L12;
        Intrinsics.x("mContext");
        r5 = null;
    L12:
        String r6 = r5.c();
        int r3 = r1.e();
        String r7 = r2.b();
        if (r7 != null) goto L15;
        r7 = "unknown";
    L15:
        r4.a(r6, r3, r7, true);
        T().A(null);
        S().j();
        return;
    L7:
        if (r0.b() != WsStatus.CONNECT_SUCCESS) goto L9;
    }

    private final void Y(String r1, int r2, String r3) {
        o.g(r2);
        p.c(r3);
        X();
    }

    private final void Z(String r4, int r5, String r6, boolean r7) {
        String r0 = "服务器连接失败: " + r5 + ' ' + r6;
        i.c(WsStatus.CONNECT_FAIL);
        t0(r0);
        refresh(r0);
        T().a(r4, r5, r6, r7);
    }

    private final void a0(j.b r4) {
        if (l.a(false, true) == false) goto L9;
        i0();
        boolean r0 = com.joyy.hagorpc.birdge.c.a.a().b();
        k.d(r0);
        o.g(0);
        p.c(null);
        T().A(r4);
        if (r0 == false) goto L7;
        u0("打开");
        return;
    L7:
        com.joyy.hagorpc.birdge.b.a.b("RPCCore", "打开失败，网络未连接");
        return;
    }

    public static /* synthetic */ void c(boolean r0) {
        e0(r0);
    }

    public static /* synthetic */ void d() {
        y0();
    }

    private final void d0(final boolean r5) {
        l.a.a(new p0("foregroundChange", new v(r5)), 0, 1, null);
    }

    public static /* synthetic */ void e() {
        j0();
    }

    private static final void e0(boolean r11) {
        long r0 = com.hago.kmmbase.o.a.a();
        Iterator<RPCRequest> r2 = a.p0().iterator();
    L3:
        String r6 = "_fore";
        if (r2.hasNext() == false) goto L10;
        RPCRequest r3 = r2.next();
        long r8 = r0 - r3.m();
        StringBuilder r10 = new StringBuilder();
        if (r11 == true) goto L9;
        r6 = "_back";
    L9:
        r10.append(r6);
        r10.append('(');
        r10.append(r8);
        r10.append(')');
        r3.e(r10.toString());
        goto L3
    L10:
        StringBuilder r4 = new StringBuilder();
        if (r11 == true) goto L14;
        r6 = "_back";
    L14:
        r4.append(r6);
        r4.append('(');
        kotlinx.atomicfu.d r12 = n;
        r4.append(r0 - r12.b());
        r4.append(')');
        String r5 = r4.toString();
        com.joyy.hagorpc.birdge.b.a.a("RPCCore", "stat foreground change: " + r5);
        r12.d(r0);
    }

    public static /* synthetic */ void f(boolean r0, j.b r1) {
        w0(r0, r1);
    }

    private final void f0(String r10) {
        if (l.c() == false) goto L28;
        int r0 = o.e();
        if (r0 == 0) goto L10;
        com.joyy.hagorpc.birdge.b r11 = com.joyy.hagorpc.birdge.b.a;
        String r1 = "disconnectReason is " + r0 + ", stop reconnecting";
    L7:
        r11.c("RPCCore", r1);
        return;
    L10:
        if (k.c() == true) goto L12;
        r11 = com.joyy.hagorpc.birdge.b.a;
        r1 = "as the network is invalid, stop reconnecting";
        goto L7
    L12:
        long r2 = com.hago.kmmbase.o.a.a();
        kotlinx.atomicfu.d r3 = m;
        long r4 = r3.b();
        long r5 = Math.abs(r2 - r4);
        if (r4 <= 0) goto L26;
        k r6 = d;
        k r7 = null;
        if (r6 != null) goto L17;
        Intrinsics.x("mContext");
        r6 = null;
    L17:
        k r8 = d;
        if (r8 != null) goto L20;
        Intrinsics.x("mContext");
    L22:
        if (r6.i(r7.c()) == true) goto L26;
        if (r5 <= 180000) goto L26;
        r11 = com.joyy.hagorpc.birdge.b.a;
        r1 = "tryReconnect mBackgroundTime: " + r3.b() + ", stay background: " + r5 + ", exceed BACKGROUND_MAX_TIME_RECONNECT： 180000";
        goto L7
    L20:
        r7 = r8;
    L26:
        t0("先销毁上一个连接，" + r10);
        t.f();
        u0(r10);
        return;
    }

    public static /* synthetic */ void g(com.joyy.hagorpc.b0 r0, j.a r1) {
        s0(r0, r1);
    }

    public static final /* synthetic */ void h(RPCCore r0) {
        r0.E();
    }

    public static final /* synthetic */ boolean i(RPCCore r0) {
        return r0.H();
    }

    private final void i0() {
        com.joyy.hagorpc.birdge.c.a.a().a(this);
    }

    public static final /* synthetic */ k j() {
        return d;
    }

    private static final void j0() {
        com.joyy.hagorpc.birdge.b.a.a("RPCCore", "connect success, reset connect count");
        t.g(0);
    }

    public static final /* synthetic */ HeartBeatTask k(RPCCore r0) {
        return r0.N();
    }

    private final long k0() {
        return c.c();
    }

    public static final /* synthetic */ kotlinx.atomicfu.e l() {
        return v;
    }

    public static final /* synthetic */ kotlinx.atomicfu.e m() {
        return q;
    }

    private final long m0() {
        int r0 = t.e();
        long[] r1 = b;
        int r2 = r0 % r1.length;
        if (r1.length <= r2) goto L5;
        long r3 = r1[r2];
        long r5 = (long) ((kotlin.random.d.a(com.hago.kmmbase.c.a.a()).nextDouble() * ((double) 500)) * ((double) r0));
    L6:
        com.joyy.hagorpc.birdge.b r4 = com.joyy.hagorpc.birdge.b.a;
        StringBuilder r7 = new StringBuilder();
        r7.append("reconnectInterval spend: ");
        r7.append(r3);
        r7.append(", random: ");
        r7.append(r5);
        r7.append(", maxConnect: ");
        k r8 = d;
        if (r8 != null) goto L9;
        Intrinsics.x("mContext");
        r8 = null;
    L9:
        r7.append(r8.m());
        r7.append(", reconnect: ");
        r7.append(r0);
        r7.append(", rc: ");
        r7.append(r2);
        r4.b("RPCCore", r7.toString());
        return r3 + r5;
    L5:
        r3 = 500;
        r5 = 0;
        goto L6
    }

    public static final /* synthetic */ com.hago.kmmbase.k n() {
        return g;
    }

    public static final /* synthetic */ INetworkClient o(RPCCore r0) {
        return r0.O();
    }

    private final void o0() {
        com.joyy.hagorpc.birdge.c.a.a().c(this);
    }

    public static final /* synthetic */ Runnable p() {
        return x;
    }

    public static final /* synthetic */ kotlinx.atomicfu.e q() {
        return r;
    }

    public static final /* synthetic */ com.joyy.hagorpc.e0 r(RPCCore r0) {
        return r0.R();
    }

    private final void r0(RPCPacketV2 r13, boolean r14, String r15, j.a r16) {
        k r0 = d;
        k r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mContext");
        k r4 = null;
    L6:
        m r5 = Q();
        k r2 = d;
        if (r2 != null) goto L9;
        Intrinsics.x("mContext");
        r2 = null;
    L9:
        String r7 = r2.c();
        k r3 = d;
        if (r3 != null) goto L12;
        Intrinsics.x("mContext");
    L13:
        new RPCRequest(r4, r5, r1.p(), r7, r13, r15, r16, r14).B();
        return;
    L12:
        r1 = r3;
        goto L13
    L5:
        r4 = r0;
        goto L6
    }

    public static final /* synthetic */ LinkedHashMap s() {
        return u;
    }

    private static final void s0(com.joyy.hagorpc.b0 r27, j.a r28) {
        Intrinsics.checkNotNullParameter(r27, "$packetFactory");
        Intrinsics.checkNotNullParameter(r28, "$callback");
        RPCPacketV2 r1 = r27.a();
        boolean r3 = r27.c();
        if (r1 != null) goto L8;
        com.joyy.hagorpc.birdge.b.a.b("RPCCore", "parse inner v2 error");
        k r2 = d;
        if (r2 != null) goto L7;
        Intrinsics.x("mContext");
        r2 = null;
    L7:
        r28.c(new RPCCallException(new com.joyy.hagorpc.r(r2.c(), 0, 0, "", "", 0, 0, 0, 0, 0, false, ""), false, false, "parse inner v2 error", 86, null));
        return;
    L8:
        a.r0(r1, r3, r27.b(), r28);
    }

    public static final /* synthetic */ k0 t(RPCCore r0) {
        return r0.S();
    }

    private final void t0(final String r4) {
        com.hago.kmmbase.l.b(g, null, new RPCCore$sendClose$1(r4), 1, null);
    }

    public static final /* synthetic */ INetworkClient.a u() {
        return h;
    }

    private final void u0(final String r4) {
        com.hago.kmmbase.l.b(g, null, new RPCCore$sendConnect$1(r4), 1, null);
    }

    public static final /* synthetic */ WsCallbackProxy v(RPCCore r0) {
        return r0.T();
    }

    public static final /* synthetic */ kotlinx.atomicfu.e w() {
        return i;
    }

    private static final void w0(boolean r1, j.b r2) {
        Intrinsics.checkNotNullParameter(r2, "$callback");
        if (r1 == false) goto L6;
        RPCCore r3 = a;
    L5:
        r3.X();
        r3.a0(r2);
        return;
    L6:
        r3 = a;
        if (r3.I() == true) goto L5;
    }

    public static final /* synthetic */ void x(RPCCore r0, String r1, int r2, String r3) {
        r0.Y(r1, r2, r3);
    }

    public static final /* synthetic */ void y(RPCCore r0, String r1, int r2, String r3, boolean r4) {
        r0.Z(r1, r2, r3, r4);
    }

    private static final void y0() {
        a.X();
    }

    public static final /* synthetic */ void z(RPCCore r0, String r1) {
        r0.f0(r1);
    }

    public void A0(@NotNull n0 r4, @NotNull com.joyy.hagorpc.n r5) {
        Intrinsics.checkNotNullParameter(r4, "id");
        Intrinsics.checkNotNullParameter(r5, "notify");
        if (w.c() == false) goto L6;
        com.joyy.hagorpc.birdge.b.a.c("RPCCore", "unregister service: " + r4.c() + ", uri: " + r4.d() + ", fullMatch: " + r4.b());
        T().C(r4, r5);
        return;
    }

    public void F() {
        if (w.c() == true) goto L5;
        return;
    L5:
        if (j.a(false, true) == false) goto L9;
        com.joyy.hagorpc.birdge.b.a.c("RPCCore", "切换到后台");
        m.d(com.hago.kmmbase.o.a.a());
        d0(false);
        return;
    }

    public void G() {
        if (w.c() == true) goto L5;
        return;
    L5:
        if (j.a(true, false) == false) goto L17;
        com.joyy.hagorpc.birdge.b.a.c("RPCCore", "切换到前台");
        m.d(-1);
        if (l.c() == true) goto L9;
    L14:
        d0(true);
        return;
    L9:
        if (k.c() == false) goto L14;
        if (H() == true) goto L13;
        refresh("切到前台");
        goto L14
    L13:
        N().l(0);
        goto L14
    }

    @NotNull
    public final String L() {
        String r0 = B;
        if (r0 != null) goto L6;
        return "unknown";
    L6:
        return r0;
    }

    @NotNull
    public final com.joyy.hagorpc.v.a M(@NotNull String r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "sName");
        if (w.c() == false) goto L12;
        StringBuilder r0 = new StringBuilder();
        k r1 = d;
        k r2 = null;
        if (r1 != null) goto L7;
        Intrinsics.x("mContext");
        r1 = null;
    L7:
        r0.append(r1.getLanguage());
        r0.append('_');
        k r3 = d;
        if (r3 != null) goto L10;
        Intrinsics.x("mContext");
    L11:
        r0.append(r2.A());
        String r4 = r0.toString();
    L13:
        com.joyy.hagorpc.v.a r7 = com.joyy.hagorpc.v.o.b().r(0).x(UniqueSeq.a.c()).y(r5).s(r4);
        String r8 = a0.a.c(r5);
        if (r8.length() <= 0) goto L16;
        boolean r9 = true;
    L17:
        if (r9 == false) goto L19;
        r7.w(com.hago.kmmbase.m.d(r8));
    L19:
        r7.q(j.c());
        if (r6 == false) goto L22;
        r7.u(MSGTYPE.MSGTYPE_REQ).z("0.0.0");
    L22:
        return r7;
    L16:
        r9 = false;
        goto L17
    L10:
        r2 = r3;
        goto L11
    L12:
        r4 = "";
        goto L13
    }

    @Nullable
    public final RPCRequest U(final long r3) {
        return (RPCRequest) com.hago.kmmbase.l.d(g, null, new RPCCore$getRequest$1(r3), 1, null);
    }

    @NotNull
    public WsStatus V() {
        return i.b();
    }

    @NotNull
    public final String W() {
        if (w.c() == false) goto L8;
        k r0 = d;
        if (r0 != null) goto L10;
        Intrinsics.x("mContext");
        r0 = null;
    L10:
        return r0.c();
    L8:
        return "";
    }

    @Override // com.joyy.hagorpc.g
    public void a(boolean r4) {
        if (k.a(!r4, r4) == false) goto L15;
        com.joyy.hagorpc.birdge.b r0 = com.joyy.hagorpc.birdge.b.a;
        r0.a("RPCCore", "network change: " + r4);
        if (l.c() == true) goto L7;
        return;
    L7:
        if (r4 == false) goto L9;
        r0.c("RPCCore", "network is connected, tryReconnect right now");
        refresh("网络恢复");
        return;
    L9:
        r0.c("RPCCore", "network disconnected");
        if (i.b() != WsStatus.CONNECT_SUCCESS) goto L17;
        j0 r5 = y;
        if (r5 == null) goto L18;
        r5.b(1006, "socket is not connected");
        return;
    L18:
        return;
    L17:
        return;
    }

    @Override // com.joyy.hagorpc.internal.j
    public void b(@NotNull final com.joyy.hagorpc.b0 r24, @NotNull final j.a r25) {
        Intrinsics.checkNotNullParameter(r24, "packetFactory");
        Intrinsics.checkNotNullParameter(r25, "callback");
        if (w.c() == false) goto L5;
        l.a.a(new p0("send[" + r24.name() + ']', new t(r24, r25)), 0, 1, null);
        return;
    L5:
        r25.c(new RPCCallException(new com.joyy.hagorpc.r("", 0, 0, "", "", 0, 0, 0, 0, 0, false, ""), false, false, "not init", 81, null));
    }

    public long b0() {
        return S().f();
    }

    public void c0(@NotNull k r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        kotlinx.atomicfu.a r0 = w;
        if (r0.c() == true) goto L5;
        d = r4;
        r0.d(true);
        com.joyy.hagorpc.birdge.b.a.c("RPCCore", "init");
        return;
    L5:
        com.joyy.hagorpc.birdge.b.a.d("RPCCore", "core init already");
    }

    public boolean g0() {
        return j.c();
    }

    public boolean h0() {
        return l.c();
    }

    @NotNull
    public Pair<Integer, Integer> l0() {
        Iterator<RPCRequest> r0 = p0().iterator();
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L10;
        if (r0.next().l() == false) goto L7;
        r2 = r2 + 1;
        goto L4
    L7:
        r1 = r1 + 1;
        goto L4
    L10:
        return new Pair(Integer.valueOf(r1), Integer.valueOf(r2));
    }

    public void n0(@NotNull n0 r4, @NotNull com.joyy.hagorpc.n r5) {
        Intrinsics.checkNotNullParameter(r4, "id");
        Intrinsics.checkNotNullParameter(r5, "notify");
        if (w.c() == false) goto L6;
        com.joyy.hagorpc.birdge.b.a.c("RPCCore", "register service: " + r4.c() + ", uri: " + r4.d() + ", fullMatch: " + r4.b());
        T().z(r4, r5);
        return;
    }

    @NotNull
    public final List<RPCRequest> p0() {
        return (List) com.hago.kmmbase.l.d(g, null, RPCCore$requestList$1.INSTANCE, 1, null);
    }

    @NotNull
    public final String q0() {
        if (w.c() == true) goto L7;
        return "";
    L7:
        return S().g();
    }

    @Override // com.joyy.hagorpc.internal.j
    public void refresh(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "reason");
        if (h0() == false) goto L6;
        J(m0(), r3);
        return;
    }

    public void v0(final boolean r4, @NotNull final j.b r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        if (w.c() == false) goto L5;
        l.a.a(new p0("create", new u(r4, r5)), 0, 1, null);
        return;
    L5:
        com.joyy.hagorpc.birdge.b.a.b("RPCCore", "create fail, not init");
    }

    public void x0() {
        if (w.c() == false) goto L5;
        l.a.a(new p0("destroy", new w()), 0, 1, null);
        return;
    L5:
        com.joyy.hagorpc.birdge.b.a.b("RPCCore", "destroy fail, not init");
    }

    public void z0(@Nullable Integer r2) {
        if (w.c() == true) goto L5;
        return;
    L5:
        if (l.c() == false) goto L13;
        HeartBeatTask r0 = N();
        if (r2 == null) goto L9;
        int r3 = r2.intValue();
    L10:
        r0.l(r3);
        return;
    L9:
        r3 = 0;
        goto L10
    }
}
