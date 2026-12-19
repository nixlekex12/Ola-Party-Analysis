package com.yy.hiyo.channel.module.main;

import android.content.DialogInterface;
import android.os.Message;
import com.google.android.gms.location.LocationRequest;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.event.fw.FWEventActionKey;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.service.t0;
import com.yy.hiyo.channel.module.main.plugins.general.PartyPanelViewModel;
import com.yy.hiyo.game.base.FilterRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class a extends com.yy.hiyo.mvp.base.r implements z {
    private i b;
    private final r.o c;
    private z d;
    private z f;
    private boolean g;
    private com.yy.hiyo.channel.base.service.intercepter.a h;
    private final r.o i;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.main.a$a, reason: collision with other inner class name */
    class RunnableC1406a implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ EnterParam b;
        final /* synthetic */ Runnable c;
        final /* synthetic */ a d;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.main.a$a$a, reason: collision with other inner class name */
        class RunnableC1407a implements Runnable {
            final /* synthetic */ RunnableC1406a a;

            RunnableC1407a(RunnableC1406a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.xO(this.a.d) != null) goto L5;
                return;
            L5:
                if (a.xO(this.a.d).isDestroyed() == true) goto L9;
                a r0 = this.a.d;
                r0.sendMessage(com.yy.hiyo.channel.cbase.d.u, -1, -1, a.xO(r0).e());
                return;
            }
        }

        RunnableC1406a(a r1, boolean r2, EnterParam r3, Runnable r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == true) goto L5;
            a.xO(this.d).tI(this.b);
        L7:
            if (a.zO(this.d) == null) goto L9;
            a.zO(this.d).pu(a.xO(this.d).qL(), a.xO(this.d).getChannel().i3(), a.xO(this.d), true);
        L9:
            Runnable r0 = this.c;
            if (r0 == null) goto L13;
            r0.run();
            return;
        L13:
            return;
        L5:
            com.yy.base.taskexecutor.u.X(new RunnableC1407a(this), 300);
            goto L7
        }
    }

    class b implements Runnable {
        final /* synthetic */ com.yy.appbase.callback.c a;
        final /* synthetic */ a b;

        b(a r1, com.yy.appbase.callback.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.appbase.callback.c r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(true);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ com.yy.appbase.callback.c b;
        final /* synthetic */ Map c;
        final /* synthetic */ boolean d;
        final /* synthetic */ String f;
        final /* synthetic */ int g;
        final /* synthetic */ a h;

        c(a r1, boolean r2, com.yy.appbase.callback.c r3, Map r4, boolean r5, String r6, int r7) {
            this.h = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = r7;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.channel.base.service.j r0 = this.h.getChannel();
            if (r0 != null) goto L5;
        L9:
            a.CO(this.h).cz(this.a, this.b, this.c, this.d, this.f, this.g);
            return;
        L5:
            if (r0.R2().yf() == null) goto L9;
            if (r0.R2().yf().mode != 1) goto L9;
            a.CO(this.h).kP(this.a, this.b, this.c, this.d, this.f, this.g, true);
        }
    }

    class d implements Runnable {
        final /* synthetic */ Runnable a;
        final /* synthetic */ a b;

        d(a r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.CO(this.b) != null) goto L5;
        L10:
            Runnable r0 = this.a;
            if (r0 == null) goto L14;
            r0.run();
            return;
        L14:
            return;
        L5:
            if (a.CO(this.b).k == true) goto L10;
            com.yy.base.logger.m.l("ChannelController_ComplexWindow", "joinMultiRoom:%s", new Object[]{a.CO(this.b).e()});
            a r1 = this.b;
            r1.sendMessage(com.yy.hiyo.channel.cbase.d.u, -1, -1, a.CO(r1).e());
            if (a.CO(this.b).getChannel().D3().M7() != a.DO(this.b)) goto L9;
            a.CO(this.b).getChannel().D3().a3(null);
            a.EO(this.b, null);
        L9:
            a.CO(this.b).getChannel().D3().d9(a.CO(this.b).getChannel().R2().yf());
            a.CO(this.b).ZP();
            goto L10
        }
    }

    class e implements com.yy.appbase.callback.c {
        final /* synthetic */ String a;
        final /* synthetic */ Runnable b;
        final /* synthetic */ a c;

        e(a r1, String r2, Runnable r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.callback.c
        public void a(boolean r5) {
            com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.appbase.notify.a.I, this.a));
            com.yy.base.event.fw.b.l(this.c, FWEventActionKey.FWAction_On_ChannelExit, new Object[]{this.a});
            this.b.run();
            if (this.c.isDestroyed() == false) goto L5;
            return;
        L5:
            if (this.c.getChannel() == null) goto L9;
            a r6 = this.c;
            r6.sendMessage(com.yy.hiyo.channel.cbase.d.u, -1, -1, r6.getChannel().e());
            return;
        }
    }

    class f implements r.o {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.main.a$f$a, reason: collision with other inner class name */
        class C1408a implements z.a {
            final /* synthetic */ f a;

            C1408a(f r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.module.main.z.a
            public boolean a(z r2, FilterRunnable r3) {
                return this.a.a.NO(r2, r3);
            }
        }

        class b implements Runnable {
            final /* synthetic */ f a;

            b(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.xO(this.a.a) != null) goto L5;
                return;
            L5:
                if (a.xO(this.a.a).isDestroyed() == true) goto L9;
                a r0 = this.a.a;
                r0.sendMessage(com.yy.hiyo.channel.cbase.d.u, -1, -1, a.xO(r0).e());
                return;
            }
        }

        f(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.main.r.o
        public void Hj(EnterParam r2, com.yy.hiyo.channel.base.bean.x r3, z r4) {
            if (a.zO(this.a) == null) goto L12;
            a.zO(this.a).Hj(r2, r3, this.a);
            if (a.CO(this.a).k == false) goto L7;
            return;
        L7:
            if (a.xO(this.a) != null) goto L9;
            return;
        L9:
            if (a.xO(this.a).isDestroyed() == true) goto L15;
            com.yy.base.taskexecutor.u.X(new b(this), 500);
            return;
        L15:
            return;
        }

        @Override // com.yy.hiyo.channel.module.main.r.o
        public com.yy.hiyo.channel.base.service.j.c T2(EnterParam r2) {
            if (a.zO(this.a) != null) goto L5;
            return null;
        L5:
            return a.zO(this.a).T2(r2);
        }

        @Override // com.yy.hiyo.channel.module.main.r.o
        public void Tj(z r6, Runnable r7, String r8) {
            com.yy.hiyo.channel.base.service.j r9 = ((com.yy.hiyo.channel.base.l) this.a.getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(r8);
            if (r9 != null) goto L5;
        L15:
            com.yy.base.logger.m.l("ChannelController_ComplexWindow", "preJoinSuccess reset subJoinChannel to Null, by pluginDataNull!", new Object[0]);
        L16:
            a.GO(this.a, null);
            a.IO(this.a, false);
        L18:
            if (a.xO(this.a) == null) goto L21;
            a.xO(this.a).Jn(new C1408a(this));
        L21:
            if (a.zO(this.a) == null) goto L24;
            a.zO(this.a).Tj(this.a, r7, r8);
            return;
        L24:
            return;
        L5:
            if (r9.R2().yf() == null) goto L15;
            if (r9.R2().yf().mode == 1) goto L11;
            com.yy.base.logger.m.l("ChannelController_ComplexWindow", "preJoinSuccess reset subJoinChannel to Null, by curChannel:%s not Base Mode!", new Object[]{r9.e()});
            goto L16
        L11:
            if (a.FO(this.a) == null) goto L18;
            if (a.FO(this.a).isDestroyed() == true) goto L18;
            a r10 = this.a;
            a.yO(r10, a.FO(r10));
            com.yy.base.logger.m.l("ChannelController_ComplexWindow", "preJoinSuccess reset subJoinChannel to:%s", new Object[]{a.xO(this.a).e()});
            a.GO(this.a, null);
            a.IO(this.a, true);
            goto L18
        }

        @Override // com.yy.hiyo.channel.module.main.r.o
        public void Uy(z r2, int r3) {
            a.IO(this.a, false);
            if (a.zO(this.a) == null) goto L6;
            a.zO(this.a).Uy(this.a, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.module.main.r.o
        public void Zc(z r2) {
            if (a.zO(this.a) == null) goto L6;
            a.zO(this.a).Zc(this.a);
            return;
        }

        @Override // com.yy.hiyo.channel.module.main.r.o
        public void dn(z r2) {
            if (a.zO(this.a) == null) goto L6;
            a.zO(this.a).dn(this.a);
            return;
        }

        @Override // com.yy.hiyo.channel.module.main.r.o
        public /* synthetic */ void pu(EnterParam r1, com.yy.hiyo.channel.base.bean.x r2, z r3, boolean r4) {
            t.a(this, r1, r2, r3, r4);
        }
    }

    class g implements Runnable {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.main.a$g$a, reason: collision with other inner class name */
        class RunnableC1409a implements Runnable {
            final /* synthetic */ g a;

            RunnableC1409a(g r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.xO(this.a.a) != null) goto L5;
                return;
            L5:
                if (a.xO(this.a.a).isDestroyed() == true) goto L9;
                a r0 = this.a.a;
                r0.sendMessage(com.yy.hiyo.channel.cbase.d.u, -1, -1, a.xO(r0).e());
                return;
            }
        }

        g(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.zO(this.a) == null) goto L6;
            a.zO(this.a).pu(a.xO(this.a).qL(), a.xO(this.a).getChannel().i3(), a.xO(this.a), true);
            com.yy.base.taskexecutor.u.X(new RunnableC1409a(this), 500);
            return;
        }
    }

    class h implements Runnable {
        final /* synthetic */ FilterRunnable a;
        final /* synthetic */ a b;

        h(a r1, FilterRunnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.CO(this.b).vP(a.CO(this.b).p, this.a);
        }
    }

    private class i extends r {
        private com.yy.framework.core.ui.l.e A;
        private Runnable B;
        private ArrayList<WeakReference<com.yy.hiyo.channel.base.service.intercepter.a.InterfaceC1215a>> C;
        private boolean D;
        private boolean E;
        private boolean F;
        final /* synthetic */ a G;
        private boolean x;
        private com.yy.hiyo.mvp.base.j.a y;
        private f0 z;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.main.a$i$a, reason: collision with other inner class name */
        class C1410a implements com.yy.hiyo.mvp.base.j.a<com.yy.hiyo.channel.base.bean.q> {
            final /* synthetic */ i a;

            C1410a(i r1) {
                this.a = r1;
            }

            public void a(com.yy.hiyo.channel.base.bean.q r9) {
                if (r9 == null) goto L28;
                com.yy.hiyo.channel.base.bean.q.a r0 = r9.c;
                if (r0 == null) goto L29;
                NotifyDataDefine.a r1 = r0.C;
                if (r1 != null) goto L8;
            L16:
                NotifyDataDefine.m r2 = r0.r;
                if (r2 != null) goto L19;
                return;
            L19:
                if (r2.a <= 0) goto L33;
                com.yy.base.logger.m.l("ChannelController_ComplexWindow", "openVoiceChatNotify:%s", new Object[]{r9.a});
                if (i.RP(this.a) != null) goto L23;
            L26:
                i.KP(this.a);
                return;
            L23:
                if (i.TP(this.a) == false) goto L26;
            L25:
                i.VP(this.a, true);
                return;
            L33:
                return;
            L8:
                if (r1.b == false) goto L16;
                if (p1.k(r1.d, this.a.getChannel().e()) == false) goto L30;
                com.yy.base.logger.m.l("ChannelController_ComplexWindow", "onHandleBgmPlayNotify:%s", new Object[]{r9.a});
                if (i.RP(this.a) != null) goto L14;
            L15:
                i.UP(this.a);
                return;
            L14:
                if (i.TP(this.a) == true) goto L25;
            L30:
                return;
            L29:
                return;
            }

            @Override // com.yy.hiyo.mvp.base.j.a
            public /* bridge */ /* synthetic */ void h0(com.yy.hiyo.channel.base.bean.q r1) {
                a(r1);
            }
        }

        class b implements Runnable {
            final /* synthetic */ i a;

            b(i r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.channel.base.service.j r0 = this.a.getChannel();
                if (r0 == null) goto L23;
                i r1 = this.a;
                if (r1.k == false) goto L8;
                return;
            L8:
                if (i.LP(r1) == true) goto L20;
                if (r0.T2().T9() == false) goto L13;
            L21:
                i.KP(this.a);
                return;
            L13:
                if (r0.x().a1() != null) goto L15;
                return;
            L15:
                if (r0.x().a1().dynamicInfo != null) goto L17;
                return;
            L17:
                if (r0.x().a1().dynamicInfo.mCurrentPlayBgUid <= 0) goto L26;
                i.UP(this.a);
                return;
            L26:
                return;
            L20:
                if (r0.T2().T9() == true) goto L21;
                return;
            }
        }

        class c implements com.yy.framework.core.ui.l.e {
            final /* synthetic */ i a;

            c(i r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.l.e
            public void N8(com.yy.framework.core.ui.l r1, boolean r2) {
            }

            @Override // com.yy.framework.core.ui.l.e
            public void Yd(com.yy.framework.core.ui.l r1, boolean r2) {
            }

            @Override // com.yy.framework.core.ui.l.e
            public void o9(com.yy.framework.core.ui.l r2) {
                if (i.RP(this.a) == null) goto L8;
                i r3 = this.a;
                if (r3.k == true) goto L9;
                i.RP(r3).run();
                i.SP(this.a, null);
                return;
            L9:
                return;
            }

            @Override // com.yy.framework.core.ui.l.e
            public void t3(com.yy.framework.core.ui.l r1) {
            }

            @Override // com.yy.framework.core.ui.l.e
            public /* synthetic */ void w5() {
                com.yy.framework.core.ui.m.a(this);
            }
        }

        class d implements h0 {
            final /* synthetic */ int a;
            final /* synthetic */ Runnable b;
            final /* synthetic */ Runnable c;
            final /* synthetic */ i d;

            d(i r1, int r2, Runnable r3, Runnable r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // com.yy.appbase.ui.dialog.h0
            public void onCancel() {
                i.MP(this.d, false);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045439").p("function_id", "no_click").p("type", String.valueOf(this.a)));
                com.yy.base.logger.m.l("ChannelController_ComplexWindow", "OpenMediaDialog canceled!", new Object[0]);
                if (this.d.k == false) goto L5;
                return;
            L5:
                Runnable r0 = this.b;
                if (r0 == null) goto L9;
                r0.run();
                return;
            }

            @Override // com.yy.appbase.ui.dialog.h0
            public void onClose() {
                i.MP(this.d, false);
            }

            @Override // com.yy.appbase.ui.dialog.h0
            public /* synthetic */ void onDismiss() {
                g0.b(this);
            }

            @Override // com.yy.appbase.ui.dialog.h0
            public void onOk() {
                com.yy.base.logger.m.l("ChannelController_ComplexWindow", "OpenMediaDialog OK!", new Object[0]);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045439").p("function_id", "is_click").p("type", String.valueOf(this.a)));
                i r1 = this.d;
                if (r1.k == false) goto L5;
                return;
            L5:
                a.AO(r1.G, false, this.c);
            }
        }

        class e implements DialogInterface.OnCancelListener {
            final /* synthetic */ int a;
            final /* synthetic */ Runnable b;
            final /* synthetic */ i c;

            e(i r1, int r2, Runnable r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface r3) {
                com.yy.base.logger.m.l("ChannelController_ComplexWindow", "OpenMediaDialog canceled2!", new Object[0]);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045439").p("function_id", "no_click").p("type", String.valueOf(this.a)));
                if (this.c.k == false) goto L5;
                return;
            L5:
                Runnable r4 = this.b;
                if (r4 == null) goto L9;
                r4.run();
                return;
            }
        }

        class f implements com.yy.hiyo.channel.base.service.intercepter.a {
            final /* synthetic */ i a;

            f(i r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.intercepter.a
            public void a(boolean r4, com.yy.hiyo.channel.base.service.j r5, Runnable r6, Runnable r7) {
                Object[] r0 = new Object[2];
                r0[0] = Integer.valueOf(r4 ? 1 : 0);
                if (r5 == null) goto L5;
                String r8 = r5.e();
            L6:
                r0[1] = r8;
                com.yy.base.logger.m.l("ChannelController_ComplexWindow", "tryOpenVoiceChat forceOpen:%d, channelId:%s!", r0);
                if (r4 == false) goto L9;
            L12:
                a.AO(this.a.G, false, r6);
                return;
            L9:
                if (a.HO(this.a.G) == false) goto L12;
                i.PP(this.a, r6, r7);
                return;
            L5:
                r8 = "";
                goto L6
            }

            @Override // com.yy.hiyo.channel.base.service.intercepter.a
            public void b(boolean r4, com.yy.hiyo.channel.base.service.j r5, Runnable r6, Runnable r7) {
                Object[] r0 = new Object[2];
                r0[0] = Integer.valueOf(r4 ? 1 : 0);
                if (r5 == null) goto L5;
                String r8 = r5.e();
            L6:
                r0[1] = r8;
                com.yy.base.logger.m.l("ChannelController_ComplexWindow", "tryPlayBgMusic forceOpen:%d, channelId:%s!", r0);
                if (r4 == false) goto L9;
            L12:
                a.AO(this.a.G, false, r6);
                return;
            L9:
                if (a.HO(this.a.G) == false) goto L12;
                i.QP(this.a, r6, r7);
                return;
            L5:
                r8 = "";
                goto L6
            }

            @Override // com.yy.hiyo.channel.base.service.intercepter.a
            public boolean c(com.yy.hiyo.channel.base.service.j r4, Runnable r5) {
                if (r4 != null) goto L5;
            L20:
                return false;
            L5:
                if (r4.R2().yf() == null) goto L20;
                if (r4.R2().yf().mode != 1) goto L20;
                if (a.xO(this.a.G) == null) goto L11;
                z r6 = a.xO(this.a.G);
            L13:
                if (a.HO(this.a.G) == false) goto L20;
                if (r6 == null) goto L20;
                if (r6.isDestroyed() == true) goto L20;
                if (r5 == null) goto L19;
                r5.run();
            L19:
                return true;
            L11:
                r6 = a.FO(this.a.G);
                goto L13
            }

            @Override // com.yy.hiyo.channel.base.service.intercepter.a
            public boolean d(com.yy.hiyo.channel.base.service.j r1) {
                if (a.HO(this.a.G) == true) goto L5;
            L7:
                return false;
            L5:
                if (a.xO(this.a.G) == null) goto L7;
                return true;
            }

            @Override // com.yy.hiyo.channel.base.service.intercepter.a
            public void e(com.yy.hiyo.channel.base.service.intercepter.a.InterfaceC1215a r4) {
                if (r4 != null) goto L5;
                return;
            L5:
                if (i.NP(this.a) != null) goto L7;
                i.OP(this.a, new ArrayList(2));
            L15:
                i.NP(this.a).add(new WeakReference(r4));
                return;
            L7:
                Iterator r0 = i.NP(this.a).iterator();
            L9:
                if (r0.hasNext() == false) goto L15;
                WeakReference r1 = (WeakReference) r0.next();
                if (r1 == null) goto L9;
                if (((com.yy.hiyo.channel.base.service.intercepter.a.InterfaceC1215a) r1.get()) != r4) goto L9;
            }

            @Override // com.yy.hiyo.channel.base.service.intercepter.a
            public void f(boolean r3, com.yy.hiyo.channel.base.service.j r4, Runnable r5, Runnable r6) {
                Object[] r7 = new Object[2];
                r7[0] = Integer.valueOf(r3 ? 1 : 0);
                if (r4 == null) goto L5;
                String r8 = r4.e();
            L6:
                r7[1] = r8;
                com.yy.base.logger.m.l("ChannelController_ComplexWindow", "tryJoinVoiceChat forceOpen:%d, channelId:%s!", r7);
                if (r3 == false) goto L9;
            L10:
                a.AO(this.a.G, false, r5);
                return;
            L9:
                if (a.HO(this.a.G) == false) goto L10;
                return;
            L5:
                r8 = "";
                goto L6
            }

            @Override // com.yy.hiyo.channel.base.service.intercepter.a
            public void g(com.yy.hiyo.channel.base.service.intercepter.a.InterfaceC1215a r4) {
                if (r4 != null) goto L4;
                return;
            L4:
                if (i.NP(this.a) != null) goto L6;
                return;
            L6:
                if (i.NP(this.a).size() <= 0) goto L25;
                Iterator r0 = i.NP(this.a).iterator();
            L10:
                if (r0.hasNext() == false) goto L26;
                WeakReference r1 = (WeakReference) r0.next();
                if (r1 == null) goto L10;
                if (((com.yy.hiyo.channel.base.service.intercepter.a.InterfaceC1215a) r1.get()) != r4) goto L10;
                i.NP(this.a).remove(r1);
                return;
            L26:
                return;
            }
        }

        class g implements Runnable {
            final /* synthetic */ i a;

            g(i r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                i.VP(this.a, false);
            }
        }

        class h implements Runnable {
            final /* synthetic */ i a;

            h(i r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.xO(this.a.G) != null) goto L5;
                return;
            L5:
                if ((a.xO(this.a.G) instanceof r) == true) goto L7;
                return;
            L7:
                if (((r) a.xO(this.a.G)).g != null) goto L9;
                return;
            L9:
                if (((r) a.xO(this.a.G)).g.isDetached() == true) goto L15;
                ((r) a.xO(this.a.G)).lP();
                return;
            }
        }

        public i(a r1, com.yy.framework.core.m r2, r.o r3) {
            this.G = r1;
            super(r2, r3);
            this.x = true;
        }

        static /* synthetic */ void KP(i r0) {
            r0.dQ();
        }

        static /* synthetic */ boolean LP(i r0) {
            return r0.D;
        }

        static /* synthetic */ boolean MP(i r0, boolean r1) {
            r0.F = r1;
            return r1;
        }

        static /* synthetic */ ArrayList NP(i r0) {
            return r0.C;
        }

        static /* synthetic */ ArrayList OP(i r0, ArrayList r1) {
            r0.C = r1;
            return r1;
        }

        static /* synthetic */ void PP(i r0, Runnable r1, Runnable r2) {
            r0.fQ(r1, r2);
        }

        static /* synthetic */ void QP(i r0, Runnable r1, Runnable r2) {
            r0.eQ(r1, r2);
        }

        static /* synthetic */ Runnable RP(i r0) {
            return r0.B;
        }

        static /* synthetic */ Runnable SP(i r0, Runnable r1) {
            r0.B = r1;
            return r1;
        }

        static /* synthetic */ boolean TP(i r0) {
            return r0.YP();
        }

        static /* synthetic */ void UP(i r0) {
            r0.cQ();
        }

        static /* synthetic */ void VP(i r0, boolean r1) {
            r0.aQ(r1);
        }

        private com.yy.hiyo.mvp.base.j.a<com.yy.hiyo.channel.base.bean.q> XP() {
            if (this.y != null) goto L6;
            this.y = new C1410a(this);
        L6:
            return this.y;
        }

        private boolean YP() {
            com.yy.hiyo.mvp.base.h r1 = rP();
            if (r1 != null) goto L5;
            return false;
        L5:
            if (r1.ZB(PartyPanelViewModel.class) == true) goto L8;
            return false;
        L8:
            return ((PartyPanelViewModel) r1.getViewModel(PartyPanelViewModel.class)).kf();
        }

        private void aQ(boolean r8) {
            com.yy.hiyo.channel.base.service.j r1 = getChannel();
            if (r1 != null) goto L5;
            return;
        L5:
            if (this.k == false) goto L8;
            return;
        L8:
            if (this.B == null) goto L11;
            return;
        L11:
            if (r8 == false) goto L13;
        L22:
            if (r8 == true) goto L24;
            return;
        L24:
            b r9 = new b(this);
            com.yy.hiyo.mvp.base.h r2 = rP();
            if (YP() == true) goto L27;
            r9.run();
            return;
        L27:
            this.B = r9;
            if (this.A != null) goto L31;
            this.A = new c(this);
        L31:
            if (r2.ZB(PartyPanelViewModel.class) == false) goto L36;
            ((PartyPanelViewModel) r2.getPresenter(PartyPanelViewModel.class)).jf(this.A);
            return;
        L36:
            return;
        L13:
            if (r1.T2().T9() == false) goto L16;
        L14:
            r8 = true;
            goto L22
        L16:
            if (r1.x().a1() == null) goto L22;
            if (r1.x().a1().dynamicInfo == null) goto L22;
            if (r1.x().a1().dynamicInfo.mCurrentPlayBgUid <= 0) goto L22;
            goto L22
        }

        private void cQ() {
            if (a.HO(this.G) == true) goto L5;
            return;
        L5:
            if (this.k == false) goto L8;
            return;
        L8:
            if (this.E == false) goto L10;
            return;
        L10:
            if (this.D == true) goto L17;
            this.E = true;
            bQ(2, x0.k(R.string.tips_close_voiceroom_when_textroom_has_music), null, null);
            return;
        }

        private void dQ() {
            if (a.HO(this.G) == true) goto L5;
            return;
        L5:
            if (this.k == true) goto L10;
            this.D = true;
            bQ(1, x0.k(R.string.tips_close_voiceroom_when_textroom_has_voice), null, null);
            return;
        }

        private void eQ(Runnable r4, Runnable r5) {
            if (this.k == false) goto L6;
            return;
        L6:
            if (d1.g("showtipwhenopenmusicin", false) == false) goto L9;
            a.AO(this.G, false, r4);
            return;
        L9:
            d1.u("showtipwhenopenmusicin", true);
            bQ(2, x0.k(R.string.tips_close_voiceroom_when_textroom_open_music), r4, r5);
        }

        private void fQ(Runnable r4, Runnable r5) {
            if (this.k == false) goto L6;
            return;
        L6:
            if (d1.g("showtipwhenopenvoicechatin", false) == false) goto L9;
            a.AO(this.G, false, r4);
            return;
        L9:
            d1.u("showtipwhenopenvoicechatin", true);
            bQ(1, x0.k(R.string.tips_close_voiceroom_when_textroom_open_voice), r4, r5);
        }

        @Override // com.yy.hiyo.channel.module.main.r, com.yy.hiyo.channel.module.main.x
        public String Vx() {
            if (a.xO(this.G) != null) goto L5;
            return "";
        L5:
            if (p1.G(a.xO(this.G).e()) == true) goto L7;
            return "";
        L7:
            return a.xO(this.G).e();
        }

        public void WP() {
            if (this.z == null) goto L8;
            com.yy.framework.core.ui.dialog.frame.h r0 = this.mDialogLinkManager;
            if (r0 == null) goto L9;
            r0.a();
            this.z = null;
            return;
        L9:
            return;
        }

        void ZP() {
            ArrayList<WeakReference<com.yy.hiyo.channel.base.service.intercepter.a.InterfaceC1215a>> r0 = this.C;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.size() == 0) goto L27;
            Iterator<WeakReference<com.yy.hiyo.channel.base.service.intercepter.a.InterfaceC1215a>> r1 = this.C.iterator();
        L9:
            if (r1.hasNext() == false) goto L28;
            WeakReference<com.yy.hiyo.channel.base.service.intercepter.a.InterfaceC1215a> r2 = r1.next();
            if (r2 == null) goto L9;
            if (r2.get() == null) goto L9;
            com.yy.hiyo.channel.base.service.intercepter.a.InterfaceC1215a r3 = r2.get();
            if (r3 == null) goto L9;
            r3.a();
            goto L9
        L28:
            return;
        }

        boolean bQ(int r5, String r6, Runnable r7, Runnable r8) {
            if (a.CO(this.G).getChannel() != null) goto L5;
        L8:
            return false;
        L5:
            if (this.F == true) goto L8;
            this.F = true;
            f0 r2 = new f0(new f0.e().e(r6).f(x0.k(R.string.btn_ok)).h(x0.k(R.string.btn_no)).c(true).g(false).i(true).d(new d(this, r5, r8, r7)));
            r2.c(new e(this, r5, r8));
            this.z = r2;
            this.mDialogLinkManager.x(r2);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045439").p("function_id", "coexistence_inquiry_popover_show").p("type", String.valueOf(r5)));
            goto L8
        }

        @Override // com.yy.hiyo.channel.module.main.r, com.yy.hiyo.channel.cbase.j
        public void jk() {
            if (getChannel() == null) goto L5;
        L8:
            a.CO(this.G).getChannel().x().a1();
            if (a.xO(this.G) != null) goto L11;
        L13:
            super.jk();
            return;
        L11:
            if (p1.G(a.xO(this.G).e()) == false) goto L13;
            a r0 = this.G;
            a.BO(r0, a.xO(r0).e());
            return;
        L5:
            if (getChannel().R2().yf().mode == 1) goto L8;
            super.jk();
        }

        @Override // com.yy.hiyo.channel.module.main.r
        public void kP(boolean r5, com.yy.appbase.callback.c r6, Map<String, Object> r7, boolean r8, String r9, int r10, boolean r11) {
            ArrayList<WeakReference<com.yy.hiyo.channel.base.service.intercepter.a.InterfaceC1215a>> r0 = this.C;
            if (r0 == null) goto L6;
            r0.clear();
        L6:
            if (a.xO(this.G) == null) goto L8;
            a.xO(this.G).Jn(null);
        L8:
            com.yy.hiyo.channel.base.service.j r1 = getChannel();
            if (r1 == null) goto L20;
            if (this.y == null) goto L14;
            ((com.yy.hiyo.mvp.base.b) r1.L2()).b(this.y);
        L14:
            if (a.DO(this.G) != null) goto L16;
        L25:
            super.kP(r5, r6, r7, r8, r9, r10, r11);
            if (this.z == null) goto L29;
            this.mDialogLinkManager.a();
            this.z = null;
            return;
        L29:
            return;
        L16:
            if (r1.D3().M7() != a.DO(this.G)) goto L25;
            t0 r2 = r1.D3();
        L18:
            r2.a3(null);
        L24:
            a.EO(this.G, null);
            goto L25
        L20:
            if (a.DO(this.G) == null) goto L25;
            r2 = ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(qL().roomId).D3();
            if (r2.M7() != a.DO(this.G)) goto L24;
            goto L24
        }

        @Override // com.yy.hiyo.channel.module.main.r
        public void oP(EnterParam r1, boolean r2, boolean r3, boolean r4) {
            super.oP(r1, r2, r3, r4);
            if (a.DO(this.G) != null) goto L5;
            a.EO(this.G, new f(this));
        L5:
            ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(qL().roomId).D3().a3(a.DO(this.G));
        }

        @Override // com.yy.hiyo.channel.module.main.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
        public void onWindowShown(AbstractWindow r6) {
            if (this.k == false) goto L5;
            return;
        L5:
            super.onWindowShown(r6);
            ChannelWindow r0 = this.g;
            if (r6 != r0) goto L18;
            Object[] r1 = new Object[2];
            r1[0] = r6;
            if (a.xO(this.G) == null) goto L10;
            String r7 = a.xO(this.G).e();
        L11:
            r1[1] = r7;
            com.yy.base.logger.m.l("ChannelController_ComplexWindow", "onWindowShown:%s, subJoinedChannel:%s", r1);
            com.yy.hiyo.channel.base.service.j r8 = getChannel();
            if (this.x == false) goto L15;
            if (r8 == null) goto L15;
            ((com.yy.hiyo.mvp.base.b) getChannel().L2()).a(XP());
            com.yy.base.taskexecutor.u.X(new g(this), 200);
        L15:
            this.x = false;
            if (a.xO(this.G) == null) goto L20;
            com.yy.base.taskexecutor.u.W(new h(this));
            return;
        L20:
            return;
        L10:
            r7 = "";
            goto L11
        L18:
            com.yy.base.logger.m.l("ChannelController_ComplexWindow", "onWindowShown:%s, mWindow:", new Object[]{r6, r0});
        }

        @Override // com.yy.hiyo.channel.module.main.r
        protected boolean uP(FilterRunnable r2) {
            return this.G.NO(this, r2);
        }
    }

    public a(com.yy.framework.core.m r2, r.o r3, z r4) {
        super(r2);
        this.g = true;
        this.i = new f(this);
        this.c = r3;
        this.f = r4;
        com.yy.base.logger.m.l("ChannelController_ComplexWindow", "create with sub:%s", new Object[]{r4.e()});
    }

    static /* synthetic */ void AO(a r0, boolean r1, Runnable r2) {
        r0.KO(r1, r2);
    }

    static /* synthetic */ void BO(a r0, String r1) {
        r0.OO(r1);
    }

    static /* synthetic */ i CO(a r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.intercepter.a DO(a r0) {
        return r0.h;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.intercepter.a EO(a r0, com.yy.hiyo.channel.base.service.intercepter.a r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ z FO(a r0) {
        return r0.f;
    }

    static /* synthetic */ z GO(a r0, z r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ boolean HO(a r0) {
        return r0.g;
    }

    static /* synthetic */ boolean IO(a r0, boolean r1) {
        r0.g = r1;
        return r1;
    }

    private void JO(EnterParam r4, boolean r5, Runnable r6) {
        if (p1.k(r4.roomId, this.b.e()) == false) goto L5;
        this.b.tI(r4);
        return;
    L5:
        z r0 = this.d;
        if (r0 != null) goto L8;
        return;
    L8:
        if (p1.k(r4.roomId, r0.e()) == false) goto L13;
        this.c.Tj(this.d, new RunnableC1406a(this, r5, r4, r6), this.d.e());
        return;
    }

    private void KO(boolean r2, Runnable r3) {
        if (this.d != null) goto L7;
        if (r3 == null) goto L9;
        r3.run();
        return;
    L9:
        return;
    L7:
        this.g = false;
        LO(new d(this, r3), "", 0);
    }

    private void LO(Runnable r12, String r13, int r14) {
        if (this.d != null) goto L7;
        if (r12 == null) goto L12;
        r12.run();
        return;
    L12:
        return;
    L7:
        i r0 = this.b;
        if ((r0 instanceof i) == false) goto L10;
        r0.WP();
    L10:
        String r1 = this.d.e();
        com.yy.base.logger.m.l("ChannelController_ComplexWindow", "destroySubJoinedChannel:%s, nextJoinSuccessChannel:%s", new Object[]{r1, r13});
        this.d.cz(false, new e(this, r1, r12), null, false, r13, r14);
        this.d = null;
    }

    private void OO(String r6) {
        if (this.c == null) goto L24;
        z r0 = this.d;
        if (r0 == null) goto L24;
        if (p1.k(r6, r0.e()) == false) goto L24;
        EnterParam r7 = this.d.getChannel().v();
        i r1 = this.b;
        if (r1 == null) goto L11;
        String r2 = r1.e();
    L12:
        if (r7 != null) goto L14;
    L23:
        r7.entry = LocationRequest.PRIORITY_LOW_POWER;
        this.c.Tj(this.d, new g(this), this.d.e());
        return;
    L14:
        if (p1.E(r2) == true) goto L23;
        Object r3 = r7.extra.get("bring_to_front_params");
        if ((r3 instanceof EnterParam) == false) goto L21;
        if (p1.k(r2, ((EnterParam) r3).backRoomId) == false) goto L21;
        r7.extra.remove("bring_to_front_params");
    L21:
        if (p1.k(r2, r7.backRoomId) == false) goto L23;
        r7.backRoomId = "";
        goto L23
    L11:
        r2 = "";
    L24:
        i r8 = this.b;
        if (r8 == null) goto L29;
        r8.pP(r8.e());
        return;
    }

    static /* synthetic */ z xO(a r0) {
        return r0.d;
    }

    static /* synthetic */ z yO(a r0, z r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ r.o zO(a r0) {
        return r0.c;
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public void Jn(z.a r2) {
        i r0 = this.b;
        if (r0 == null) goto L6;
        r0.Jn(r2);
        return;
    }

    public void MO(boolean r9, com.yy.appbase.callback.c r10, Map<String, Object> r11) {
        z r0 = this.d;
        if (r0 != null) goto L5;
    L7:
        cz(r9, r10, r11, false, "", -1);
        return;
    L5:
        if (r0.isDestroyed() == true) goto L7;
        JO(this.d.qL(), true, new b(this, r10));
    }

    protected boolean NO(z r2, FilterRunnable r3) {
        i r4 = this.b;
        if (r4 != null) goto L5;
    L12:
        i r5 = this.b;
        if (r5 != null) goto L15;
        return false;
    L15:
        return r5.vP(r5.p, r3);
    L5:
        if (r4.IP(r3) == false) goto L12;
        if (this.d == null) goto L10;
        KO(false, new h(this, r3));
        return true;
    L10:
        i r6 = this.b;
        return r6.vP(r6.p, r3);
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public z Y3() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public void cz(boolean r13, com.yy.appbase.callback.c r14, Map<String, Object> r15, boolean r16, String r17, int r18) {
        Object[] r0 = new Object[3];
        r0[0] = r17;
        z r1 = this.d;
        if (r1 == null) goto L5;
        String r2 = r1.e();
    L6:
        r0[1] = r2;
        r0[2] = e();
        com.yy.base.logger.m.l("ChannelController_ComplexWindow", "destroy nextJoinSuccessChannel:%s,subJoinedChannel:%s,curToDestroyChannel:%s", r0);
        c r11 = new c(this, r13, r14, r15, r16, r17, r18);
        if (this.d != null) goto L21;
        z r3 = this.f;
        if (r3 == null) goto L21;
        if (p1.k(r17, r3.e()) == true) goto L21;
        if (this.f.isDestroyed() == true) goto L21;
        i r4 = this.b;
        if (r4 == null) goto L21;
        if (r4.qL() == null) goto L21;
        if (this.b.qL().entry != 47) goto L21;
        this.d = this.f;
        this.f = null;
    L25:
        LO(r11, r17, r18);
        return;
    L21:
        z r5 = this.d;
        if (r5 != null) goto L24;
    L26:
        r11.run();
        return;
    L24:
        if (p1.k(r17, r5.e()) == true) goto L26;
    L5:
        r2 = "";
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public String e() {
        return this.b.e();
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public com.yy.hiyo.channel.base.service.j getChannel() {
        return this.b.getChannel();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        if (r3.what != com.yy.hiyo.channel.b.e) goto L10;
        i r0 = this.b;
        if (r0 == null) goto L7;
        r0.handleMessage(r3);
    L7:
        z r1 = this.d;
        if (r1 == null) goto L14;
        r1.handleMessage(r3);
        return;
    L14:
        return;
    L10:
        i r2 = this.b;
        if (r2 == null) goto L16;
        r2.handleMessage(r3);
        return;
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r4) {
        Object r0 = null;
        if (r4 != null) goto L6;
        return null;
    L6:
        if (r4.what != com.yy.hiyo.channel.b.e) goto L18;
        z r1 = this.d;
        if (r1 == null) goto L10;
    L9:
        r0 = r1.handleMessageSync(r4);
    L13:
        if (r0 != null) goto L32;
        i r2 = this.b;
        if (r2 != null) goto L17;
        return r0;
    L17:
        return r2.handleMessageSync(r4);
    L32:
        return r0;
    L10:
        r1 = this.f;
        if (r1 == null) goto L13;
    L18:
        i r3 = this.b;
        if (r3 != null) goto L21;
        z r5 = this.d;
        if (r5 != null) goto L25;
        z r6 = this.f;
        if (r6 == null) goto L31;
        return r6.handleMessageSync(r4);
    L31:
        return super.handleMessageSync(r4);
    L25:
        return r5.handleMessageSync(r4);
    L21:
        return r3.handleMessageSync(r4);
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public boolean isDestroyed() {
        i r0 = this.b;
        if (r0 != null) goto L5;
        return true;
    L5:
        return r0.k;
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public void mA(EnterParam r4, boolean r5, boolean r6) {
        i r0 = new i(this, getEnvironment(), this.i);
        this.b = r0;
        r0.oP(r4, r5, r6, true);
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public String mj() {
        z r0 = this.d;
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.e();
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public EnterParam qL() {
        return this.b.qL();
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public void rE(boolean r8) {
        cz(r8, null, null, false, null, 0);
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public EnterParam tB() {
        z r0 = this.d;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.qL();
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public void tI(EnterParam r3) {
        JO(r3, false, null);
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public void x4(boolean r2) {
        KO(r2, null);
    }
}
