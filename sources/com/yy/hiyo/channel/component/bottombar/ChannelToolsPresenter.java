package com.yy.hiyo.channel.component.bottombar;

import android.os.Bundle;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.bean.ChannelToolsBean;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.plugintools.IPlayToolsManager;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GrabCusPacketMsg;
import com.yy.hiyo.channel.component.guide.RoomBubblePresenter;
import com.yy.hiyo.channel.component.play.RoomGameAndActivityListPresenter;
import com.yy.hiyo.proto.RoomPluginType;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelToolsPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.component.bottombar.add.a, com.yy.hiyo.channel.cbase.publicscreen.callback.l<com.yy.hiyo.channel.cbase.publicscreen.msg.a> {

    @NotNull
    public static final a v = null;

    @NotNull
    private final kotlin.j h;
    private int i;
    private int j;
    private int k;
    private int l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private final kotlin.j n;

    @Nullable
    private com.yy.hiyo.channel.base.bean.e o;

    @NotNull
    private final List<Long> p;
    private int q;
    private boolean r;

    @NotNull
    private final Function0<Unit> s;

    @NotNull
    private final Function0<Unit> t;

    @NotNull
    private final kotlin.j u;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        v = new a(null);
    }

    public ChannelToolsPresenter() {
        this.h = kotlin.k.b(new ChannelToolsPresenter$binder$2(this));
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.m = kotlin.k.b(new ChannelToolsPresenter$mPanel$2(this));
        this.n = kotlin.k.b(ChannelToolsPresenter$charStorageFileHelper$2.INSTANCE);
        this.p = new ArrayList();
        this.q = -1;
        this.s = new ChannelToolsPresenter$animDelayRunnable$1(this);
        this.t = new ChannelToolsPresenter$openToolsDelayRunnable$1(this);
        this.u = kotlin.k.b(ChannelToolsPresenter$bubbleHelper$2.INSTANCE);
    }

    public static final /* synthetic */ void Af(ChannelToolsPresenter r0, int r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void Bf(ChannelToolsPresenter r0, com.yy.hiyo.channel.base.bean.e r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void Cf(ChannelToolsPresenter r0, int r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void Df(ChannelToolsPresenter r0, int r1) {
        r0.j = r1;
    }

    private final com.yy.base.event.kvo.helper.a Ff() {
        return (com.yy.base.event.kvo.helper.a) this.h.getValue();
    }

    private final com.yy.hiyo.channel.common.a Gf() {
        return (com.yy.hiyo.channel.common.a) this.u.getValue();
    }

    private final com.yy.hiyo.channel.common.a Hf() {
        return (com.yy.hiyo.channel.common.a) this.n.getValue();
    }

    private final ChannelToolsPanel If() {
        return (ChannelToolsPanel) this.m.getValue();
    }

    private static final void Kf(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private final boolean Mf() {
        ABConfig<com.yy.appbase.abtest.i> r0 = com.yy.appbase.abtest.newab.d.s0;
        if (r0.matchB() == false) goto L5;
    L8:
        return true;
    L5:
        if (r0.matchC() == true) goto L8;
        return false;
    }

    private final boolean Nf(List<Long> r5) {
        boolean r0 = Gf().b().isEmpty();
        boolean r1 = false;
        Iterator<T> r6 = r5.iterator();
        if (r0 == false) goto L9;
    L5:
        if (r6.hasNext() == false) goto L7;
        long r2 = ((Number) r6.next()).longValue();
        Gf().a(String.valueOf(r2));
        goto L5
    L7:
        return false;
    L9:
        if (r6.hasNext() == false) goto L13;
        long r3 = ((Number) r6.next()).longValue();
        if (Gf().c(String.valueOf(r3)) == true) goto L9;
        r1 = true;
        goto L9
    L13:
        return r1;
    }

    private static final void Qf(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void Rf(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void Sf(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void Tf(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private final void Wf(final int r4) {
        if (B() != 1) goto L5;
        return;
    L5:
        this.q = r4;
        com.yy.base.taskexecutor.u.W(new x(this, r4));
        final Function0<Unit> r5 = this.s;
        com.yy.base.taskexecutor.u.Z(new y(r5));
        final Function0<Unit> r6 = this.s;
        com.yy.base.taskexecutor.u.X(new z(r6), 1000);
    }

    private static final void Xf(ChannelToolsPresenter r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isDestroyed() == true) goto L7;
        if (r2 < 0) goto L8;
        r1.If().u3(r2);
        return;
    L8:
        return;
    }

    private static final void Yf(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void Zf(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private final void ag() {
        if (this.r == false) goto L5;
    L16:
        this.r = true;
        return;
    L5:
        if (com.yy.appbase.account.a.a().getBoolean("key_public_screen_msg", false) == true) goto L16;
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r0 = com.yy.hiyo.channel.cbase.publicscreen.msg.a.n.a().y("https://o-static.ihago.net/hgx/c913e3b6593df85721ca50484b6f82e7/20230530144057.png");
        String r2 = x0.k(R.string.tips_vote_public_msg);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.tips_vote_public_msg)");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r1 = r0.g(r2);
        String r3 = x0.k(R.string.msg_revenue_rich_txt_check);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.msg_revenue_rich_txt_check)");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a r6 = r1.e(r3).w(this).f();
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r4 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r5 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        ChannelInfo r7 = getChannel().t().baseInfo;
        if (r7 == null) goto L10;
        String r8 = r7.gid;
    L11:
        GrabCusPacketMsg r9 = r5.p(r8, r6, 0, 0);
        if (r4 == null) goto L14;
        r4.b8(r9);
    L14:
        com.yy.appbase.account.a.a().putBoolean("key_public_screen_msg", true);
        this.r = true;
        return;
    L10:
        r8 = null;
        goto L11
    }

    private final void bg(final List<Long> r5) {
        if (Nf(r5) == true) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("ChannelToolsPresenter", "showNewPlayToolsBubble ids " + r5, new Object[0]);
        KeyEvent.Callback r0 = ((BottomPresenter) getPresenter(BottomPresenter.class)).fg();
        if ((r0 instanceof f) == false) goto L8;
        f r1 = (f) r0;
    L9:
        if (r1 == null) goto L14;
        View r2 = r1.getShowArrowView();
        if (r2 == null) goto L15;
        RoomBubblePresenter r3 = (RoomBubblePresenter) getPresenter(RoomBubblePresenter.class);
        String r4 = x0.k(R.string.tips_new_play_tools_bubble_test);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.tips_…w_play_tools_bubble_test)");
        r3.lf(r2, r4, new ChannelToolsPresenter$showNewPlayToolsBubble$1$1(r5, this));
        return;
    L15:
        return;
    L14:
        return;
    L8:
        r1 = null;
        goto L9
    }

    private final void cg() {
        if (B() != 1) goto L5;
        return;
    L5:
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == false) goto L7;
    L10:
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.e.class)).v4(getChannel().e(), m3(), 34, new v(this), true);
        return;
    L7:
        if (getChannel().t3().N() == true) goto L10;
        if (getChannel().t3().J() == true) goto L10;
    }

    private static final void dg(ChannelToolsPresenter r5, ActivityActionList r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.isDestroyed() == false) goto L5;
        return;
    L5:
        if (r6 == null) goto L18;
        List<ActivityAction> r7 = r6.list;
        if (r7 == null) goto L18;
        Iterator<T> r8 = r7.iterator();
    L10:
        if (r8.hasNext() == false) goto L18;
        ActivityAction r0 = (ActivityAction) r8.next();
        r5.p.add(Long.valueOf(r0.id));
        int r2 = (int) (r0.id + ((long) ToolsID.PluginTools.getId()));
        boolean r1 = r5.Of(r2, r0.hasShowRed);
        if (((com.yy.hiyo.channel.cbase.context.c) r5.getMvpContext()).isDestroy() == true) goto L14;
        ((BottomPresenter) r5.getPresenter(BottomPresenter.class)).Sh(r2, r1);
    L14:
        if (r1 == false) goto L10;
        if (r0.roomPluginType != RoomPluginType.RPT_VOTER.getValue()) goto L10;
        r5.ag();
    L18:
        r5.bg(r5.p);
    }

    public static /* synthetic */ void jf(Function0 r0) {
        Qf(r0);
    }

    public static /* synthetic */ void kf(Function0 r0) {
        Tf(r0);
    }

    public static /* synthetic */ void lf(Function0 r0) {
        Kf(r0);
    }

    private final com.yy.hiyo.wallet.base.action.c m3() {
        ChannelDetailInfo r0 = getChannel().x().a1();
        if (r0 != null) goto L5;
        r0 = new ChannelDetailInfo();
    L5:
        ChannelTagItem r1 = r0.baseInfo.tag.getFirstTag();
        com.yy.hiyo.wallet.base.action.c r2 = new com.yy.hiyo.wallet.base.action.c("" + r1.getTagId(), r1.getName(), getChannel().T2().Eb(com.yy.appbase.account.b.n()));
        r2.m(getChannel().R2().yf().getMode());
        r2.k(getChannel().R2().yf().getPluginId());
        ChannelPluginData r3 = getChannel().R2().yf();
        Intrinsics.checkNotNullExpressionValue(r3, "channel.pluginService.curPluginData");
        r2.l(com.yy.hiyo.channel.base.bean.plugins.a.a(r3));
        r2.j(getChannel().t3().d4());
        return r2;
    }

    public static /* synthetic */ void mf(ChannelToolsPresenter r0, int r1) {
        Xf(r0, r1);
    }

    public static /* synthetic */ void nf(Function0 r0) {
        Zf(r0);
    }

    public static /* synthetic */ void pf(Function0 r0) {
        Sf(r0);
    }

    public static /* synthetic */ void qf(Function0 r0) {
        Rf(r0);
    }

    public static /* synthetic */ void rf(Function0 r0) {
        Yf(r0);
    }

    public static /* synthetic */ void sf(ChannelToolsPresenter r0, ActivityActionList r1) {
        dg(r0, r1);
    }

    public static final /* synthetic */ int tf(ChannelToolsPresenter r0) {
        return r0.k;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.common.a uf(ChannelToolsPresenter r0) {
        return r0.Gf();
    }

    public static final /* synthetic */ int vf(ChannelToolsPresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ int wf(ChannelToolsPresenter r0) {
        return r0.q;
    }

    public static final /* synthetic */ ChannelToolsPanel xf(ChannelToolsPresenter r0) {
        return r0.If();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.bean.e yf(ChannelToolsPresenter r0) {
        return r0.o;
    }

    public static final /* synthetic */ void zf(ChannelToolsPresenter r0, int r1) {
        r0.k = r1;
    }

    public final void Ef(int r2) {
        Hf().a(String.valueOf(r2));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        cg();
        return;
    }

    @NotNull
    public final View Jf() {
        If().n7(ef());
        return If().getPanel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.yy.hiyo.mvp.base.h] */
    public final void Lf(int r1, int r2, int r3, int r4) {
        this.i = r1;
        this.j = r2;
        this.k = r3;
        this.l = r4;
        Ff().a();
        ChannelToolsBean r5 = ((com.yy.hiyo.channel.base.service.t) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.service.t.class)).K4(getMvpContext());
        Ff().d(r5);
    }

    public final boolean Of(int r1, boolean r2) {
        if (r2 == true) goto L4;
        return false;
    L4:
        return !Hf().c(String.valueOf(r1));
    }

    public void Pf(@NotNull com.yy.hiyo.channel.cbase.publicscreen.msg.a r1, @Nullable Object r2) {
        Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.MessageBody.MSG);
        ((IPlayToolsManager) getPresenter(IPlayToolsManager.class)).mf();
    }

    public final void Uf() {
        com.yy.hiyo.channel.component.bottombar.add.a.C1262a.a(this, -1, ToolsID.VIDEO_QUALITY.getId(), 0, 0, 12, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.yy.hiyo.mvp.base.h] */
    public final void Vf(@NotNull Message r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
        Bundle r7 = r6.getData();
        int r0 = r7.getInt("sub_id", -1);
        int r2 = r7.getInt("id", -1);
        if (r7.getBoolean("hide_panel", false) == false) goto L5;
        ((com.yy.hiyo.channel.base.service.t) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.t.class)).nG(r2, r0, getMvpContext());
        return;
    L5:
        if (Mf() == false) goto L7;
        ((RoomGameAndActivityListPresenter) getPresenter(RoomGameAndActivityListPresenter.class)).Mf(-1);
        return;
    L7:
        Lf(r2, r0, -1, -1);
        If().a0(ef());
        com.yy.hiyo.channel.cbase.channelhiido.a.a.y3();
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.l
    public /* bridge */ /* synthetic */ void W7(com.yy.hiyo.channel.cbase.publicscreen.callback.i r1, Object r2) {
        Pf((com.yy.hiyo.channel.cbase.publicscreen.msg.a) r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.add.a
    public void b4(int r1, int r2, int r3, int r4) {
        Lf(r1, r2, r3, r4);
        If().a0(ef());
        com.yy.hiyo.channel.cbase.channelhiido.a.a.y3();
    }

    public void j() {
        If().n7(ef());
        final Function0<Unit> r0 = this.t;
        com.yy.base.taskexecutor.u.Z(new w(r0));
        Ff().a();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        final Function0<Unit> r0 = this.s;
        com.yy.base.taskexecutor.u.Z(new r(r0));
        final Function0<Unit> r1 = this.t;
        com.yy.base.taskexecutor.u.Z(new s(r1));
        ((com.yy.hiyo.channel.base.service.t) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.service.t.class)).onDestroy();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(@Nullable String r1, int r2) {
        super.onMyRoleChanged(r1, r2);
        cg();
    }

    @KvoMethodAnnotation(name = "toolsList", sourceClass = ChannelToolsBean.class)
    public final void onToolsListChange(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "eventIntent");
        com.yy.base.event.kvo.list.a r9 = (com.yy.base.event.kvo.list.a) r8.o();
        Object r2 = null;
        if (r9 == null) goto L16;
        ArrayList r3 = new ArrayList();
        Iterator<T> r10 = r9.iterator();
    L6:
        if (r10.hasNext() == false) goto L17;
        Object r4 = r10.next();
        com.yy.hiyo.channel.base.bean.e r5 = (com.yy.hiyo.channel.base.bean.e) r4;
        if (getChannel().t().baseInfo.isLoopMicRoom() == true) goto L10;
    L13:
        boolean r6 = true;
    L14:
        if (r6 == false) goto L6;
        r3.add(r4);
        goto L6
    L10:
        if (r5.l() != RoomPluginType.RPT_CLOUDGAMING.getValue()) goto L13;
        r6 = false;
    L17:
        If().y3(r3);
        if (this.k <= 0) goto L23;
        int r11 = If().t3(this.k);
        if (r11 <= 0) goto L28;
    L21:
        Wf(r11);
    L28:
        if (this.i <= 0) goto L59;
        if (r3 == null) goto L60;
        Iterator r12 = r3.iterator();
    L32:
        if (r12.hasNext() == false) goto L45;
        Object r7 = r12.next();
        com.yy.hiyo.channel.base.bean.e r13 = (com.yy.hiyo.channel.base.bean.e) r7;
        if (r13.f().getId() != this.i) goto L42;
        int r14 = this.j;
        if (r14 <= 0) goto L40;
        if (r14 != r13.n()) goto L40;
    L41:
        boolean r15 = true;
    L43:
        if (r15 == false) goto L32;
        r2 = r7;
    L40:
        if (this.j < 0) goto L41;
    L42:
        r15 = false;
    L45:
        com.yy.hiyo.channel.base.bean.e r16 = (com.yy.hiyo.channel.base.bean.e) r2;
        if (r16 == null) goto L61;
        this.o = r16;
        final Function0<Unit> r17 = this.t;
        com.yy.base.taskexecutor.u.Z(new t(r17));
        final Function0<Unit> r18 = this.t;
        com.yy.base.taskexecutor.u.X(new u(r18), 1000);
        return;
    L61:
        return;
    L60:
        return;
    L59:
        return;
    L23:
        if (this.l <= 0) goto L28;
        r11 = If().t3(this.l);
        if (r11 <= 0) goto L28;
    L16:
        r3 = null;
        goto L17
    }
}
