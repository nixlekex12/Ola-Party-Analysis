package com.yy.hiyo.proto;

import android.os.Debug;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.joyy.hagorpc.WsStatus;
import com.squareup.wire.AndroidMessage;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiyo.proto.notify.INotifyInterceptor;
import common.Header;
import common.Page;

/* JADX INFO: loaded from: classes9.dex */
public class r implements com.yy.framework.core.t {
    private static com.yy.hiyo.proto.preventduplicater.d a;
    private static com.yy.hiyo.proto.preventduplicater.e b;

    class a implements com.yy.hiyo.proto.preventduplicater.e {
        final /* synthetic */ r a;

        a(r r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.preventduplicater.e
        public <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void a(String r7, REQ r8, com.yy.hiyo.proto.rpc.a<REQ, RES> r9, @Nullable com.yy.hiyo.proto.callback.d<RES> r10, boolean r11) {
            r.c(this.a, r7, r8, r9, r10, r11);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> extends com.yy.hiyo.proto.callback.a<T> {
        private final com.yy.base.taskexecutor.u.i d;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ com.yy.hiyo.proto.callback.b h;
        final /* synthetic */ r i;

        class a extends com.yy.base.taskexecutor.u.i {
            final /* synthetic */ String a;
            final /* synthetic */ String b;
            final /* synthetic */ b c;

            a(b r1, String r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            public static /* synthetic */ void a(String r0, String r1) {
                b(r0, r1);
            }

            private static /* synthetic */ void b(String r3, String r4) {
                throw new RuntimeException("httpRpcImp request not return, sName: " + r3 + ", sMethod: " + r4 + ", threadPoolInfo: " + com.yy.base.okhttp.g.v(RPCManagerWrapper.e0()));
            }

            @Override // java.lang.Runnable
            public void run() {
                if ((getArg() instanceof Boolean) == false) goto L6;
                return;
            L6:
                if (com.yy.base.utils.g.e() == false) goto L18;
                if (Debug.isDebuggerConnected() == true) goto L18;
                if (com.yy.base.g.t == false) goto L18;
                boolean r0 = d1.g("pageautoswitch", false);
                boolean r1 = d1.g("pageautovoiceswitch", false);
                if (r0 == true) goto L18;
                if (r1 == true) goto L18;
                if (this.c.c() == true) goto L18;
                com.yy.base.logger.m.r("Crash Happen", true);
                final String r2 = this.a;
                final String r3 = this.b;
                com.yy.base.taskexecutor.u.X(new s(r2, r3), 5000);
            L18:
                if (com.yy.base.utils.g.e() == false) goto L20;
                return;
            L20:
                if (com.yy.base.utils.network.g.E() != null) goto L22;
                return;
            L22:
                if (this.a != null) goto L24;
                return;
            L24:
                if (this.b != null) goto L26;
                return;
            L26:
                if (this.c.c() == true) goto L33;
                com.yy.base.utils.network.g.E().c("HttpRpc", this.a + "_" + this.b);
                return;
            }
        }

        b(r r1, String r2, String r3, com.yy.hiyo.proto.callback.b r4) {
            this.i = r1;
            this.f = r2;
            this.g = r3;
            this.h = r4;
            if (p1.G(r2) == true) goto L5;
        L7:
            com.yy.base.taskexecutor.u.i r5 = null;
        L8:
            this.d = r5;
            return;
        L5:
            if (p1.G(r3) == false) goto L7;
            r5 = m(r2, r3);
            goto L8
        }

        private void l(com.joyy.hagorpc.r r9) {
            if (com.yy.base.utils.g.e() == false) goto L15;
            if (r9 != null) goto L6;
            return;
        L6:
            if (r9.j() == true) goto L17;
            com.yy.base.logger.m.l("ProtoManager", "monitorSendOverflow request: " + r9, new Object[0]);
            if (r9.d() > 5) goto L14;
            if (r9.d() <= 0) goto L12;
            com.yy.base.monitor.c.a.c(100, 1, r9.g() + "_" + r9.b(), "").f();
        L12:
            com.yy.base.monitor.c.a.c(100, 2, r9.b() + "_" + r9.f(), "").f();
            return;
        L14:
            throw new RuntimeException("" + r9.toString() + "  出现多次重试，超出涉及范畴");
        L17:
            return;
        }

        private com.yy.base.taskexecutor.u.i m(String r3, String r4) {
            if (com.yy.base.utils.network.g.E() == null) goto L7;
            if (com.yy.base.utils.network.g.E().d() == false) goto L7;
        L10:
            if (Debug.isDebuggerConnected() == false) goto L12;
            return null;
        L12:
            if (com.yy.base.g.t == false) goto L16;
            a r1 = new a(this, r3, r4);
            com.yy.base.taskexecutor.u.X(r1, 120000);
            return r1;
        L16:
            return null;
        L7:
            if (com.yy.base.utils.g.e() == true) goto L10;
            return null;
        }

        private void n(com.yy.base.taskexecutor.u.i r2, String r3, String r4) {
            if (r2 == null) goto L11;
            r2.setArg(Boolean.TRUE);
            com.yy.base.taskexecutor.u.Y(r2);
            if (com.yy.base.utils.g.e() == false) goto L6;
            return;
        L6:
            if (com.yy.base.utils.network.g.E() == null) goto L13;
            if (r3 == null) goto L14;
            if (r4 == null) goto L15;
            com.yy.base.utils.network.g.E().e("HttpRpc", r3 + "_" + r4);
            return;
        L15:
            return;
        L14:
            return;
        L13:
            return;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public long b() {
            com.yy.hiyo.proto.callback.b r0 = this.h;
            if (r0 == null) goto L7;
            return r0.b();
        L7:
            return super.b();
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean d() {
            com.yy.hiyo.proto.callback.b r0 = this.h;
            if (r0 == null) goto L7;
            return r0.d();
        L7:
            return super.d();
        }

        @Override // com.yy.hiyo.proto.callback.a, com.yy.hiyo.proto.callback.b
        public void e(@Nullable T r4) {
            n(this.d, this.f, this.g);
            com.yy.hiyo.proto.callback.b r0 = this.h;
            if (r0 == null) goto L6;
            r0.e(r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            n(this.d, this.f, this.g);
            com.yy.hiyo.proto.callback.b r0 = this.h;
            if (r0 != null) goto L5;
        L7:
            return false;
        L5:
            if (r0.f(r4, r5, r6) == false) goto L7;
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            n(this.d, this.f, this.g);
            com.yy.hiyo.proto.callback.b r0 = this.h;
            if (r0 != null) goto L5;
        L7:
            return false;
        L5:
            if (r0.g(r4) == false) goto L7;
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.a, com.yy.hiyo.proto.callback.g
        public boolean g0() {
            com.yy.hiyo.proto.callback.b r0 = this.h;
            if (r0 == null) goto L7;
            return r0.g0();
        L7:
            return super.g0();
        }

        @Override // com.yy.hiyo.proto.callback.b
        public void h(com.yy.hiyo.proto.callback.b.a r2) {
            com.yy.hiyo.proto.callback.b r0 = this.h;
            if (r0 == null) goto L5;
            r0.h(r2);
            return;
        L5:
            super.h(r2);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public void i(boolean r2) {
            super.i(r2);
            com.yy.hiyo.proto.callback.b r0 = this.h;
            if (r0 == null) goto L6;
            r0.i(r2);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.a
        public void j(@Nullable com.joyy.hagorpc.r r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            com.yy.hiyo.proto.callback.b.a r0 = new com.yy.hiyo.proto.callback.b.a();
            r0.a = r4.g();
            r0.b = r4.b();
            r0.c = r4.h();
            r0.d = r4.f();
            h(r0);
            l(r4);
        }

        @Override // com.yy.hiyo.proto.callback.a
        public void k(@NonNull T r4, long r5, String r7) {
            n(this.d, this.f, this.g);
            com.yy.hiyo.proto.callback.b r0 = this.h;
            if ((r0 instanceof com.yy.hiyo.proto.callback.d) == false) goto L5;
            ((com.yy.hiyo.proto.callback.d) r0).l(r4, r5, r7);
            return;
        L5:
            r0.e(r4);
        }
    }

    private static class c {
        private static final r a = null;

        static {
            a = new r(null);
        }

        static /* synthetic */ r a() {
            return a;
        }
    }

    public static class d {
        public long a;
        public long b;
        public long c;
        public long d;

        public d() {
        }

        public String toString() {
            return "Page{snap='" + this.a + "', offset='" + this.b + "', limit='" + this.c + "', total='" + this.d + "'}";
        }
    }

    private r() {
        com.yy.base.taskexecutor.u.W(new q(this));
    }

    /* synthetic */ r(a r1) {
        this();
    }

    private <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void A(String r10, REQ r11, com.yy.hiyo.proto.rpc.a<REQ, RES> r12, @Nullable com.yy.hiyo.proto.callback.d<RES> r13, boolean r14) {
        if (com.yy.base.utils.g.e() == false) goto L6;
        if (r12 == null) goto L6;
        com.yy.base.logger.perf.a.a("Net_WSRequest %s %s", new Object[]{r12.a, r12.b()});
    L6:
        RPCManagerWrapper.o0(r10, r11, r12, n(r12.a, r12.b(), System.currentTimeMillis(), r13), !r14);
    }

    private <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void J(String r7, REQ r8, @Nullable com.yy.hiyo.proto.callback.d<RES> r9, boolean r10) {
        t(r7, r8, t.a(r8, r9), r10, r9);
    }

    private <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void K(final String r8, final REQ r9, @Nullable final com.yy.hiyo.proto.callback.d<RES> r10, final boolean r11) {
        if (com.yy.base.utils.g.e() == false) goto L6;
        com.yy.hiyo.proto.rpc.a r0 = t.a(r9, r10);
        com.yy.base.monitor.c.a.c(1, 0, r0.a, r0.b()).f();
    L6:
        if (d1.g("disable_proto_send_executor", true) == false) goto L8;
        J(r8, r9, r10, r11);
        return;
    L8:
        com.yy.base.taskexecutor.u.q(new p(this, r8, r9, r10, r11));
    }

    public static void Q(com.yy.hiyo.proto.preventduplicater.d r0) {
        a = r0;
    }

    public static void V(String r5) {
        if (p1.E(r5) == false) goto L6;
        return;
    L6:
        if (r5.startsWith("http://") == false) goto L8;
    L10:
        String r0 = RPCManagerWrapper.W();
        RPCManagerWrapper.C0(r5);
        Log.i("ProtoManager", "update rpc url: " + r5 + "oldUrl: " + r0);
        com.yy.base.logger.m.l("ProtoManager", "update rpc url: %s oldUrl: %s", new Object[]{r5, r0});
        if (p1.k(r0, r5) == true) goto L14;
        o().f(true);
        return;
    L14:
        return;
    L8:
        if (r5.startsWith("https://") == true) goto L10;
        r5 = "https://" + r5;
        goto L10
    }

    public static /* synthetic */ void a(r r0) {
        r0.w();
    }

    public static /* synthetic */ void b(r r0, String r1, AndroidMessage r2, com.yy.hiyo.proto.callback.d r3, boolean r4) {
        r0.x(r1, r2, r3, r4);
    }

    static /* synthetic */ void c(r r0, String r1, AndroidMessage r2, com.yy.hiyo.proto.rpc.a r3, com.yy.hiyo.proto.callback.d r4, boolean r5) {
        r0.A(r1, r2, r3, r4, r5);
    }

    private void f(boolean r2) {
        if (p1.E(RPCManagerWrapper.W()) == false) goto L5;
        return;
    L5:
        if (p1.E(RPCManagerWrapper.b0()) == true) goto L10;
        RPCManagerWrapper.H(r2);
        return;
    }

    private <T> com.yy.hiyo.proto.callback.a<T> n(@Nullable String r1, @Nullable String r2, long r3, com.yy.hiyo.proto.callback.b<T> r5) {
        return new b(this, r1, r2, r5);
    }

    public static r o() {
        return c.a();
    }

    public static boolean u(long r3) {
        if (r3 != 0) goto L5;
        return true;
    L5:
        return false;
    }

    private /* synthetic */ void w() {
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.e, this);
    }

    private /* synthetic */ void x(String r1, AndroidMessage r2, com.yy.hiyo.proto.callback.d r3, boolean r4) {
        J(r1, r2, r3, r4);
    }

    public static d y(Page r3) {
        d r0 = new d();
        r0.a = r3.snap.longValue();
        r0.c = r3.limit.longValue();
        r0.b = r3.offset.longValue();
        r0.d = r3.total.longValue();
        return r0;
    }

    public static Page z(d r3) {
        Page.Builder r0 = new Page.Builder();
        r0.snap(Long.valueOf(r3.a));
        r0.limit(Long.valueOf(r3.c));
        r0.offset(Long.valueOf(r3.b));
        return r0.build();
    }

    public void B(com.yy.hiyo.proto.callback.f r1) {
        RPCManagerWrapper.i0(r1);
    }

    public <T> void C(com.yy.hiyo.proto.a<T> r1) {
        RPCManagerWrapper.i0(r1);
    }

    public <T> void D(Class<T> r1, com.yy.hiyo.proto.thirdnotify.b<T> r2) {
        RPCManagerWrapper.i0(r2);
    }

    public void E(INotifyInterceptor r1) {
        RPCManagerWrapper.k0(r1);
    }

    public void F(com.yy.hiyo.proto.callback.h r1) {
        RPCManagerWrapper.l0(r1);
    }

    public <RES extends AndroidMessage<RES, ?>> void G(RES r7, @Nullable com.yy.hiyo.proto.callback.d<RES> r8) {
        RPCManagerWrapper.n0(r7, n(null, null, System.currentTimeMillis(), r8));
    }

    public <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void H(REQ r3, @Nullable com.yy.hiyo.proto.callback.d<RES> r4) {
        K("", r3, r4, false);
    }

    public <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void I(String r2, REQ r3, @Nullable com.yy.hiyo.proto.callback.d<RES> r4) {
        K(r2, r3, r4, false);
    }

    public void L(String r7, String r8, byte[] r9, @Nullable com.yy.hiyo.proto.callback.b<byte[]> r10) {
        RPCManagerWrapper.p0(r7, r8, r9, n(r7, r8, System.currentTimeMillis(), r10));
    }

    public <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void M(REQ r3, @Nullable com.yy.hiyo.proto.callback.d<RES> r4) {
        K("", r3, r4, true);
    }

    public <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void N(String r2, REQ r3, @Nullable com.yy.hiyo.proto.callback.d<RES> r4) {
        K(r2, r3, r4, true);
    }

    public synchronized void O(long r11, String r13, boolean r14) {
        monitor-enter(this);
        String r0 = RPCManagerWrapper.b0();     // Catch: Throwable -> L34
        long r1 = RPCManagerWrapper.c0();     // Catch: Throwable -> L34
        Object[] r5 = new Object[4];     // Catch: Throwable -> L34
        r5[0] = Long.valueOf(r11);     // Catch: Throwable -> L34
        if (r13 == null) goto L6;
        int r6 = r13.length();     // Catch: Throwable -> L34
    L7:
        r5[1] = Integer.valueOf(r6);     // Catch: Throwable -> L34
        r5[2] = Long.valueOf(r1);     // Catch: Throwable -> L34
        if (r0 == null) goto L10;
        int r2 = r0.length();     // Catch: Throwable -> L34
    L11:
        r5[3] = Integer.valueOf(r2);     // Catch: Throwable -> L34
        com.yy.base.logger.m.l("ProtoManager", "setCurToken: (%d, token length %d); (Old: %d, old token length %s)", r5);     // Catch: Throwable -> L34
        Object[] r4 = new Object[1];     // Catch: Throwable -> L34
        if (r14 == false) goto L14;
        int r7 = 1;
    L15:
        r4[0] = Integer.valueOf(r7);     // Catch: Throwable -> L34
        com.yy.base.logger.m.l("ProtoManager", "setCurToken: forceReConnect: %d", r4);     // Catch: Throwable -> L34
        com.yy.base.env.l.F();     // Catch: Throwable -> L34
        RPCManagerWrapper.A0(r11, r13);     // Catch: Throwable -> L34
        if (p1.G(r13) == false) goto L19;
        RPCManagerWrapper.u0(false);     // Catch: Throwable -> L34
    L19:
        if (r11 != r1) goto L31;
        if (r14 == true) goto L31;
        boolean r12 = d1.g("wsTokenProtectNew", true);     // Catch: Throwable -> L34
        WsStatus r15 = RPCManagerWrapper.a0();     // Catch: Throwable -> L34
        if (d1.g("wsclient_token_uniformity_opt_off", false) == false) goto L27;
        if (r12 == false) goto L31;
        if (r15 != WsStatus.CONNECT_FAIL) goto L31;
    L30:
        r14 = true;
        goto L31
    L27:
        if (r12 == false) goto L31;
        if (r15 != WsStatus.CONNECT_SUCCESS) goto L30;
    L31:
        f(r14);     // Catch: Throwable -> L34
        monitor-exit(this);
        return;
    L14:
        r7 = 0;
        goto L15
    L10:
        r2 = 0;
        goto L11
    L6:
        r6 = 0;
    L34:
        th = move-exception;
        throw th;
    }

    public void P(String r1) {
        RPCManagerWrapper.B0(r1);
    }

    public void R(int r1) {
        RPCManagerWrapper.w0(Integer.valueOf(r1));
    }

    public void S(com.yy.hiyo.proto.callback.f r1) {
        RPCManagerWrapper.y0(r1);
    }

    public <T> void T(com.yy.hiyo.proto.a<T> r1) {
        RPCManagerWrapper.y0(r1);
    }

    public void U(com.yy.hiyo.proto.thirdnotify.b r1) {
        RPCManagerWrapper.y0(r1);
    }

    public void d(INotifyInterceptor r1) {
        RPCManagerWrapper.y(r1);
    }

    public void e(com.yy.hiyo.proto.callback.h r1) {
        RPCManagerWrapper.z(r1);
    }

    public void g() {
        RPCManagerWrapper.J();
    }

    public long h() {
        return RPCManagerWrapper.L();
    }

    public String i() {
        return RPCManagerWrapper.f0();
    }

    public long j() {
        return RPCManagerWrapper.c0();
    }

    public WsStatus k() {
        return RPCManagerWrapper.a0();
    }

    public Header l(String r1) {
        return m(r1).build();
    }

    public Header.Builder m(String r2) {
        return com.joyy.hagorpc.internal.f0.a(r2, false).lang(SystemUtils.g()).back_ground(Boolean.valueOf(!com.yy.base.g.t));
    }

    @Override // com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r3) {
        if (r3.a == com.yy.framework.core.e.e) goto L5;
        return;
    L5:
        if (((Boolean) r3.b).booleanValue() == false) goto L7;
        RPCManagerWrapper.D();
        return;
    L7:
        RPCManagerWrapper.B();
    }

    public String p(int r1) {
        switch(r1) {
            case 0: goto L19;
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            case 7: goto L5;
            default: goto L3;
        };
    L3:
        return "系统错误";
    L5:
        return "服务器忙";
    L7:
        return "账号被封禁";
    L9:
        return "不再支持该版本";
    L11:
        return "服务器不支持的uri";
    L13:
        return "未授权";
    L15:
        return "cookie错误";
    L17:
        return "参数错误";
    L19:
        return "成功";
    }

    public String q() {
        return RPCManagerWrapper.Y();
    }

    public long r() {
        return RPCManagerWrapper.Z();
    }

    public String s() {
        return RPCManagerWrapper.X();
    }

    public <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void t(String r9, REQ r10, com.yy.hiyo.proto.rpc.a<REQ, RES> r11, boolean r12, @Nullable com.yy.hiyo.proto.callback.d<RES> r13) {
        com.yy.hiyo.proto.preventduplicater.d r6 = a;
        if (r6 == null) goto L12;
        if (r6.a(r9, r10, r11, r13, r12) == false) goto L12;
        if (b != null) goto L9;
        b = new a(this);
    L9:
        r6.b(r9, r10, r11, r13, r12, b);
        return;
    L12:
        if (com.yy.base.utils.g.e() == true) goto L14;
        com.yy.base.monitor.c.a.c(1, 0, r11.a, r11.b()).f();
    L14:
        A(r9, r10, r11, r13, r12);
    }

    public boolean v() {
        if (k() != WsStatus.CONNECT_SUCCESS) goto L5;
        return true;
    L5:
        return false;
    }
}
