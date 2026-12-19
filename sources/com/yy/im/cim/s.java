package com.yy.im.cim;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.CInterregion;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.s0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes9.dex */
public class s implements com.yy.hiyo.channel.base.bean.unreadmsg.b, CIMProxy.z {
    private com.yy.base.taskexecutor.g a;
    private final List<CIMProxy.k> b;
    private boolean c;
    private boolean d;
    private com.yy.hiyo.channel.base.bean.unreadmsg.a e;

    class a implements com.yy.appbase.service.j.a {
        final /* synthetic */ com.yy.appbase.service.j.a a;
        final /* synthetic */ s b;

        a(s r1, com.yy.appbase.service.j.a r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void b(com.yy.appbase.service.j.a r0, int r1) {
            c(r0, r1);
        }

        private static /* synthetic */ void c(com.yy.appbase.service.j.a r1, int r2) {
            if (r1 == null) goto L5;
            r1.onError(r2, "");
            return;
        }

        @Override // com.yy.appbase.service.j.a
        public void a() {
            com.yy.appbase.service.j.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.a();
            return;
        }

        @Override // com.yy.appbase.service.j.a
        public void onError(final int r2, String r3) {
            final com.yy.appbase.service.j.a r4 = this.a;
            u.W(new r(r4, r2));
        }
    }

    class b implements com.yy.appbase.service.j.a {
        final /* synthetic */ Runnable a;
        final /* synthetic */ s b;

        b(s r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.j.a
        public void a() {
            this.a.run();
        }

        @Override // com.yy.appbase.service.j.a
        public void onError(int r1, String r2) {
            this.a.run();
        }
    }

    class c implements CIMProxy.f<List<CIMProxy.y>> {
        final /* synthetic */ com.yy.hiyo.channel.base.bean.unreadmsg.c a;
        final /* synthetic */ s b;

        c(s r1, com.yy.hiyo.channel.base.bean.unreadmsg.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.im.cim.CIMProxy.f
        public void a(CIMProxy.i r5) {
            com.yy.base.logger.m.d("CimUnreadMsgPuller", "doChangeChatInfoInner refreshing err:%s", new Object[]{r5});
            s.i(this.b, false);
            com.yy.hiyo.channel.base.bean.unreadmsg.c r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(r5.b, r5.c);
            return;
        }

        public void b(List<CIMProxy.y> r5) {
            Object[] r0 = new Object[1];
            if (r5 == null) goto L5;
            int r2 = r5.size();
        L6:
            r0[0] = Integer.valueOf(r2);
            com.yy.base.logger.m.l("CimUnreadMsgPuller", "doChangeChatInfoInner onSuccess size:%d", r0);
            s.i(this.b, false);
            s.j(this.b, r5, this.a);
            if (s.k(this.b).isEmpty() == true) goto L12;
            com.yy.hiyo.channel.base.bean.unreadmsg.c r6 = this.a;
            if (r6 == null) goto L13;
            r6.c(s.k(this.b));
            return;
        L13:
            return;
        L12:
            return;
        L5:
            r2 = 0;
            goto L6
        }

        @Override // com.yy.im.cim.CIMProxy.f
        public /* bridge */ /* synthetic */ void onSuccess(List<CIMProxy.y> r1) {
            b(r1);
        }
    }

    public s() {
        this.b = new ArrayList(10);
        this.d = false;
    }

    public static /* synthetic */ void e(List r0, com.yy.hiyo.channel.base.bean.unreadmsg.c r1, HashMap r2) {
        q(r0, r1, r2);
    }

    public static /* synthetic */ void f(s r0, ArrayList r1, com.yy.hiyo.channel.base.bean.unreadmsg.c r2) {
        r0.o(r1, r2);
    }

