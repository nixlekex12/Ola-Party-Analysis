package com.yy.hiyo.channel.plugins.audiopk.pk.contribution;

import android.annotation.SuppressLint;
import android.os.SystemClock;
import android.text.style.TextAppearanceSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.dd;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.AudioPkReportTrack;
import com.yy.hiyo.channel.plugins.audiopk.pk.warning.PkWarningViewModel;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.pk.base.gift.PkGiftActionType;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.webservice.WebEnvSettings;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.roompk.TeamTheme;
import net.ihago.show.api.pk.ActionType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ClassComment"})
public class PkContributionPresenter extends AbsAudioPkPresenter implements com.yy.hiyo.channel.cbase.context.e, com.yy.hiyo.channel.plugins.audiopk.pk.contribution.b {

    @NotNull
    public static final a u = null;
    private int h;
    private int i;

    @Nullable
    private m j;
    private long k;
    private int l;

    @NotNull
    private final kotlin.j m;

    @Nullable
    private Runnable n;
    private long o;
    private long p;
    private boolean q;
    private boolean r;

    @Nullable
    private com.yy.hiyo.pk.base.audio.bean.e s;

    @Nullable
    private com.yy.hiyo.pk.base.audio.bean.e t;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ PkContributionPresenter a;

        b(PkContributionPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.base.logger.m.l("PkContributionPresenter", "onFail not config AudioPkReductionGiftId", new Object[0]);
        }

