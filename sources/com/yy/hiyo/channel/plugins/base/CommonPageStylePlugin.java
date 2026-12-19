package com.yy.hiyo.channel.plugins.base;

import android.os.Message;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.appbase.i;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.l;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.AbsPlugin;
import com.yy.hiyo.channel.cbase.channelhiido.ChannelHiddoPresenter;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.cbase.j;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.base.ProxyPresenter;
import com.yy.hiyo.channel.component.bigface.FaceGamePresenter;
import com.yy.hiyo.channel.component.bigface.FacePresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.contributionnew.NewContributionPresenter;
import com.yy.hiyo.channel.component.debug.DebugPresenter;
import com.yy.hiyo.channel.component.entertrigger.EnterTriggerPresenter;
import com.yy.hiyo.channel.component.extbiz.GuestLimitPresenter;
import com.yy.hiyo.channel.component.familyupgrade.FamilyUpgradePresenter;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.component.lbs.LBSPresenter;
import com.yy.hiyo.channel.component.music.MusicHelper;
import com.yy.hiyo.channel.component.music.musicplayer.MusicPlayerPresenter;
import com.yy.hiyo.channel.component.newcomer.NewComerPresenter;
import com.yy.hiyo.channel.component.profile.headFrame.HeadFramePresenter;
import com.yy.hiyo.channel.component.profile.honor.HonorPresenter;
import com.yy.hiyo.channel.component.roompush.ChannelPushPresenter;
import com.yy.hiyo.channel.component.seat.MicChangeReportPresenter;
import com.yy.hiyo.channel.component.secret.SecretWinPresenter;
import com.yy.hiyo.channel.component.setting.report.ChannelBannedPresenter;
import com.yy.hiyo.channel.component.setting.report.ChannelReportPresenter;
import com.yy.hiyo.channel.component.topact.ChannelTLCornerActPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.module.bigface.BigFacePresent;
import com.yy.hiyo.channel.module.family.FamilyCommonPresent;
import com.yy.hiyo.channel.module.floatplay.ChannelFloatPlayPresenter;
import com.yy.hiyo.channel.module.main.enter.KeepAlivePresenter;
import com.yy.hiyo.channel.module.main.enter.upgard.UpgardPresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.common.party.PartyMasterPresenter;
import com.yy.mediaservice.c0;
import com.yy.mediaservice.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public abstract class CommonPageStylePlugin<PAGE extends CommonStylePage, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> extends AbsPlugin<PAGE, CONTEXT> {

    @NotNull
    private final j m;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ CommonPageStylePlugin a;
        final /* synthetic */ CommonStylePage b;
        final /* synthetic */ com.yy.hiyo.channel.cbase.context.c c;

        public a(CommonPageStylePlugin r1, CommonStylePage r2, com.yy.hiyo.channel.cbase.context.c r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            if (Intrinsics.c(Boolean.TRUE, this.a.isDestroyData().f()) == true) goto L6;
            this.a.l0(this.b, this.c);
            u.X(new b(this.a, this.b, this.c), this.a.h0());
            return;
        }
    }

    static final class b implements Runnable {
        final /* synthetic */ CommonPageStylePlugin<PAGE, CONTEXT> a;
        final /* synthetic */ PAGE b;
        final /* synthetic */ CONTEXT c;

        b(CommonPageStylePlugin<PAGE, CONTEXT> r1, PAGE r2, CONTEXT r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (Intrinsics.c(Boolean.TRUE, this.a.isDestroyData().f()) == true) goto L6;
            this.a.o0(this.b, this.c);
            return;
        }
    }

    public static final class c implements com.yy.hiyo.channel.cbase.context.pagelifecycle.b {
        final /* synthetic */ CommonPageStylePlugin<PAGE, CONTEXT> a;
        final /* synthetic */ PAGE b;
        final /* synthetic */ CONTEXT c;

        c(CommonPageStylePlugin<PAGE, CONTEXT> r1, PAGE r2, CONTEXT r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void a(CommonPageStylePlugin r0, CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
            b(r0, r1, r2);
        }

        private static final void b(CommonPageStylePlugin r2, CommonStylePage r3, com.yy.hiyo.channel.cbase.context.c r4) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "$page");
            Intrinsics.checkNotNullParameter(r4, "$mvpContext");
            if (Intrinsics.c(Boolean.TRUE, r2.isDestroyData().f()) == true) goto L6;
            r2.o0(r3, r4);
            return;
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void I4() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.b(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void T7() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.g(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void g6() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.a(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void i3() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.f(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void l() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.c(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onDetach() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.d(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onHidden() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.e(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void onShown() {
            if (Intrinsics.c(Boolean.TRUE, this.a.isDestroyData().f()) == true) goto L5;
            this.a.l0(this.b, this.c);
            final CommonPageStylePlugin<PAGE, CONTEXT> r0 = this.a;
            final PAGE r1 = this.b;
            final CONTEXT r2 = this.c;
            u.X(new com.yy.hiyo.channel.plugins.base.a(r0, r1, r2), this.a.h0());
        L5:
            this.c.E5().t6(this);
        }
    }

    public static final class d implements h0 {
        final /* synthetic */ CommonPageStylePlugin<PAGE, CONTEXT> a;

        d(CommonPageStylePlugin<PAGE, CONTEXT> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            m.l("CommonPageStylePlugin", "onWindowBackKeyEvent onCancel", new Object[0]);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            m.l("CommonPageStylePlugin", "onWindowBackKeyEvent onOk", new Object[0]);
            this.a.t0();
            if (CommonPageStylePlugin.c0(this.a) == false) goto L5;
            CommonPageStylePlugin.a0(this.a);
        L6:
            com.yy.hiyo.channel.ad.b.b(this.a.e());
            return;
        L5:
            this.a.u0();
            goto L6
        }
    }

    public CommonPageStylePlugin(@NotNull com.yy.hiyo.channel.base.service.j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull com.yy.framework.core.m r5, @NotNull j r6) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super((e0) r2, r3, r4, r5);
        this.m = r6;
    }

    public static final /* synthetic */ void a0(CommonPageStylePlugin r0) {
        r0.r0();
    }

    public static final /* synthetic */ boolean c0(CommonPageStylePlugin r0) {
        return r0.s0();
    }

    private final void r0() {
        String r0 = getChannel().t().baseInfo.pid;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        return;
    L11:
        EnterParam.openBackChannelAndParty(getChannel(), r0, Boolean.TRUE);
        return;
    L5:
        if (h.C(r0) == true) goto L8;
        r1 = false;
        goto L9
    }

    private final boolean s0() {
        EnterParam r0 = getChannel().v();
        if (r0 == null) goto L5;
        Boolean r1 = (Boolean) r0.getExtra("from_discover_people_party_card", Boolean.FALSE);
    L6:
        if (r1 != null) goto L9;
        return false;
    L9:
        return r1.booleanValue();
    L5:
        r1 = null;
        goto L6
    }

    private final void v0() {
        m.l("CommonPageStylePlugin", "showExitConfirmDialog", new Object[0]);
        new com.yy.framework.core.ui.dialog.frame.h(r().getContext()).x(new f0.e().e(x0.k(R.string.short_tips_room_minimize_confirm)).c(true).d(new d(this)).a());
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ void D(com.yy.hiyo.channel.cbase.c r1, com.yy.hiyo.channel.cbase.context.c r2) {
        p0((CommonStylePage) r1, r2);
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public boolean K() {
        if (q0() == false) goto L5;
        v0();
        return true;
    L5:
        boolean r0 = G();
        m.l("CommonPageStylePlugin", "onBackClick detach:" + r0, new Object[0]);
        if (r0 == false) goto L8;
        return false;
    L8:
        t0();
        if (s0() == false) goto L11;
        r0();
        return true;
    L11:
        u0();
        return true;
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public void P() {
        super.P();
        if (Nd().isVideoMode() == true) goto L8;
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(x.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IMediaComponent::class.java)");
        c0 r1 = x.a.b((x) r0, e(), false, 2, null);
        if (r1 == null) goto L9;
        r1.destroy();
        return;
    L9:
        return;
    }

    public long g0() {
        return 0;
    }

    public long h0() {
        return l.b.f();
    }

    @NotNull
    public final j j0() {
        return this.m;
    }

    protected void l0(@NotNull PAGE r7, @NotNull CONTEXT r8) {
        Intrinsics.checkNotNullParameter(r7, "page");
        Intrinsics.checkNotNullParameter(r8, "mvpContext");
        m.l("CommonPageStylePlugin", "initAfterCommonPresenter, this " + this + ",  page " + r7 + ", mvpContext " + r8, new Object[0]);
        View r0 = r7.m(R.id.bottomHolder);
        if (r0 == null) goto L6;
        ((BottomPresenter) r8.getPresenter(BottomPresenter.class)).ta(r0);
    L6:
        if (com.yy.appbase.account.b.n() == r8.getChannel().getOwnerUid()) goto L8;
        return;
    L8:
        if (d1.g(i.h(r8.getChannel().l()), false) == true) goto L12;
        ((UpgardPresenter) r8.getPresenter(UpgardPresenter.class)).vf(r8.getContext(), r8.getChannel(), r7.r().getPanelLayer(), 2);
        return;
    }

    protected void m0(@NotNull PAGE r4, @NotNull CONTEXT r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        m.l("CommonPageStylePlugin", "initCommonPresenter, this " + this + ",  page " + r4 + ", mvpContext " + r5, new Object[0]);
        r5.getPresenter(ChannelHiddoPresenter.class);
        final ProxyPresenter r0 = (ProxyPresenter) r5.getPresenter(ProxyPresenter.class);
        com.yy.hiyo.channel.cbase.widget.d r1 = this.m.iF();
        Intrinsics.checkNotNullExpressionValue(r1, "pluginCallback.channelListDrawerListener");
        r0.yf(r1);
        Intrinsics.f(this, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.AbsPlugin<com.yy.hiyo.channel.cbase.AbsPage, com.yy.hiyo.channel.cbase.context.IChannelPageContext<com.yy.hiyo.channel.cbase.AbsPage>>");
        r0.zf(this);
        r0.xf(new CommonPageStylePlugin$initCommonPresenter$1$1$1(this, r0));
        View r2 = r4.m(R.id.topBarHolder);
        if (r2 == null) goto L5;
        ((TopPresenter) r5.getPresenter(TopPresenter.class)).ta(r2);
    L5:
        View r6 = r4.m(R.id.publicScreenHolder);
        if (r6 == null) goto L9;
        ((IPublicScreenModulePresenter) r5.getPresenter(IPublicScreenModulePresenter.class)).ta(r6);
        return;
    }

    protected void o0(@NotNull PAGE r4, @NotNull CONTEXT r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        m.l("CommonPageStylePlugin", "initFinalPresenter, this " + this + ",  page " + r4 + ", mvpContext " + r5, new Object[0]);
        r5.getPresenter(KeepAlivePresenter.class);
        r5.getPresenter(InvitePresenter.class);
        r5.getPresenter(ChannelPushPresenter.class);
        r5.getPresenter(GuestLimitPresenter.class);
        r5.getPresenter(MusicPlayerPresenter.class);
        r5.getPresenter(NewContributionPresenter.class);
        r5.getPresenter(ChannelReportPresenter.class);
        if (r5.getChannel().R2().yf().isParty3D() == true) goto L5;
        r5.getPresenter(FacePresenter.class);
    L5:
        r5.getPresenter(HonorPresenter.class);
        r5.getPresenter(HeadFramePresenter.class);
        r5.getPresenter(FaceGamePresenter.class);
        r5.getPresenter(ChannelTLCornerActPresenter.class);
        r5.getPresenter(PartyMasterPresenter.class);
        if (g.e() == false) goto L10;
        View r6 = r4.m(R.id.debugHolder);
        if (r6 == null) goto L10;
        ((DebugPresenter) r5.getPresenter(DebugPresenter.class)).ta(r6);
    L10:
        r5.getPresenter(LBSPresenter.class);
        r5.getPresenter(ChannelFloatPlayPresenter.class);
        if (r5.getChannel().R2().yf().isParty3D() == true) goto L13;
        r5.getPresenter(BigFacePresent.class);
    L13:
        r5.getPresenter(EnterTriggerPresenter.class);
        r5.getPresenter(MicChangeReportPresenter.class);
        r5.getPresenter(FamilyCommonPresent.class);
        r5.getPresenter(ChannelBannedPresenter.class);
        if (r5.Nd().mode != 1) goto L16;
    L20:
        r5.getPresenter(FamilyUpgradePresenter.class);
        if (r5.Nd().mode != 1) goto L23;
        return;
    L23:
        if (r5.Nd().mode == 14) goto L27;
        r5.getPresenter(NewComerPresenter.class);
        return;
    L27:
        return;
    L16:
        if (r5.Nd().mode == 14) goto L20;
        if (r5.Nd().mode == 15) goto L20;
        r5.getPresenter(SecretWinPresenter.class);
        goto L20
    }

    protected void p0(@NotNull PAGE r6, @NotNull CONTEXT r7) {
        Intrinsics.checkNotNullParameter(r6, "page");
        Intrinsics.checkNotNullParameter(r7, "mvpContext");
        m.l("CommonPageStylePlugin", "initPresenter, this " + this + ",  page " + r6 + ", mvpContext " + r7, new Object[0]);
        m0(r6, r7);
        super.D(r6, r7);
        if (g0() <= 0) goto L5;
        u.X(new a(this, r6, r7), g0());
        return;
    L5:
        r7.E5().G4(new c(this, r6, r7));
    }

    protected boolean q0() {
        return false;
    }

    protected void t0() {
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == true) goto L5;
    L7:
        this.m.jk();
        return;
    L5:
        if (d1.g("voice_room_first_minimized", false) == true) goto L7;
        d1.u("voice_room_first_minimized", true);
        FragmentActivity r1 = r().getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        ToastUtils.k(r1, R.string.short_tips_room_minimize, 1);
        goto L7
    }

    protected final void u0() {
        if (Nd().isParty3D() == false) goto L6;
        m.l("CommonPageStylePlugin", "3D mode do not show exit room ad", new Object[0]);
        return;
    L6:
        com.yy.hiyo.channel.ad.a.g(com.yy.hiyo.channel.ad.a.b(Nd()), null, null, 6, null);
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public void y(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        super.y(r4);
        int r1 = r4.what;
        if (r1 != com.yy.hiyo.channel.cbase.d.g) goto L8;
        if ((r4.obj instanceof MusicPlaylistDBBean) == false) goto L17;
        MusicPlayerPresenter r0 = (MusicPlayerPresenter) r().getPresenter(MusicPlayerPresenter.class);
        Object r5 = r4.obj;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.appbase.data.MusicPlaylistDBBean");
        r0.Xf((MusicPlaylistDBBean) r5);
        return;
    L17:
        return;
    L8:
        if (r1 != com.yy.framework.core.d.STOP_VOICE_ROOM_MUSIC) goto L14;
        if (MusicHelper.c() != 0) goto L12;
        return;
    L12:
        ((MusicPlayerPresenter) r().getPresenter(MusicPlayerPresenter.class)).jg(false);
        return;
    L14:
        if (r1 != com.yy.hiyo.channel.cbase.d.L) goto L20;
        ((DebugPresenter) r().getPresenter(DebugPresenter.class)).mf();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    @Nullable
    public Object z(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        int r0 = r3.what;
        if (r0 != com.yy.framework.core.d.CHANNEL_NEED_FORBID_TOAST) goto L8;
        boolean r4 = J();
    L6:
        return Boolean.valueOf(r4);
    L8:
        if (r0 != com.yy.hiyo.channel.cbase.d.R) goto L11;
        r4 = I();
        goto L6
    L11:
        return super.z(r3);
    }
}