    public static /* synthetic */ void g(com.yy.hiyo.channel.base.bean.unreadmsg.c r0, HashMap r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void h(s r0, Runnable r1) {
        r0.p(r1);
    }

    static /* synthetic */ boolean i(s r0, boolean r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ void j(s r0, List r1, com.yy.hiyo.channel.base.bean.unreadmsg.c r2) {
        r0.s(r1, r2);
    }

    static /* synthetic */ List k(s r0) {
        return r0.b;
    }

    private void l(List<CIMProxy.k> r4, final ArrayList<MyJoinChannelItem> r5, final com.yy.hiyo.channel.base.bean.unreadmsg.c r6) {
        if (this.a != null) goto L5;
        this.a = u.h(3000, false);
    L5:
        monitor-enter(this);
        if (r4 != null) goto L8;
        this.b.clear();     // Catch: Throwable -> L17
        this.c = true;     // Catch: Throwable -> L17
    L11:
        monitor-exit(this);     // Catch: Throwable -> L17
        if (this.d == false) goto L15;
        return;
    L15:
        final Runnable r7 = new n(this, r5, r6);
        this.a.execute(new o(this, r7));
        return;
    L8:
        List<CIMProxy.k> r0 = this.b;     // Catch: Throwable -> L17
        if (r0 == r4) goto L11;
        r0.addAll(r4);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    private void m(List<CIMProxy.k> r11, ArrayList<MyJoinChannelItem> r12, com.yy.hiyo.channel.base.bean.unreadmsg.c r13) {
        if (r12 != null) goto L4;
        return;
    L4:
        if (r12.size() > 0) goto L7;
        return;
    L7:
        if (this.d == false) goto L9;
        return;
    L9:
        ArrayList r0 = null;
        Iterator<MyJoinChannelItem> r14 = r12.iterator();
    L11:
        if (r14.hasNext() == false) goto L21;
        MyJoinChannelItem r1 = r14.next();
        if (r1 == null) goto L11;
        ChannelPluginData r3 = r1.mPluginData;
        if (r3 == null) goto L11;
        if (r3.mode != 1) goto L11;
        if (r0 != null) goto L20;
        r0 = new ArrayList(10);
    L20:
        r0.add(r1);
        goto L11
    L21:
        if (r0 != null) goto L23;
        return;
    L23:
        if (r0.size() <= 0) goto L111;
        this.d = true;
        com.yy.base.logger.m.l("CimUnreadMsgPuller", "doChangeChatInfoInner!", new Object[0]);
        HashMap r2 = new HashMap(r0.size(), 1.0f);
        Iterator r4 = r0.iterator();
    L27:
        if (r4.hasNext() == false) goto L32;
        MyJoinChannelItem r5 = (MyJoinChannelItem) r4.next();
        if (r5 == null) goto L27;
        r2.put(r5.cid, r5);
        goto L27
    L32:
        ArrayList r6 = new ArrayList(r0.size());
        if (r11 != null) goto L48;
        Iterator r15 = r0.iterator();
    L36:
        if (r15.hasNext() == false) goto L73;
        MyJoinChannelItem r7 = (MyJoinChannelItem) r15.next();
        if (r7 == null) goto L36;
        CRC32 r8 = new CRC32();
        r8.update(r7.cid.getBytes());
        CInterregion r9 = r7.region;
        String r10 = "";
        if (r9 == null) goto L46;
        String r16 = r9.region;
        if (r16 == null) goto L45;
        r10 = r16.toLowerCase(Locale.US);
    L45:
        CIMProxy.b r17 = new CIMProxy.b(r7.cid, r8.getValue(), r10);
    L47:
        r6.add(new CIMProxy.x().b(r7.lastReadMsgTime).c(r17));
        goto L36
    L46:
        r17 = new CIMProxy.b(r7.cid, r8.getValue(), "");
    L73:
        com.yy.im.cim.service.f r18 = (com.yy.im.cim.service.f) CIMProxy.d(com.yy.im.cim.service.f.class);
        com.yy.base.logger.m.l("CimUnreadMsgPuller", "doChangeChatInfoInner roamingService:%s", new Object[]{r18});
        if (r18 == null) goto L109;
        r18.n(r6, new c(this, r13));
        return;
    L109:
        return;
    L48:
        ArrayList r19 = new ArrayList(r11.size());
        Iterator<CIMProxy.k> r110 = r11.iterator();
    L50:
        if (r110.hasNext() == false) goto L71;
        CIMProxy.k r20 = r110.next();
        if ((r20 instanceof CIMProxy.b) == false) goto L50;
        String r21 = ((CIMProxy.b) r20).c();
        if (r19.size() == 0) goto L55;
        Iterator r22 = r19.iterator();
    L58:
        if (r22.hasNext() == false) goto L62;
        if (p1.k((String) r22.next(), r21) == false) goto L58;
        boolean r23 = true;
    L63:
        if (r23 == false) goto L55;
    L62:
        r23 = false;
    L55:
        r19.add(r21);
        MyJoinChannelItem r24 = (MyJoinChannelItem) r2.get(r21);
        CIMProxy.x r25 = new CIMProxy.x().c(r20);
        if (r24 != null) goto L68;
        long r26 = 0;
    L69:
        r6.add(r25.b(r26));
        goto L50
    L68:
        r26 = r24.lastReadMsgTime;
        goto L69
    L71:
        if (com.yy.base.g.f == false) goto L73;
        com.yy.base.logger.m.l("CimUnreadMsgPuller", "doChangeChatInfoInner:%s", new Object[]{r19});
        goto L73
    }

    private void n(com.yy.appbase.service.j.a r3) {
        com.yy.appbase.service.j r0 = (com.yy.appbase.service.j) ServiceManagerProxy.getService(com.yy.appbase.service.j.class);
        if (r0 != null) goto L5;
    L7:
        if (r0 == null) goto L10;
        if (r3 == null) goto L14;
        r3.a();
        return;
    L14:
        return;
    L10:
        if (r3 == null) goto L16;
        r3.onError(-1, "service is null!");
        return;
    L16:
        return;
    L5:
        if (r0.tK() == true) goto L7;
        r0.mx();
        r0.av(new a(this, r3));
    }

    private /* synthetic */ void o(ArrayList r3, com.yy.hiyo.channel.base.bean.unreadmsg.c r4) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.c == false) goto L6;
        this.c = false;     // Catch: Throwable -> L11
        ArrayList r0 = null;
    L7:
        this.b.clear();     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        m(r0, r3, r4);
        return;
    L6:
        r0 = new ArrayList(this.b);     // Catch: Throwable -> L11
        goto L7
    }

    private /* synthetic */ void p(Runnable r2) {
        n(new b(this, r2));
    }

    private static /* synthetic */ void q(List r6, com.yy.hiyo.channel.base.bean.unreadmsg.c r7, HashMap r8) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.size() <= 0) goto L22;
        Iterator r9 = r6.iterator();
    L7:
        if (r9.hasNext() == false) goto L23;
        CIMProxy.y r0 = (CIMProxy.y) r9.next();
        if ((r0.b() instanceof CIMProxy.b) == false) goto L7;
        s0 r1 = new s0();
        String r2 = ((CIMProxy.b) r0.b()).c();
        r1.a = r0.c();
        CIMProxy.n r3 = r0.a();
        if (r3 == null) goto L15;
        r1.b = r3.n();
        CIMProxy.h r4 = r3.b();
        if ((r4 instanceof t) == false) goto L15;
        r1.c = r7.a(r3.o(), ((t) r4).f(), null, r3.l() instanceof CIMProxy.n.f);
    L15:
        r8.put(r2, r1);
        goto L7
    L23:
        return;
    }

