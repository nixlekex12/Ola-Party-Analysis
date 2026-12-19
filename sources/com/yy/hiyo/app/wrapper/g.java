package com.yy.hiyo.app.wrapper;

import com.hiyo.webviewx.WebViewX;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.v;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.webservice.webwindow.webview.base.YYWebView;
import com.yy.yylite.commonbase.crash.CrashSdk;

/* JADX INFO: loaded from: classes5.dex */
class g extends com.yy.hiyo.app.wrapper.c {
    com.yy.hiyo.game.service.protocol.a b;

    class a implements com.yy.base.callback.a<com.yy.hiyo.game.service.f> {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        public void a(com.yy.hiyo.game.service.f r1) {
            g.s(this.a);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.game.service.f r1) {
            a(r1);
        }
    }

    class b implements com.yy.yylite.commonbase.crash.a {
        final /* synthetic */ g a;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ boolean b;
            final /* synthetic */ String c;
            final /* synthetic */ b d;

            a(b r1, String r2, boolean r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                StatisContent r0 = new StatisContent();
                r0.h("act", "hagoperf");
                r0.h("sfield", com.yy.base.guid.a.a().a());
                r0.h("sfieldtwo", this.a);
                r0.f("ifield", this.b ? 1 : 0);
                r0.h("sfieldthree", this.c);
                r0.h("perftype", CrashHianalyticsData.EVENT_ID_CRASH);
                com.yy.yylite.commonbase.hiido.i.M(r0);
            }
        }

        b(g r1) {
            this.a = r1;
        }

        @Override // com.yy.yylite.commonbase.crash.a
        public void a(String r2, boolean r3, String r4) {
            u.q(new a(this, r2, r3, r4));
            CrashSdk r5 = CrashSdk.INSTANCE;
            r5.addExtend("WebViewInstance", String.valueOf(YYWebView.getWebViewCount()));
            r5.addExtend("WebViewXInstance", String.valueOf(WebViewX.getWebViewCount()));
            r5.addExtend("WebViewInitTime", String.valueOf(YYWebView.getsWebViewIndex()));
            com.yy.base.utils.memory.b.f(CrashHianalyticsData.EVENT_ID_CRASH);
            com.yy.base.logger.m.r("Crash Happen", false);
            v.r().i(com.yy.hiyo.main.msg.a.T);
        }

        @Override // com.yy.yylite.commonbase.crash.a
        public void b(String r4) {
            StatisContent r0 = new StatisContent();
            r0.h("act", "hagoperf");
            r0.h("perftype", "error_stat");
            r0.h("sfield", r4);
            com.yy.yylite.commonbase.hiido.i.M(r0);
        }
    }

    class c extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ g a;

        c(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(com.yy.hiyo.game.service.bean.j r2, int r3) {
            CrashSdk r4 = CrashSdk.INSTANCE;
            r4.addExtend("GameId", "");
            r4.addExtend("GameVersion", "");
            com.yy.hiyo.proto.r.o().P("");
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onLoadGameFinish(com.yy.hiyo.game.service.bean.j r2, int r3, DefaultWindow r4) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (r2.getGameInfo() == null) goto L9;
            CrashSdk r5 = CrashSdk.INSTANCE;
            r5.addExtend("GameId", r2.getGameInfo().getGid());
            r5.addExtend("GameVersion", r2.getGameInfo().getModulerVer());
            com.yy.hiyo.proto.r.o().P(r2.getGameInfo().getGid());
            return;
        }
    }

    g() {
    }

    static /* synthetic */ void s(g r0) {
        r0.v();
    }

    private void u() {
        CrashSdk.INSTANCE.setCrashCallBack(new b(this));
    }

    private void v() {
        com.yy.hiyo.game.service.f r0 = (com.yy.hiyo.game.service.f) a().U(com.yy.hiyo.game.service.f.class);
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isPlaying() == false) goto L9;
        GameInfo r1 = r0.qw();
        if (r1 == null) goto L9;
        CrashSdk.INSTANCE.addExtend("gameId", r1.getGid());
        com.yy.hiyo.proto.r.o().P(r1.getGid());
    L9:
        r0.registerGameLifecycle(t());
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void d() {
        CrashSdk.INSTANCE.addExtend("abi", "abi32");
        w0.m(com.yy.appbase.unifyconfig.config.opt.crash.a.i());
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void e(com.yy.framework.core.m r1) {
        super.e(r1);
        u();
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void f(boolean r4) {
        CrashSdk r0 = CrashSdk.INSTANCE;
        if (com.yy.base.g.t == false) goto L5;
        String r1 = "1";
    L6:
        r0.addExtend("foreground", r1);
        int r2 = com.yy.appbase.unifyconfig.config.opt.crash.a.b();
        if (r2 <= 1000) goto L11;
        if (r4 == false) goto L10;
        r0.updateAnrCheckTimeThreshold(1000);
        goto L11
    L10:
        r0.updateAnrCheckTimeThreshold(r2);
    L11:
        w0.a();
        return;
    L5:
        r1 = "0";
        goto L6
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void m() {
        CrashSdk r1 = CrashSdk.INSTANCE;
        if (com.yy.base.g.t == false) goto L5;
        String r2 = "1";
    L6:
        r1.addExtend("foreground", r2);
        r1.addExtend("country", com.yy.appbase.account.b.v());
        if (a().b(com.yy.hiyo.game.service.f.class) == false) goto L9;
        a().d(com.yy.hiyo.game.service.f.class, new a(this));
        return;
    L9:
        v();
        return;
    L5:
        r2 = "0";
        goto L6
    }

    public com.yy.hiyo.game.service.protocol.a t() {
        if (this.b != null) goto L6;
        this.b = new c(this);
    L6:
        return this.b;
    }
}
