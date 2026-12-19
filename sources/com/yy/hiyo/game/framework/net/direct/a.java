package com.yy.hiyo.game.framework.net.direct;

import com.hiyo.grace.Grace;
import com.hiyo.grace.Request;
import com.hiyo.grace.f0;
import com.hiyo.grace.r1;
import com.hiyo.grace.s1;
import com.hiyo.grace.y1;
import com.hiyo.grace.z1;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.framework.net.c;
import com.yy.hiyo.game.framework.net.d;

/* JADX INFO: loaded from: classes8.dex */
public class a implements c {
    private final Grace a;
    private final boolean b;
    private y1 c;
    private d d;
    com.yy.hiyo.game.framework.net.a e;

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.net.direct.a$a, reason: collision with other inner class name */
    class C1858a extends Request.a<s1> {
        final /* synthetic */ a a;

        C1858a(a r1) {
            this.a = r1;
        }
    }

    class b extends z1 {
        private boolean a;
        final /* synthetic */ a b;

        /* JADX INFO: renamed from: com.yy.hiyo.game.framework.net.direct.a$b$a, reason: collision with other inner class name */
        class RunnableC1859a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ b c;

            RunnableC1859a(b r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (b.g(this.c) == true) goto L6;
                a.e(this.c.b).d(this.a, this.b);
                b.h(this.c, true);
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.game.framework.net.direct.a$b$b, reason: collision with other inner class name */
        class RunnableC1860b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ Throwable b;
            final /* synthetic */ int c;
            final /* synthetic */ b d;

            RunnableC1860b(b r1, String r2, Throwable r3, int r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.e(this.d.b).c(this.a, this.b, this.c);
                if (b.g(this.d) == true) goto L6;
                a.e(this.d.b).d("", -1);
                b.h(this.d, true);
                return;
            }
        }

        b(a r1) {
            this.b = r1;
        }

        static /* synthetic */ boolean g(b r0) {
            return r0.a;
        }

        static /* synthetic */ boolean h(b r0, boolean r1) {
            r0.a = r1;
            return r1;
        }

        @Override // com.hiyo.grace.z1
        public void a(y1 r3, int r4, String r5) {
            super.a(r3, r4, r5);
            m.l("WebSocketDirect", "websocket.onClosed, code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r5});
            u.X(new RunnableC1859a(this, r5, r4), 1000);
        }

        @Override // com.hiyo.grace.z1
        public void b(y1 r4, int r5, String r6) {
            m.l("WebSocketDirect", "websocket.onClosing", new Object[0]);
            super.b(r4, r5, r6);
        }

        @Override // com.hiyo.grace.z1
        public void c(y1 r4, int r5, Throwable r6) {
            super.c(r4, r5, r6);
            if (r6 == null) goto L5;
            String r7 = r6.toString();
        L6:
            m.c("WebSocketDirect", "websocket.onFailure:" + r7, r6, new Object[0]);
            u.X(new RunnableC1860b(this, r7, r6, r5), 1000);
            return;
        L5:
            r7 = "";
            goto L6
        }

        @Override // com.hiyo.grace.z1
        public void d(y1 r1, String r2) {
            super.d(r1, r2);
            a.e(this.b).a(r2);
        }

        @Override // com.hiyo.grace.z1
        public void e(y1 r1, byte[] r2) {
            super.e(r1, r2);
            a.e(this.b).e(r2);
        }

        @Override // com.hiyo.grace.z1
        public void f(y1 r3, r1 r4, String r5) {
            super.f(r3, r4, r5);
            String r6 = r4.j().f("Sec-WebSocket-Protocol", "");
            Object[] r0 = new Object[3];
            r0[0] = r6;
            r0[1] = r5;
            if (r3 != null) goto L5;
            String r7 = "unknown";
        L6:
            r0[2] = r7;
            m.l("WebSocketDirect", "websocket.onOpen, selectedProtocol: %s, remoteIp: %s, network: %s", r0);
            if (r5 == null) goto L9;
            this.b.e.b(r5);
        L9:
            a.e(this.b).b(r6, this.b.e);
            return;
        L5:
            r7 = r3.a();
            goto L6
        }
    }

    public a(Grace r2, boolean r3) {
        this.e = new com.yy.hiyo.game.framework.net.a();
        this.a = r2;
        this.b = r3;
    }

    static /* synthetic */ d e(a r0) {
        return r0.d;
    }

    private static void f(Grace r2) {
        if (r2 != null) goto L9;
        return;
    L9:
        r2.i(null);     // Catch: Exception -> L6
        r2.h(null);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        m.d("WebSocketDirect", "cleanupOkHttpClient failed, message: %s", new Object[]{e.getMessage()});
    }

    @Override // com.yy.hiyo.game.framework.net.c
    public void a(byte[] r3) {
        y1 r0 = this.c;
        if (r0 == null) goto L6;
        r0.b(r3);
        return;
    L6:
        if (g.f == true) goto L10;
        m.l("WebSocketDirect", "sendBinary when WebSocketImpl not Exist!", new Object[0]);
        return;
    L10:
        throw new RuntimeException("WebSocketDirectsendBinary when WebSocketImpl not Exist!");
    }

    @Override // com.yy.hiyo.game.framework.net.c
    public void b() {
        m.l("WebSocketDirect", "cleanup: mIsShareOkHttpClient: " + this.b, new Object[0]);
        if (this.b == true) goto L6;
        f(this.a);
        return;
    }

    @Override // com.yy.hiyo.game.framework.net.c
    public void c(String r3, String r4, d r5, String r6, String r7) {
        this.d = r5;
        f0.a r8 = new f0.a();
        m.l("WebSocketDirect", "websocket.open: %s, protocols: %s, roomId: %s, gameId: %s", new Object[]{r3, r4, r6, r7});
        if (r4.isEmpty() == true) goto L5;
        r8.a("Sec-WebSocket-Protocol", r4);
    L5:
        this.c = new com.yy.base.okhttp.websocket.ws.b(this.a).a(new C1858a(this).get().headers(r8.c()).url(r3).build(), new b(this), null);
    }

    @Override // com.yy.hiyo.game.framework.net.c
    public void close() {
        StringBuilder r0 = new StringBuilder();
        r0.append("close, webSocketImpl is not null: ");
        if (this.c == null) goto L5;
        boolean r1 = true;
    L6:
        r0.append(r1);
        m.l("WebSocketDirect", r0.toString(), new Object[0]);
        y1 r2 = this.c;
        if (r2 == null) goto L10;
        m.l("WebSocketDirect", "close, result: " + r2.close(1000, "close by myself"), new Object[0]);
        return;
    L10:
        if (g.f == true) goto L14;
        m.l("WebSocketDirect", "close when WebSocketImpl not Exist!", new Object[0]);
        return;
    L14:
        throw new RuntimeException("WebSocketDirectclose when WebSocketImpl not Exist!");
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.yy.hiyo.game.framework.net.c
    public void d(String r3) {
        y1 r0 = this.c;
        if (r0 == null) goto L6;
        r0.send(r3);
        return;
    L6:
        if (g.f == true) goto L10;
        m.l("WebSocketDirect", "sendString when WebSocketImpl not Exist!", new Object[0]);
        return;
    L10:
        throw new RuntimeException("WebSocketDirectsendString when WebSocketImpl not Exist!");
    }

    protected void finalize() throws Throwable {
        super.finalize();
        m.l("WebSocketDirect", "finalize", new Object[0]);
    }
}
