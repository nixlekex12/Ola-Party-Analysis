package com.yy.hiyo.plugintools.budredhead;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.abtest.i;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.bean.e;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.topact.PlayToolsTopPresenter;
import com.yy.hiyo.plugintools.AbsPlayToolsPresenter;
import com.yy.hiyo.plugintools.PlayToolsManager;
import com.yy.hiyo.plugintools.base.budredhead.BudRedheadModuleData;
import com.yy.hiyo.plugintools.base.budredhead.STATUS;
import com.yy.hiyo.plugintools.budredhead.ui.BudRedheadResultDialog;
import com.yy.hiyo.plugintools.budredhead.ui.CountDownAnimView;
import com.yy.hiyo.plugintools.budredhead.ui.PunishmentTagView;
import com.yy.hiyo.plugintools.budredhead.ui.o;
import com.yy.hiyo.plugintools.budredhead.ui.s;
import com.yy.hiyo.plugintools.budredhead.ui.u;
import com.yy.hiyo.plugintools.common.data.SeatIndexHolderData;
import com.yy.hiyo.proto.RoomPluginType;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.weight.YYPlaceHolderView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.truthordare.ReportEndRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BudRedheadPresenter extends AbsPlayToolsPresenter implements View.OnClickListener, com.yy.hiyo.plugintools.common.callback.b, com.yy.hiyo.plugintools.budredhead.callback.c {

    @NotNull
    public static final a r = null;
    private boolean h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    @NotNull
    private final j k;

    @NotNull
    private final j l;

    @NotNull
    private final j m;
    private int n;

    @NotNull
    private final Map<Integer, u> o;

    @NotNull
    private final j p;

    @NotNull
    private final j q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.push.pushhiido.a<ReportEndRsp> {
        final /* synthetic */ com.yy.appbase.callback.b<String> a;
        final /* synthetic */ BudRedheadPresenter b;

        b(com.yy.appbase.callback.b<String> r1, BudRedheadPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable ReportEndRsp r5) {
            com.yy.appbase.callback.b<String> r0 = this.a;
            boolean r1 = false;
            if (r0 == null) goto L5;
            r0.O1("", new Object[0]);
        L5:
            com.yy.hiyo.channel.cbase.channelhiido.a r2 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
            if (r5 == null) goto L8;
            r1 = true;
        L8:
            r2.X0(r1, BudRedheadPresenter.pf(this.b).Nh().isCpType());
        }

        @Override // com.yy.appbase.push.pushhiido.a
        public /* bridge */ /* synthetic */ void onSuccess(ReportEndRsp r1) {
            a(r1);
        }
    }

    public static final class c implements com.yy.hiyo.plugintools.base.budredhead.a {
        final /* synthetic */ BudRedheadPresenter a;

        c(BudRedheadPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.plugintools.base.budredhead.a
        public void a() {
            if (this.a.hf() == true) goto L6;
            m.l("BudRedheadPresenter", "showBudRecommendDialog return, isViewAttached =" + this.a.hf(), new Object[0]);
            return;
        L6:
            BudRedheadPresenter.mf(this.a).x(BudRedheadPresenter.nf(this.a));
            com.yy.hiyo.channel.cbase.channelhiido.a.a.f3(String.valueOf(RoomPluginType.RPT_TRUTHORDARE.getValue()));
        }
    }

    public static final class d implements com.yy.hiyo.plugintools.budredhead.callback.b {
        final /* synthetic */ BudRedheadPresenter a;

        d(BudRedheadPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.plugintools.budredhead.callback.b
        public void a() {
            BudRedheadPresenter.mf(this.a).a();
            BudRedheadPresenter.pf(this.a).Nh().setCpType(true);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.E0();
        }

        @Override // com.yy.hiyo.plugintools.budredhead.callback.b
        public void onClose() {
            BudRedheadPresenter.mf(this.a).a();
        }
    }

    static {
        r = new a(null);
    }

    public BudRedheadPresenter() {
        this.i = k.b(new BudRedheadPresenter$binder$2(this));
        this.j = k.b(new BudRedheadPresenter$progressView$2(this));
        this.k = k.b(new BudRedheadPresenter$resultDialog$2(this));
        this.l = k.b(new BudRedheadPresenter$dialogManager$2(this));
        this.m = k.b(new BudRedheadPresenter$countDownAnimView$2(this));
        this.n = -1;
        this.o = new LinkedHashMap();
        this.p = k.b(new BudRedheadPresenter$service$2(this));
        this.q = k.b(new BudRedheadPresenter$recommendDialog$2(this));
    }

    private final int Af() {
        UserInfo r0 = Df().Nh().getPunishmentData().getUser();
        if (r0 == null) goto L5;
        Long r1 = r0.uid;
    L7:
        if (r1 != null) goto L9;
    L14:
        m.l("BudRedheadPresenter", "startSeatAnim error return punishmentUid: " + r1, new Object[0]);
        return -1;
    L9:
        if (r1.longValue() <= 0) goto L14;
        int r2 = getChannel().T2().Eb(r1.longValue());
        if (Df().Nh().getSeatData().getSelectSeatList().contains(Integer.valueOf(r2)) == true) goto L17;
        return -1;
    L17:
        return r2;
    L5:
        r1 = null;
        goto L7
    }

    private final s Bf() {
        return (s) this.q.getValue();
    }

    private final BudRedheadResultDialog Cf() {
        return (BudRedheadResultDialog) this.k.getValue();
    }

    private final com.yy.hiyo.plugintools.budredhead.service.a Df() {
        return (com.yy.hiyo.plugintools.budredhead.service.a) this.p.getValue();
    }

    private final boolean Ef() {
        ABConfig<i> r0 = com.yy.appbase.abtest.newab.d.s0;
        if (r0.matchB() == false) goto L5;
    L8:
        return true;
    L5:
        if (r0.matchC() == true) goto L8;
        return false;
    }

    private final void Ff() {
        if (this.h == false) goto L5;
    L9:
        this.h = true;
        return;
    L5:
        if (com.yy.appbase.account.a.a().getBoolean("key_upgrade_guide", false) == true) goto L9;
        this.h = true;
        com.yy.appbase.account.a.a().putBoolean("key_upgrade_guide", true);
        h r0 = yf();
        d r2 = new d(this);
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.plugintools.a.g;
        Intrinsics.checkNotNullExpressionValue(r3, "icon_bud_redhead_upgrade");
        r0.x(new o(r2, r3));
        com.yy.hiyo.channel.cbase.channelhiido.a.a.F0();
    }

    private final void Gf() {
        if (hf() == true) goto L6;
        m.l("BudRedheadPresenter", "showResultDialog return, isViewAttached =" + hf(), new Object[0]);
        return;
    L6:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.V0(Df().Nh().isCpType());
        yf().x(Cf());
    }

    private final void Hf() {
        this.n = -1;
        int r0 = Af();
        Iterator<Integer> r1 = Df().Nh().getSeatData().getSelectSeatList().iterator();
        int r3 = 0;
    L4:
        if (r1.hasNext() == false) goto L10;
        Integer r4 = r1.next();
        Intrinsics.checkNotNullExpressionValue(r4, "seatIndex");
        int r5 = r4.intValue();
        int r6 = r3 * 300;
        if (r0 == r4.intValue()) goto L8;
        boolean r7 = true;
    L9:
        If(r5, r6, r7);
        r3 = r3 + 1;
        goto L4
    L8:
        r7 = false;
        goto L9
    }

    private final void If(int r9, int r10, boolean r11) {
        YYPlaceHolderView r0 = ((SeatPresenter) getPresenter(SeatPresenter.class)).Jf(r9 - 1);
        if (r0 == null) goto L10;
        FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        u r7 = new u(r2, r9, r10, this, r11);
        if (Df().Nh().isCpType() == false) goto L7;
        int r12 = R.drawable.icon_bud_redhead_new;
    L8:
        r7.setTagBackgroundResource(r12);
        r0.c(r7);
        this.o.put(Integer.valueOf(r9), r7);
        r7.s3();
        return;
    L7:
        r12 = R.drawable.icon_bud_redhead;
        goto L8
    }

    private final void Jf() {
        int r1 = Df().Nh().getStatus();
        boolean r3 = true;
        if (r1 != STATUS.START.getValue()) goto L6;
    L9:
        if (r3 == false) goto L15;
        if (zf().getParent() != null) goto L13;
        ((PlayToolsTopPresenter) getPresenter(PlayToolsTopPresenter.class)).jf(zf());
        com.yy.hiyo.channel.cbase.channelhiido.a.a.Z0(getChannel().t3().S1(), Df().Nh().isCpType());
    L13:
        com.yy.hiyo.plugintools.budredhead.callback.d r0 = zf();
        String r2 = x0.k(R.string.tips_paying);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.tips_paying)");
        r0.setData(r2);
        return;
    L15:
        if (r1 != STATUS.RESULT.getValue()) goto L25;
        if (zf().getParent() != null) goto L20;
        ((PlayToolsTopPresenter) getPresenter(PlayToolsTopPresenter.class)).jf(zf());
        com.yy.hiyo.channel.cbase.channelhiido.a.a.Z0(getChannel().t3().S1(), Df().Nh().isCpType());
    L20:
        if (Df().Nh().isManager() == false) goto L22;
        int r4 = R.string.tips_play_again;
    L23:
        com.yy.hiyo.plugintools.budredhead.callback.d r5 = zf();
        String r6 = x0.k(r4);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(string)");
        r5.setData(r6);
    L29:
        vf();
        return;
    L22:
        r4 = R.string.tips_look;
        goto L23
    L25:
        if (r1 == STATUS.END.getValue()) goto L27;
        return;
    L27:
        if (zf().getParent() == null) goto L29;
        ((PlayToolsTopPresenter) getPresenter(PlayToolsTopPresenter.class)).lf(zf());
        goto L29
    L6:
        if (r1 == STATUS.PLAYING.getValue()) goto L9;
        r3 = false;
        goto L9
    }

    private final void Kf() {
        if (Df().Nh().getStatus() != STATUS.RESULT.getValue()) goto L15;
        Iterator<com.yy.hiyo.channel.cbase.plugintools.a> r0 = ((PlayToolsManager) getPresenter(PlayToolsManager.class)).sf().getList().iterator();
    L6:
        if (r0.hasNext() == false) goto L21;
        com.yy.hiyo.channel.cbase.plugintools.a r1 = r0.next();
        YYPlaceHolderView r2 = r1.X();
        if (r2 == null) goto L10;
        View r3 = r2.getContentView();
    L12:
        if ((r3 instanceof PunishmentTagView) == true) goto L6;
        FragmentActivity r4 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "mvpContext.context");
        PunishmentTagView r5 = new PunishmentTagView(r4);
        r5.setPunishmentData(Df().Nh());
        r1.b0(r5);
        goto L6
    L10:
        r3 = null;
        goto L12
    L21:
        return;
    }

    public static final /* synthetic */ h mf(BudRedheadPresenter r0) {
        return r0.yf();
    }

    public static final /* synthetic */ s nf(BudRedheadPresenter r0) {
        return r0.Bf();
    }

    public static final /* synthetic */ com.yy.hiyo.plugintools.budredhead.service.a pf(BudRedheadPresenter r0) {
        return r0.Df();
    }

    public static final /* synthetic */ boolean qf(BudRedheadPresenter r0) {
        return r0.Ef();
    }

    public static final /* synthetic */ void rf(BudRedheadPresenter r0) {
        r0.Ff();
    }

    public static final /* synthetic */ void sf(BudRedheadPresenter r0) {
        r0.Hf();
    }

    public static final /* synthetic */ void tf(BudRedheadPresenter r0) {
        r0.Kf();
    }

    private final void uf() {
        if (this.o.isEmpty() == true) goto L5;
        return;
    L5:
        if (Df().Nh().getStatus() != STATUS.PLAYING.getValue()) goto L7;
    L8:
        Df().Nh().setStatus(STATUS.RESULT.getValue());
        Gf();
        return;
    L7:
        if (Df().Nh().getStatus() == STATUS.START.getValue()) goto L8;
    }

    private final void vf() {
        Iterator<Map.Entry<Integer, u>> r0 = this.o.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L16;
        u r1 = r0.next().getValue();
        if (r1.getParent() == null) goto L4;
        if ((r1.getParent() instanceof ViewGroup) == false) goto L4;
        ViewParent r2 = r1.getParent();     // Catch: Exception -> L11
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L11
        ((ViewGroup) r2).removeView(r1);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L4;
        throw e;
    }

    private final com.yy.base.event.kvo.helper.a wf() {
        return (com.yy.base.event.kvo.helper.a) this.i.getValue();
    }

    private final CountDownAnimView xf() {
        return (CountDownAnimView) this.m.getValue();
    }

    private final h yf() {
        return (h) this.l.getValue();
    }

    private final com.yy.hiyo.plugintools.budredhead.callback.d zf() {
        return (com.yy.hiyo.plugintools.budredhead.callback.d) this.j.getValue();
    }

    @Override // com.yy.hiyo.plugintools.common.callback.b
    public void Ca(int r1, boolean r2) {
        if (r2 == false) goto L4;
        this.o.remove(Integer.valueOf(r1));
    L6:
        if (this.o.size() != 1) goto L12;
        int r3 = this.n;
        if (r3 < 0) goto L12;
        u r4 = this.o.get(Integer.valueOf(r3));
        if (r4 == null) goto L12;
        r4.t3();
    L12:
        uf();
        return;
    L4:
        this.n = r1;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        wf().a();
        wf().d(((PlayToolsManager) getPresenter(PlayToolsManager.class)).sf());
        wf().d(Df().Nh());
        wf().d(Df().Nh().getPunishmentData());
        wf().d(Df().Nh().getSeatData());
        Df().fi(new c(this));
        return;
    }

    @Override // com.yy.hiyo.plugintools.budredhead.callback.c
    public void d(long r3) {
        if (isDestroyed() == true) goto L6;
        ((ProfileCardPresenter) getPresenter(ProfileCardPresenter.class)).Af(r3, OpenProfileFrom.FROM_OTHER);
        return;
    }

    @Override // com.yy.hiyo.plugintools.budredhead.callback.c
    public void dismiss() {
        yf().a();
    }

    @Override // com.yy.hiyo.plugintools.AbsPlayToolsPresenter
    public void jf(@Nullable com.yy.appbase.callback.b<String> r3) {
        Df().bi(new b(r3, this));
        ((BudRedheadOpenPresenter) getPresenter(BudRedheadOpenPresenter.class)).j();
    }

    @Override // com.yy.hiyo.plugintools.AbsPlayToolsPresenter
    public void lf(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        ((BudRedheadOpenPresenter) getPresenter(BudRedheadOpenPresenter.class)).qf("0");
        Ff();
    }

    @Override // com.yy.hiyo.plugintools.common.callback.b
    public void n2(int r2) {
        this.o.remove(Integer.valueOf(r2));
        uf();
    }

    @KvoMethodAnnotation(name = "key_bud_redhead_cp_type", sourceClass = BudRedheadModuleData.class)
    public final void onBudPlayTypeChange(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        Boolean r6 = (Boolean) r5.o();
        if (r6 == null) goto L13;
        boolean r7 = r6.booleanValue();
        int r0 = R.drawable.bg_bud_redhead_progress_new;
        if (r7 == false) goto L8;
        com.yy.hiyo.plugintools.budredhead.callback.d.s3(zf(), R.drawable.icon_bud_redhead_new, null, 2, null);
        zf().setBgRes(R.drawable.bg_bud_redhead_progress_new);
        return;
    L8:
        if (Ef() == false) goto L10;
        com.yy.hiyo.plugintools.budredhead.callback.d r8 = zf();
    L11:
        r8.setBgRes(r0);
        com.yy.hiyo.plugintools.budredhead.callback.d.s3(zf(), R.drawable.icon_bud_redhead, null, 2, null);
        return;
    L10:
        r8 = zf();
        r0 = R.drawable.bg_bud_redhead_progress;
        goto L11
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r3) {
        if (Df().Nh().getStatus() != STATUS.RESULT.getValue()) goto L6;
        ((BudRedheadOperatePresenter) getPresenter(BudRedheadOperatePresenter.class)).pf();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.Y0(getChannel().t3().S1(), Df().Nh().isCpType());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        xf().y3();
        Df().fi(null);
        wf().a();
    }

    @KvoMethodAnnotation(name = "key_play_tools_list", sourceClass = SeatIndexHolderData.class)
    public final void onSeatIndexChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.weight.extensions.k.w(this, new AnonymousClass1(this));
    }

    @KvoMethodAnnotation(name = "key_bud_redhead_status", sourceClass = BudRedheadModuleData.class)
    public final void onStatusChange(@NotNull com.yy.base.event.kvo.b r7) {
        Intrinsics.checkNotNullParameter(r7, "eventIntent");
        Integer r8 = (Integer) r7.o();
        if (r8 == null) goto L25;
        int r0 = STATUS.START.getValue();
        if (r8.intValue() == r0) goto L7;
        int r1 = STATUS.PLAYING.getValue();
        if (r8.intValue() == r1) goto L14;
        int r2 = STATUS.END.getValue();
        if (r8.intValue() != r2) goto L20;
        xf().t3();
    L23:
        Kf();
        Jf();
        return;
    L20:
        int r3 = STATUS.RESULT.getValue();
        if (r8.intValue() != r3) goto L23;
        xf().v3();
        goto L23
    L14:
        if (xf().u3() == false) goto L16;
        xf().s3(new BudRedheadPresenter$onStatusChange$1$1(this));
        goto L23
    L16:
        Hf();
        goto L23
    L7:
        if (Df().Nh().isCpType() == false) goto L9;
        int r4 = R.drawable.icon_bud_redhead_new;
    L10:
        CountDownAnimView r5 = xf();
        String r6 = x0.k(R.string.tips_budredhead_already_start);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.tips_budredhead_already_start)");
        RelativeLayout r9 = ef().getExtLayer();
        Intrinsics.checkNotNullExpressionValue(r9, "window.extLayer");
        r5.w3(r6, r4, r9, 5);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.W0(Df().Nh().isCpType());
        goto L23
    L9:
        r4 = R.drawable.icon_bud_big_logo;
        goto L10
    }
}
