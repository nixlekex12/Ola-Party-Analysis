package com.joyy.hagorpc.internal;

import com.hago.kmmbase.PlatformUtils;
import com.joyy.hagorpc.MSGTYPE;
import com.joyy.hagorpc.RPCPacketV2;
import com.joyy.hagorpc.RPCPacketV3;
import com.joyy.hagorpc.WsStatus;
import com.joyy.hagorpc.birdge.RPCPacketBridge;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class WsCallbackProxy implements j.b {

    @NotNull
    public static final a f = null;

    @NotNull
    private final k a;

    @Nullable
    private j.b b;

    @NotNull
    private final kotlinx.atomicfu.e<WsStatus> c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j e;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[WsStatus.values().length];
            r0[WsStatus.CONNECTING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[WsStatus.CONNECT_FAIL.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[WsStatus.CONNECT_NONE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[WsStatus.CONNECT_SUCCESS.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    static {
        f = new a(null);
    }

    public WsCallbackProxy(@NotNull k r2) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        this.a = r2;
        this.c = kotlinx.atomicfu.b.g(WsStatus.CONNECT_NONE);
        this.d = kotlin.k.b(WsCallbackProxy$mNotifyDispatcher$2.INSTANCE);
        this.e = kotlin.k.b(new WsCallbackProxy$mFrequencyHandler$2(this));
    }

    private final RPCPacketV2 B(byte[] r15, long r16, Function1<? super byte[], Unit> r18) {
        RPCPacketBridge r2 = RPCPacketBridge.a;
        RPCPacketV2 r3 = r2.c(r15);
        String r4 = this.a.getUid();
        com.joyy.hagorpc.birdge.b r11 = com.joyy.hagorpc.birdge.b.a;
        r11.a("RPCCallbackProxy", "rpc try parse proto innerV2");
        if (r3 == null) goto L5;
        com.joyy.hagorpc.v r5 = r3.a;
    L6:
        if (r5 != null) goto L29;
        RPCPacketV3 r1 = r2.d(r15);
        r11.a("RPCCallbackProxy", "rpc try parse proto innerV3: " + r1);
        boolean r6 = false;
        if (r1 != null) goto L10;
    L12:
        if (r6 == false) goto L28;
        if (r1.b != RPCPacketV3.EMsgType.MSG_DOWNSTREAM_RELIABLE.getValue()) goto L23;
        a0 r7 = a0.a;
        long r8 = a0.b(r7, r4, 0, 2, null);
        if (r8 != 0) goto L18;
    L21:
        r7.e(r4, r1.a);
        goto L23
    L18:
        if (r8 <= r1.a) goto L21;
        r11.a("RPCCallbackProxy", "rpc parse innerV3 duplicated broadcast, drop it localSeqId: " + r8 + ", innerV3 seqId: " + r1.a);
        return null;
    L23:
        if (r1.c != RPCPacketV3.EMsgUnpackType.MSG_UNPACK_INNERV2.getValue()) goto L28;
        r18.invoke(r1.e);
        RPCPacketV2 r9 = r2.c(r1.e);
        r11.a("RPCCallbackProxy", "rpc parse innerV3 unpack innerV2");
        if (r9 != null) goto L30;
        this.a.o().b(r16, r1.a);
        return r9;
    L30:
        return r9;
    L28:
        return null;
    L10:
        if (r1.d != 1214343022) goto L12;
        r6 = true;
        goto L12
    L29:
        return r3;
    L5:
        r5 = null;
        goto L6
    }

    private final void D(WsStatus r7, Integer r8, String r9, boolean r10) {
        WsStatus r0 = this.c.b();
        if (r0 != r7) goto L7;
        com.joyy.hagorpc.birdge.b.a.c("RPCCallbackProxy", "same state: " + r7 + ", reasonCode: " + r8 + ", reasonInfo: " + r9);
        return;
    L7:
        if (this.c.a(r0, r7) == false) goto L33;
        com.joyy.hagorpc.birdge.b.a.c("RPCCallbackProxy", "update state: " + r7 + ", reasonCode: " + r8 + ", reasonInfo: " + r9);
        int r11 = b.a[r7.ordinal()];
        if (r11 != 1) goto L11;
        j.b r12 = this.b;
        if (r12 == null) goto L38;
        r12.e(RPCCore.a.q0());
        return;
    L38:
        return;
    L11:
        if (r11 != 2) goto L13;
    L20:
        j.b r13 = this.b;
        if (r13 == null) goto L36;
        String r1 = RPCCore.a.q0();
        if (r8 == null) goto L25;
        int r14 = r8.intValue();
    L26:
        if (r9 != null) goto L28;
        r9 = "unknown";
    L28:
        r13.a(r1, r14, r9, r10);
        return;
    L25:
        r14 = 4900;
        goto L26
    L36:
        return;
    L13:
        if (r11 == 3) goto L20;
        if (r11 != 4) goto L39;
        j.b r15 = this.b;
        if (r15 == null) goto L34;
        r15.c(RPCCore.a.q0());
        return;
    L34:
        return;
    L39:
        return;
    }

    public static /* synthetic */ void f(WsCallbackProxy r0, boolean r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void g(WsCallbackProxy r0) {
        w(r0);
    }

    public static /* synthetic */ void h(WsCallbackProxy r0) {
        x(r0);
    }

    public static /* synthetic */ void i(WsCallbackProxy r0, String r1, byte[] r2, long r3) {
        y(r0, r1, r2, r3);
    }

    public static final /* synthetic */ k j(WsCallbackProxy r0) {
        return r0.a;
    }

    public static final /* synthetic */ c k(WsCallbackProxy r0) {
        return r0.m();
    }

    private final i l() {
        return (i) this.e.getValue();
    }

    private final c m() {
        return (c) this.d.getValue();
    }

    private final RPCRequest n(long r2) {
        return RPCCore.a.U(r2);
    }

    private final void o() {
        if (this.a.g() == true) goto L6;
        com.joyy.hagorpc.birdge.b.a.c("RPCCallbackProxy", "no need to resend request after ws connected");
        return;
    L6:
        long r0 = com.hago.kmmbase.o.a.a();
        List<RPCRequest> r2 = RPCCore.a.p0();
        if ((!r2.isEmpty()) == false) goto L20;
        Iterator<RPCRequest> r3 = r2.iterator();
    L10:
        if (r3.hasNext() == false) goto L29;
        RPCRequest r4 = r3.next();
        r4.e("_connect(" + (r0 - r4.m()) + ')');
        if (r4.s() == true) goto L10;
        if ((r0 - r4.m()) <= 20000) goto L19;
        if (r4.m() > 0) goto L10;
    L19:
        r4.B();
        goto L10
    L29:
        return;
    }

    private final void p(boolean r4, String r5, int r6) {
        Iterator<RPCRequest> r0 = RPCCore.a.p0().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        RPCRequest r1 = r0.next();
        if (r1.l() == true) goto L4;
        q(r1, r4, r5, r6);
        goto L4
    }

    private final boolean q(RPCRequest r12, boolean r13, String r14, int r15) {
        com.joyy.hagorpc.birdge.b.a.c("RPCCallbackProxy", "requestOnError: " + r14 + ", code: " + r15 + ", request: " + r12);
        if (r13 == false) goto L8;
        if (r12.j() < this.a.d()) goto L8;
        r13 = false;
    L8:
        if (r14 != null) goto L10;
        r14 = "";
    L10:
        boolean r16 = RPCRequest.v(r12, r13, false, r15, r14, null, 16, null);
        if (r13 == false) goto L15;
        if (r16 == false) goto L15;
        r12.z();
        return true;
    L15:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v21, types: [T, byte[]] */
    /* JADX WARN: Type inference failed for: r4v8, types: [T, byte[]] */
    private final void r(String r18, byte[] r19, long r20) {
        if (r19 != 0) goto L7;
        com.joyy.hagorpc.birdge.b r1 = com.joyy.hagorpc.birdge.b.a;
        String r3 = "rpc receive response data ignore, data is null";
    L5:
        r1.b("RPCCallbackProxy", r3);
        return;
    L7:
        final Ref$ObjectRef r4 = new Ref$ObjectRef();
        r4.element = r19;
        long r8 = r19.length;
        if (this.a.k(r18) == false) goto L11;
        r4.element = com.joyy.hagorpc.birdge.a.a.a(r19);
    L11:
        if (r4.element != 0) goto L13;
        r4.element = r19;
    L13:
        RPCPacketV2 r6 = B((byte[]) r4.element, r20, new WsCallbackProxy$innerHandleResponse$finalProtocol$1(r4));
        if (r6 == null) goto L16;
        com.joyy.hagorpc.v r2 = r6.a;
    L17:
        if (r2 != null) goto L19;
        r1 = com.joyy.hagorpc.birdge.b.a;
        r3 = "parse rpc response inner proto fail, callback will not be called, until queue task timeout";
        goto L5
    L19:
        com.joyy.hagorpc.birdge.b.a.c("RPCCallbackProxy", "rpc receive response: header: " + r2);
        if (r2.h.length() <= 0) goto L22;
        boolean r5 = true;
    L23:
        if (r5 == true) goto L25;
        byte[] r7 = (byte[]) r4.element;
        if (r7 != null) goto L42;
        r7 = new byte[0];
    L42:
        t(new com.joyy.hagorpc.d0(r6, r7, r8, r20, 0, null, 48, null));
        return;
    L25:
        if (PlatformUtils.a.d() == true) goto L27;
        r4.element = r6.c;
    L27:
        MSGTYPE r9 = r2.i;
        if (r9 != MSGTYPE.MSGTYPE_NOTICE) goto L34;
        byte[] r10 = (byte[]) r4.element;
        if (r10 != null) goto L32;
        r10 = new byte[0];
    L32:
        s(new com.joyy.hagorpc.d0(r6, r10, r8, r20, 0, null, 48, null));
        return;
    L34:
        if (r9 != MSGTYPE.MSGTYPE_RESP) goto L45;
        byte[] r11 = (byte[]) r4.element;
        if (r11 != null) goto L38;
        r11 = new byte[0];
    L38:
        u(new com.joyy.hagorpc.d0(r6, r11, r8, r20, 0, null, 48, null));
        return;
    L45:
        return;
    L22:
        r5 = false;
        goto L23
    L16:
        r2 = null;
        goto L17
    }

    private final void s(com.joyy.hagorpc.d0 r4) {
        l().a(new com.joyy.hagorpc.z(r4.b(), r4.c()));
    }

    private final void t(com.joyy.hagorpc.d0 r7) {
        com.joyy.hagorpc.v r0 = r7.b().a;
        RPCRequest r1 = n(r0.b);
        com.joyy.hagorpc.v r2 = null;
        if (r1 == null) goto L5;
        RPCPacketV2 r3 = r1.i();
    L6:
        if (r3 == null) goto L8;
        r2 = r3.a;
    L8:
        if (r2 != null) goto L10;
    L19:
        s(r7);
        return;
    L10:
        if (Intrinsics.c(r0.a, r3.a.a) == false) goto L19;
        if ((r3.b + 1) != r7.b().b) goto L19;
        byte[] r4 = r0.m;
        if (r4 != null) goto L16;
    L18:
        r1.w(r7);
        return;
    L16:
        if (com.hago.kmmbase.n.a(r4) == true) goto L18;
        String r5 = com.hago.kmmbase.m.c(r0.m);
        com.joyy.hagorpc.birdge.b.a.a("RPCCallbackProxy", "rpc receive response to update routing key: " + r5);
        a0.a.f(r0.a, r5);
        goto L18
    L5:
        r3 = null;
        goto L6
    }

    private final void u(com.joyy.hagorpc.d0 r13) {
        com.joyy.hagorpc.v r0 = r13.b().a;
        RPCRequest r3 = n(r0.b);
        if (r0.c == 0) goto L8;
        com.joyy.hagorpc.birdge.b.a.b("RPCCallbackProxy", "rpc receive response code: " + r0.c + ", some error in service, tid: " + r0.e);
        if (r3 == null) goto L25;
        q(r3, true, "rpc receive some error in service", (int) r0.c);
        return;
    L25:
        return;
    L8:
        if (r3 != null) goto L11;
        com.joyy.hagorpc.birdge.b.a.b("RPCCallbackProxy", "rpc handle response ignore, not found request");
        return;
    L11:
        RPCPacketV2 r1 = r3.i();
        if (r0.i == MSGTYPE.MSGTYPE_RESP) goto L14;
    L23:
        RPCRequest.v(r3, true, false, 86, "rpc receive response same seqId but sname or method not equals", null, 16, null);
        com.joyy.hagorpc.birdge.b.a.b("RPCCallbackProxy", "rpc receive response same seqId but sname or method not equals");
        return;
    L14:
        if (Intrinsics.c(r0.g, r1.a.g) == false) goto L23;
        if (Intrinsics.c(r0.a, r1.a.a) == false) goto L23;
        byte[] r2 = r0.m;
        if (r2 != null) goto L20;
    L22:
        r3.w(r13);
        return;
    L20:
        if (com.hago.kmmbase.n.a(r2) == true) goto L22;
        String r4 = com.hago.kmmbase.m.c(r0.m);
        com.joyy.hagorpc.birdge.b.a.a("RPCCallbackProxy", "rpc receive response to update routing key: " + r4);
        a0.a.f(r0.a, r4);
        goto L22
    }

    private static final void v(WsCallbackProxy r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 == false) goto L5;
        String r0 = "websocket onClosed";
    L6:
        if (r3 == false) goto L8;
        int r4 = 84;
    L9:
        r2.p(false, r0, r4);
        return;
    L8:
        r4 = 85;
        goto L9
    L5:
        r0 = "websocket onFailure";
        goto L6
    }

    private static final void w(WsCallbackProxy r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.o();
    }

    private static final void x(WsCallbackProxy r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.p(false, "websocket failed and retry with max times", 88);
    }

    private static final void y(WsCallbackProxy r1, String r2, byte[] r3, long r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$wsUrl");
        Intrinsics.checkNotNullParameter(r3, "$bytes");
        r1.r(r2, r3, r4);
    }

    public final void A(@Nullable j.b r1) {
        this.b = r1;
    }

    public final void C(@NotNull com.joyy.hagorpc.p r2, @NotNull com.joyy.hagorpc.n r3) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r3, "notify");
        m().l(r2, r3);
    }

    @Override // com.joyy.hagorpc.internal.j.b
    public void a(@NotNull String r4, int r5, @NotNull String r6, final boolean r7) {
        Intrinsics.checkNotNullParameter(r4, "wsUrl");
        Intrinsics.checkNotNullParameter(r6, "reason");
        RPCCore r8 = RPCCore.a;
        boolean r0 = !r8.h0();
        D(r8.V(), Integer.valueOf(r5), r6, r7);
        if (r0 == false) goto L5;
        l.a.a(new p0("WebSocketOnError", new q0(this, r7)), 0, 1, null);
        return;
    L5:
        com.joyy.hagorpc.birdge.b.a.a("RPCCallbackProxy", "websocket onError but not notice request, code: " + r5 + ", reason: " + r6);
    }

    @Override // com.joyy.hagorpc.internal.j.b
    public void b(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "wsUrl");
        l.a.a(new p0("WebSocketReconnectMaxError", new t0(this)), 0, 1, null);
        j.b r0 = this.b;
        if (r0 == null) goto L6;
        r0.b(r6);
        return;
    }

    @Override // com.joyy.hagorpc.internal.j.b
    public void c(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "wsUrl");
        D(RPCCore.a.V(), null, null, false);
        l.a.a(new p0("WebSocketOnConnect", new r0(this)), 0, 1, null);
    }

    @Override // com.joyy.hagorpc.internal.j.b
    public void d(@NotNull final String r9, @NotNull final byte[] r10) {
        Intrinsics.checkNotNullParameter(r9, "wsUrl");
        Intrinsics.checkNotNullParameter(r10, "bytes");
        final long r5 = com.hago.kmmbase.c.a.a();
        l.a.a(new l0("WebsocketOnMessage", new s0(this, r9, r10, r5)), 0, 1, null);
        j.b r0 = this.b;
        if (r0 == null) goto L6;
        r0.d(r9, r10);
        return;
    }

    @Override // com.joyy.hagorpc.internal.j.b
    public void e(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "wsUrl");
        D(RPCCore.a.V(), null, null, false);
    }

    public final void z(@NotNull com.joyy.hagorpc.p r2, @NotNull com.joyy.hagorpc.n r3) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r3, "notify");
        m().k(r2, r3);
    }
}