        public void a(@Nullable Boolean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (Intrinsics.c(r2, Boolean.TRUE) == false) goto L5;
            PkContributionPresenter.xf(this.a, true);
            this.a.ag();
            return;
        L5:
            com.yy.base.logger.m.l("PkContributionPresenter", "onSuccess not config AudioPkReductionGiftId", new Object[0]);
        }
    }

    static {
        u = new a(null);
    }

    public PkContributionPresenter() {
        PkGiftActionType r0 = PkGiftActionType.ACTION_TYPE_NONE;
        this.h = r0.getValue();
        this.i = r0.getValue();
        this.m = kotlin.k.b(PkContributionPresenter$mViewEnable$2.INSTANCE);
        this.o = -1;
        this.p = -1;
    }

    public static final /* synthetic */ void Af(PkContributionPresenter r0, long r1) {
        r0.o = r1;
    }

    private static final void Cf(PkContributionPresenter r0, Integer r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.ng();
    }

    private static final void Ef(PkContributionPresenter r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.vg(r2.booleanValue());
    }

    private final void Ff() {
        m r0 = this.j;
        if (r0 == null) goto L6;
        r0.k0();
        return;
    }

    private final void Gf(int r3, com.yy.appbase.callback.b<Boolean> r4) {
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).mf(GiftChannel.VIDEO_PK_CHANNEL.getChannel(), r3, r4);
    }

    private final List<com.yy.hiyo.pk.base.audio.bean.a> Kf(List<com.yy.hiyo.pk.base.audio.bean.a> r11, List<UserInfo> r12, int r13) {
        if (r11.size() < 3) goto L5;
        ArrayList r0 = new ArrayList(r11.subList(0, 3));
    L10:
        UserInfo r14 = (UserInfo) r.v0(r12);
        String r1 = null;
        if (r14 == null) goto L13;
        Long r2 = r14.uid;
    L14:
        if (r2 != null) goto L16;
        long r3 = 0;
    L18:
        if (r14 == null) goto L20;
        r1 = r14.avatar;
    L20:
        if (r1 != null) goto L22;
        String r6 = "";
    L23:
        r0.add(new com.yy.hiyo.pk.base.audio.bean.a(r3, 0, r6, 0, r13));
        return r0;
    L22:
        r6 = r1;
        goto L23
    L16:
        r3 = r2.longValue();
        goto L18
    L13:
        r2 = null;
        goto L14
    L5:
        r0 = new ArrayList(r11);
        if (r0.size() >= 3) goto L10;
        int r4 = 3 - r0.size();
    L8:
        if (r4 <= 0) goto L10;
        r0.add(new com.yy.hiyo.pk.base.audio.bean.a(0, 0, "", r4, r13));
        r4 = r4 - 1;
        goto L8
    }

    private final m Lf() {
        if (this.j != null) goto L5;
        this.j = Hf();
    L5:
        m r0 = this.j;
        Intrinsics.e(r0);
        return r0;
    }

    private final t<Boolean> Mf() {
        return (t) this.m.getValue();
    }

    private final void Nf() {
        if (this.l != 5) goto L5;
        int r0 = 4;
    L6:
        this.l = r0;
        m r1 = this.j;
        if (r1 == null) goto L10;
        r1.t0(r0);
        return;
    L10:
        return;
    L5:
        ug(this, false, 1, null);
        r0 = Tf();
        goto L6
    }

    private final void Of() {
        if (this.l != 5) goto L5;
        int r0 = 3;
    L6:
        this.l = r0;
        m r1 = this.j;
        if (r1 == null) goto L10;
        r1.u0(r0);
        return;
    L10:
        return;
    L5:
        ug(this, false, 1, null);
        r0 = Tf();
        goto L6
    }

    private final int Tf() {
        int r0 = this.l;
        if (r0 != 5) goto L5;
    L10:
        return 1;
    L5:
        if (r0 == 3) goto L10;
        if (r0 != 4) goto L12;
        return 2;
    L12:
        return r0;
    }

    private final void Uf(int r6, boolean r7) {
        if (r6 == 99) goto L8;
        if (r6 == 100) goto L8;
        if (r6 == 300) goto L8;
        eg(false, r7);
    L9:
        if (r6 == 99) goto L12;
        if (r6 == 100) goto L12;
        bg(false);
        return;
    L12:
        bg(true);
        return;
    L8:
        eg(true, r7);
        goto L9
    }

    static /* synthetic */ void Vf(PkContributionPresenter r0, int r1, boolean r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = true;
    L6:
        r0.Uf(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeState");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void Wf(final PkContributionPresenter r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if (com.yy.base.utils.network.g.N(((AudioPkContext) r6.getMvpContext()).getContext()) == true) goto L7;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        return;
    L7:
        if (r6.r == false) goto L13;
        dd r8 = (dd) UnifyConfig.INSTANCE.getConfigData(BssCode.VIDEO_PK_CONFIG);
        if (r8 == null) goto L13;
        r6.jg(r8.c());
        return;
    L13:
        if (r6.jf().getOwnIsJoin() == false) goto L17;
        IRevenueToolsModulePresenter r9 = (IRevenueToolsModulePresenter) ((AudioPkContext) r6.getMvpContext()).getPresenter(IRevenueToolsModulePresenter.class);
        if (r9 == null) goto L18;
        r9.yf(15);
    L18:
        AudioPkReportTrack.a.e();
        return;
    L17:
        com.yy.hiyo.pk.base.audio.d.a.a(((AudioPkContext) r6.getMvpContext()).o(), r6.e(), new PkContributionPresenter$setContainer$3$1$2(r6), 0, 4, null);
        goto L18
    }

    private static final void Xf(PkContributionPresenter r6, com.yy.hiyo.pk.base.audio.bean.k r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if (r6.isDestroyed() == false) goto L5;
        return;
    L5:
        Long r0 = null;
        if (r7 == null) goto L8;
        Long r1 = Long.valueOf(r7.d());
    L10:
        if (CommonExtensionsKt.p(r1) <= 0) goto L19;
        if (r7 == null) goto L14;
        r0 = Long.valueOf(r7.e());
    L14:
        if (CommonExtensionsKt.p(r0) <= 0) goto L19;
        r6.k = SystemClock.elapsedRealtime() + (r7.e() * ((long) 1000));
        m r2 = r6.j;
        if (r2 == null) goto L18;
        r2.Q0((int) r7.d(), Intrinsics.c(r6.e(), r7.a()), r6.l);
    L18:
        r6.kg();
    L23:
        r6.ag();
        return;
    L19:
        m r8 = r6.j;
        if (r8 == null) goto L22;
        r8.x0();
    L22:
        r6.mg();
        goto L23
    L8:
        r1 = null;
        goto L10
    }

    private final void Yf() {
        dg();
        m r0 = this.j;
        if (r0 != null) goto L5;
        return;
    L5:
        if (jf().getOwnPkScore() != null) goto L8;
        r0.m();
    L8:
        if (jf().getOtherPkScore() != null) goto L10;
        r0.G();
    L10:
        List<com.yy.hiyo.pk.base.audio.bean.a> r1 = jf().getOwnContributionUsers();
        List<UserInfo> r2 = jf().getOwnLastJoinUsers();
        com.yy.hiyo.pk.base.audio.bean.m r3 = jf().getOwnTeam();
        if (r3 == null) goto L13;
        int r4 = r3.d();
    L14:
        r0.s(Kf(r1, r2, r4));
        List<com.yy.hiyo.pk.base.audio.bean.a> r5 = jf().getOtherContributionUsers();
        List<UserInfo> r6 = jf().getOtherLastJoinUsers();
        com.yy.hiyo.pk.base.audio.bean.m r7 = jf().getOtherTeam();
        if (r7 == null) goto L17;
        int r8 = r7.d();
    L18:
        r0.z(Kf(r5, r6, r8));
        return;
    L17:
        r8 = TeamTheme.TEAM_THEME_FIRE.getValue();
        goto L18
    L13:
        r4 = TeamTheme.TEAM_THEME_ICE.getValue();
        goto L14
    }

    private final void bg(boolean r2) {
        m r0 = this.j;
        if (r0 == null) goto L6;
        r0.setJoinButtonVisible(r2);
        return;
    }

    private final void dg() {
        m r0 = this.j;
        if (r0 == null) goto L17;
        com.yy.hiyo.pk.base.audio.bean.i r1 = jf().getOwnPkScore();
        long r2 = 0;
        if (r1 == null) goto L7;
        long r4 = r1.a();
        long r6 = r1.b();
    L8:
        com.yy.hiyo.pk.base.audio.bean.i r3 = jf().getOtherPkScore();
        if (r3 == null) goto L11;
        r2 = r3.a();
        long r8 = r3.b();
    L12:
        r0.setOwnJoinScore(r4);
        r0.setOwnTotalScore(r6);
        r0.setOtherJoinScore(r2);
        r0.setOtherTotalScore(r8);
        if (r0.A0() == false) goto L15;
        this.o = r6;
        this.p = r8;
        return;
    L15:
        r0.Q1(r6, r8);
        return;
    L11:
        r8 = 0;
        goto L12
    L7:
        r4 = 0;
        r6 = 0;
        goto L8
    }

    private final void eg(boolean r2, boolean r3) {
        m r0 = this.j;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        if (r2 == false) goto L7;
        r0.setVisibility(0);
        ag();
        Yf();
        return;
    L7:
        r0.setVisibility(4);
        return;
    L8:
        if (r3 == false) goto L13;
        Zf();
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void jg(int r4) {
        if (r4 <= 0) goto L5;
        ShowGiftPanelParam r2 = new ShowGiftPanelParam(15);
        r2.setSelectPropPacketTab(true);
        r2.setPropId(r4);
        ((IRevenueToolsModulePresenter) ((AudioPkContext) getMvpContext()).getPresenter(IRevenueToolsModulePresenter.class)).zf(r2);
        return;
    L5:
        ((IRevenueToolsModulePresenter) ((AudioPkContext) getMvpContext()).getPresenter(IRevenueToolsModulePresenter.class)).yf(15);
    }

    private final void kg() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        Runnable r0 = this.n;
        if (r0 != null) goto L8;
        this.n = new f(this);
    L9:
        wg();
        u.X(this.n, 999);
        return;
    L8:
        u.Z(r0);
        goto L9
    }

    private static final void lg(PkContributionPresenter r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.isDestroyed() == false) goto L6;
        return;
    L6:
        if (r5.wg() <= 0) goto L9;
        u.X(r5.n, 999);
        return;
    }

    private final void mg() {
        Runnable r0 = this.n;
        if (r0 == null) goto L5;
        u.Z(r0);
    L5:
        this.n = null;
    }

    public static /* synthetic */ void qf(PkContributionPresenter r0, com.yy.hiyo.pk.base.audio.bean.k r1) {
        Xf(r0, r1);
    }

    public static /* synthetic */ void qg(PkContributionPresenter r6, long r7, int r9, int r10, float r11, int r12, Object r13) {
        if (r13 != null) goto L14;
        if ((r12 & 4) == 0) goto L6;
        int r4 = 0;
    L8:
        if ((r12 & 8) == 0) goto L10;
        float r5 = 0.0f;
    L11:
        r6.pg(r7, r9, r4, r5);
        return;
    L10:
        r5 = r11;
        goto L11
    L6:
        r4 = r10;
        goto L8
    L14:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateOtherPkGiftAnimAreaVisibility");
    }

    private final void resetPkGiftAnimAreaVisibility() {
        int r0 = this.h;
        PkGiftActionType r1 = PkGiftActionType.ACTION_TYPE_NONE;
        if (r0 == r1.getValue()) goto L6;
        sg(this, 0, ActionType.ACTION_TYPE_NONE.getValue(), 0, 0.0f, 12, null);
    L6:
        if (this.i == r1.getValue()) goto L9;
        qg(this, 0, ActionType.ACTION_TYPE_NONE.getValue(), 0, 0.0f, 12, null);
        return;
    }

    public static /* synthetic */ void rf(PkContributionPresenter r0, View r1) {
        Wf(r0, r1);
    }

    public static /* synthetic */ void sf(PkContributionPresenter r0, Integer r1) {
        Cf(r0, r1);
    }

    public static /* synthetic */ void sg(PkContributionPresenter r6, long r7, int r9, int r10, float r11, int r12, Object r13) {
        if (r13 != null) goto L14;
        if ((r12 & 4) == 0) goto L6;
        int r4 = 0;
    L8:
        if ((r12 & 8) == 0) goto L10;
        float r5 = 0.0f;
    L11:
        r6.rg(r7, r9, r4, r5);
        return;
    L10:
        r5 = r11;
        goto L11
    L6:
        r4 = r10;
        goto L8
    L14:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateOwnerPkGiftAnimAreaVisibility");
    }

    public static /* synthetic */ void tf(PkContributionPresenter r0) {
        lg(r0);
    }

    public static /* synthetic */ void uf(PkContributionPresenter r0, Boolean r1) {
        Ef(r0, r1);
    }

    public static /* synthetic */ void ug(PkContributionPresenter r0, boolean r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = false;
    L6:
        r0.tg(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updatePkDouble");
    }

    public static final /* synthetic */ long vf(PkContributionPresenter r2) {
        return r2.p;
    }

    public static final /* synthetic */ long wf(PkContributionPresenter r2) {
        return r2.o;
    }

    private final long wg() {
        long r0 = (this.k - SystemClock.elapsedRealtime()) / ((long) 1000);
        if (r0 >= 0) goto L6;
        r0 = 0;
    L6:
        if (r0 != 0) goto L8;
        com.yy.base.logger.m.l("PkContributionPresenter", "warning timer end!", new Object[0]);
    L8:
        m r2 = this.j;
        if (r2 == null) goto L11;
        r2.a2(r0);
    L11:
        return r0;
    }

    public static final /* synthetic */ void xf(PkContributionPresenter r0, boolean r1) {
        r0.r = r1;
    }

    public static final /* synthetic */ void yf(PkContributionPresenter r0, long r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void zf(PkContributionPresenter r0, long r1) {
        r0.p = r1;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.b
    public void A9() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "addition_gift_effect").p("round_id", jf().getPkId()).p("room_id", e()).p("room_type", "8").p("owner_id", String.valueOf(getChannel().t3().K())));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.lifecycle.n, com.yy.hiyo.mvp.base.h] */
    public void Bf() {
        com.yy.hiyo.pk.base.audio.b r0 = kf();
        if (r0 == null) goto L8;
        t<Integer> r1 = r0.b();
        if (r1 == null) goto L9;
        r1.j(getMvpContext(), new e(this));
        return;
    L9:
        return;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.lifecycle.n, com.yy.hiyo.mvp.base.h] */
    public void Df() {
        Mf().j(getMvpContext(), new g(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public m Hf() {
        FragmentActivity r1 = ((AudioPkContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        return new m(r1, this, new PkContributionPresenter$createContributionView$1(this));
    }

    public final void If() {
        m r0 = this.j;
        if (r0 == null) goto L6;
        r0.n0();
        return;
    }

    @Nullable
    public final m Jf() {
        return this.j;
    }

    public final void Pf() {
        this.t = null;
        m r0 = this.j;
        if (r0 == null) goto L6;
        r0.v0();
        return;
    }

    public final void Qf() {
        this.s = null;
        m r0 = this.j;
        if (r0 == null) goto L6;
        r0.w0();
        return;
    }

    public final void Rf() {
        if (this.r == true) goto L5;
        return;
    L5:
        this.r = false;
        ag();
    }

    protected final void Sf(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r3;
        r0.isShowBackBtn = false;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webViewBackgroundColor = 0;
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        ((h0) ServiceManagerProxy.c().U(h0.class)).loadUrl(r0);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void T5(@NotNull String r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        Vf(this, r4, false, 2, null);
    }

    public void Zf() {
        Mf().q(Boolean.TRUE);
    }

    public void ag() {
        com.yy.hiyo.pk.base.audio.bean.k r0 = jf().getPkSeatAlert();
        if (r0 == null) goto L5;
        Long r1 = Long.valueOf(r0.d());
    L7:
        if (CommonExtensionsKt.p(r1) <= 0) goto L15;
        com.yy.hiyo.pk.base.audio.bean.k r2 = jf().getPkSeatAlert();
        if (r2 == null) goto L11;
        Long r3 = Long.valueOf(r2.e());
    L13:
        if (CommonExtensionsKt.p(r3) <= 0) goto L15;
    L16:
        boolean r4 = true;
    L19:
        if (jf().getOwnIsJoin() == false) goto L21;
    L23:
        boolean r5 = false;
    L24:
        m r6 = this.j;
        if (r6 == null) goto L31;
        com.yy.hiyo.pk.base.audio.bean.m r7 = jf().getOwnTeam();
        if (r7 == null) goto L29;
        int r8 = r7.d();
    L30:
        r6.B(r5, r4, r8);
        goto L31
    L29:
        r8 = TeamTheme.TEAM_THEME_NONE.getValue();
    L31:
        m r9 = this.j;
        if (r9 == null) goto L52;
        YYTextView r10 = r9.getJoinButtonTV();
        if (r10 != null) goto L36;
        return;
    L36:
        if (this.r == false) goto L40;
        int r11 = R.string.tip_pkgift_freeze_send_gift;
    L38:
        r10.setText(x0.k(r11));
        r10.getLayoutParams().width = CommonExtensionsKt.d(87).intValue();
        ViewGroup.LayoutParams r12 = r10.getLayoutParams();
        int r13 = 28;
    L39:
        r12.height = CommonExtensionsKt.d(r13).intValue();
        r10.setLayoutParams(r10.getLayoutParams());
        return;
    L40:
        if (r5 == false) goto L51;
        IChainSpan r14 = ChainSpan.b.c(ChainSpan.h, null, 1, null).append(x0.k(R.string.audio_pk_join)).c();
        com.yy.hiyo.pk.base.audio.bean.m r15 = jf().getOwnTeam();
        if (r15 != null) goto L44;
    L46:
        boolean r16 = false;
    L47:
        if (r16 == false) goto L49;
        int r17 = R.drawable.audio_pk_contribution_ice_flag;
    L50:
        IChainSpan r18 = r14.q(r17, com.yy.weight.span.d.a(CommonExtensionsKt.d(10).intValue(), CommonExtensionsKt.d(10).intValue()), new com.yy.weight.span.c()).d();
        TextAppearanceSpan r19 = com.yy.weight.span.f.d().e(11).c(-1).a(false).b();
        Intrinsics.checkNotNullExpressionValue(r19, "of()\n                   …     .bold(false).build()");
        r10.setText(r18.w("+1", new Object[]{r19}).l());
        r10.getLayoutParams().width = CommonExtensionsKt.d(88).intValue();
        r12 = r10.getLayoutParams();
        r13 = 38;
        goto L39
    L49:
        r17 = R.drawable.audio_pk_contribution_fire_flag;
        goto L50
    L44:
        if (r15.d() != TeamTheme.TEAM_THEME_ICE.getValue()) goto L46;
        r16 = true;
        goto L47
    L51:
        r11 = R.string.btn_profile_card_send_gift;
        goto L38
    L52:
        return;
    L21:
        if (this.r == true) goto L23;
        r5 = true;
        goto L24
    L11:
        r3 = null;
    L15:
        if (this.r == true) goto L16;
        r4 = false;
        goto L19
    L5:
        r1 = null;
        goto L7
    }

    protected final void cg(boolean r1) {
        this.q = r1;
    }

    public final void fg() {
        com.yy.hiyo.pk.base.audio.bean.k r0 = jf().getPkSeatAlert();
        String r1 = null;
        if (r0 == null) goto L5;
        Long r2 = Long.valueOf(r0.d());
    L6:
        long r3 = CommonExtensionsKt.p(r2);
        boolean r4 = true;
        if (r3 <= 0) goto L15;
        com.yy.hiyo.pk.base.audio.bean.k r5 = jf().getPkSeatAlert();
        if (r5 == null) goto L11;
        Long r6 = Long.valueOf(r5.e());
    L13:
        if (CommonExtensionsKt.p(r6) <= 0) goto L15;
        boolean r7 = true;
    L16:
        if (r7 == false) goto L27;
        com.yy.hiyo.pk.base.audio.bean.k r8 = jf().getPkSeatAlert();
        if (r8 == null) goto L20;
        String r9 = r8.a();
    L21:
        com.yy.hiyo.pk.base.audio.bean.m r10 = jf().getOwnTeam();
        if (r10 == null) goto L25;
        r1 = r10.b();
    L25:
        if (Intrinsics.c(r9, r1) == false) goto L27;
        boolean r11 = true;
    L28:
        int r12 = (int) (System.currentTimeMillis() / com.yy.base.utils.m.a);
        if (r7 == false) goto L54;
        com.yy.hiyo.channel.cbase.e r13 = com.yy.hiyo.channel.cbase.e.b;
        if (r13.getBoolean("ALERT_POPUP" + r12, true) == false) goto L55;
        r13.putBoolean("ALERT_POPUP" + r12, false);
        if (r11 == false) goto L35;
    L46:
        int r14 = -5609962;
    L47:
        if (r11 == false) goto L49;
        int r15 = R.string.short_tips_audio_pk_alert_popup_tips_dangers;
    L50:
        String r16 = x0.k(r15);
        m r17 = this.j;
        if (r17 == null) goto L56;
        Intrinsics.checkNotNullExpressionValue(r16, "tips");
        r17.M0(r16, r14);
        return;
    L56:
        return;
    L49:
        r15 = R.string.short_tips_audio_pk_alert_popup_tips;
        goto L50
    L35:
        if (this.q == true) goto L46;
        com.yy.hiyo.pk.base.audio.bean.m r18 = jf().getOwnTeam();
        if (r18 != null) goto L40;
    L42:
        r4 = false;
    L43:
        if (r4 == false) goto L45;
        r14 = -14398308;
        goto L47
    L45:
        r14 = -8182763;
        goto L47
    L40:
        if (r18.d() != TeamTheme.TEAM_THEME_ICE.getValue()) goto L42;
    L55:
        return;
    L54:
        return;
    L20:
        r9 = null;
    L27:
        r11 = false;
        goto L28
    L11:
        r6 = null;
    L15:
        r7 = false;
        goto L16
    L5:
        r2 = null;
        goto L6
    }

    public final void gg(long r2, float r4, int r5) {
        m r0 = this.j;
        if (r0 != null) goto L6;
        this.t = new com.yy.hiyo.pk.base.audio.bean.e(r2, r4, r5);
        return;
    L6:
        if (r0 == null) goto L9;
        r0.I0(r2, r4, r5);
        return;
    }

    public final void hg(long r2, float r4, int r5) {
        m r0 = this.j;
        if (r0 != null) goto L6;
        this.s = new com.yy.hiyo.pk.base.audio.bean.e(r2, r4, r5);
        return;
    L6:
        if (r0 == null) goto L9;
        r0.K0(r2, r4, r5);
        return;
    }

    public final void ig() {
        if (this.r == false) goto L5;
        return;
    L5:
        dd r0 = (dd) UnifyConfig.INSTANCE.getConfigData(BssCode.VIDEO_PK_CONFIG);
        if (r0 != null) goto L8;
        return;
    L8:
        if (r0.c() <= 0) goto L10;
        Gf(r0.c(), new b(this));
        return;
    L10:
        com.yy.base.logger.m.l("PkContributionPresenter", "not config AudioPkReductionGiftId", new Object[0]);
    }

    public final boolean ng() {
        if (isDestroyed() == false) goto L6;
        return true;
    L6:
        Yf();
        m r0 = this.j;
        if (r0 != null) goto L9;
        return false;
    L9:
        if (r0.getJoinButtonTV() != null) goto L11;
        return false;
    L11:
        if (jf().getOwnIsJoin() == false) goto L17;
        ag();
        return false;
    L17:
        return false;
    }

    public final void og(@Nullable com.yy.hiyo.pk.base.audio.bean.c r2) {
        Lf().P1(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        m r0 = this.j;
        if (r0 == null) goto L5;
        r0.m0();
    L5:
        mg();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkEnd(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        resetPkGiftAnimAreaVisibility();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkShowResult(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "pkId");
        com.yy.base.logger.m.l("PkContributionPresenter", "Timer dismiss: onPkShowResult:" + this.k, new Object[0]);
        bg(false);
        resetPkGiftAnimAreaVisibility();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkStart(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "pkId");
        bg(true);
        Ff();
        m r0 = this.j;
        if (r0 == null) goto L6;
        m.n1(r0, 1, false, 2, null);
        return;
    }

    public final void pg(long r8, int r10, int r11, float r12) {
        if (this.i != r10) goto L5;
        return;
    L5:
        int r1 = 5;
        if (r10 != PkGiftActionType.ACTION_TYPE_BONUS.getValue()) goto L19;
        if (r8 > 0) goto L10;
        Of();
    L15:
        m r0 = this.j;
        if (r0 != null) goto L24;
    L32:
        m r2 = this.j;
        if (r2 == null) goto L35;
        r2.J0(r8, r10, r11, r12);
    L35:
        this.i = r10;
        return;
    L24:
        r0.U0(this.l);
        goto L32
    L10:
        if (this.l == 3) goto L13;
        r1 = 4;
    L13:
        this.l = r1;
        tg(true);
        goto L15
    L19:
        if (r10 != PkGiftActionType.ACTION_TYPE_FREEZE.getValue()) goto L30;
        int r3 = this.l;
        if (r3 != 4) goto L25;
        this.l = 2;
        ug(this, false, 1, null);
        r0 = this.j;
        if (r0 == null) goto L32;
    L25:
        if (r3 != 5) goto L32;
        this.l = 3;
        ug(this, false, 1, null);
        r0 = this.j;
        if (r0 == null) goto L32;
    L30:
        if (r10 != PkGiftActionType.ACTION_TYPE_NONE.getValue()) goto L32;
        Of();
        goto L32
    }

    public final void rg(long r8, int r10, int r11, float r12) {
        if (this.h != r10) goto L5;
        return;
    L5:
        int r1 = 5;
        if (r10 != PkGiftActionType.ACTION_TYPE_BONUS.getValue()) goto L19;
        if (r8 > 0) goto L10;
        Nf();
    L15:
        m r0 = this.j;
        if (r0 != null) goto L24;
    L32:
        m r2 = this.j;
        if (r2 == null) goto L35;
        r2.L0(r8, r10, r11, r12);
    L35:
        this.h = r10;
        return;
    L24:
        r0.U0(this.l);
        goto L32
    L10:
        if (this.l == 4) goto L13;
        r1 = 3;
    L13:
        this.l = r1;
        tg(true);
        goto L15
    L19:
        if (r10 != PkGiftActionType.ACTION_TYPE_FREEZE.getValue()) goto L30;
        int r3 = this.l;
        if (r3 != 3) goto L25;
        this.l = 1;
        ug(this, false, 1, null);
        r0 = this.j;
        if (r0 == null) goto L32;
    L25:
        if (r3 != 5) goto L32;
        this.l = 4;
        ug(this, false, 1, null);
        r0 = this.j;
        if (r0 == null) goto L32;
    L30:
        if (r10 != PkGiftActionType.ACTION_TYPE_NONE.getValue()) goto L32;
        Nf();
        goto L32
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [androidx.lifecycle.n, com.yy.hiyo.mvp.base.h] */
    /* JADX WARN: Type inference failed for: r0v14, types: [androidx.lifecycle.n, com.yy.hiyo.mvp.base.h] */
    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r6) {
        Intrinsics.checkNotNullParameter(r6, "container");
        if ((r6 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        ((YYPlaceHolderView) r6).c(Lf());
        com.yy.hiyo.pk.base.audio.bean.e r7 = this.s;
        if (r7 == null) goto L8;
        m r0 = this.j;
        Intrinsics.e(r0);
        r0.K0(r7.a(), r7.c(), r7.b());
    L8:
        com.yy.hiyo.pk.base.audio.bean.e r8 = this.t;
        if (r8 == null) goto L11;
        m r1 = this.j;
        Intrinsics.e(r1);
        r1.I0(r8.a(), r8.c(), r8.b());
    L11:
        final m r9 = this.j;
        Intrinsics.e(r9);
        com.yy.hiyo.pk.base.audio.bean.m r2 = ((AudioPkContext) getMvpContext()).n().getOwnTeam();
        if (r2 == null) goto L14;
        int r3 = r2.d();
    L15:
        com.yy.hiyo.pk.base.audio.bean.m r4 = ((AudioPkContext) getMvpContext()).n().getOtherTeam();
        if (r4 == null) goto L18;
        int r5 = r4.d();
    L19:
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.b r10 = com.yy.hiyo.channel.plugins.audiopk.widget.theme.b.a;
        r9.G0(r10.D(r10.c(), r3), r10.z(r10.e(), r5));
        r9.F0(r10.D(r10.d(), r3), r10.z(r10.f(), r5));
        r9.e(r10.D(r10.n(), r3), r10.z(r10.l(), r5));
        r9.f(r10.D(r10.o(), r3), r10.z(r10.m(), r5));
        r9.H0(r10.D(r10.p(), r3), r10.z(r10.q(), r5));
        YYTextView r11 = r9.getJoinButtonTV();
        if (r11 == null) goto L22;
        r11.setOnClickListener(new c(this));
    L22:
        r9.setReductionAnimCallback(new PkContributionPresenter$setContainer$3$2(this, r9));
        dg();
        ag();
        Df();
        Bf();
        com.yy.hiyo.pk.base.audio.b r12 = kf();
        if (r12 == null) goto L27;
        t<com.yy.hiyo.pk.base.audio.bean.k> r13 = r12.c();
        if (r13 == null) goto L27;
        r13.j(getMvpContext(), new d(this));
    L27:
        com.yy.hiyo.pk.base.audio.b r14 = kf();
        if (r14 == null) goto L33;
        LiveData<com.yy.appbase.eventobserver.a<Long>> r15 = r14.f();
        if (r15 == null) goto L34;
        r15.j(getMvpContext(), new com.yy.appbase.eventobserver.b(new PkContributionPresenter$setContainer$5(this)));
        return;
    L34:
        return;
    L33:
        return;
    L18:
        r5 = TeamTheme.TEAM_THEME_NONE.getValue();
        goto L19
    L14:
        r3 = TeamTheme.TEAM_THEME_NONE.getValue();
        goto L15
    }

    public void tg(boolean r2) {
        this.q = r2;
        ((PkWarningViewModel) getPresenter(PkWarningViewModel.class)).sf(r2);
    }

    protected final void vg(boolean r2) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (r2 == false) goto L8;
        Uf(jf().getPkState(), false);
        return;
    }
}
