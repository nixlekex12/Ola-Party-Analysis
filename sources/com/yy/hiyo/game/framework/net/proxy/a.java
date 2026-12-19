package com.yy.hiyo.game.framework.net.proxy;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.joyy.hagorpc.WsStatus;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.r;
import common.Header;
import ikxd.gameproxy.GameDataNotify;
import ikxd.gameproxy.GameDataReq;
import ikxd.gameproxy.GameProxy;
import ikxd.gameproxy.Uri;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import okio.ByteString;

/* JADX INFO: loaded from: classes8.dex */
public class a implements com.yy.hiyo.game.framework.net.c {
    private static int r;
    private boolean a;
    private final ArrayList<g> b;
    private WsStatus c;
    private com.yy.hiyo.proto.callback.f d;
    private com.yy.hiyo.proto.callback.h e;
    private final HashMap<Integer, WeakReference<a>> f;
    private final byte[] g;
    private final byte[] h;
    private final byte[] i;
    private final byte[] j;
    private final int k;
    private com.yy.hiyo.game.framework.net.d l;
    private int m;
    private String n;
    private String o;
    private final Handler p;
    private Runnable q;

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.net.proxy.a$a, reason: collision with other inner class name */
    class C1863a extends com.yy.hiyo.proto.callback.d<GameProxy> {
        final /* synthetic */ Header d;
        final /* synthetic */ a f;

