package com.yy.hiyo.channel.plugins.general.online;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.widget.imagelistview.ImageListView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.GroupPlayData;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.proto.p0;
import com.yy.weight.YYPlaceHolderView;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.GetPartyOnlinesWithStatusReq;
import net.ihago.channel.srv.mgr.GetPartyOnlinesWithStatusRes;
import net.ihago.channel.srv.mgr.MemberWithStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class OnlineEntPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    private final kotlin.j h;

    @Nullable
    private com.yy.hiyo.channel.plugins.general.databinding.d i;

    @Nullable
    private ViewGroup j;
    private boolean k;

    @NotNull
    private final Runnable l;

    @NotNull
    private final com.yy.base.taskexecutor.d m;

    @SourceDebugExtension
    public static final class a implements t {
        final /* synthetic */ OnlineEntPresenter a;

        a(OnlineEntPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r8) {
            Intrinsics.checkNotNullParameter(r8, "userInfos");
            com.yy.hiyo.channel.plugins.general.databinding.d r0 = OnlineEntPresenter.rf(this.a);
            if (r0 == null) goto L13;
            ImageListView r1 = r0.b;
            if (r1 == null) goto L14;
            ArrayList r2 = new ArrayList(r.w(r8, 10));
            Iterator<T> r9 = r8.iterator();
        L8:
            if (r9.hasNext() == false) goto L10;
            r2.add(((UserInfoKS) r9.next()).avatar);
            goto L8
        L10:
            ImageListView.i(r1, r.X0(r2), null, 0, 6, null);
            return;
        L14:
            return;
        }
    }

    public OnlineEntPresenter() {
        this.h = kotlin.k.b(new OnlineEntPresenter$binder$2(this));
        this.l = new e(this);
        this.m = new com.yy.base.taskexecutor.d(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, true);
    }

    private static final void Af(OnlineEntPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Bf();
    }

    private final void Bf() {
        GetPartyOnlinesWithStatusReq r0 = new GetPartyOnlinesWithStatusReq.Builder().cid(e()).page(new Page.Builder().limit(1L).build()).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.channel.srv.mgr.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.mgr.a) ((com.yy.hiyo.proto.l) r2)).j(r0).a().a(new OnlineEntPresenter$refresh$1(this)).a(OnlineEntPresenter$refresh$2.INSTANCE);
    }

    private final void Cf(List<MemberWithStatus> r5) {
        ArrayList r0 = new ArrayList();
        Iterator<MemberWithStatus> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        MemberWithStatus r1 = r6.next();
        if (r0.size() >= 3) goto L8;
        Long r2 = r1.member.uid;
        Intrinsics.checkNotNullExpressionValue(r2, "item.member.uid");
        r0.add(r2);
    L8:
        ((g0) ServiceManagerProxy.getService(g0.class)).O6(r0, new a(this));
    }

    private static final void Df(OnlineEntPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Bf();
    }

    private static final void Gf(OnlineEntPresenter r1, GetPartyOnlinesWithStatusRes r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$res");
        if (((com.yy.hiyo.channel.cbase.context.c) r1.getMvpContext()).Eb(OnlineBarPresenter.class) == false) goto L5;
        ((OnlineBarPresenter) r1.getPresenter(OnlineBarPresenter.class)).mf();
        r1.wf();
    L5:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.P3((int) r2.page.total.longValue());
    }

    private static final void Hf(OnlineEntPresenter r0, GetPartyOnlinesWithStatusRes r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$res");
        ((TopPresenter) r0.getPresenter(TopPresenter.class)).rg();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.P3((int) r1.page.total.longValue());
    }

    public static /* synthetic */ void jf(OnlineEntPresenter r0, GetPartyOnlinesWithStatusRes r1, View r2) {
        Hf(r0, r1, r2);
    }

    public static /* synthetic */ void kf(OnlineEntPresenter r0) {
        sf(r0);
    }

    public static /* synthetic */ void lf(OnlineEntPresenter r0) {
        Df(r0);
    }

    public static /* synthetic */ void mf(OnlineEntPresenter r0, View r1) {
        zf(r0, r1);
    }

    public static /* synthetic */ void nf(OnlineEntPresenter r0) {
        Af(r0);
    }

    public static /* synthetic */ void pf(OnlineEntPresenter r0, GetPartyOnlinesWithStatusRes r1, View r2) {
        Gf(r0, r1, r2);
    }

    public static final /* synthetic */ void qf(OnlineEntPresenter r0, GetPartyOnlinesWithStatusRes r1) {
        r0.tf(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.general.databinding.d rf(OnlineEntPresenter r0) {
        return r0.i;
    }

    private static final void sf(OnlineEntPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.xf();
    }

    private final void tf(GetPartyOnlinesWithStatusRes r5) {
        Long r6 = r5.page.total;
        Intrinsics.checkNotNullExpressionValue(r6, "res.page.total");
        if (r6.longValue() > 0) goto L6;
        return;
    L6:
        if (com.yy.hiyo.channel.plugins.general.b.a().e().getBoolean("key_auto_show_online_bar", false) == false) goto L9;
        return;
    L9:
        if (getChannel().t().baseInfo.isFamily() == true) goto L11;
    L13:
        ((OnlineBarPresenter) getPresenter(OnlineBarPresenter.class)).mf();
        wf();
        com.yy.hiyo.channel.plugins.general.b.a().e().putBoolean("key_auto_show_online_bar", true);
        u.V(5000, this.l);
        return;
    L11:
        if (com.yy.hiyo.channel.plugins.general.b.a().e().getBoolean("family_task_entry_feature_guide", true) == false) goto L13;
    }

    private final void uf() {
        vf().d(getChannel().v3().a());
    }

    private final com.yy.base.event.kvo.helper.a vf() {
        return (com.yy.base.event.kvo.helper.a) this.h.getValue();
    }

    private final void xf() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(OnlineBarPresenter.class) == false) goto L9;
        ((OnlineBarPresenter) getPresenter(OnlineBarPresenter.class)).lf();
        Ef();
        return;
    }

    private final void yf() {
        com.yy.hiyo.channel.plugins.general.databinding.d r0 = this.i;
        if (r0 == null) goto L8;
        YYConstraintLayout r1 = r0.b();
        if (r1 == null) goto L9;
        r1.setOnClickListener(new f(this));
        return;
    L9:
        return;
    }

    private static final void zf(OnlineEntPresenter r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (((com.yy.hiyo.channel.cbase.context.c) r1.getMvpContext()).Eb(OnlineBarPresenter.class) == false) goto L6;
        ((OnlineBarPresenter) r1.getPresenter(OnlineBarPresenter.class)).mf();
        r1.wf();
        return;
    }

    public final void Ef() {
        ViewGroup r0 = this.j;
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.Y(r0);
    L5:
        u.Z(this.l);
    }

    public final void Ff(@NotNull final GetPartyOnlinesWithStatusRes r10) {
        Intrinsics.checkNotNullParameter(r10, "res");
        List<MemberWithStatus> r0 = r10.members;
        Intrinsics.checkNotNullExpressionValue(r0, "res.members");
        Cf(r0);
        Long r1 = r10.page.total;
        Intrinsics.checkNotNullExpressionValue(r1, "res.page.total");
        if (r1.longValue() <= 0) goto L5;
        StringBuilder r2 = new StringBuilder();
        r2.append(r10.page.total.longValue());
        r2.append(' ');
        String r3 = r2.toString();
    L6:
        com.yy.hiyo.channel.plugins.general.databinding.d r4 = this.i;
        if (r4 == null) goto L9;
        YYTextView r5 = r4.d;
    L11:
        if (r5 == null) goto L14;
        r5.setText(x0.l(R.string.tips_general_online_count, new Object[]{r3}));
    L14:
        Long r6 = r10.page.total;
        Intrinsics.checkNotNullExpressionValue(r6, "res.page.total");
        long r7 = r6.longValue();
        com.yy.hiyo.channel.plugins.general.databinding.d r8 = this.i;
        if (r7 <= 0) goto L20;
        if (r8 == null) goto L26;
        YYConstraintLayout r9 = r8.b();
        if (r9 == null) goto L26;
        View.OnClickListener r11 = new c(this, r10);
    L24:
        r9.setOnClickListener(r11);
    L26:
        if (this.k == true) goto L29;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.Q3((int) r10.page.total.longValue());
        this.k = true;
        return;
    L29:
        return;
    L20:
        if (r8 == null) goto L26;
        r9 = r8.b();
        if (r9 == null) goto L26;
        r11 = new d(this, r10);
        goto L24
    L9:
        r5 = null;
        goto L11
    L5:
        r3 = "";
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void Hc(@Nullable String r1, long r2) {
        super.Hc(r1, r2);
        this.m.execute(new g(this));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        u.Z(this.l);
        this.m.a();
        vf().a();
    }

    @KvoMethodAnnotation(name = "kvo_channel_group_panel_real_status", sourceClass = GroupPlayData.class)
    public final void onPlayPanelStateChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        Boolean r4 = (Boolean) r3.o();
        if (r4 != null) goto L9;
        r4 = Boolean.FALSE;
    L9:
        if (r4.booleanValue() == true) goto L12;
        return;
    L12:
        if (com.yy.hiyo.channel.plugins.general.b.a().e().getBoolean("key_auto_show_online_bar", false) == true) goto L14;
        return;
    L14:
        xf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        YYPlaceHolderView r5 = (YYPlaceHolderView) r4;
        LayoutInflater r0 = LayoutInflater.from(r5.getContext());
        ViewParent r1 = r5.getParent();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");
        com.yy.hiyo.channel.plugins.general.databinding.d r2 = com.yy.hiyo.channel.plugins.general.databinding.d.c(r0, (ViewGroup) r1, false);
        this.i = r2;
        Intrinsics.e(r2);
        YYConstraintLayout r3 = r2.b();
        Intrinsics.checkNotNullExpressionValue(r3, "binding!!.root");
        r5.c(r3);
        this.j = (ViewGroup) bf().m(R.id.belowBar);
        yf();
        this.m.execute(new b(this));
        uf();
    }

    public final void wf() {
        ViewGroup r0 = this.j;
        if (r0 == null) goto L6;
        com.yy.weight.extensions.k.E(r0);
        return;
    }
}
