package com.yy.hiyo.channel.plugins.party3d;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.dialog.e0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.bean.SoundSpaceBean;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.plugins.party3d.anchoract.Party3dAnchorActPresenter;
import com.yy.hiyo.channel.plugins.party3d.banner.Party3dBannerPresenter;
import com.yy.hiyo.channel.plugins.party3d.bottombar.Party3dBottomPresenter;
import com.yy.hiyo.channel.plugins.party3d.spacesound.SpaceSoundPresenter;
import com.yy.hiyo.channel.plugins.party3d.upgrade.Party3dGameVerUpDatePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.VirtualGamePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.VirtualViewContainer;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.edge.Notify;
import net.ihago.money.api.turnoverrank.GetShineScore;
import net.ihago.money.api.turnoverrank.NotifyMsg;
import net.ihago.money.api.turnoverrank.NotifyUri;
import net.ihago.money.api.turnoverrank.ScoreSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class Party3dPresenter extends VirtualGamePresenter {

    @NotNull
    public static final a u = null;
    private boolean q;

    @Nullable
    private com.yy.hiyo.proto.callback.f<NotifyMsg> r;
    private boolean s;

    @NotNull
    private final c t;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.proto.callback.f<NotifyMsg> {
        final /* synthetic */ Party3dPresenter a;

        b(Party3dPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull NotifyMsg r3) {
            Intrinsics.checkNotNullParameter(r3, "notify");
            Integer r0 = r3.uri;
            int r1 = NotifyUri.kUriGetShineScore.getValue();
            if (r0 != null) goto L6;
            return;
        L6:
            if (r0.intValue() != r1) goto L9;
            Party3dPresenter r2 = this.a;
            GetShineScore r4 = r3.get_score;
            Intrinsics.checkNotNullExpressionValue(r4, "notify.get_score");
            Party3dPresenter.Rf(r2, r4);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.turnoverrank";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((NotifyMsg) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.callback.forwardjoinnotify.a {
        final /* synthetic */ Party3dPresenter a;

        c(Party3dPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.forwardjoinnotify.a
        public void u(@NotNull Object r7) {
            Intrinsics.checkNotNullParameter(r7, "notify");
            if ((r7 instanceof Notify) == false) goto L13;
            Notify r8 = (Notify) r7;
            Long r0 = r8.scene_expire_remind.remain_second;
            Intrinsics.checkNotNullExpressionValue(r0, "notify.scene_expire_remind.remain_second");
            if (r0.longValue() < 1800) goto L7;
            return;
        L7:
            if (this.a.getChannel().t3().S1() == true) goto L9;
            Party3dPresenter r1 = this.a;
            Long r9 = r8.scene_expire_remind.remain_second;
            Intrinsics.checkNotNullExpressionValue(r9, "notify.scene_expire_remind.remain_second");
            Party3dPresenter.Sf(r1, r9.longValue());
            return;
        L9:
            if (Intrinsics.c(this.a.getChannel().v().extra.get("had_show_expire_dialog"), Boolean.TRUE) == true) goto L15;
            Party3dPresenter r2 = this.a;
            Long r10 = r8.scene_expire_remind.remain_second;
            Intrinsics.checkNotNullExpressionValue(r10, "notify.scene_expire_remind.remain_second");
            Party3dPresenter.Tf(r2, r10.longValue());
            return;
        L15:
            return;
        }
    }

    static {
        u = new a(null);
    }

    public Party3dPresenter() {
        this.t = new c(this);
    }

    public static /* synthetic */ void Pf(Party3dPresenter r0) {
        Yf(r0);
    }

    public static /* synthetic */ void Qf(Party3dPresenter r0, long r1, long r3) {
        gg(r0, r1, r3);
    }

    public static final /* synthetic */ void Rf(Party3dPresenter r0, GetShineScore r1) {
        r0.Uf(r1);
    }

    public static final /* synthetic */ void Sf(Party3dPresenter r0, long r1) {
        r0.fg(r1);
    }

    public static final /* synthetic */ void Tf(Party3dPresenter r0, long r1) {
        r0.jg(r1);
    }

    private final void Uf(GetShineScore r7) {
        Long r0 = r7.uid;
        long r1 = com.yy.appbase.account.b.n();
        boolean r3 = false;
        if (r0 != null) goto L6;
    L7:
        com.yy.base.logger.m.d("Party3dPresenter", "addCharmPublicScreenMsg uid:" + r7.uid + " error!", new Object[0]);
        return;
    L6:
        if (r0.longValue() != r1) goto L7;
        Integer r2 = r7.source;
        int r4 = ScoreSource.SourceSendProp.getValue();
        if (r2 != null) goto L13;
    L16:
        int r5 = ScoreSource.SourceDressupGift.getValue();
        if (r2 != null) goto L20;
    L22:
        int r6 = ScoreSource.SourceDressupPurchase.getValue();
        if (r2 != null) goto L26;
    L28:
        int r8 = ScoreSource.SourceThemeUpgradeFur.getValue();
        if (r2 != null) goto L32;
    L34:
        int r9 = ScoreSource.SourceThemeBuyTicket.getValue();
        if (r2 != null) goto L38;
    L40:
        boolean r10 = false;
    L41:
        if (r10 == false) goto L43;
    L42:
        r3 = true;
    L49:
        if (r3 == false) goto L57;
        int r11 = R.string.party3d_charm_score_type4;
    L15:
        String r12 = x0.k(r11);
        UserInfoKS r13 = ((g0) ServiceManagerProxy.c().U(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r13, "getInstance()\n          …nfo(AccountUtil.getUid())");
        String r14 = r12 + " +" + r7.score + ' ' + x0.k(R.string.party3d_charm_score_name);
        String r15 = UriProvider.G0();
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r16 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        String r17 = r13.nick;
        Intrinsics.checkNotNullExpressionValue(r17, "mySelf.nick");
        BaseImMsg r18 = r16.x(r17, r14, cf(), r15);
        if (isDestroyed() == true) goto L58;
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r19 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r19 == null) goto L59;
        r19.b8(r18);
        return;
    L59:
        return;
    L58:
        return;
    L57:
        return;
    L43:
        int r20 = ScoreSource.SourceThemeBuyTheme.getValue();
        if (r2 == null) goto L49;
        if (r2.intValue() != r20) goto L49;
    L38:
        if (r2.intValue() != r9) goto L40;
    L33:
        r10 = true;
        goto L41
    L32:
        if (r2.intValue() != r8) goto L34;
    L26:
        if (r2.intValue() != r6) goto L28;
        r11 = R.string.party3d_charm_score_type3;
        goto L15
    L20:
        if (r2.intValue() != r5) goto L22;
        r11 = R.string.party3d_charm_score_type2;
        goto L15
    L13:
        if (r2.intValue() != r4) goto L16;
        r11 = R.string.party3d_charm_score_type1;
        goto L15
    }

    private final void Vf() {
        if (this.q == false) goto L6;
        ((IGamePlayPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(IGamePlayPresenter.class)).openVirtual();
        this.q = false;
        return;
    }

    private final void Wf() {
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        String r1 = r0.avatar3d;
        boolean r2 = false;
        if (r1 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L16;
        String r4 = r0.shot3d;
        if (r4 != null) goto L13;
    L14:
        r2 = true;
    L15:
        if (r2 == true) goto L16;
        return;
    L13:
        if (kotlin.text.h.C(r4) == false) goto L15;
    L16:
        com.duowan.hiyo.dress.base.b.a.a((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class), e(), r.e(Long.valueOf(com.yy.appbase.account.b.n())), false, new Party3dPresenter$checkGen3dAvatarAndScene$1(this), 4, null);
        return;
    L5:
        if (kotlin.text.h.C(r1) == true) goto L8;
        r3 = false;
        goto L9
    }

    private final void Xf() {
        if (this.s == true) goto L8;
        this.s = true;
        if (Intrinsics.c(getChannel().v().getExtra("openPhoto", Boolean.FALSE), Boolean.TRUE) == false) goto L9;
        u.X(new o(this), 500);
        return;
    L9:
        return;
    }

    private static final void Yf(Party3dPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ((Party3dBottomPresenter) r1.getPresenter(Party3dBottomPresenter.class)).mj();
    }

    private final void Zf() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L12;
        com.yy.hiyo.wallet.base.k r1 = (com.yy.hiyo.wallet.base.k) r0.U(com.yy.hiyo.wallet.base.k.class);
        if (r1 == null) goto L13;
        com.yy.hiyo.wallet.base.revenue.prop.e r2 = r1.qm(e());
        if (r2 == null) goto L14;
        int r3 = com.yy.hiyo.channel.gift.c.a.b(getChannel());
        if (r3 == r2.e().getChannelId()) goto L15;
        com.yy.base.logger.m.l("Party3dPresenter", "checkPropChannelIdConfig, before:" + r2.e().getChannelId() + ", after:" + r3, new Object[0]);
        r2.e().setChannelId(r3);
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    private final void ag() {
        ((Party3dGameVerUpDatePresenter) getPresenter(Party3dGameVerUpDatePresenter.class)).kf();
    }

    private final com.yy.hiyo.proto.callback.f<NotifyMsg> bg() {
        return new b(this);
    }

    private final void dg() {
        if (getChannel().M2().R1() != Party3dData.SwitchType.MANUAL) goto L10;
        if (getChannel().t3().S1() == false) goto L7;
        FragmentActivity r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        int r1 = R.string.party3d_scene_switch_completed_owner;
    L8:
        ToastUtils.n(r0, x0.k(r1));
    L52:
        getChannel().M2().Z2(Party3dData.SwitchType.NONE);
        return;
    L7:
        r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        r1 = R.string.party3d_scene_switch_completed_other;
        goto L8
    L10:
        if (getChannel().M2().R1() != Party3dData.SwitchType.AUTO) goto L52;
        c0 r2 = ServiceManagerProxy.d();
        String r3 = null;
        if (r2 == null) goto L16;
        com.yy.hiyo.game.service.i r4 = (com.yy.hiyo.game.service.i) r2.U(com.yy.hiyo.game.service.i.class);
        if (r4 == null) goto L16;
        GameInfo r5 = r4.getGameInfoByIdWithType(getChannel().M2().a().getBeforeGid(), GameInfoSource.IN_VOICE_ROOM);
    L17:
        c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L22;
        com.yy.hiyo.game.service.i r7 = (com.yy.hiyo.game.service.i) r6.U(com.yy.hiyo.game.service.i.class);
        if (r7 == null) goto L22;
        GameInfo r8 = r7.getGameInfoByIdWithType(cf(), GameInfoSource.IN_VOICE_ROOM);
    L23:
        String r9 = "";
        if (getChannel().t3().S1() == false) goto L38;
        FragmentActivity r10 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Object[] r11 = new Object[2];
        if (r5 == null) goto L28;
        String r12 = r5.getGname();
    L29:
        if (r12 != null) goto L31;
        r12 = "";
    L31:
        r11[0] = r12;
        if (r8 == null) goto L34;
        r3 = r8.getGname();
    L34:
        if (r3 == null) goto L37;
        r9 = r3;
    L37:
        r11[1] = r9;
        String r13 = x0.l(R.string.party3d_scene_auto_switch_completed_owner, r11);
    L51:
        ToastUtils.n(r10, r13);
        goto L52
    L28:
        r12 = null;
        goto L29
    L38:
        r10 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Object[] r14 = new Object[2];
        if (r5 == null) goto L41;
        String r15 = r5.getGname();
    L42:
        if (r15 != null) goto L44;
        r15 = "";
    L44:
        r14[0] = r15;
        if (r8 == null) goto L47;
        r3 = r8.getGname();
    L47:
        if (r3 == null) goto L50;
        r9 = r3;
    L50:
        r14[1] = r9;
        r13 = x0.l(R.string.party3d_scene_auto_switch_completed_other, r14);
        goto L51
    L41:
        r15 = null;
    L22:
        r8 = null;
    L16:
        r5 = null;
        goto L17
    }

    private final void eg() {
        com.yy.hiyo.game.framework.download.version.g r0 = GameVersion.a.E(cf());
        Party3dData r1 = getChannel().M2().a();
        if (r0 == null) goto L6;
        String r2 = r0.o();
        if (r2 == null) goto L6;
    L7:
        r1.setAfterLocalGameVer(r2);
        com.yy.hiyo.channel.cbase.module.party3d.a.a.h(e(), cf(), getChannel().M2().a().getBeforeLocalGameVer(), getChannel().M2().a().getAfterLocalGameVer());
        return;
    L6:
        r2 = "";
        goto L7
    }

    private final void fg(long r11) {
        boolean r1 = false;
        com.yy.base.logger.m.l("Party3dPresenter", "pushSceneExpireMsg: " + r11, new Object[0]);
        long r2 = (long) 60;
        final long r6 = r11 / r2;
        final long r8 = r11 % r2;
        if (0 <= r6) goto L5;
    L7:
        if (r1 == false) goto L10;
        u.W(new p(this, r6, r8));
        return;
    L10:
        return;
    L5:
        if (r6 >= 31) goto L7;
        r1 = true;
        goto L7
    }

    private static final void gg(Party3dPresenter r4, long r5, long r7) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        c0 r0 = ServiceManagerProxy.d();
        String r1 = null;
        if (r0 == null) goto L7;
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r2 == null) goto L7;
        GameInfo r3 = r2.getGameInfoByIdWithType(r4.cf(), GameInfoSource.IN_VOICE_ROOM);
    L8:
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r6 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        if (r3 == null) goto L11;
        r1 = r3.getGname();
    L11:
        if (r1 != null) goto L13;
        r1 = "";
    L13:
        BaseImMsg r8 = r6.K(r1, (int) r5, (int) r7);
        if (r4.isDestroyed() == false) goto L16;
        return;
    L16:
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r9 = ((IPublicScreenModulePresenter) r4.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r9 == null) goto L20;
        r9.b8(r8);
        return;
    L20:
        return;
    L7:
        r3 = null;
        goto L8
    }

    private final void hg() {
        getChannel().N2().D(this.t);
    }

    private final void jg(long r14) {
        com.yy.base.logger.m.l("Party3dPresenter", "showSceneExpireDialog: " + r14, new Object[0]);
        long r2 = (long) 60;
        long r4 = r14 / r2;
        long r15 = r14 % r2;
        if (0 <= r4) goto L5;
    L7:
        boolean r6 = false;
    L8:
        if (r6 == false) goto L41;
        c0 r7 = ServiceManagerProxy.d();
        String r8 = null;
        if (r7 == null) goto L14;
        com.yy.hiyo.game.service.i r9 = (com.yy.hiyo.game.service.i) r7.U(com.yy.hiyo.game.service.i.class);
        if (r9 == null) goto L14;
        GameInfo r10 = r9.getGameInfoByIdWithType(cf(), GameInfoSource.IN_VOICE_ROOM);
    L15:
        e0 r11 = new e0();
        r11.f();
        String r12 = x0.k(R.string.party3d_scene_expried_title);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.party3d_scene_expried_title)");
        r11.w(r12);
        String r13 = "";
        if (r4 <= 0) goto L25;
        Object[] r16 = new Object[2];
        if (r10 == null) goto L20;
        r8 = r10.getGname();
    L20:
        if (r8 == null) goto L23;
        r13 = r8;
    L23:
        r16[0] = r13;
        r16[1] = String.valueOf(r4);
        String r17 = x0.l(R.string.party3d_scene_expried_min_content, r16);
    L24:
        Intrinsics.checkNotNullExpressionValue(r17, "getString(\n             …g()\n                    )");
        r11.q(r17);
    L35:
        com.yy.hiyo.channel.cbase.context.c r18 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r18 == null) goto L42;
        com.yy.framework.core.ui.dialog.frame.h r19 = r18.getDialogLinkManager();
        if (r19 == null) goto L43;
        r19.x(r11);
        return;
    L43:
        return;
    L42:
        return;
    L25:
        if (r4 != 0) goto L35;
        if (r15 <= 0) goto L35;
        Object[] r3 = new Object[2];
        if (r10 == null) goto L31;
        r8 = r10.getGname();
    L31:
        if (r8 == null) goto L34;
        r13 = r8;
    L34:
        r3[0] = r13;
        r3[1] = String.valueOf(r15);
        r17 = x0.l(R.string.party3d_scene_expried_second_content, r3);
    L14:
        r10 = null;
        goto L15
    L41:
        return;
    L5:
        if (r4 >= 31) goto L7;
        r6 = true;
        goto L8
    }

    private final void kg() {
        getChannel().N2().dd(this.t);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.VirtualGamePresenter
    public void Df(@Nullable com.yy.hiyo.channel.cbase.c r2) {
        if (r2 == null) goto L6;
        View r3 = r2.o();
        if (r3 == null) goto L6;
        YYConstraintLayout r4 = (YYConstraintLayout) r3.findViewById(R.id.publicContainer);
    L7:
        Kf(r4);
        return;
    L6:
        r4 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.VirtualGamePresenter
    public void Ef(@Nullable com.yy.hiyo.channel.cbase.c r2) {
        if (r2 == null) goto L6;
        View r3 = r2.o();
        if (r3 == null) goto L6;
        VirtualViewContainer r4 = (VirtualViewContainer) r3.findViewById(R.id.ll_container);
    L7:
        Nf(r4);
        return;
    L6:
        r4 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.VirtualGamePresenter, com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@Nullable com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        super.Fc(r1, r2);
        hg();
        if (r2 == true) goto L6;
        this.r = bg();
        com.yy.hiyo.proto.r.o().B(this.r);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.VirtualGamePresenter
    public void Ff() {
        Vf();
        dg();
        Wf();
        Zf();
        ag();
        eg();
        Xf();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.VirtualGamePresenter
    public void If(boolean r2) {
        ((Party3dBannerPresenter) getPresenter(Party3dBannerPresenter.class)).setVisible(r2);
    }

    public final boolean cg() {
        return this.q;
    }

    public final void ig() {
        this.q = true;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.VirtualGamePresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r1) {
        super.la(r1);
        kg();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.VirtualGamePresenter, com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        kg();
        com.yy.hiyo.proto.callback.f<NotifyMsg> r0 = this.r;
        if (r0 == null) goto L6;
        com.yy.hiyo.proto.r.o().S(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.IVirtualGamePresenter
    public int tf() {
        return ((Party3dAnchorActPresenter) getPresenter(Party3dAnchorActPresenter.class)).Bf();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.IVirtualGamePresenter
    public void zf(@NotNull List<SoundSpaceBean> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        ((SpaceSoundPresenter) getPresenter(SpaceSoundPresenter.class)).wf(r2);
    }
}
