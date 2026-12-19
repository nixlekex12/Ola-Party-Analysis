package com.joyy.hagorpc.internal;

import com.joyy.hagorpc.RPCCallException;
import com.joyy.hagorpc.RPCPacketV2;
import com.joyy.hagorpc.birdge.ExecutorBridge;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class RPCRequest implements Runnable {

    @NotNull
    public static final a y = null;

    @NotNull
    private final k a;

    @NotNull
    private final m b;

    @NotNull
    private final String c;

    @NotNull
    private String d;

    @NotNull
    private final RPCPacketV2 f;

    @Nullable
    private final String g;

    @NotNull
    private final j.a h;
    private final boolean i;
    private final long j;
    private final long k;
    private long l;
    private final long m;
    private int n;
    private boolean o;
    private boolean p;

    @NotNull
    private final StringBuilder q;

    @Nullable
    private u0 r;
    private long s;
    private long t;

    @NotNull
    private final kotlinx.atomicfu.a u;

    @NotNull
    private final kotlinx.atomicfu.a v;

    @NotNull
    private final com.hago.kmmbase.k w;

    @Nullable
    private com.joyy.hagorpc.r x;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        y = new a(null);
    }

    public RPCRequest(@NotNull k r2, @NotNull m r3, @NotNull String r4, @NotNull String r5, @NotNull RPCPacketV2 r6, @Nullable String r7, @NotNull j.a r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "action");
        Intrinsics.checkNotNullParameter(r4, "httpUrl");
        Intrinsics.checkNotNullParameter(r5, "wsUrl");
        Intrinsics.checkNotNullParameter(r6, "packet");
        Intrinsics.checkNotNullParameter(r8, "callback");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = r6;
        this.g = r7;
        this.h = r8;
        this.i = r9;
        this.k = r6.a.b;
        this.m = r6.b().invoke().longValue();
        this.q = new StringBuilder("create");
        this.s = com.hago.kmmbase.o.a.a();
        this.t = com.hago.kmmbase.c.a.a();
        this.u = kotlinx.atomicfu.b.a(false);
        this.v = kotlinx.atomicfu.b.a(false);
        this.w = new com.hago.kmmbase.k();
    }

    private static final void A(RPCRequest r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.v.c() == true) goto L6;
        r4.n++;
        com.joyy.hagorpc.birdge.b.a.c("RPCRequest", "resend increment retryCount：" + r4.n + ", seqId: " + r4.k);
        r4.B();
        return;
    }

    private final boolean D() {
        ExecutorBridge.a.f().a(this, o());
        return this.b.c(this);
    }

    public static /* synthetic */ void a(RPCRequest r0) {
        A(r0);
    }

    public static /* synthetic */ void b(RPCRequest r0, com.joyy.hagorpc.r r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void c(RPCRequest r0, com.joyy.hagorpc.r r1, String r2) {
        y(r0, r1, r2);
    }

    public static final /* synthetic */ StringBuilder d(RPCRequest r0) {
        return r0.q;
    }

    private final void f() {
        if (RPCCore.a.g0() == false) goto L5;
        String r1 = "Back";
    L7:
        if (this.o == false) goto L9;
        String r2 = "Http";
    L11:
        if (this.n > 0) goto L13;
        StringBuilder r3 = new StringBuilder();
        String r4 = "_send";
    L14:
        r3.append(r4);
        r3.append(r2);
        r3.append(r1);
        e(r3.toString());
        boolean r5 = this.o;
        if (r5 == false) goto L17;
        String r6 = this.c;
    L18:
        String r18 = r6;
        long r7 = this.j;
        long r8 = this.k;
        RPCPacketV2 r9 = this.f;
        com.joyy.hagorpc.v r10 = r9.a;
        final com.joyy.hagorpc.r r11 = new com.joyy.hagorpc.r(r18, r7, r8, r10.a, r10.g, r9.b, this.m, this.t, this.n, this.l, r5, p());
        this.x = r11;
        com.joyy.hagorpc.birdge.b.a.a("RPCRequest", "callback before request: " + r11);
        this.h.b(r11);
        if (this.n > 0) goto L22;
        ExecutorBridge.a.d().execute(new i0(this, r11));
        return;
    L22:
        return;
    L17:
        r6 = this.d;
        goto L18
    L13:
        r3 = new StringBuilder();
        r4 = "_resend";
        goto L14
    L9:
        r2 = "Ws";
        goto L11
    L5:
        r1 = "Fore";
        goto L7
    }

    private static final void g(RPCRequest r1, com.joyy.hagorpc.r r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$call");
        r1.a.o().a(r2);
    }

    private final long o() {
        long r0 = this.h.a();
        if (r0 > 0) goto L6;
        return 10000;
    L6:
        return r0;
    }

    private final boolean r(long r3) {
        if (this.b.d(this, r3) == false) goto L5;
        ExecutorBridge.a.f().a(this, o());
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean v(RPCRequest r1, boolean r2, boolean r3, int r4, String r5, Map r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r2 = false;
    L6:
        if ((r7 & 2) == 0) goto L9;
        r3 = false;
    L9:
        if ((r7 & 4) == 0) goto L12;
        r4 = 80;
    L12:
        if ((r7 & 8) == 0) goto L15;
        r5 = "";
    L15:
        if ((r7 & 16) == 0) goto L18;
        r6 = kotlin.collections.j0.h();
    L18:
        return r1.u(r2, r3, r4, r5, r6);
    }

    private final void x() {
        if (this.v.a(false, true) == false) goto L9;
        e("_recycle");
        final String r0 = p();
        com.joyy.hagorpc.birdge.b.a.a("RPCRequest", "recycle reqId: " + this.k + ", trace: " + r0);
        final com.joyy.hagorpc.r r1 = this.x;
        if (r1 == null) goto L7;
        ExecutorBridge.a.d().execute(new h0(this, r1, r0));
    L7:
        this.b.b(this);
        return;
    }

    private static final void y(RPCRequest r1, com.joyy.hagorpc.r r2, String r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$it");
        Intrinsics.checkNotNullParameter(r3, "$traceLog");
        r1.a.o().d(new com.joyy.hagorpc.r(r2, r3));
    }

    public final boolean B() {
        if (this.v.c() == false) goto L8;
        com.joyy.hagorpc.birdge.b r0 = com.joyy.hagorpc.birdge.b.a;
        StringBuilder r3 = new StringBuilder();
        String r4 = "send fail, is recycled!!! ";
    L5:
        r3.append(r4);
        r3.append(this);
        r0.b("RPCRequest", r3.toString());
        return false;
    L8:
        if (this.b.a(this) == false) goto L10;
        r0 = com.joyy.hagorpc.birdge.b.a;
        r3 = new StringBuilder();
        r4 = "send is intercepted!!! ";
        goto L5
    L10:
        ExecutorBridge.a.f().cancel(this);
        this.b.e(this);
        Pair<Integer, Integer> r1 = RPCCore.a.l0();
        this.l = ((long) r1.getFirst().intValue()) + ((long) r1.getSecond().intValue());
        com.joyy.hagorpc.i.b r5 = null;
        if (this.i == false) goto L14;
        com.joyy.hagorpc.v r6 = this.f.a;
        r5 = this.a.l(new com.joyy.hagorpc.i.a(r6.a, r6.g, this.h.d(), this.h.needToken(), r1.getFirst().intValue()));
    L14:
        if (r5 != null) goto L16;
    L18:
        boolean r7 = false;
    L19:
        if (r5 != null) goto L21;
    L23:
        boolean r8 = false;
    L24:
        if (r8 == false) goto L26;
        long r9 = this.h.a();
    L27:
        String r10 = "http";
        if (this.n > 0) goto L32;
        StringBuilder r11 = new StringBuilder();
        r11.append("send request use ");
        if (r7 == true) goto L36;
    L35:
        r10 = "ws";
    L36:
        r11.append(r10);
        r11.append(' ');
        r11.append(this);
        String r12 = r11.toString();
        com.joyy.hagorpc.birdge.b.a.a("RPCRequest", r12 + ", ws requesting: " + r1.getFirst().intValue() + ", http requesting: " + r1.getSecond().intValue());
        this.s = com.hago.kmmbase.o.a.a();
        this.u.d(false);
        this.t = com.hago.kmmbase.c.a.a();
        if (r7 == false) goto L39;
        this.o = true;
        f();
        boolean r2 = r(r9);
    L40:
        this.p = r2;
        return r2;
    L39:
        this.o = false;
        f();
        r2 = D();
        goto L40
    L32:
        r11 = new StringBuilder();
        r11.append("resend request use ");
        if (r7 == false) goto L35;
    L26:
        r9 = 0;
        goto L27
    L21:
        if (r5.b() != true) goto L23;
        r8 = true;
        goto L24
    L16:
        if (r5.a() != true) goto L18;
        r7 = true;
        goto L19
    }

    public final void C(@Nullable u0 r1) {
        this.r = r1;
    }

    public final void e(@NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r4, "log");
        com.hago.kmmbase.l.b(this.w, null, new RPCRequest$addTrace$1(this, r4), 1, null);
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L32:
        return false;
    L8:
        if (Intrinsics.c(kotlin.jvm.internal.z.b(RPCRequest.class), kotlin.jvm.internal.z.b(r7.getClass())) == false) goto L32;
        RPCRequest r8 = (RPCRequest) r7;
        if (Intrinsics.c(this.c, r8.c) == true) goto L14;
        return false;
    L14:
        if (Intrinsics.c(this.d, r8.d) == true) goto L17;
        return false;
    L17:
        if (Intrinsics.c(this.f, r8.f) == true) goto L20;
        return false;
    L20:
        if (Intrinsics.c(this.g, r8.g) == true) goto L23;
        return false;
    L23:
        if (Intrinsics.c(this.h, r8.h) == true) goto L26;
        return false;
    L26:
        if (this.i == r8.i) goto L29;
        return false;
    L29:
        if (this.k == r8.k) goto L31;
        return false;
    L31:
        return true;
    }

    @NotNull
    public final String h() {
        return this.c;
    }

    public int hashCode() {
        int r0 = ((((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + this.f.hashCode()) * 31;
        String r1 = this.g;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return ((((((r0 + r2) * 31) + this.h.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.i)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.k);
    L5:
        r2 = 0;
        goto L7
    }

    @NotNull
    public final RPCPacketV2 i() {
        return this.f;
    }

    public final int j() {
        return this.n;
    }

    @Nullable
    public final String k() {
        return this.g;
    }

    public final boolean l() {
        return this.o;
    }

    public final long m() {
        return this.s;
    }

    public final long n() {
        return this.k;
    }

    @NotNull
    public final String p() {
        Object r0 = com.hago.kmmbase.l.d(this.w, null, new RPCRequest$getTraceLog$1(this), 1, null);
        Intrinsics.checkNotNullExpressionValue(r0, "fun getTraceLog(): Strin…        }\n        }\n    }");
        return (String) r0;
    }

    @NotNull
    public final String q() {
        return this.d;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.joyy.hagorpc.birdge.b.a.b("RPCRequest", "request timeout: " + this);
        if (this.n < this.a.d()) goto L5;
        boolean r0 = false;
    L6:
        boolean r1 = v(this, r0, true, 99, "request no response", null, 16, null);
        if (r0 == false) goto L11;
        if (r1 == false) goto L12;
        z();
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r0 = true;
        goto L6
    }

    public final boolean s() {
        return this.p;
    }

    public final boolean t() {
        return this.h.needToken();
    }

    @NotNull
    public String toString() {
        return "RPCRequest(seqId=" + this.k + ", httpUrl='" + this.c + "', wsUrl='" + this.d + "', packet=" + this.f + "routingKey=" + this.g + ", canUseHttp=" + this.i + ", queueSize=" + this.l + ", length=" + this.m + ", retryCount=" + this.n + ", sendByHttp=" + this.o + ", isSent=" + this.p + ", sendElapsedTime=" + this.s + ", sendTimestamp=" + this.t + ", callbackHandled=" + this.u.c() + ", recycled=" + this.v.c() + ", traceLog=" + p() + ')';
    }

    public final boolean u(boolean r9, boolean r10, int r11, @NotNull String r12, @NotNull Map<String, ? extends List<String>> r13) {
        Intrinsics.checkNotNullParameter(r12, "reason");
        Intrinsics.checkNotNullParameter(r13, "responseHeader");
        boolean r1 = false;
        if (this.v.c() == false) goto L5;
    L17:
        return r1;
    L5:
        if (this.u.a(false, true) == false) goto L17;
        ExecutorBridge.a.f().cancel(this);
        if (r10 == false) goto L9;
        String r0 = "_onTimeout";
    L10:
        e(r0);
        RPCCallException r2 = new RPCCallException(new com.joyy.hagorpc.r(this.x, p()), r9, r10, r12, r11, r13);
        u0 r14 = this.r;
        if (r14 == null) goto L13;
        r14.c(this, r2);
    L13:
        r1 = this.h.c(r2);
        if (r1 == false) goto L16;
        if (r9 == true) goto L17;
    L16:
        x();
        goto L17
    L9:
        r0 = "_onError";
        goto L10
    }

    public final void w(@NotNull com.joyy.hagorpc.d0 r12) {
        Intrinsics.checkNotNullParameter(r12, "success");
        if (this.v.c() == false) goto L5;
        return;
    L5:
        if (this.u.a(false, true) == false) goto L12;
        ExecutorBridge.a.f().cancel(this);
        e("_onResponse");
        u0 r0 = this.r;
        if (r0 == null) goto L9;
        r0.b(this);
    L9:
        x();
        com.joyy.hagorpc.s r1 = new com.joyy.hagorpc.s(new com.joyy.hagorpc.r(this.x, p()), r12.c(), r12.e(), r12.f(), r12.a(), r12.d());
        this.h.e(r1);
        return;
    }

    public final void z() {
        new p0("resend", new g0(this)).a(1000);
    }
}
