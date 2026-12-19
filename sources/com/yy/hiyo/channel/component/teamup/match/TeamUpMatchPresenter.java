package com.yy.hiyo.channel.component.teamup.match;

import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.unifyconfig.config.ac;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.TeamUpGameData;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.bean.a2;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.ITeamUpGameProfileService;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.weight.YYPlaceHolderView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import kotlin.k;
import net.ihago.channel.srv.mgr.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TeamUpMatchPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a r = null;

    @Nullable
    private com.yy.hiyo.channel.component.teamup.match.e h;
    private boolean i;

    @NotNull
    private final com.yy.base.event.kvo.helper.a j;
    private boolean k;

    @Nullable
    private String l;

    @NotNull
    private final j m;

    @NotNull
    private final j n;

    @NotNull
    private final j o;

    @NotNull
    private final ITeamUpGameProfileService.e p;

    @NotNull
    private final u<List<SeatItem>> q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements ITeamUpGameProfileService.e {
        final /* synthetic */ TeamUpMatchPresenter a;

        b(TeamUpMatchPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.e
        public void a(boolean r3, @Nullable String r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "gid");
            if (TextUtils.isEmpty(r4) == true) goto L5;
            TeamUpMatchPresenter r6 = this.a;
            Intrinsics.e(r4);
            TeamUpMatchPresenter.uf(r6, r4);
        L5:
            TeamUpMatchPresenter.wf(this.a);
            com.yy.hiyo.channel.cbase.module.teamup.a.a.w(this.a.e(), TeamUpMatchPresenter.nf(this.a), this.a.Jf(), r3);
        }
    }

    public static final class c implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ TeamUpMatchPresenter a;

        c(TeamUpMatchPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (Intrinsics.c(r3, Boolean.TRUE) == true) goto L5;
            return;
        L5:
            if (TeamUpMatchPresenter.sf(this.a) == true) goto L7;
            TeamUpMatchPresenter.Xf(this.a, false, 1, null);
            return;
        L7:
            TeamUpMatchPresenter.wf(this.a);
        }
    }

    public static final class d implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ TeamUpMatchPresenter a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> c;

        d(TeamUpMatchPresenter r1, String r2, com.yy.appbase.callback.b<Boolean> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.appbase.callback.b<Boolean> r5 = this.c;
            if (r5 == null) goto L6;
            r5.W8(r2, r3, new Object[0]);
            return;
        }

        public void a(@Nullable Boolean r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L5;
            TeamUpMatchPresenter.rf(this.a).Xf(this.b, this.a.getChannel().e(), this.c);
            return;
        L5:
            com.yy.appbase.callback.b<Boolean> r5 = this.c;
            if (r5 == null) goto L10;
            r5.W8(0, "getGameMatchConfig fail", new Object[0]);
            return;
        }
    }

    public static final class e implements y.m {
        final /* synthetic */ TeamUpMatchPresenter a;

        e(TeamUpMatchPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.m
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            if (r2 != ECode.NO_PERMIT.getValue()) goto L6;
            ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext(), x0.k(R.string.tips_channel_no_permission), 0);
            return;
        L6:
            if (r2 == 1016) goto L10;
            ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext(), R.string.tips_channel_join_net_error);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.y.m
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.m
        public void c(@Nullable String r3) {
            FragmentActivity r0 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext();
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            ToastUtils.q(r0, r3, 0);
        }

        @Override // com.yy.hiyo.channel.base.service.y.m
        public void d() {
        }

        @Override // com.yy.hiyo.channel.base.service.y.m
        public void e() {
            ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext(), x0.k(R.string.tips_channel_name_sensitive), 0);
        }
    }

    public static final class f implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ TeamUpMatchPresenter a;

        f(TeamUpMatchPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (Intrinsics.c(r2, Boolean.TRUE) == false) goto L6;
            TeamUpMatchPresenter.vf(this.a);
            ToastUtils.m(com.yy.base.g.b, R.string.tips_team_up_match_confirm, 0);
            return;
        }
    }

    public static final class g implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ TeamUpMatchPresenter a;

        g(TeamUpMatchPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            TeamUpMatchPresenter.xf(this.a);
        }

        public void a(@Nullable Boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            TeamUpMatchPresenter.xf(this.a);
        }
    }

    public static final class h implements h0 {
        final /* synthetic */ TeamUpMatchPresenter a;

        h(TeamUpMatchPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.hiyo.channel.cbase.module.teamup.a.a.s(this.a.e(), TeamUpMatchPresenter.nf(this.a), this.a.Jf());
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
            TeamUpMatchPresenter.Cf(this.a, null, 1, null);
            com.yy.hiyo.channel.cbase.module.teamup.a.a.t(this.a.e(), TeamUpMatchPresenter.nf(this.a), this.a.Jf());
        }
    }

    static {
        r = new a(null);
    }

    public TeamUpMatchPresenter() {
        this.j = new com.yy.base.event.kvo.helper.a(this);
        this.l = "";
        this.m = k.b(new TeamUpMatchPresenter$seatService$2(this));
        this.n = k.b(TeamUpMatchPresenter$teamUpService$2.INSTANCE);
        this.o = k.b(TeamUpMatchPresenter$teamUpGamePresenter$2.INSTANCE);
        this.p = new b(this);
        this.q = new com.yy.hiyo.channel.component.teamup.match.a(this);
    }

    private final void Af() {
        m.l("TeamUpMatchPresenter", "bindObserver", new Object[0]);
        this.j.d(Mf().a());
    }

    private final void Bf(String r5) {
        m.l("TeamUpMatchPresenter", "cancelMatch", new Object[0]);
        if (TextUtils.isEmpty(r5) == false) goto L5;
        r5 = Gf();
    L5:
        if (r5 == null) goto L8;
        Mf().Ye(r5, 0, getChannel().e(), null);
        return;
    }

    static /* synthetic */ void Cf(TeamUpMatchPresenter r0, String r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.Bf(r1);
    }

    private final void Df() {
        if (Kf().g6().isInFirstSeat(com.yy.appbase.account.b.n()) == false) goto L7;
        m.l("TeamUpMatchPresenter", "updateMatchBtn match true", new Object[0]);
        com.yy.hiyo.channel.component.teamup.match.e r0 = this.h;
        if (r0 == null) goto L11;
        r0.t3(true);
        return;
    L11:
        return;
    L7:
        m.l("TeamUpMatchPresenter", "updateMatchBtn but not in first seat, break", new Object[0]);
        com.yy.hiyo.channel.component.teamup.match.e r1 = this.h;
        if (r1 == null) goto L13;
        r1.t3(false);
        return;
    }

    private final void Ef(Function0<Unit> r7) {
        long r0 = ac.b.a();
        long r4 = (System.currentTimeMillis() - d1.n("key_long_team_up_match_cancel_time" + Gf() + e() + com.yy.appbase.account.b.n(), 0)) / ((long) 1000);
        if (r4 < r0) goto L5;
        r7.invoke();
        return;
    L5:
        d0 r8 = d0.a;
        String r9 = x0.k(R.string.tips_team_up_match_confirm_limited);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.tips_…up_match_confirm_limited)");
        String r10 = String.format(r9, Arrays.copyOf(new Object[]{Long.valueOf(r0 - r4)}, 1));
        Intrinsics.checkNotNullExpressionValue(r10, "format(format, *args)");
        ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r10, 1);
    }

    private final void Ff() {
        Hf(new c(this));
    }

    private final String Gf() {
        com.yy.hiyo.channel.base.service.plugin.a r0 = getChannel().R2();
        if (r0 == null) goto L7;
        ChannelPluginData r1 = r0.yf();
        if (r1 == null) goto L7;
        String r2 = r1.getPluginId();
    L8:
        this.l = r2;
        return r2;
    L7:
        r2 = null;
        goto L8
    }

    private final void Hf(com.yy.appbase.callback.b<Boolean> r4) {
        m.l("TeamUpMatchPresenter", "fetchMatchConfigByGid", new Object[0]);
        String r0 = Gf();
        if (r0 == null) goto L6;
        Mf().WI(r0, new d(this, r0, r4));
        return;
    }

    private final String If() {
        return getChannel().s3().Tb();
    }

    private final h1 Kf() {
        return (h1) this.m.getValue();
    }

    private final ITeamUpGameProfileService Lf() {
        return (ITeamUpGameProfileService) this.o.getValue();
    }

    private final m1 Mf() {
        return (m1) this.n.getValue();
    }

    private final boolean Nf() {
        if (getChannel().t().baseInfo.enterMode != 2) goto L5;
        return true;
    L5:
        return false;
    }

    private final boolean Of() {
        com.yy.base.event.kvo.list.a<TeamUpGameInfoBean> r0 = Mf().a().getMatchInfoList();
        String r1 = Gf();
        Iterator<TeamUpGameInfoBean> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        TeamUpGameInfoBean r3 = r2.next();
        if (Intrinsics.c(r1, r3.getGid()) == false) goto L4;
    L9:
        TeamUpGameInfoBean r4 = r3;
        if (r4 != null) goto L12;
    L14:
        return false;
    L12:
        if ((!r4.getList().isEmpty()) == false) goto L14;
        return true;
    L8:
        r3 = null;
        goto L9
    }

    private static final void Pf(TeamUpMatchPresenter r4, List r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        boolean r6 = r4.Kf().g6().isInFirstSeat(com.yy.appbase.account.b.n());
        m.l("TeamUpMatchPresenter", "updateSeatData isFirstSeat:" + r6, new Object[0]);
        if (r6 == true) goto L12;
        com.yy.hiyo.channel.component.teamup.match.e r0 = r4.h;
        if (r0 == null) goto L8;
        r0.t3(false);
    L8:
        if (r4.i == false) goto L12;
        if (r4.Qf() == false) goto L12;
        Cf(r4, null, 1, null);
    L12:
        r4.i = r6;
    }

    private final boolean Qf() {
        m1 r0 = Mf();
        if (r0 == null) goto L7;
        Boolean r1 = r0.qz(Gf());
        if (r1 == null) goto L7;
        boolean r2 = r1.booleanValue();
    L8:
        this.k = r2;
        return r2;
    L7:
        r2 = false;
        goto L8
    }

    private final void Rf(String r3) {
        y r0 = getChannel().x();
        if (r0 == null) goto L9;
        ChannelDetailInfo r1 = r0.a1();
        if (r1 == null) goto L9;
        ChannelInfo r2 = r1.baseInfo;
        if (r2 == null) goto L9;
        String r4 = r2.name;
    L11:
        if (Intrinsics.c(r4, r3) == false) goto L14;
        m.l("TeamUpMatchPresenter", "name same before. channelName:" + r3, new Object[0]);
        return;
    L14:
        y r5 = getChannel().x();
        if (r5 == null) goto L18;
        r5.L0(r3, new e(this));
        return;
    L18:
        return;
    L9:
        r4 = null;
        goto L11
    }

    private final void Sf() {
        int r0 = 0;
        m.l("TeamUpMatchPresenter", "publishScreenMsg", new Object[0]);
        com.yy.appbase.service.g0 r1 = (com.yy.appbase.service.g0) ServiceManagerProxy.c().U(com.yy.appbase.service.g0.class);
        String r2 = null;
        if (r1 == null) goto L5;
        UserInfoKS r3 = r1.u3(com.yy.appbase.account.b.n());
    L6:
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r4 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        String r5 = e();
        Object[] r6 = new Object[1];
        if (r3 == null) goto L9;
        r2 = r3.nick;
    L9:
        r6[0] = r2;
        String r7 = x0.l(R.string.tips_assist_game_start_match_msg, r6);
        e0 r8 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel();
        if (r8 == null) goto L14;
        com.yy.hiyo.channel.base.service.d1 r9 = r8.t3();
        if (r9 == null) goto L14;
        r0 = r9.d4();
    L14:
        PureTextMsg r10 = r4.Q(r5, r7, r0);
        if (isDestroyed() == true) goto L20;
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r11 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r11 == null) goto L21;
        r11.w6(r10);
        return;
    L21:
        return;
    L20:
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final void Tf() {
        m1 r0 = Mf();
        String r1 = this.l;
        Intrinsics.e(r1);
        r0.Ye(r1, 1, getChannel().e(), new f(this));
    }

    private final void Uf() {
        boolean r1 = true;
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == true) goto L7;
        if (getChannel().t3().N() == true) goto L7;
    L34:
        if (Kf().g6().isInFirstSeat(com.yy.appbase.account.b.n()) == true) goto L36;
    L38:
        com.yy.hiyo.channel.component.teamup.match.e r0 = this.h;
        if (r0 == null) goto L46;
        r0.setVisibility(8);
        return;
    L46:
        return;
    L36:
        if (Qf() == false) goto L38;
        Cf(this, null, 1, null);
    L7:
        if (Nf() == true) goto L34;
        if (getChannel().R2().yf().mode != 400) goto L34;
        Map<String, List<a2>> r2 = Mf().a().getMatchConfigMap();
        String r3 = Gf();
        Intrinsics.e(r3);
        if (r2.get(r3) == null) goto L34;
        com.yy.hiyo.channel.component.teamup.match.e r4 = this.h;
        if (r4 != null) goto L15;
    L17:
        r1 = false;
    L18:
        if (r1 == true) goto L24;
        com.yy.hiyo.channel.cbase.module.teamup.a r5 = com.yy.hiyo.channel.cbase.module.teamup.a.a;
        String r6 = e();
        String r7 = Gf();
        String r8 = Jf();
        if (Qf() == false) goto L22;
        String r9 = "1";
    L23:
        r5.x(r6, r7, r8, r9);
        goto L24
    L22:
        r9 = "3";
    L24:
        com.yy.hiyo.channel.component.teamup.match.e r10 = this.h;
        if (r10 == null) goto L29;
        r10.setVisibility(0);
    L29:
        if (getChannel().t3().S1() == true) goto L31;
        return;
    L31:
        if (Of() == false) goto L44;
        Tf();
        return;
    L44:
        return;
    L15:
        if (r4.getVisibility() != 0) goto L17;
        goto L17
    }

    private final void Vf() {
        long r0 = ac.b.a();
        if (r0 <= 0) goto L5;
        d0 r4 = d0.a;
        String r5 = x0.k(R.string.tips_team_up_match_confirm_cancel);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.tips_…_up_match_confirm_cancel)");
        String r1 = String.format(r5, Arrays.copyOf(new Object[]{Long.valueOf(r0)}, 1));
        Intrinsics.checkNotNullExpressionValue(r1, "format(format, *args)");
        new com.yy.framework.core.ui.dialog.frame.h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()).x(new f0(r1, x0.k(R.string.minor_dialog_ok), x0.k(R.string.contact_dialog_cancel), new h(this)));
        com.yy.hiyo.channel.cbase.module.teamup.a.a.u(e(), Gf(), Jf());
        return;
    L5:
        Cf(this, null, 1, null);
    }

    public static /* synthetic */ void Xf(TeamUpMatchPresenter r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.Wf(r1);
    }

    private static final void Zf(TeamUpMatchPresenter r18) {
        Intrinsics.checkNotNullParameter(r18, "this$0");
        if (r18.isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.component.teamup.match.e r2 = r18.h;
        if (r2 != null) goto L8;
        return;
    L8:
        if (r2.getVisibility() != 0) goto L12;
        FragmentActivity r3 = ((com.yy.hiyo.channel.cbase.context.c) r18.getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "mvpContext.context");
        d0 r1 = d0.a;
        String r4 = x0.k(R.string.tips_team_up_match_btn);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.tips_team_up_match_btn)");
        String r5 = String.format(r4, Arrays.copyOf(new Object[]{r18.If()}, 1));
        Intrinsics.checkNotNullExpressionValue(r5, "format(format, *args)");
        com.yy.appbase.ui.widget.bubble.a.d(r2, r3, r5, i.e("#ffffff"), 5000, 0, w0.d(5.0f), 4, 2, 0, i.e("#333333"), 0, null, 6144, null);
        d1.u("key_teamup_game_match_tips", false);
        return;
    }

    private final void ag() {
        m.l("TeamUpMatchPresenter", "unBindObserver", new Object[0]);
        this.j.a();
    }

    public static /* synthetic */ void jf(TeamUpMatchPresenter r0) {
        Zf(r0);
    }

    public static /* synthetic */ void kf(TeamUpMatchPresenter r0, List r1) {
        Pf(r0, r1);
    }

    public static final /* synthetic */ void lf(TeamUpMatchPresenter r0, Function0 r1) {
        r0.Ef(r1);
    }

    public static final /* synthetic */ void mf(TeamUpMatchPresenter r0) {
        r0.Ff();
    }

    public static final /* synthetic */ String nf(TeamUpMatchPresenter r0) {
        return r0.Gf();
    }

    public static final /* synthetic */ String pf(TeamUpMatchPresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ h1 qf(TeamUpMatchPresenter r0) {
        return r0.Kf();
    }

    public static final /* synthetic */ m1 rf(TeamUpMatchPresenter r0) {
        return r0.Mf();
    }

    public static final /* synthetic */ boolean sf(TeamUpMatchPresenter r0) {
        return r0.Of();
    }

    public static final /* synthetic */ boolean tf(TeamUpMatchPresenter r0) {
        return r0.Qf();
    }

    public static final /* synthetic */ void uf(TeamUpMatchPresenter r0, String r1) {
        r0.Rf(r1);
    }

    public static final /* synthetic */ void vf(TeamUpMatchPresenter r0) {
        r0.Sf();
    }

    public static final /* synthetic */ void wf(TeamUpMatchPresenter r0) {
        r0.Tf();
    }

    public static final /* synthetic */ void xf(TeamUpMatchPresenter r0) {
        r0.Uf();
    }

    public static final /* synthetic */ void yf(TeamUpMatchPresenter r0) {
        r0.Vf();
    }

    private final void zf() {
        ((SeatPresenter) getPresenter(SeatPresenter.class)).U8().j(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2(), this.q);
    }

    @NotNull
    public final String Jf() {
        return String.valueOf(getChannel().t3().d4());
    }

    public final void Wf(boolean r4) {
        m.l("TeamUpMatchPresenter", "showMatchPanel", new Object[0]);
        String r0 = Gf();
        if (r0 == null) goto L6;
        Lf().a(this.p, r4, r0);
        return;
    }

    public final void Yf() {
        m.l("TeamUpMatchPresenter", "showMatchTips", new Object[0]);
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == true) goto L7;
        if (getChannel().t3().N() == true) goto L7;
        return;
    L7:
        if (Nf() == false) goto L9;
        return;
    L9:
        if (d1.g("key_teamup_game_match_tips", true) == false) goto L14;
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.channel.component.teamup.match.b(this), 3000);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void g5(@Nullable String r2, @Nullable ChannelDetailInfo r3) {
        super.g5(r2, r3);
        StringBuilder r4 = new StringBuilder();
        r4.append("onDataUpdate isPrivate:");
        if (r3 == null) goto L7;
        ChannelInfo r5 = r3.baseInfo;
        if (r5 == null) goto L7;
        Boolean r6 = Boolean.valueOf(r5.isPrivate);
    L8:
        r4.append(r6);
        m.l("TeamUpMatchPresenter", r4.toString(), new Object[0]);
        Uf();
        return;
    L7:
        r6 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ag();
        this.h = null;
        ((SeatPresenter) getPresenter(SeatPresenter.class)).U8().o(this.q);
        if (this.i == true) goto L5;
    L9:
        Mf().ZM();
        return;
    L5:
        if (this.k == false) goto L9;
        if (getChannel().v().savingStatesForTeamUp == true) goto L9;
        Bf(this.l);
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(@Nullable String r1, int r2) {
        super.onMyRoleChanged(r1, r2);
        Uf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        com.yy.hiyo.channel.component.teamup.match.e r0 = new com.yy.hiyo.channel.component.teamup.match.e(r1);
        this.h = r0;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.component.teamup.match.TeamUpMatchView");
        ((YYPlaceHolderView) r4).c(r0);
        com.yy.hiyo.channel.component.teamup.match.e r5 = this.h;
        if (r5 == null) goto L9;
        r5.setVisibility(8);
    L9:
        this.i = Kf().g6().isInFirstSeat(com.yy.appbase.account.b.n());
        zf();
        com.yy.hiyo.channel.component.teamup.match.e r6 = this.h;
        if (r6 == null) goto L12;
        r6.t3(false);
    L12:
        Af();
        Hf(new g(this));
        com.yy.hiyo.channel.component.teamup.match.e r7 = this.h;
        if (r7 == null) goto L17;
        r7.setClickCallback(new TeamUpMatchPresenter$setContainer$2(this));
        return;
    }

    @KvoMethodAnnotation(name = "kvo_match_game_info_list", sourceClass = TeamUpGameData.class)
    public final void updateLastMatchStatus(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        if (r4.i() == false) goto L6;
        return;
    L6:
        if (((com.yy.base.event.kvo.list.a) r4.o()) != null) goto L8;
        return;
    L8:
        if (Of() == false) goto L12;
        com.yy.hiyo.channel.component.teamup.match.e r5 = this.h;
        if (r5 == null) goto L17;
        r5.y3(true, new TeamUpMatchPresenter$updateLastMatchStatus$1$1(this));
        return;
    L17:
        return;
    L12:
        com.yy.hiyo.channel.component.teamup.match.e r6 = this.h;
        if (r6 == null) goto L19;
        com.yy.hiyo.channel.component.teamup.match.e.z3(r6, false, null, 2, null);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_team_up_match_status", sourceClass = TeamUpGameData.class)
    public final void updateMatchBtn(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        if (r5.i() == false) goto L5;
        return;
    L5:
        Boolean r6 = (Boolean) r5.o();
        if (r6 == null) goto L14;
        m.l("TeamUpMatchPresenter", "updateMatchBtn gid:" + r6.booleanValue(), new Object[0]);
        boolean r7 = Qf();
        if (r7 == false) goto L10;
        m.l("TeamUpMatchPresenter", "getMatchStatus matchStatus:" + r7, new Object[0]);
        Df();
        return;
    L10:
        m.l("TeamUpMatchPresenter", "updateMatchBtn match false", new Object[0]);
        com.yy.hiyo.channel.component.teamup.match.e r8 = this.h;
        if (r8 == null) goto L16;
        r8.t3(false);
        return;
    L16:
        return;
    }
}
