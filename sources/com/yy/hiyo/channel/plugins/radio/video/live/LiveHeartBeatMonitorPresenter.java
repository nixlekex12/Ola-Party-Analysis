package com.yy.hiyo.channel.plugins.radio.video.live;

import android.os.SystemClock;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q9;
import com.yy.appbase.unifyconfig.config.r9;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.channel.base.bean.ChannelLeaveResp;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioNewPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class LiveHeartBeatMonitorPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {
    private int h;
    private long i;

    @NotNull
    private String j;

    @NotNull
    private final com.yy.framework.core.t k;

    @NotNull
    private final Runnable l;

    public LiveHeartBeatMonitorPresenter() {
        this.h = 8;
        this.j = "LiveHeartBeatMonitorPresenter_";
        this.k = new j(this);
        this.l = new k(this);
    }

    private final boolean N() {
        return ((RadioNewPresenter) getPresenter(RadioNewPresenter.class)).d7();
    }

    public static /* synthetic */ void jf(LiveHeartBeatMonitorPresenter r0, com.yy.framework.core.y r1) {
        qf(r0, r1);
    }

    public static /* synthetic */ void kf(LiveHeartBeatMonitorPresenter r0) {
        rf(r0);
    }

    private final long mf() {
        long r0 = s1.i();
        if (r0 > 0) goto L6;
        r0 = 15000;
    L6:
        return (((long) this.h) * r0) + 5000;
    }

    private static final void qf(LiveHeartBeatMonitorPresenter r2, com.yy.framework.core.y r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3.a != com.yy.appbase.notify.a.L0) goto L6;
        r2.yf(r2.mf());
        return;
    }

    private static final void rf(LiveHeartBeatMonitorPresenter r10) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        boolean r2 = false;
        com.yy.base.logger.m.d(r10.j, "mTimeOutTask execute!!! isDestroyed:" + r10.isDestroyed(), new Object[0]);
        if (r10.isDestroyed() == false) goto L5;
        return;
    L5:
        if (com.yy.base.utils.g.e() == false) goto L8;
        return;
    L8:
        if (r10.N() == false) goto L12;
        if (p1.k(com.yy.base.env.l.l(), r10.e()) == false) goto L12;
    L15:
        r2 = true;
    L17:
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "heartbeattimeoutcloselive");
        r0.h("sfield", r10.e());
        if (com.yy.base.g.t == false) goto L20;
        r0.h("ifield", "1");
    L22:
        if (r10.N() == false) goto L24;
        r0.h("ifieldtwo", "1");
    L26:
        if (r10.i <= 0) goto L28;
        String r3 = "" + ((SystemClock.elapsedRealtime() - r10.i) / ((long) 1000));
    L29:
        r0.h("ifieldthree", r3);
        if (r10.getChannel().R2().yf() != null) goto L32;
    L34:
        if (r2 == false) goto L37;
        r0.f("ifieldfive", 1);
    L37:
        if (p1.k(r10.e(), com.yy.base.env.l.l()) == true) goto L39;
        r0.h("sfieldtwo", com.yy.base.env.l.l());
    L39:
        r0.h("sfieldthree", r10.nf());
        if (com.yy.base.env.l.o() != null) goto L42;
    L44:
        com.yy.yylite.commonbase.hiido.i.M(r0);
        if (r2 == false) goto L49;
        com.yy.framework.core.v.r().a(com.yy.appbase.a.d.g);
        com.yy.hiyo.channel.module.main.exit.b.b(r10.getChannel(), new ChannelLeaveResp(false, 0, 0, true), r10.getChannel().R2().yf());
        return;
    L49:
        return;
    L42:
        if (p1.G(com.yy.base.env.l.o().u()) == false) goto L44;
        r0.h("sfieldthree", com.yy.base.env.l.o().u());
        goto L44
    L32:
        if (r10.getChannel().R2().yf().isVideoMode() == false) goto L34;
        r0.f("ifieldfour", 1);
        goto L34
    L28:
        r3 = "-1";
        goto L29
    L24:
        r0.h("ifieldtwo", "0");
        goto L26
    L20:
        r0.h("ifield", "0");
    L12:
        if (com.yy.base.env.l.o() != null) goto L14;
    L16:
        com.yy.base.logger.m.d(r10.j, "not anchor", new Object[0]);
        goto L17
    L14:
        if (p1.k(r10.e(), com.yy.base.env.l.o().u()) == false) goto L16;
        goto L15
    }

    private final void uf(boolean r3) {
        com.yy.framework.core.z r0 = com.yy.framework.core.z.i();
        if (r3 == false) goto L5;
        r0.p(com.yy.appbase.notify.a.L0, this.k);
        return;
    L5:
        r0.t(com.yy.appbase.notify.a.L0, this.k);
    }

    private final void vf() {
        com.yy.base.logger.m.l(this.j, "removeTimeOutTask!", new Object[0]);
        com.yy.base.taskexecutor.u.Y(this.l);
    }

    private final void yf(long r4) {
        com.yy.base.logger.m.l(this.j, "startTimeOutTaskCountDown delay:" + r4, new Object[0]);
        vf();
        if (r4 != 0) goto L5;
        this.l.run();
        return;
    L5:
        com.yy.base.taskexecutor.u.X(this.l, r4);
    }

    @NotNull
    public final String getTAG() {
        return this.j;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r7) {
        Intrinsics.checkNotNullParameter(r7, "mvpContext");
        super.mo751if(r7);
        this.j += lf() + getChannel().e();
        com.yy.appbase.unifyconfig.config.a r8 = UnifyConfig.INSTANCE.getConfigData(BssCode.RADIO_LIVE_CONFIG);
        r9 r1 = null;
        if ((r8 instanceof q9) == false) goto L5;
        q9 r9 = (q9) r8;
    L6:
        if (r9 == null) goto L8;
        r1 = r9.b();
    L8:
        long r2 = s1.i();
        if (r1 != null) goto L11;
    L15:
        com.yy.base.logger.m.l(this.j, "init mTimeOutTimes:" + this.h + ", heartBeatGap:" + r2, new Object[0]);
        return;
    L11:
        if (r1.m() > 0) goto L13;
        com.yy.base.logger.m.d(this.j, "config error times:" + r1.m(), new Object[0]);
        int r0 = 8;
    L14:
        this.h = r0;
        goto L15
    L13:
        r0 = r1.m();
        goto L14
    L5:
        r9 = null;
        goto L6
    }

    @NotNull
    public String lf() {
        return "";
    }

    @NotNull
    public String nf() {
        return "";
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.logger.m.l(this.j, "onDestroy()", new Object[0]);
        wf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    protected final void pf() {
        boolean r0 = N();
        com.yy.base.logger.m.l(this.j, "judgeSelfLiving isMeAnchor:" + r0, new Object[0]);
        if (r0 == false) goto L5;
        uf(true);
        yf(mf());
        this.i = SystemClock.elapsedRealtime();
        return;
    L5:
        wf();
    }

    public void sf(long r1) {
    }

    public void tf(long r1) {
    }

    public final void wf() {
        uf(false);
        vf();
        this.i = 0;
    }

    public final void xf(long r1) {
        this.i = r1;
    }
}
