package com.yy.hiyo.channel.module.main.game;

import android.os.Message;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.game.base.FilterRunnable;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.IGameFliterInterface;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;

/* JADX INFO: loaded from: classes7.dex */
public class o {
    private FilterRunnable a;
    private boolean b;
    private boolean c;
    private String d;
    private e e;
    private IGameFliterInterface f;

    class a implements IGameFliterInterface {
        final /* synthetic */ o a;

        a(o r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameFliterInterface
        public boolean filter(FilterRunnable r2) {
            return o.b(this.a).a(r2);
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameFliterInterface
        public int getFilterPriority() {
            return 0;
        }
    }

    class b implements com.yy.base.callback.a<Boolean> {
        final /* synthetic */ o a;

        b(o r1) {
            this.a = r1;
        }

        public void a(Boolean r4) {
            String r0 = o.c(this.a);
            Object[] r1 = new Object[1];
            if (r4 != null) goto L5;
        L7:
            String r5 = "false";
        L8:
            r1[0] = r5;
            com.yy.base.logger.m.l(r0, "onExitChannel callBack exited:%s!", r1);
            FilterRunnable r6 = o.d(this.a);
            if (r6 == null) goto L11;
            u.W(r6);
            com.yy.base.featurelog.d.b("FTVoiceRoom", "run game filter delay", new Object[0]);
        L11:
            o.e(this.a, null);
            o.f(this.a);
            return;
        L5:
            if (r4.booleanValue() == false) goto L7;
            r5 = "true";
            goto L8
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Boolean r1) {
            a(r1);
        }
    }

    class c implements com.yy.hiyo.game.service.callback.m {
        final /* synthetic */ com.yy.base.callback.a a;
        final /* synthetic */ o b;

        c(o r1, com.yy.base.callback.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.game.service.callback.m
        public void a(GameInfo r1, com.yy.hiyo.game.service.bean.j r2) {
            com.yy.base.callback.a r3 = this.a;
            if (r3 == null) goto L6;
            r3.onResponse(Boolean.TRUE);
            return;
        }
    }

    class d implements com.yy.hiyo.channel.base.callback.d {
        final /* synthetic */ o a;
        final /* synthetic */ FilterRunnable b;

        d(o r1, FilterRunnable r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.callback.d
        public void a(boolean r1, boolean r2) {
            if (r1 == false) goto L5;
            this.a.h(this.b);
            return;
        }
    }

    public interface e {
        boolean a(FilterRunnable r1);

        void exit();

        com.yy.hiyo.channel.base.service.j getChannel();
    }

    public o(String r2, e r3) {
        this.d = "ChannelWindowController";
        this.f = new a(this);
        this.d = r2;
        this.e = r3;
    }

    public static /* synthetic */ void a(o r0, FilterRunnable r1) {
        r0.l(r1);
    }

    static /* synthetic */ e b(o r0) {
        return r0.e;
    }

    static /* synthetic */ String c(o r0) {
        return r0.d;
    }

    static /* synthetic */ FilterRunnable d(o r0) {
        return r0.a;
    }

    static /* synthetic */ FilterRunnable e(o r0, FilterRunnable r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ void f(o r0) {
        r0.p();
    }

    private void g() {
        com.yy.base.logger.m.l(this.d, "GameFilter addGameFilter!", new Object[0]);
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.c().U(com.yy.hiyo.game.service.f.class)).p9(28, this.f);
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.c().U(com.yy.hiyo.game.service.f.class)).Ki(28, this.f);
    }

    private com.yy.hiyo.channel.base.service.j j() {
        e r0 = this.e;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getChannel();
    }

    public static boolean k(o r5, FilterRunnable r6) {
        Object[] r1 = new Object[1];
        if (r6 != null) goto L5;
        Object r2 = "";
    L6:
        r1[0] = r2;
        com.yy.base.logger.m.l("MyChannelGameFilter", "GameFilter filter!, gameInfo:%s", r1);
        if (q(r6) == false) goto L16;
        com.yy.hiyo.game.service.bean.a r3 = r6.gameContext;
        if ((r3 instanceof com.yy.hiyo.game.service.bean.i) == false) goto L11;
    L14:
        d r4 = new d(r5, r6);
        Message r7 = Message.obtain();
        r7.what = com.yy.framework.core.d.SHOW_MINI_EXIT_CHANNEL_DIALOG;
        r7.obj = r4;
        v.r().v(r7);
    L15:
        return true;
    L11:
        if ((r3 instanceof com.yy.hiyo.game.service.bean.l) == true) goto L14;
        r5.h(r6);
        goto L15
    L16:
        return false;
    L5:
        r2 = r6.gameInfo;
        goto L6
    }

    private /* synthetic */ void l(FilterRunnable r6) {
        this.a = r6;
        com.yy.hiyo.channel.base.service.j r0 = j();
        if (r0 == null) goto L13;
        com.yy.hiyo.game.service.bean.a r3 = r6.gameContext;
        if (r3 == null) goto L13;
        if (r3.mFrom != GameContextDef$JoinFrom.FROM_HAGO_GROUP) goto L13;
        if (r0.R2().yf() == null) goto L13;
        if (r0.R2().yf().mode != 1) goto L13;
        com.yy.base.logger.m.l(this.d, "handle filter exit, but not leave channel!", new Object[0]);
        this.c = e0.f(r0.T2().H(com.yy.appbase.account.b.n()));
        r0.D3().T8(1, null);
        r0.D3().P();
        o();
        this.b = true;
        return;
    L13:
        String r1 = this.d;
        Object[] r2 = new Object[1];
        com.yy.hiyo.game.service.bean.a r7 = r6.gameContext;
        if (r7 == null) goto L16;
        Object r8 = r7.mFrom;
    L17:
        r2[0] = r8;
        com.yy.base.logger.m.l(r1, "handle filter from:%s", r2);
        this.e.exit();
        return;
    L16:
        r8 = "";
        goto L17
    }

    private void p() {
        com.yy.base.logger.m.l(this.d, "GameFilter removeGameFilter!", new Object[0]);
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.c().U(com.yy.hiyo.game.service.f.class)).p9(28, this.f);
    }

    public static boolean q(FilterRunnable r2) {
        if (r2 == null) goto L14;
        GameInfo r0 = r2.gameInfo;
        if (r0 == null) goto L14;
        if (r0.isPopupGame() == true) goto L14;
        if (r2.gameInfo.getGameMode() == 8) goto L14;
        if (r2.gameInfo.is3DParty() == true) goto L14;
        if (r2.gameInfo.getGameMode() == 10) goto L14;
        return true;
    L14:
        return false;
    }

    public void h(final FilterRunnable r2) {
        u.W(new n(this, r2));
    }

    public void i(com.yy.base.callback.a<Boolean> r3) {
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.c().U(com.yy.hiyo.game.service.f.class)).eM(new c(this, r3));
    }

    public void m() {
        if (this.b == false) goto L13;
        g();
        com.yy.hiyo.channel.base.service.j r0 = j();
        if (r0 == null) goto L11;
        r0.D3().d9(r0.R2().yf());
        if (r0.T2().W8() == false) goto L11;
        if (this.c == false) goto L11;
        r0.D3().p7(1, null);
    L11:
        this.b = false;
        return;
    }

    public void n() {
        g();
    }

    public void o() {
        com.yy.base.logger.m.l(this.d, "onExitChannel!", new Object[0]);
        i(new b(this));
    }
}