    private static /* synthetic */ void r(com.yy.hiyo.channel.base.bean.unreadmsg.c r0, HashMap r1) {
        r0.b(r1);
    }

    private void s(final List<CIMProxy.y> r4, final com.yy.hiyo.channel.base.bean.unreadmsg.c r5) {
        com.yy.base.logger.m.l("CimUnreadMsgPuller", "onRoamingChatResponse has data:%b", new Object[]{Boolean.valueOf(true ^ com.yy.base.utils.r.f(r4))});
        final HashMap r0 = new HashMap();
        u.t(new p(r4, r5, r0), new q(r5, r0));
    }

    @Override // com.yy.im.cim.CIMProxy.z
    public void a(List<? extends CIMProxy.k> r2) {
        com.yy.hiyo.channel.base.bean.unreadmsg.a r0 = this.e;
        if (r0 == null) goto L6;
        r0.e(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.base.bean.unreadmsg.b
    public void b(com.yy.hiyo.channel.base.bean.unreadmsg.a r2) {
        if (this.e != r2) goto L8;
        this.e = null;
        com.yy.appbase.service.j r3 = (com.yy.appbase.service.j) ServiceManagerProxy.getService(com.yy.appbase.service.j.class);
        if (r3 == null) goto L9;
        r3.cG(this);
        return;
    L9:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.base.bean.unreadmsg.b
    public void c(List r2, ArrayList<MyJoinChannelItem> r3, com.yy.hiyo.channel.base.bean.unreadmsg.c r4) {
        List<CIMProxy.k> r0 = this.b;
        if (r0 == r2) goto L10;
        if (r2 != null) goto L6;
    L8:
        r2 = null;
    L9:
        l(r2, r3, r4);
        return;
    L6:
        if (r2.size() <= 0) goto L8;
    L10:
        l(r0, r3, r4);
    }

    @Override // com.yy.hiyo.channel.base.bean.unreadmsg.b
    public void d(com.yy.hiyo.channel.base.bean.unreadmsg.a r3) {
        com.yy.appbase.service.j r0 = (com.yy.appbase.service.j) ServiceManagerProxy.getService(com.yy.appbase.service.j.class);
        com.yy.hiyo.channel.base.bean.unreadmsg.a r1 = this.e;
        if (r1 == r3) goto L10;
        if (r0 == null) goto L11;
        if (r1 == null) goto L8;
        r0.cG(this);
    L8:
        this.e = r3;
        r0.dN(this);
        return;
    L11:
        return;
    }
}
