package com.yy.hiyo.channel.component.publicscreen.receiver;

import androidx.annotation.NonNull;
import biz.IMMsgItem;
import biz.IMMsgSection;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.SceneOptConfigItem;
import com.yy.appbase.unifyconfig.config.sa;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.g;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.service.x0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.channel.srv.mgr.Notify;
import net.ihago.channel.srv.mgr.NotifyReceiveMsg;
import net.ihago.channel.srv.mgr.Uri;

/* JADX INFO: loaded from: classes6.dex */
public class e extends k implements x0 {
    private j a;
    private com.yy.hiyo.channel.base.callback.j b;
    private final ArrayList<d> c;
    private g d;
    private Runnable f;
    private f<Notify> g;

    class a implements f<Notify> {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull Notify r6) {
            if (r6 != null) goto L4;
            return;
        L4:
            List<Integer> r0 = r6.uris;
            if (r0.isEmpty() == false) goto L7;
        L25:
            m.l("HagoMsgSource", "uri is not valid, urr:%s", new Object[]{e.tO(this.a, r0)});
            return;
        L7:
            if (r0.contains(Integer.valueOf(Uri.UriReceiveMsg.getValue())) == false) goto L25;
            String r1 = r6.cid;
            NotifyReceiveMsg r7 = r6.receive_msg;
            com.yy.hiyo.channel.cbase.publicscreen.c r2 = (com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class);
            if (r7 == null) goto L27;
            if (r2 != null) goto L13;
        L23:
            m.l("HagoMsgSource", "3.3 之后的版本，公屏不需要显示不兼容玩法消息", new Object[0]);
            return;
        L13:
            if (r2.i8().c(r7.msg) == true) goto L23;
            if (sa.e() == true) goto L18;
        L17:
            e.uO(this.a, r1, r7);
            return;
        L18:
            SceneOptConfigItem r3 = sa.c("publicscreen");
            if (r3 == null) goto L17;
            if (r3.unconventionalSwitchOn == false) goto L17;
            e.vO(this.a, r1, r7);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "net.ihago.channel.srv.mgr";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((Notify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ NotifyReceiveMsg b;
        final /* synthetic */ e c;

        class a implements Runnable {
            final /* synthetic */ BaseImMsg a;
            final /* synthetic */ b b;

            a(b r1, BaseImMsg r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (e.xO(this.b.c) == null) goto L11;
                BaseImMsg r0 = this.a;
                if (r0 != null) goto L7;
                return;
            L7:
                if (ChannelDefine.a == true) goto L9;
                m.l("HagoMsgSource", "onNotify receiver Msg:%s", new Object[]{r0.toString()});
            L9:
                e.xO(this.b.c).d(this.b.c.zO(), this.a);
                return;
            }
        }

        b(e r1, String r2, NotifyReceiveMsg r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseImMsg r0 = e.wO(this.c, this.a, this.b);
            if (r0 != null) goto L5;
            return;
        L5:
            u.W(new a(this, r0));
        }
    }

    class c implements Runnable {
        final /* synthetic */ e a;

        class a implements Runnable {
            final /* synthetic */ ArrayList a;
            final /* synthetic */ c b;

            a(c r1, ArrayList r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (e.xO(this.b.a) == null) goto L6;
                e.xO(this.b.a).e(this.b.a.zO(), this.a);
                return;
            }
        }

        c(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList r0 = e.yO(this.a);
            monitor-enter(r0);
            d r4 = null;
            if (e.yO(this.a).size() != 1) goto L7;
            r4 = (d) e.yO(this.a).get(0);     // Catch: Throwable -> L25
            ArrayList r1 = null;
        L8:
            e.yO(this.a).clear();     // Catch: Throwable -> L25
            monitor-exit(r0);     // Catch: Throwable -> L25
            if (r4 == null) goto L12;
            e.uO(this.a, r4.a, r4.b);
            return;
        L12:
            if (r1 != null) goto L14;
            return;
        L14:
            if (r1.size() <= 0) goto L39;
            ArrayList r2 = new ArrayList(r1.size());
            Iterator r3 = r1.iterator();
        L17:
            if (r3.hasNext() == false) goto L23;
            d r5 = (d) r3.next();
            BaseImMsg r6 = e.wO(this.a, r5.a, r5.b);
            r5.c = r6;
            r2.add(r6);
            if (ChannelDefine.a == true) goto L17;
            BaseImMsg r7 = r5.c;
            if (r7 == null) goto L17;
            m.l("HagoMsgSource", "notify receiver Msgs:%s", new Object[]{r7.toString()});
            goto L17
        L23:
            u.W(new a(this, r2));
            return;
        L39:
            return;
        L7:
            r1 = new ArrayList(e.yO(this.a).size());     // Catch: Throwable -> L25
            r1.addAll(e.yO(this.a));     // Catch: Throwable -> L25
        L25:
            th = move-exception;
            throw th;
        }
    }

    private static class d {
        String a;
        NotifyReceiveMsg b;
        BaseImMsg c;

        private d() {
        }

        /* synthetic */ d(a r1) {
            this();
        }
    }

    public e(com.yy.framework.core.m r1) {
        super(r1);
        this.a = u.k();
        this.c = new ArrayList();
        this.d = null;
        this.g = new a(this);
    }

    private BaseImMsg AO(String r10, NotifyReceiveMsg r11) {
        r11.all.booleanValue();
        String r0 = r11.msgid;
        IMMsgItem r1 = r11.msg;
        com.yy.hiyo.channel.cbase.publicscreen.c r2 = (com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class);
        if (r1 == null) goto L25;
        if (p1.E(r0) == true) goto L25;
        if (r2 == null) goto L25;
        List<IMMsgSection> r8 = r1.sections;
        if (r8 == null) goto L25;
        if (r8.size() <= 0) goto L25;
        BaseImMsg r3 = r2.i8().b(r0, r1, null);
        if (r3 == null) goto L20;
        if (p1.E(r3.getCid()) == false) goto L20;
        if (p1.G(r10) == false) goto L20;
        r3.setCid(r10);
    L20:
        if (ChannelDefine.a == true) goto L23;
        if (r3 != null) goto L23;
        m.l("HagoMsgSource", "onNotify receiver unkown Msg:%s", new Object[]{r11.toString()});
    L23:
        return r3;
    L25:
        if (ChannelDefine.a == true) goto L27;
        m.l("HagoMsgSource", "onNotify receiver unkown Msg:%s", new Object[]{r11.toString()});
    L27:
        return null;
    }

    private String BO(List<Integer> r3) {
        if (r3 != null) goto L4;
        return "empty";
    L4:
        if (r3.isEmpty() == true) goto L15;
        StringBuilder r0 = new StringBuilder();
        Iterator<Integer> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L11;
        r0.append(r4.next());
        r0.append(",");
        goto L8
    L11:
        return r0.toString();
    L15:
        return "empty";
    }

    private void CO(String r3, NotifyReceiveMsg r4) {
        this.a.execute(new b(this, r3, r4), 0);
    }

    private void DO(String r4, NotifyReceiveMsg r5) {
        ArrayList<d> r0 = this.c;
        monitor-enter(r0);
        d r1 = new d(null);     // Catch: Throwable -> L14
        r1.a = r4;     // Catch: Throwable -> L14
        r1.b = r5;     // Catch: Throwable -> L14
        this.c.add(r1);     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        if (this.d != null) goto L10;
        this.d = u.h(150, false);
    L10:
        if (this.f != null) goto L12;
        this.f = new c(this);
    L12:
        this.d.execute(this.f);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ String tO(e r0, List r1) {
        return r0.BO(r1);
    }

    static /* synthetic */ void uO(e r0, String r1, NotifyReceiveMsg r2) {
        r0.CO(r1, r2);
    }

    static /* synthetic */ void vO(e r0, String r1, NotifyReceiveMsg r2) {
        r0.DO(r1, r2);
    }

    static /* synthetic */ BaseImMsg wO(e r0, String r1, NotifyReceiveMsg r2) {
        return r0.AO(r1, r2);
    }

    static /* synthetic */ com.yy.hiyo.channel.base.callback.j xO(e r0) {
        return r0.b;
    }

    static /* synthetic */ ArrayList yO(e r0) {
        return r0.c;
    }

    @Override // com.yy.hiyo.channel.base.service.x0
    public void g6(com.yy.hiyo.channel.base.callback.j r3) {
        this.b = r3;
        r.o().B(this.g);
        if (ChannelDefine.a == true) goto L6;
        m.l("HagoMsgSource", "init!", new Object[0]);
        return;
    }

    public String zO() {
        return "hago_source";
    }
}
