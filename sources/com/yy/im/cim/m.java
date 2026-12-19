package com.yy.im.cim;

import android.text.TextUtils;
import com.joyy.hagorpc.WsStatus;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CRC32;
import kotlin.Unit;

/* JADX INFO: loaded from: classes9.dex */
public class m extends com.yy.framework.core.k implements com.yy.appbase.service.j {
    private boolean a;
    private boolean b;
    private boolean c;
    private boolean d;
    private List<com.yy.appbase.data.m> f;
    private CIMProxy.z g;

    class a implements Runnable {
        final /* synthetic */ m a;

        a(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.yy.hiyo.channel.base.l) this.a.getServiceManager().U(com.yy.hiyo.channel.base.l.class)).CF();
            ((com.yy.hiyo.im.r) this.a.getServiceManager().U(com.yy.hiyo.im.r.class)).kj().c();
        }
    }

    class b implements CIMModule.e {
        final /* synthetic */ com.yy.appbase.service.j.a a;
        final /* synthetic */ int b;
        final /* synthetic */ m c;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ b b;

            a(b r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("CIMServer", "open CIMModule failed, tips: " + this.a + ", retryTimes = " + this.b.b, new Object[0]);
                b r0 = this.b;
                m.zO(r0.c, r0.a, r0.b + 1);
            }
        }

        b(m r1, com.yy.appbase.service.j.a r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.im.cim.CIMModule.e
        public void a() {
            com.yy.base.logger.m.l("CIMServer", "open CIMModule success", new Object[0]);
            m.vO(this.c, true);
            m.wO(this.c, false);
            com.yy.appbase.service.j.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.a();
        L6:
            if (m.xO(this.c) == null) goto L9;
            m r1 = this.c;
            r1.og(m.xO(r1));
        L9:
            if (m.yO(this.c) == null) goto L12;
            m r2 = this.c;
            r2.dN(m.yO(r2));
            return;
        }

        @Override // com.yy.im.cim.CIMModule.e
        public void onError(int r4, String r5) {
            m.wO(this.c, false);
            if (this.b >= 2) goto L5;
            u.X(new a(this, r5), 1000);
            return;
        L5:
            com.yy.base.logger.m.d("CIMServer", "open CIMModule failed, tips: " + r5, new Object[0]);
            com.yy.appbase.service.j.a r0 = this.a;
            if (r0 == null) goto L10;
            r0.onError(r4, r5);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ m a;

        c(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            m r0 = this.a;
            monitor-enter(r0);
        L35:
            th = move-exception;
            throw th;
        L5:
            if (m.xO(this.a) != null) goto L7;
        L33:
            monitor-exit(r0);     // Catch: Throwable -> L35
            return;
        L7:
            if (m.xO(this.a).size() <= 0) goto L33;
            ArrayList r1 = new ArrayList(m.xO(this.a));     // Catch: Throwable -> L35
            monitor-exit(r0);     // Catch: Throwable -> L35
            Iterator r2 = r1.iterator();
        L13:
            if (r2.hasNext() == false) goto L22;
            com.yy.appbase.data.m r3 = (com.yy.appbase.data.m) r2.next();
            String r4 = r3.a();
            CRC32 r5 = new CRC32();
            r5.update(r4.getBytes());
            long r7 = r5.getValue();
            ((com.yy.im.cim.service.d) CIMProxy.d(com.yy.im.cim.service.d.class)).b(new CIMProxy.d0(new CIMProxy.d0.c(r7, "aggregate_" + r4, r3.b(), CIMProxy.FetchStrategy.IgnoreBefore)));
            if (com.yy.base.utils.g.e() == false) goto L13;
            if (TextUtils.isEmpty(r3.b()) == false) goto L13;
            String r6 = p1.o("非法频道大区 cid: %s, region: %s", new Object[]{r4, r3.b()});
            com.yy.base.logger.m.d("CIMServer", r6, new Object[0]);
            throw new IllegalStateException(r6);
        L22:
            if (com.yy.base.g.f == true) goto L25;
            com.yy.base.logger.m.l("CIMServer", "addNotifySources!", new Object[0]);
        L25:
            m r8 = this.a;
            monitor-enter(r8);
            m.xO(this.a).clear();     // Catch: Throwable -> L30
            monitor-exit(r8);     // Catch: Throwable -> L30
            return;
        L30:
            th = move-exception;
            throw th;
        }
    }

    class d implements com.yy.appbase.service.j.a {
        final /* synthetic */ Runnable a;
        final /* synthetic */ m b;

        d(m r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.j.a
        public void a() {
            this.a.run();
        }

        @Override // com.yy.appbase.service.j.a
        public void onError(int r1, String r2) {
        }
    }

    public m(com.yy.framework.core.m r1) {
        super(r1);
        com.yy.hiyo.mvp.base.a.d(new k(this));
    }

    private long AO() {
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Test) goto L6;
        return 1414209574;
    L6:
        return 1236618350;
    }

    private void BO(WsStatus r2, String r3, int r4, String r5) {
        com.yy.base.logger.m.l("CIMServer", "handleSocketChanged status: %s, inited: %b, uid: %d", new Object[]{r2, Boolean.valueOf(this.a), Long.valueOf(com.yy.appbase.account.b.n())});
        if (r2 != WsStatus.CONNECT_SUCCESS) goto L11;
        if (this.a == false) goto L8;
        CIMModule.INSTANCE.socketConnected();
        return;
    L8:
        if (com.yy.appbase.account.b.n() <= 0) goto L20;
        mx();
        return;
    L20:
        return;
    L11:
        if (r2 != WsStatus.CONNECTING) goto L16;
        if (this.a == false) goto L22;
        CIMModule.INSTANCE.socketConnecting();
        return;
    L22:
        return;
    L16:
        if (this.a == false) goto L24;
        CIMModule.INSTANCE.socketDisconnected();
        return;
    }

    private /* synthetic */ Unit CO() {
        z.i().p(com.yy.framework.core.e.s, this);
        com.yy.hiyo.proto.r.o().e(new l(this));
        if (com.yy.base.g.q == false) goto L5;
        com.yy.base.logger.m.l("CIMServer", "try init cim", new Object[0]);
        mx();
        return null;
    L5:
        z.i().p(com.yy.framework.core.e.j, this);
        return null;
    }

    private void DO(com.yy.appbase.service.j.a r2) {
        EO(r2, 0);
    }

    private void EO(com.yy.appbase.service.j.a r5, int r6) {
        if (this.b == false) goto L5;
        return;
    L5:
        this.c = true;
        CIMModule.INSTANCE.open(com.yy.appbase.account.b.n(), new b(this, r5, r6));
    }

    public static /* synthetic */ void tO(m r0, WsStatus r1, String r2, int r3, String r4) {
        r0.BO(r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit uO(m r0) {
        return r0.CO();
    }

    static /* synthetic */ boolean vO(m r0, boolean r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ boolean wO(m r0, boolean r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ List xO(m r0) {
        return r0.f;
    }

    static /* synthetic */ CIMProxy.z yO(m r0) {
        return r0.g;
    }

    static /* synthetic */ void zO(m r0, com.yy.appbase.service.j.a r1, int r2) {
        r0.EO(r1, r2);
    }

    @Override // com.yy.appbase.service.j
    public synchronized void PI(List<com.yy.appbase.data.m> r9) {
        monitor-enter(this);
        monitor-enter(this);     // Catch: Throwable -> L31
    L28:
        th = move-exception;
        throw th;     // Catch: Throwable -> L31
    L5:
        if (this.f == null) goto L14;
        Iterator<com.yy.appbase.data.m> r0 = r9.iterator();     // Catch: Throwable -> L28
    L8:
        if (r0.hasNext() == false) goto L14;
        com.yy.appbase.data.m r1 = r0.next();     // Catch: Throwable -> L28
        Iterator<com.yy.appbase.data.m> r2 = this.f.iterator();     // Catch: Throwable -> L28
        if (r2.hasNext() == false) goto L8;
        if (p1.m(r2.next().a(), r1.a()) == false) goto L8;
        r2.remove();     // Catch: Throwable -> L28
    L14:
        monitor-exit(this);     // Catch: Throwable -> L28
    L16:
        if (com.yy.base.g.f == true) goto L19;
        com.yy.base.logger.m.l("CIMServer", "addNotifySources!", new Object[0]);     // Catch: Throwable -> L31
    L19:
        Iterator<com.yy.appbase.data.m> r10 = r9.iterator();     // Catch: Throwable -> L31
    L21:
        if (r10.hasNext() == false) goto L26;
        com.yy.appbase.data.m r3 = r10.next();     // Catch: Throwable -> L31
        CRC32 r4 = new CRC32();     // Catch: Throwable -> L31
        r4.update(r3.a().getBytes());     // Catch: Throwable -> L31
        long r5 = r4.getValue();     // Catch: Throwable -> L31
        com.yy.im.cim.service.d r6 = (com.yy.im.cim.service.d) CIMProxy.d(com.yy.im.cim.service.d.class);     // Catch: Throwable -> L31
        if (r6 == null) goto L21;
        r6.d(new CIMProxy.d0(new CIMProxy.d0.c(r5, "aggregate_" + r3.a(), r3.b())));     // Catch: Throwable -> L31
        goto L21
    L26:
        monitor-exit(this);
        return;
    L31:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.appbase.service.j
    public Object Q5() {
        return new i(this.mEnvironment);
    }

    @Override // com.yy.appbase.service.j
    public void av(com.yy.appbase.service.j.a r2) {
        if (this.b == false) goto L5;
        r2.a();
        return;
    L5:
        DO(r2);
    }

    @Override // com.yy.appbase.service.j
    public void cG(Object r4) {
        com.yy.base.logger.m.l("CIMServer", "removeRoamingCahtListener!", new Object[0]);
        if (tK() == true) goto L6;
        return;
    L6:
        if (this.g != r4) goto L8;
        this.g = null;
    L8:
        com.yy.im.cim.service.f r0 = (com.yy.im.cim.service.f) CIMProxy.d(com.yy.im.cim.service.f.class);
        if (r0 == null) goto L12;
        r0.k((CIMProxy.z) r4);
        return;
    }

    @Override // com.yy.appbase.service.j
    public void dN(Object r5) {
        if (tK() == false) goto L8;
        com.yy.base.logger.m.l("CIMServer", "addRoamingCahtListener!", new Object[0]);
        if ((r5 instanceof com.yy.hiyo.channel.base.bean.unreadmsg.a) == false) goto L7;
        ((com.yy.im.cim.service.f) CIMProxy.d(com.yy.im.cim.service.f.class)).e((CIMProxy.z) r5);
    L7:
        ((com.yy.im.cim.service.f) CIMProxy.d(com.yy.im.cim.service.f.class)).e((CIMProxy.z) r5);
        return;
    L8:
        this.g = (CIMProxy.z) r5;
    }

    @Override // com.yy.appbase.service.j
    public synchronized void f0() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (com.yy.appbase.account.b.n() > 0) goto L6;
    L11:
        com.yy.base.logger.m.l("CIMServer", "Ignore open, opened: " + this.b + ", uid: " + com.yy.appbase.account.b.n(), new Object[0]);     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L6:
        if (this.b == true) goto L11;
        com.yy.base.logger.m.l("CIMServer", "open", new Object[0]);     // Catch: Throwable -> L14
        DO(null);     // Catch: Throwable -> L14
        monitor-exit(this);
    }

    @Override // com.yy.appbase.service.j
    public synchronized boolean mx() {
        monitor-enter(this);
    L21:
        th = move-exception;
        throw th;
    L4:
        if (this.a == false) goto L6;
    L18:
        com.yy.base.logger.m.l("CIMServer", "Ignore initCIM, inited: " + this.a + ", uid: " + com.yy.appbase.account.b.n(), new Object[0]);     // Catch: Throwable -> L21
        boolean r0 = this.d;     // Catch: Throwable -> L21
        monitor-exit(this);
        return r0;
    L6:
        if (com.yy.appbase.account.b.n() <= 0) goto L18;
        this.a = true;     // Catch: Throwable -> L21
        CIMModule r2 = CIMModule.INSTANCE;     // Catch: Throwable -> L21
        this.d = r2.init(com.yy.base.g.b, AO(), "indonesia/test/hago");     // Catch: Throwable -> L21
        if (com.yy.hiyo.proto.r.o().v() == false) goto L11;
        r2.socketConnected();     // Catch: Throwable -> L21
    L11:
        Object[] r4 = new Object[1];     // Catch: Throwable -> L21
        if (this.d == false) goto L14;
        int r5 = 1;
    L15:
        r4[0] = Integer.valueOf(r5);     // Catch: Throwable -> L21
        com.yy.base.logger.m.l("CIMServer", "initCIM result:%d", r4);     // Catch: Throwable -> L21
        com.yy.base.logger.perf.a.a("Net_", new Object[]{"initCIM"});     // Catch: Throwable -> L21
        u.W(new a(this));     // Catch: Throwable -> L21
        boolean r1 = this.d;     // Catch: Throwable -> L21
        monitor-exit(this);
        return r1;
    L14:
        r5 = 0;
        goto L15
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public synchronized void notify(y r10) {
        monitor-enter(this);
        super.notify(r10);     // Catch: Throwable -> L26
        int r0 = r10.a;     // Catch: Throwable -> L26
        if (r0 != com.yy.framework.core.e.s) goto L22;
        long r1 = -1;
        Object r11 = r10.b;     // Catch: Throwable -> L26
        if (r11 == null) goto L8;
        r1 = ((Long) r11).longValue();     // Catch: Throwable -> L26
    L8:
        com.yy.base.logger.m.l("CIMServer", "on login account change, oldUid:%d newUid:%d, opened:%b, inited:%b", new Object[]{Long.valueOf(r1), Long.valueOf(com.yy.appbase.account.b.n()), Boolean.valueOf(this.b), Boolean.valueOf(this.a)});     // Catch: Throwable -> L26
        if (r1 <= 0) goto L13;
        if (com.yy.appbase.account.b.n() != r1) goto L13;
    L16:
        if (com.yy.appbase.account.b.n() > 0) goto L18;
    L24:
        monitor-exit(this);
        return;
    L18:
        if (this.a == true) goto L20;
        mx();     // Catch: Throwable -> L26
    L20:
        f0();     // Catch: Throwable -> L26
    L13:
        if (this.b == false) goto L16;
        com.yy.base.logger.m.l("CIMServer", "close", new Object[0]);     // Catch: Throwable -> L26
        CIMModule.INSTANCE.reset();     // Catch: Throwable -> L26
        this.b = false;     // Catch: Throwable -> L26
        this.a = false;     // Catch: Throwable -> L26
        goto L16
    L22:
        if (r0 != com.yy.framework.core.e.j) goto L24;
        com.yy.base.logger.m.l("CIMServer", "start after 3s try init cim inited:%b, uid:%d", new Object[]{Boolean.valueOf(this.a), Long.valueOf(com.yy.appbase.account.b.n())});     // Catch: Throwable -> L26
        mx();     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.appbase.service.j
    public synchronized void og(List<com.yy.appbase.data.m> r2) {
        monitor-enter(this);
    L22:
        th = move-exception;
        throw th;
    L4:
        if (this.f != null) goto L6;
        this.f = new ArrayList();     // Catch: Throwable -> L22
    L6:
        monitor-enter(this);     // Catch: Throwable -> L22
        List<com.yy.appbase.data.m> r0 = this.f;     // Catch: Throwable -> L19
        if (r2 == r0) goto L10;
        r0.addAll(r2);     // Catch: Throwable -> L19
    L10:
        monitor-exit(this);     // Catch: Throwable -> L19
        c r3 = new c(this);     // Catch: Throwable -> L22
        if (tK() == false) goto L15;
        r3.run();     // Catch: Throwable -> L22
    L17:
        monitor-exit(this);
        return;
    L15:
        if (this.c == true) goto L17;
        mx();     // Catch: Throwable -> L22
        DO(new d(this, r3));     // Catch: Throwable -> L22
        goto L17
    L19:
        th = move-exception;
        throw th;     // Catch: Throwable -> L22
    }

    @Override // com.yy.appbase.service.j
    public boolean tK() {
        if (this.a == true) goto L5;
    L7:
        return false;
    L5:
        if (this.b == false) goto L7;
        return true;
    }
}
