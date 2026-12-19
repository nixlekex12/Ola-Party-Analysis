package com.yy.hiyo.channel.plugins.voiceroom.plugin.amongus;

import android.os.SystemClock;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.invite.InvitePanelFrom;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.mvp.base.callback.n;
import com.yy.webservice.WebEnvSettings;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class AmongUsPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a n = null;

    @Nullable
    private m.a h;
    private boolean i;
    private long j;
    private final Runnable k;
    private final Runnable l;

    @NotNull
    private final com.yy.hiyo.mvp.base.j.a<q> m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        n = new a(null);
    }

    public AmongUsPresenter() {
        this.k = n.f(this, new com.yy.hiyo.channel.plugins.voiceroom.plugin.amongus.a(this));
        this.l = n.f(this, new b(this));
        this.m = new c(this);
    }

    public static /* synthetic */ void jf(AmongUsPresenter r0) {
        rf(r0);
    }

    public static /* synthetic */ void kf(long r0) {
        sf(r0);
    }

    public static /* synthetic */ void lf(AmongUsPresenter r0) {
        nf(r0);
    }

    public static /* synthetic */ void mf(AmongUsPresenter r0, q r1) {
        vf(r0, r1);
    }

    private static final void nf(AmongUsPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        String r0 = x0.k(R.string.among_us_follow_guide);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.among_us_follow_guide)");
        r2.wf(r0);
    }

    private final int pf() {
        int r0 = getChannel().T2().g6().getHasUserSeatList().size();
        com.yy.base.logger.m.l("AmongUsPresenter", "getSeatUserCount = " + r0, new Object[0]);
        return r0;
    }

    private final String qf() {
        if (tf() == false) goto L7;
        String r0 = x0.k(R.string.among_us_user_welcome);
        String r1 = "getString(R.string.among_us_user_welcome)";
    L5:
        Intrinsics.checkNotNullExpressionValue(r0, r1);
        return r0;
    L7:
        r0 = x0.k(R.string.among_us_welcome);
        r1 = "getString(R.string.among_us_welcome)";
        goto L5
    }

    private static final void rf(AmongUsPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        String r0 = x0.k(R.string.among_us_invite_text);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.among_us_invite_text)");
        r3.wf(r0);
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r1 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        String r2 = x0.k(R.string.among_us_invite_button);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.among_us_invite_button)");
        BaseImMsg r4 = r1.t0(r2);
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r5 = ((IPublicScreenModulePresenter) r3.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r5 == null) goto L6;
        r5.b8(r4);
    L6:
        if (r3.i == false) goto L8;
        ((InvitePresenter) r3.getPresenter(InvitePresenter.class)).Tf(InvitePanelFrom.NONE, new d());
        return;
    L8:
        com.yy.base.logger.m.l("AmongUsPresenter", "inviteGuide not auto show invite pannel", new Object[0]);
    }

    private static final void sf(long r2) {
        com.yy.base.logger.m.l("AmongUsPresenter", "inviteGuide invite uid = " + r2, new Object[0]);
    }

    private final boolean tf() {
        return Ze().baseInfo.isAmongUsUser();
    }

    private final boolean uf() {
        return Ze().baseInfo.isAmongUs();
    }

    private static final void vf(AmongUsPresenter r6, q r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if (r7 != null) goto L7;
        com.yy.base.logger.m.l("AmongUsPresenter", "onHandleNotify notify null", new Object[0]);
        return;
    L7:
        if (r6.uf() == true) goto L10;
        return;
    L10:
        if (r7.b == q.b.e) goto L12;
        return;
    L12:
        if (r7.c.a.user == com.yy.appbase.account.b.n()) goto L14;
        return;
    L14:
        int r8 = r6.pf();
        boolean r2 = true;
        if (r8 != 1) goto L26;
        m.a r3 = r6.h;
        if (r3 == null) goto L19;
        int r4 = r3.e();
    L20:
        m.a r5 = r6.h;
        if (r5 == null) goto L23;
        boolean r9 = r5.d();
    L24:
        r6.i = r9;
    L40:
        com.yy.base.logger.m.l("AmongUsPresenter", "room user size: " + r8 + " stayTime:" + r4 + " showInvite:" + r6.i, new Object[0]);
        if (r4 == (-1)) goto L43;
        u.X(r6.l, ((long) r4) * 1000);
        return;
    L43:
        com.yy.base.logger.m.l("AmongUsPresenter", "not match condition，don`t show invite guide", new Object[0]);
        return;
    L23:
        r9 = false;
        goto L24
    L19:
        r4 = 5;
        goto L20
    L26:
        if (2 <= r8) goto L28;
    L30:
        r2 = false;
    L31:
        if (r2 == false) goto L39;
        m.a r10 = r6.h;
        if (r10 == null) goto L35;
        r4 = r10.c();
    L36:
        m.a r11 = r6.h;
        if (r11 == null) goto L23;
        r9 = r11.b();
        goto L24
    L35:
        r4 = 20;
        goto L36
    L39:
        r4 = -1;
        goto L40
    L28:
        if (r8 >= 4) goto L30;
        goto L30
    }

    private final void xf() {
        BaseImMsg r0 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().k();
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r1 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r1 == null) goto L6;
        r1.b8(r0);
        return;
    }

    private final void yf() {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = UriProvider.m("invite.html");
        r0.isShowBackBtn = false;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webViewBackgroundColor = x0.b(R.color.transparent);
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L8;
        h0 r2 = (h0) r1.U(h0.class);
        if (r2 == null) goto L9;
        r2.loadUrl(r0);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "page");
        super.Fc(r5, r6);
        L2().a(this.m);
        com.yy.base.logger.m.l("AmongUsPresenter", "onPageAttach", new Object[0]);
        if (r6 == true) goto L18;
        this.j = SystemClock.elapsedRealtime();
        com.yy.base.logger.m.l("AmongUsPresenter", "source = " + Ze().baseInfo.source, new Object[0]);
        wf(qf());
        xf();
        if (tf() == true) goto L7;
        m.a r7 = this.h;
        if (r7 == null) goto L15;
        int r8 = r7.a();
    L16:
        u.X(this.k, r8 * 1000);
        return;
    L15:
        r8 = 240;
        goto L16
    L7:
        if (d1.g("KEY_SHOW_AMONG_US_HELP", false) == true) goto L9;
        yf();
        d1.u("KEY_SHOW_AMONG_US_HELP", true);
    L9:
        String r9 = x0.k(R.string.among_us_user_invite);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.among_us_user_invite)");
        wf(r9);
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r10 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        String r11 = x0.k(R.string.among_us_invite_button);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.among_us_invite_button)");
        BaseImMsg r12 = r10.t0(r11);
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r13 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r13 == null) goto L19;
        r13.b8(r12);
        return;
    L19:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        com.yy.appbase.unifyconfig.config.a r4 = UnifyConfig.INSTANCE.getConfigData(BssCode.AMONG_US_CONFIG);
        m.a r1 = null;
        if ((r4 instanceof m) == false) goto L5;
        m r5 = (m) r4;
    L6:
        if (r5 == null) goto L8;
        r1 = r5.a();
    L8:
        this.h = r1;
        return;
    L5:
        r5 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r3) {
        super.la(r3);
        com.yy.base.logger.m.l("AmongUsPresenter", "onPageDetach", new Object[0]);
        u.Y(this.k);
        L2().b(this.m);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        long r0 = SystemClock.elapsedRealtime() - this.j;
        com.yy.base.logger.m.l("AmongUsPresenter", "onDestroy remainTime = " + r0 + " isAmongUs = " + uf(), new Object[0]);
        if (uf() == false) goto L5;
        com.yy.hiyo.amongus.base.b.a.c("gang_up_stay_time", r0);
    L5:
        L2().b(this.m);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public final void wf(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.MSG);
        long r5 = Ze().baseInfo.ownerUid;
        BaseImMsg r9 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().D(e(), r8, -1, r5);
        if (r9 == null) goto L8;
        r9.setMsgState(1);
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r0 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r0 == null) goto L9;
        r0.b8(r9);
        return;
    L9:
        return;
    }
}