        C1863a(a r1, Header r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((GameProxy) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            m.d("WebSocketProxy", "proxySend retryWhenError", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.d("WebSocketProxy", "proxySend retryWhenTimeout : %s ,seqId = %s", new Object[]{Boolean.valueOf(r4), this.d.seqid});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            return 0;
        }

        public void m(@Nullable GameProxy r1) {
        }
    }

    class b implements com.yy.hiyo.proto.callback.f<GameProxy> {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull GameProxy r5) {
            if (m.o() == true) goto L6;
            m.o();
        L6:
            if (r5.uri == Uri.kUriGameDataNotify) goto L8;
            return;
        L8:
            if (m.o() == true) goto L10;
            m.o();
        L10:
            GameDataNotify r0 = r5.game_data_notify;
            if (r0 != null) goto L13;
            return;
        L13:
            if (m.o() == true) goto L15;
            m.o();
        L15:
            a.e(this.a, r5.header.roomid, new String(r0.header.toByteArray()), r0.body.toByteArray());
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "ikxd_gameproxy_d";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((GameProxy) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class c implements com.yy.hiyo.proto.callback.h {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.callback.h
        public void a(WsStatus r2, String r3, int r4, String r5) {
            m.d("JavaWebSocketProxy", "onSocketStateChanged status=%s", new Object[]{r2});
            a.f(this.a, r2, r5);
        }
    }

    class d implements Runnable {
        final /* synthetic */ a a;

        d(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.g(this.a, "", 99);
        }
    }

    class e implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ a c;

        e(a r1, String r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.h(this.c) == null) goto L5;
            a.h(this.c).c(this.a, null, this.b);
        L5:
            a.i(this.c, this.a);
        }
    }

    class f implements Runnable {
        final /* synthetic */ com.yy.hiyo.game.framework.net.d a;
        final /* synthetic */ String b;
        final /* synthetic */ a c;

        f(a r1, com.yy.hiyo.game.framework.net.d r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.game.framework.net.d r0 = this.a;
            if (r0 == null) goto L6;
            r0.d(this.b, -1);
            return;
        }
    }

    private static class g {
        int a;
        String b;

        g(int r1, String r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    static class h {
        int a;
        int b;
        int c;

        h() {
        }
    }

    static {
    }

    public a() {
        this.b = new ArrayList(8);
        this.c = WsStatus.CONNECT_SUCCESS;
        this.d = new b(this);
        this.e = new c(this);
        this.f = new HashMap(1);
        this.g = new byte[0];
        this.m = 0;
        this.n = "";
        this.o = "";
        this.p = new Handler(Looper.getMainLooper());
        this.q = new d(this);
        int r0 = r + 1;
        r = r0;
        this.k = r0;
        this.h = ("[2," + r0 + ",1]").getBytes();
        this.i = ("[2," + r0 + ",2]").getBytes();
        this.j = ("[3," + r0 + "]").getBytes();
    }

    static /* synthetic */ void e(a r0, String r1, String r2, byte[] r3) {
        r0.j(r1, r2, r3);
    }

    static /* synthetic */ void f(a r0, WsStatus r1, String r2) {
        r0.t(r1, r2);
    }

    static /* synthetic */ void g(a r0, String r1, int r2) {
        r0.q(r1, r2);
    }

    static /* synthetic */ com.yy.hiyo.game.framework.net.d h(a r0) {
        return r0.l;
    }

    static /* synthetic */ void i(a r0, String r1) {
        r0.p(r1);
    }

    private void j(String r6, String r7, byte[] r8) {
        h r9 = u(r7);
        if (r9 != null) goto L6;
        m.d("JavaWebSocketProxy", "appReceiveData, parseHeader failed, header: %s", new Object[]{r7});
        return;
    L6:
        int r10 = r9.a;
        int r2 = r9.b;
        HashMap<Integer, WeakReference<a>> r3 = this.f;
        monitor-enter(r3);
        WeakReference<a> r4 = this.f.get(Integer.valueOf(r2));     // Catch: Throwable -> L36
        monitor-exit(r3);     // Catch: Throwable -> L36
        if (r4 != null) goto L13;
        m.o();
        return;
    L13:
        a r5 = r4.get();
        if (r5 != null) goto L16;
    L34:
        m.d("JavaWebSocketProxy", "appReceiveData, couldn't find WebSocket instance!", new Object[0]);
        return;
    L16:
        if (r5.l == null) goto L34;
        if (r10 != 1) goto L21;
        r5.r("");
        return;
    L21:
        if (r10 != 2) goto L27;
        if (r9.c != 1) goto L25;
        r5.s(new String(r8));
        return;
    L25:
        r5.n(r8);
        return;
    L27:
        if (r10 != 4) goto L30;
        r5.q("", -1001);
        return;
    L30:
        if (r10 != 3) goto L32;
        r5.o("");
        return;
    L32:
        m.d("JavaWebSocketProxy", "Invalid command: %d", new Object[]{Integer.valueOf(r10)});
        return;
    L36:
        th = move-exception;
        throw th;
    }

    private void k() {
        Runnable r0 = this.q;
        if (r0 == null) goto L6;
        this.p.removeCallbacks(r0);
        this.q = null;
        return;
    }

    private ArrayList<a> l() {
        HashMap<Integer, WeakReference<a>> r0 = this.f;
        monitor-enter(r0);
    L27:
        th = move-exception;
        throw th;
    L5:
        if (this.f.size() <= 0) goto L7;
        ArrayList<a> r1 = new ArrayList(this.f.size());     // Catch: Throwable -> L27
        Set<Integer> r2 = this.f.keySet();     // Catch: Throwable -> L27
        if (r2 != null) goto L12;
    L25:
        monitor-exit(r0);     // Catch: Throwable -> L27
        return r1;
    L12:
        if (r2.size() <= 0) goto L25;
        Iterator<Integer> r3 = r2.iterator();     // Catch: Throwable -> L27
    L15:
        if (r3.hasNext() == false) goto L25;
        Integer r4 = r3.next();     // Catch: Throwable -> L27
        WeakReference<a> r5 = this.f.get(r4);     // Catch: Throwable -> L27
        if (r5 == null) goto L15;
        a r6 = r5.get();     // Catch: Throwable -> L27
        if (r6 == null) goto L15;
        if (r6.l == null) goto L15;
        r1.add(r6);     // Catch: Throwable -> L27
        goto L15
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L27
        return null;
    }

    private boolean m() {
        if (this.c != WsStatus.CONNECT_SUCCESS) goto L5;
        return true;
    L5:
        return false;
    }

    private void n(byte[] r2) {
        com.yy.hiyo.game.framework.net.d r0 = this.l;
        if (r0 == null) goto L6;
        r0.e(r2);
        return;
    }

    private void o(String r8) {
        if (this.m == 3) goto L12;
        k();
        this.m = 3;
        this.p.postDelayed(new f(this, this.l, r8), 1000);
        HashMap<Integer, WeakReference<a>> r9 = this.f;
        monitor-enter(r9);
        this.f.remove(Integer.valueOf(this.k));     // Catch: Throwable -> L9
        m.l("JavaWebSocketProxy", "notifyWebSocketOnClose, sWebSocketProxyMap size: %d", new Object[]{Integer.valueOf(this.f.size())});     // Catch: Throwable -> L9
        monitor-exit(r9);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    L12:
        m.d("JavaWebSocketProxy", "notifyWebSocketOnClose cid %d was closed!", new Object[]{Integer.valueOf(this.k)});
    }

    private void p(String r6) {
        if (this.m == 3) goto L15;
        k();
        this.m = 3;
        com.yy.hiyo.game.framework.net.d r0 = this.l;
        if (r0 == null) goto L7;
        r0.d(r6, -1);
    L7:
        HashMap<Integer, WeakReference<a>> r7 = this.f;
        monitor-enter(r7);
        this.f.remove(Integer.valueOf(this.k));     // Catch: Throwable -> L12
        m.l("JavaWebSocketProxy", "notifyWebSocketOnCloseWithoutDelay, sWebSocketProxyMap size: %d", new Object[]{Integer.valueOf(this.f.size())});     // Catch: Throwable -> L12
        monitor-exit(r7);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    L15:
        m.d("JavaWebSocketProxy", "notifyWebSocketOnCloseWithoutDelay cid %d was closed!", new Object[]{Integer.valueOf(this.k)});
    }

    private void q(String r4, int r5) {
        int r0 = this.m;
        if (r0 != 2) goto L5;
    L9:
        m.w("JavaWebSocketProxy", "notifyWebSocketOnError, cid (%d) is closing or closed!", new Object[]{Integer.valueOf(this.k)});
        return;
    L5:
        if (r0 == 3) goto L9;
        this.m = 2;
        this.p.postDelayed(new e(this, r4, r5), 1000);
    }

    private void r(String r3) {
        this.m = 1;
        k();
        com.yy.hiyo.game.framework.net.d r0 = this.l;
        if (r0 == null) goto L6;
        r0.b(r3, new com.yy.hiyo.game.framework.net.a());
        return;
    }

    private void s(String r2) {
        com.yy.hiyo.game.framework.net.d r0 = this.l;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    private void t(WsStatus r9, String r10) {
        m.l("JavaWebSocketProxy", "onAppChannelStateChanged: state: %d", new Object[]{r9});
        this.c = r9;
        if (r9 != WsStatus.CONNECT_SUCCESS) goto L17;
        ArrayList<g> r0 = this.b;
        monitor-enter(r0);
        Iterator<g> r11 = this.b.iterator();     // Catch: Throwable -> L13
    L8:
        if (r11.hasNext() == false) goto L10;
        g r12 = r11.next();     // Catch: Throwable -> L13
        String r1 = "[3," + r12.a + "]";     // Catch: Throwable -> L13
        m.l("JavaWebSocketProxy", "onAppChannelStateChanged, send close event (cid: %d, context: %s) to game proxy!", new Object[]{Integer.valueOf(r12.a), r12.b});     // Catch: Throwable -> L13
        v(r12.b, r1.getBytes(), this.g);     // Catch: Throwable -> L13
        goto L8
    L10:
        this.b.clear();     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    L17:
        if (r9 != WsStatus.CONNECT_FAIL) goto L19;
    L20:
        ArrayList<a> r13 = l();
        if (r13 != null) goto L23;
        return;
    L23:
        if (r13.isEmpty() == true) goto L44;
        Iterator<a> r14 = r13.iterator();
    L26:
        if (r14.hasNext() == false) goto L45;
        a r2 = r14.next();
        ArrayList<g> r3 = this.b;
        monitor-enter(r3);
        this.b.add(new g(r2.k, r2.n));     // Catch: Throwable -> L32
        monitor-exit(r3);     // Catch: Throwable -> L32
        r2.q(r10, -1002);
    L32:
        th = move-exception;
        throw th;
    L45:
        return;
    L44:
        return;
    L19:
        if (r9 == WsStatus.CONNECT_NONE) goto L20;
    }

    private h u(String r9) {
        String r0 = r9.trim();
        if (r0.charAt(0) == '[') goto L7;
        m.d("JavaWebSocketProxy", "trimmedHeader[0] is not [, header: " + r9, new Object[0]);
        return null;
    L7:
        if (r0.charAt(r0.length() - 1) == ']') goto L10;
        m.d("JavaWebSocketProxy", "trimmedHeader[' + (trimmedHeader.length-1) + '] is not ], header: " + r9, new Object[0]);
        return null;
    L10:
        String[] r1 = r0.substring(1, r0.length() - 1).split(",");
        if (r1.length != 2) goto L13;
    L16:
        h r10 = new h();
        r10.a = Integer.parseInt(r1[0].trim());
        r10.b = Integer.parseInt(r1[1].trim());
        if (r1.length != 3) goto L19;
        int r2 = Integer.parseInt(r1[2].trim());
    L20:
        r10.c = r2;
        return r10;
    L19:
        r2 = -1;
        goto L20
    L13:
        if (r1.length == 3) goto L16;
        m.d("JavaWebSocketProxy", "Wrong element count: " + r1.length + ", header: " + r9, new Object[0]);
        return null;
    }

    @Override // com.yy.hiyo.game.framework.net.c
    public void a(byte[] r5) {
        if (this.m == 1) goto L5;
        m.d("JavaWebSocketProxy", "sendBinary ws isn't opened!", new Object[0]);
        return;
    L5:
        if (m() == false) goto L7;
        v(this.n, this.i, r5);
        return;
    L7:
        m.d("JavaWebSocketProxy", "sendBinary, channel isn't ready!", new Object[0]);
    }

    @Override // com.yy.hiyo.game.framework.net.c
    public void b() {
        x();
    }

    @Override // com.yy.hiyo.game.framework.net.c
    public void c(String r4, String r5, com.yy.hiyo.game.framework.net.d r6, String r7, String r8) {
        w();
        this.n = r7;
        this.o = r8;
        m.l("JavaWebSocketProxy", "WS open, context: %s", new Object[]{r7});
        this.l = r6;
        if (m() == false) goto L12;
        HashMap<Integer, WeakReference<a>> r9 = this.f;
        monitor-enter(r9);
        this.f.put(Integer.valueOf(this.k), new WeakReference(this));     // Catch: Throwable -> L9
        m.l("JavaWebSocketProxy", "open, sWebSocketProxyMap size: %d", new Object[]{Integer.valueOf(this.f.size())});     // Catch: Throwable -> L9
        monitor-exit(r9);     // Catch: Throwable -> L9
        v(this.n, ("[1," + this.k + ",\"" + r4 + "\"]").getBytes(), this.g);
        Handler r10 = this.p;
        Runnable r11 = this.q;
        long r12 = 10000;
    L13:
        r10.postDelayed(r11, r12);
        return;
    L9:
        th = move-exception;
        throw th;
    L12:
        r10 = this.p;
        r11 = this.q;
        r12 = 1000;
        goto L13
    }

    @Override // com.yy.hiyo.game.framework.net.c
    public void close() {
        m.l("JavaWebSocketProxy", "WS connection id (%d), context (%s) requests to close!", new Object[]{Integer.valueOf(this.k), this.n});
        int r0 = this.m;
        if (r0 != 2) goto L5;
        return;
    L5:
        if (r0 == 3) goto L22;
        this.m = 2;
        if (m() == false) goto L10;
        m.l("JavaWebSocketProxy", "close, ws cid (%d) context (%s) send close event to gameproxy!", new Object[]{Integer.valueOf(this.k), this.n});
        v(this.n, this.j, this.g);
    L14:
        x();
        o("");
        return;
    L10:
        m.l("JavaWebSocketProxy", "channel isn't ready, cache cid (%d) context (%s)", new Object[]{Integer.valueOf(this.k), this.n});
        ArrayList<g> r1 = this.b;
        monitor-enter(r1);
        this.b.add(new g(this.k, this.n));     // Catch: Throwable -> L16
        monitor-exit(r1);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.game.framework.net.c
    public void d(String r5) {
        if (this.m == 1) goto L5;
        m.d("JavaWebSocketProxy", "sendString ws isn't opened!", new Object[0]);
        return;
    L5:
        if (m() == false) goto L7;
        v(this.n, this.h, r5.getBytes());
        return;
    L7:
        m.d("JavaWebSocketProxy", "sendString, channel isn't ready!", new Object[0]);
    }

    protected void finalize() throws Throwable {
        m.o();
        super.finalize();
    }

    public void v(String r2, byte[] r3, byte[] r4) {
        m.o();
        GameDataReq r5 = new GameDataReq.Builder().header(ByteString.of(r3)).body(ByteString.of(r4)).build();
        Header r6 = r.o().m("ikxd_gameproxy_d").roomid(r2).gameid(this.o).build();
        GameProxy r7 = new GameProxy.Builder().header(r6).uri(Uri.kUriGameDataReq).game_data_req(r5).build();
        r.o().G(r7, new C1863a(this, r6));
    }

    public void w() {
        if (this.a == true) goto L6;
        m.l("JavaWebSocketProxy", "registerGameProxyNotify", new Object[0]);
        r.o().B(this.d);
        r.o().e(this.e);
        this.a = true;
        return;
    }

    public void x() {
        if (this.a == false) goto L6;
        m.l("JavaWebSocketProxy", "unregisterGameProxyNotify", new Object[0]);
        r.o().S(this.d);
        r.o().F(this.e);
        this.a = false;
        return;
    }
}
