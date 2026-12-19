package com.yy.hiyo.channel.plugins.party3d;

import android.os.Message;
import android.view.View;
import androidx.lifecycle.d0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.fd;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.r;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.act.rightbanner.RightBannerActivityPresenter;
import com.yy.hiyo.channel.component.base.ProxyPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.bottombar.virtual.BaseVirtualBottomPresenter;
import com.yy.hiyo.channel.component.bottombar.virtual.VirtualInputEntrancePresenter;
import com.yy.hiyo.channel.component.divide.Divide3DGiftPresenter;
import com.yy.hiyo.channel.component.guide.Channel3dPartyGuidePresenter;
import com.yy.hiyo.channel.component.guidehandler.GuideControllerPresenter;
import com.yy.hiyo.channel.component.profile.entranceshow.EntranceShowPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.component.topbar.virtual.BaseVirtualTopPresenter;
import com.yy.hiyo.channel.component.topbar.virtual.VirtualTopBackPresenter;
import com.yy.hiyo.channel.component.virtualretry.VirtualRetryPresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.party3d.ad.ActivityAd3DPresenter;
import com.yy.hiyo.channel.plugins.party3d.ad.AdRevenuePresenter;
import com.yy.hiyo.channel.plugins.party3d.anchoract.Party3dAnchorActPresenter;
import com.yy.hiyo.channel.plugins.party3d.banner.Party3dBannerPresenter;
import com.yy.hiyo.channel.plugins.party3d.bottombar.Party3dBottomPresenter;
import com.yy.hiyo.channel.plugins.party3d.entershow.Party3dEnterShowPresenter;
import com.yy.hiyo.channel.plugins.party3d.game.Load3dGamePresenter;
import com.yy.hiyo.channel.plugins.party3d.level.Party3dLevelUpgradePresenter;
import com.yy.hiyo.channel.plugins.party3d.lipsync.MetaBoltLipSyncPresenter;
import com.yy.hiyo.channel.plugins.party3d.lipsync.VirtualLipSyncPresenter;
import com.yy.hiyo.channel.plugins.party3d.newloading.New3dLoadingPresenter;
import com.yy.hiyo.channel.plugins.party3d.profile.Party3DProfileCardPresenter;
import com.yy.hiyo.channel.plugins.party3d.publicscreen.Party3dPbSwitchPresenter;
import com.yy.hiyo.channel.plugins.party3d.spacesound.SpaceSoundPresenter;
import com.yy.hiyo.channel.plugins.party3d.topbar.Party3dTopPresenter;
import com.yy.hiyo.channel.plugins.party3d.upgrade.Party3dGameVerUpDatePresenter;
import com.yy.hiyo.channel.plugins.party3d.upgrade.Party3dSceneUpgradePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.VirtualGamePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.loadgame.LoadVirtualGamePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.seat.virtualgame.VirtualGameSeatPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import com.yy.weight.YYPlaceHolderView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class n extends com.yy.hiyo.channel.plugins.voiceroom.c {
    private Party3dContext p;
    private boolean q;

    @NotNull
    private final com.yy.base.event.kvo.helper.a r;
    private boolean s;
    private int t;
    private boolean u;

    public n(@NotNull com.yy.hiyo.channel.base.service.j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull com.yy.framework.core.m r5, @NotNull com.yy.hiyo.channel.cbase.j r6) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super(r2, r3, r4, r5, r6);
        this.r = new com.yy.base.event.kvo.helper.a(this);
    }

    public static /* synthetic */ void S0(n r0, Function0 r1, Boolean r2) {
        Z0(r0, r1, r2);
    }

    public static /* synthetic */ void T0(n r0, com.yy.hiyo.channel.cbase.k r1, Boolean r2) {
        b1(r0, r1, r2);
    }

    public static /* synthetic */ void U0(n r0, Function1 r1, Boolean r2) {
        h1(r0, r1, r2);
    }

    private static final void Z0(n r0, Function0 r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.l();
        r0.getChannel().M2().resetData();
        if (r1 == null) goto L6;
        r1.invoke();
        return;
    }

    private static final void b1(n r0, com.yy.hiyo.channel.cbase.k r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        super.C(r1);
    }

    private static final void h1(n r0, Function1 r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        super.T(r1);
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public void C(@Nullable final com.yy.hiyo.channel.cbase.k r3) {
        Party3dContext r0 = this.p;
        if (r0 != null) goto L5;
        Intrinsics.x("channelContext");
        r0 = null;
    L5:
        ((Load3dGamePresenter) r0.getPresenter(Load3dGamePresenter.class)).uf(new l(this, r3), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public boolean K() {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r0 == null) goto L7;
        y r1 = r0.x();
        if (r1 == null) goto L7;
        Boolean r2 = (Boolean) r1.G0("party3d_intercept_back_key", Boolean.FALSE);
    L8:
        if (r2 != null) goto L10;
        boolean r3 = false;
    L11:
        if (r3 == false) goto L15;
        ((IGamePlayPresenter) ((ChannelPageContext) r()).getPresenter(IGamePlayPresenter.class)).onBackKeyPressed();
        return true;
    L15:
        return super.K();
    L10:
        r3 = r2.booleanValue();
    L7:
        r2 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public void P() {
        super.P();
        this.r.d(getChannel().M2().a());
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    public void Q() {
        super.Q();
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).Qr(true);
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public void T(@Nullable final Function1<? super Boolean, Unit> r6) {
        if (getChannel().M2().a().getLoadGameCompleted() == true) goto L5;
        com.yy.hiyo.channel.cbase.module.party3d.a.a.i(e(), Nd().getPluginId());
    L5:
        Party3dContext r0 = this.p;
        Party3dContext r1 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("channelContext");
        r0 = null;
    L8:
        ((Load3dGamePresenter) r0.getPresenter(Load3dGamePresenter.class)).uf(new k(this, r6), 1);
        com.yy.base.logger.m.l("Party3dPlugin", "prePopWindow showRetryView false", new Object[0]);
        Party3dContext r2 = this.p;
        if (r2 != null) goto L11;
        Intrinsics.x("channelContext");
    L12:
        ((VirtualRetryPresenter) r1.getPresenter(VirtualRetryPresenter.class)).tf(false);
        return;
    L11:
        r1 = r2;
        goto L12
    }

    @NotNull
    protected com.yy.hiyo.channel.plugins.voiceroom.b V0(@NotNull AbsChannelWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        return new j(r2, this);
    }

    @NotNull
    protected Party3dContext X0(@NotNull ChannelPluginData r4) {
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        if (this.q == true) goto L5;
        this.p = new Party3dContext(getChannel(), p(), r4);
        this.q = true;
    L5:
        Party3dContext r5 = this.p;
        if (r5 != null) goto L9;
        Intrinsics.x("channelContext");
        return null;
    L9:
        return r5;
    }

    @NotNull
    public final String a1() {
        Object r0 = getChannel().v().extra.get("openDress");
        Boolean r1 = Boolean.TRUE;
        if (Intrinsics.c(r0, r1) == false) goto L8;
        String r2 = x0.k(R.string.party3d_open_dress_toast);
        String r3 = "getString(R.string.party3d_open_dress_toast)";
    L5:
        Intrinsics.checkNotNullExpressionValue(r2, r3);
        return r2;
    L8:
        if (Intrinsics.c(getChannel().v().extra.get("sceneUpgrade"), r1) == false) goto L10;
        r2 = x0.k(R.string.party3d_open_upgrade_toast);
        r3 = "getString(R.string.party3d_open_upgrade_toast)";
        goto L5
    L10:
        return "";
    }

    protected void d1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r3, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.l0(r3, r4);
        YYPlaceHolderView r0 = r3.l(R.id.cl_banner_container);
        if (r0 == null) goto L5;
        ((Party3dBannerPresenter) r4.getPresenter(Party3dBannerPresenter.class)).ta(r0);
    L5:
        View r1 = r3.m(R.id.activityHolder);
        if (r1 == null) goto L8;
        ((RightBannerActivityPresenter) r4.getPresenter(RightBannerActivityPresenter.class)).ta(r1);
    L8:
        YYPlaceHolderView r2 = r3.l(R.id.topAnchorActHolder);
        if (r2 == null) goto L11;
        ((Party3dAnchorActPresenter) r4.getPresenter(Party3dAnchorActPresenter.class)).ta(r2);
    L11:
        View r5 = r3.m(R.id.activity3DHolder);
        if (r5 == null) goto L14;
        ((ActivityAd3DPresenter) r4.getPresenter(ActivityAd3DPresenter.class)).ta(r5);
    L14:
        YYPlaceHolderView r6 = r3.l(R.id.retryHolder);
        if (r6 == null) goto L18;
        ((VirtualRetryPresenter) r4.getPresenter(VirtualRetryPresenter.class)).ta(r6);
        return;
    }

    protected void e1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r4, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        YYPlaceHolderView r1 = r4.l(R.id.newLoadingHolder);
        if (r1 == null) goto L5;
        ((New3dLoadingPresenter) r5.getPresenter(New3dLoadingPresenter.class)).ta(r1);
    L5:
        r5.getPresenter(Channel3dPartyGuidePresenter.class);
        super.m0(r4, r5);
        YYPlaceHolderView r2 = r4.l(R.id.gameContainerHolder);
        if (r2 == null) goto L8;
        ((Load3dGamePresenter) r5.getPresenter(Load3dGamePresenter.class)).ta(r2);
        ((Load3dGamePresenter) r5.getPresenter(Load3dGamePresenter.class)).Ff(0, a1());
    L8:
        YYPlaceHolderView r0 = r4.l(R.id.backBtnHolder);
        if (r0 == null) goto L11;
        ((VirtualTopBackPresenter) r5.getPresenter(VirtualTopBackPresenter.class)).ta(r0);
    L11:
        YYPlaceHolderView r3 = r4.l(R.id.inputEntranceHolder);
        if (r3 == null) goto L14;
        ((VirtualInputEntrancePresenter) r5.getPresenter(VirtualInputEntrancePresenter.class)).ta(r3);
    L14:
        r5.getPresenter(Party3dPresenter.class);
        YYPlaceHolderView r6 = r4.l(R.id.collapsedPbHolder);
        if (r6 == null) goto L17;
        ((IPublicScreenModulePresenter) r5.getPresenter(IPublicScreenModulePresenter.class)).lf().ta(r6);
    L17:
        YYPlaceHolderView r7 = r4.l(R.id.pbSwitchHolder);
        if (r7 == null) goto L21;
        ((Party3dPbSwitchPresenter) r5.getPresenter(Party3dPbSwitchPresenter.class)).ta(r7);
        return;
    }

    protected void f1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r4, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.o0(r4, r5);
        ((Party3dPresenter) r5.getPresenter(Party3dPresenter.class)).Bf();
        r5.getPresenter(Party3dGuidePresenter.class);
        r5.getPresenter(Party3dGameVerUpDatePresenter.class);
        r5.getPresenter(AdRevenuePresenter.class);
        ((Party3dPresenter) r5.getPresenter(Party3dPresenter.class)).Hf();
        r5.getPresenter(Divide3DGiftPresenter.class);
        r5.getPresenter(Party3dLevelUpgradePresenter.class);
        boolean r6 = d1.g("key_no_use_metabolt", false);
        com.yy.base.logger.m.l("Party3dPlugin", "noUseMetaBole:" + r6, new Object[0]);
        if (fd.b.f() == false) goto L6;
        if (r6 == true) goto L6;
        Class<T> r7 = MetaBoltLipSyncPresenter.class;
    L7:
        r5.getPresenter(r7);
        r5.getPresenter(SpaceSoundPresenter.class);
        return;
    L6:
        r7 = VirtualLipSyncPresenter.class;
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.c h(AbsChannelWindow r1) {
        return V0(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "kvo_party_3d_in_game_completed", sourceClass = Party3dData.class)
    public final void handleLoadCompleted(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        Object r4 = r3.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r4, "eventIntent.caseNewValue(false)");
        if (((Boolean) r4).booleanValue() == true) goto L5;
        return;
    L5:
        if (this.s == false) goto L17;
        int r5 = this.t;
        if (r5 == 0) goto L18;
        this.s = false;
        if (r5 != com.yy.hiyo.channel.cbase.d.N) goto L12;
        ((Party3dSceneUpgradePresenter) ((ChannelPageContext) r()).getPresenter(Party3dSceneUpgradePresenter.class)).pf(this.u);
    L14:
        this.t = 0;
        return;
    L12:
        if (r5 != com.yy.hiyo.channel.cbase.d.O) goto L14;
        ((Party3dBottomPresenter) ((ChannelPageContext) r()).getPresenter(Party3dBottomPresenter.class)).mj();
        goto L14
    L18:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.context.c i(ChannelPluginData r1) {
        return X0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        return j0.o(super.k(), j0.k(new Pair[]{kotlin.o.a(SeatPresenter.class, VirtualGameSeatPresenter.class), kotlin.o.a(TopPresenter.class, Party3dTopPresenter.class), kotlin.o.a(BottomPresenter.class, Party3dBottomPresenter.class), kotlin.o.a(ProfileCardPresenter.class, Party3DProfileCardPresenter.class), kotlin.o.a(BaseVirtualBottomPresenter.class, Party3dBottomPresenter.class), kotlin.o.a(BaseVirtualTopPresenter.class, Party3dTopPresenter.class), kotlin.o.a(VirtualGamePresenter.class, Party3dPresenter.class), kotlin.o.a(LoadVirtualGamePresenter.class, Load3dGamePresenter.class), kotlin.o.a(EntranceShowPresenter.class, Party3dEnterShowPresenter.class)}));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void l0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        d1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public void m(@Nullable final Function0<Unit> r3) {
        this.r.a();
        Party3dContext r0 = this.p;
        if (r0 != null) goto L5;
        Intrinsics.x("channelContext");
        r0 = null;
    L5:
        ((Load3dGamePresenter) r0.getPresenter(Load3dGamePresenter.class)).uf(new m(this, r3), 0);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        e1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public boolean n() {
        return false;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void o0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        f1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    public SceneAudioConfig u() {
        com.duowan.hiyo.virtualscene.base.d r0 = (com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.virtualscene.base.d.class);
        String r1 = Nd().getPluginId();
        if (r1 != null) goto L6;
        r1 = "";
    L6:
        if (r0.hm(r1) == false) goto L10;
        return SceneAudioConfig.Companion.h();
    L10:
        return SceneAudioConfig.Companion.g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public void y(@NotNull Message r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.MessageBody.MSG);
        super.y(r11);
        int r1 = r11.what;
        Boolean r3 = null;
        if (r1 != com.yy.hiyo.channel.cbase.d.M) goto L14;
        Object r12 = r11.obj;
        if ((r12 instanceof String) == false) goto L7;
        String r13 = (String) r12;
    L9:
        if (p1.G(r13) == false) goto L68;
        com.duowan.hago.virtualscenelist.base.c r0 = (com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class);
        Intrinsics.e(r13);
        GameInfo r2 = r0.em(r13);
        if (r2 == null) goto L13;
        ((ProxyPresenter) ((ChannelPageContext) r()).getPresenter(ProxyPresenter.class)).Af(19, r13, r2, null);
    L13:
        ((r) ServiceManagerProxy.getService(r.class)).tu(r13);
        return;
    L68:
        return;
    L7:
        r13 = null;
        goto L9
    L14:
        int r4 = com.yy.hiyo.channel.cbase.d.N;
        boolean r5 = false;
        if (r1 == r4) goto L17;
        r4 = com.yy.hiyo.channel.cbase.d.O;
        if (r1 != r4) goto L38;
        if (getChannel().M2().a().getLoadGameCompleted() == false) goto L36;
        this.t = 0;
        this.s = false;
        ((Party3dBottomPresenter) ((ChannelPageContext) r()).getPresenter(Party3dBottomPresenter.class)).mj();
        return;
    L36:
        this.t = r4;
        this.s = true;
        return;
    L38:
        if (r1 != com.yy.appbase.a.d.W0) goto L41;
        getChannel().M2().sc();
        ((GuideControllerPresenter) ((ChannelPageContext) r()).getPresenter(GuideControllerPresenter.class)).mf();
        return;
    L41:
        if (r1 != com.yy.appbase.a.d.a) goto L46;
        if (Intrinsics.c(r11.getData().get("openDress"), Boolean.TRUE) == false) goto L74;
        ((Party3dPresenter) ((ChannelPageContext) r()).getPresenter(Party3dPresenter.class)).ig();
        return;
    L74:
        return;
    L46:
        if (r1 != com.yy.appbase.a.d.c) goto L49;
        ((IGamePlayPresenter) ((ChannelPageContext) r()).getPresenter(IGamePlayPresenter.class)).openPvp();
        return;
    L49:
        if (r1 != com.yy.appbase.a.d.d) goto L52;
        ((IGamePlayPresenter) ((ChannelPageContext) r()).getPresenter(IGamePlayPresenter.class)).pvpVoucherChange();
        return;
    L52:
        if (r1 != com.yy.appbase.a.d.b) goto L60;
        LinkedHashMap r6 = new LinkedHashMap();
        int r7 = r11.getData().getInt("category", 0);
        r6.put("category", Integer.valueOf(r7));
        r6.put("tabId", Long.valueOf(r11.getData().getLong("tabId", 0)));
        r6.put("secondTabId", Long.valueOf(r11.getData().getLong("secondTabId", 0)));
        r6.put("isAllTab", Boolean.valueOf(r11.getData().getBoolean("isAllTab", false)));
        r6.put("dressId", Long.valueOf(r11.getData().getLong("dressId", 0)));
        r6.put("isMeTab", Boolean.valueOf(r11.getData().getBoolean("isMeTab", false)));
        r6.put("isWear", Boolean.valueOf(r11.getData().getBoolean("isWear", false)));
        r6.put("source", Integer.valueOf(r11.getData().getInt("source", 0)));
        String r8 = r11.getData().getString("actId", "");
        Intrinsics.checkNotNullExpressionValue(r8, "msg.data.getString(LinkKeyDef.DRESS_ACT_ID, \"\")");
        r6.put("actId", r8);
        r6.put("needRecommend", Boolean.valueOf(r11.getData().getBoolean("needRecommend", false)));
        String r9 = r11.getData().getString("ddlUri", "");
        Intrinsics.checkNotNullExpressionValue(r9, "msg.data.getString(LinkKeyDef.DRESS_DDL_URI, \"\")");
        r6.put("ddlUri", r9);
        String r10 = r11.getData().getString("suitList", "");
        Intrinsics.checkNotNullExpressionValue(r10, "msg.data.getString(LinkKeyDef.DRESS_SUIT_LIST, \"\")");
        r6.put("suitList", r10);
        r6.put("delaySyncAvatar", Integer.valueOf(r11.getData().getInt("delaySyncAvatar")));
        if (((ChannelPageContext) r()).isDestroy() == true) goto L78;
        getChannel().M2().I1(r6);
        ((IGamePlayPresenter) ((ChannelPageContext) r()).getPresenter(IGamePlayPresenter.class)).openVirtual();
        com.duowan.hiyo.dress.base.b r14 = (com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class);
        if (r14.Yc() == false) goto L79;
        if (r7 <= 0) goto L80;
        r14.s0(com.duowan.hiyo.dress.base.bean.g.n.a(r6));
        return;
    L80:
        return;
    L79:
        return;
    L78:
        return;
    L60:
        if (r1 != com.yy.appbase.a.d.d1) goto L63;
        t0();
        return;
    L63:
        if (r1 != com.yy.appbase.a.d.e) goto L83;
        LinkedHashMap r15 = new LinkedHashMap();
        int r16 = r11.getData().getInt("commodity_type", 0);
        long r17 = r11.getData().getLong("commodity_id", 0);
        r15.put("commodity_id", Long.valueOf(r17));
        r15.put("commodity_type", Integer.valueOf(r16));
        if (((ChannelPageContext) r()).isDestroy() == true) goto L84;
        ((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).VJ(new com.duowan.hiyo.virtualmall.resource.a(r17, r16));
        ((IGamePlayPresenter) ((ChannelPageContext) r()).getPresenter(IGamePlayPresenter.class)).openDiyPage();
        return;
    L84:
        return;
    L83:
        return;
    L17:
        if (getChannel().M2().a().getLoadGameCompleted() == false) goto L25;
        this.t = 0;
        this.s = false;
        Object r18 = r11.obj;
        if ((r18 instanceof Boolean) == false) goto L21;
        r3 = (Boolean) r18;
    L21:
        Party3dSceneUpgradePresenter r19 = (Party3dSceneUpgradePresenter) ((ChannelPageContext) r()).getPresenter(Party3dSceneUpgradePresenter.class);
        if (r3 == null) goto L24;
        r5 = r3.booleanValue();
    L24:
        r19.pf(r5);
        return;
    L25:
        Object r110 = r11.obj;
        if ((r110 instanceof Boolean) == false) goto L28;
        r3 = (Boolean) r110;
    L28:
        if (r3 == null) goto L30;
        r5 = r3.booleanValue();
    L30:
        this.u = r5;
        goto L36
    }
}
