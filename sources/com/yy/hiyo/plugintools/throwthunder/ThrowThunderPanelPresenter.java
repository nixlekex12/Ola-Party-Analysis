package com.yy.hiyo.plugintools.throwthunder;

import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.plugintools.base.common.ToolSeatData;
import com.yy.hiyo.plugintools.common.data.ToolPanelRulesBean;
import com.yy.hiyo.plugintools.common.data.f;
import com.yy.hiyo.plugintools.throwthunder.ui.ThrowThunderIntroPanel;
import com.yy.hiyo.plugintools.throwthunder.ui.ThrowThunderOperatePanel;
import com.yy.hiyo.proto.RoomPluginType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ThrowThunderPanelPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.plugintools.common.callback.c {

    @NotNull
    public static final a n = null;

    @NotNull
    private String h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    @NotNull
    private final j k;
    private boolean l;

    @NotNull
    private final j m;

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

    public ThrowThunderPanelPresenter() {
        this.h = "";
        this.i = k.b(new ThrowThunderPanelPresenter$mBinder$2(this));
        this.j = k.b(new ThrowThunderPanelPresenter$mIntroPanel$2(this));
        this.k = k.b(new ThrowThunderPanelPresenter$mOperatePanel$2(this));
        this.l = true;
        this.m = k.b(new ThrowThunderPanelPresenter$mService$2(this));
    }

    public static final /* synthetic */ String jf(ThrowThunderPanelPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ com.yy.hiyo.plugintools.throwthunder.service.b kf(ThrowThunderPanelPresenter r0) {
        return r0.pf();
    }

    private final com.yy.base.event.kvo.helper.a lf() {
        return (com.yy.base.event.kvo.helper.a) this.i.getValue();
    }

    private final ThrowThunderIntroPanel mf() {
        return (ThrowThunderIntroPanel) this.j.getValue();
    }

    private final ThrowThunderOperatePanel nf() {
        return (ThrowThunderOperatePanel) this.k.getValue();
    }

    private final com.yy.hiyo.plugintools.throwthunder.service.b pf() {
        return (com.yy.hiyo.plugintools.throwthunder.service.b) this.m.getValue();
    }

    private final boolean rf(List<Integer> r10) {
        Iterator<T> r0 = getChannel().T2().E().iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L11;
        m1 r3 = (m1) r0.next();
        if (r3.b <= 0) goto L4;
        if (r10.contains(Integer.valueOf(r3.a)) == false) goto L4;
        r2 = r2 + 1;
        goto L4
    L11:
        if (r2 >= 2) goto L21;
        return true;
    L21:
        return false;
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public void A() {
        boolean r0 = pf().a().getSeatData().getSelectedSeatUp();
        ArrayList r1 = new ArrayList();
        if (B() != 21) goto L5;
        r1.add(1L);
        r1.add(2L);
    L14:
        pf().i3(r1, r0, new ThrowThunderPanelPresenter$onStartGameClick$2(this));
        qf();
        return;
    L5:
        com.yy.base.event.kvo.list.a<Integer> r2 = pf().a().getSeatData().getSelectSeatList();
        if (r2.size() >= 2) goto L8;
    L16:
        ToastUtils.n(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), x0.k(R.string.tips_member_not_allow));
        return;
    L8:
        if (rf(r2) == true) goto L16;
        Iterator<Integer> r3 = r2.iterator();
    L12:
        if (r3.hasNext() == false) goto L14;
        r1.add(Long.valueOf(r3.next().intValue()));
        goto L12
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public void C9(boolean r1) {
        com.yy.hiyo.plugintools.common.callback.c.a.c(this, r1);
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public void I1() {
        boolean r0 = pf().a().getSeatData().getSelectAll();
        pf().a().getSeatData().setSelectAll(!r0);
        com.yy.base.event.kvo.list.a<Integer> r1 = pf().a().getSeatData().getSelectSeatList();
        if (r0 == true) goto L9;
        ArrayList r2 = new ArrayList();
        List<m1> r3 = getChannel().T2().g6().getSeatList();
        Intrinsics.checkNotNullExpressionValue(r3, "channel.seatService.getSeatData().seatList");
        Iterator<T> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        r2.add(Integer.valueOf(((m1) r4.next()).a));
        goto L6
    L8:
        r1.d(r2);
    L10:
        d.a.d();
        return;
    L9:
        r1.clear();
        goto L10
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public void Oc(boolean r2) {
        pf().a().getSeatData().setSelectedSeatUp(r2);
        if (r2 == false) goto L5;
        d.a.b();
        return;
    L5:
        d.a.a();
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public double Q() {
        if (B() != 21) goto L6;
        return 0.9416d;
    L6:
        return 1.389d;
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public void X2(int r5) {
        com.yy.base.event.kvo.list.a<Integer> r0 = pf().a().getSeatData().getSelectSeatList();
        Iterator<Integer> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L14;
        Integer r2 = r1.next();
        Integer r3 = r2;
        if (r3 != null) goto L9;
    L11:
        boolean r4 = false;
    L12:
        if (r4 == false) goto L4;
    L15:
        Integer r6 = r2;
        if (r6 == null) goto L18;
        r0.remove(r6);
    L19:
        d.a.c(r5);
        return;
    L18:
        r0.add(Integer.valueOf(r5));
        goto L19
    L9:
        if (r3.intValue() != r5) goto L11;
        r4 = true;
        goto L12
    L14:
        r2 = null;
        goto L15
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    @Nullable
    public com.yy.hiyo.channel.service.a ee() {
        return com.yy.hiyo.plugintools.common.callback.c.a.a(this);
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public void g() {
        lf().b("key_select_seat_index");
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    @NotNull
    public ToolSeatData gd() {
        return pf().a().getSeatData();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        lf().a();
    }

    @KvoMethodAnnotation(name = "key_select_seat_index", sourceClass = ToolSeatData.class)
    public final void onSeatIndexChange(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        com.yy.base.event.kvo.list.a r7 = (com.yy.base.event.kvo.list.a) r6.o();
        ToolSeatData r0 = pf().a().getSeatData();
        boolean r1 = true;
        if (r7 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        r0.setSelectAll(r3);
        ThrowThunderIntroPanel r2 = mf();
        if (r7 == null) goto L11;
        int r8 = r7.size();
    L12:
        if (r8 > 1) goto L15;
        r1 = false;
    L15:
        r2.setClickEnable(r1);
        return;
    L11:
        r8 = 0;
        goto L12
    L5:
        if (r7.size() != getChannel().T2().g6().getSeatList().size()) goto L7;
        r3 = true;
        goto L8
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public void pc() {
        com.yy.hiyo.plugintools.common.callback.c.a.e(this);
    }

    public final void qf() {
        mf().v3();
    }

    public final void sf(@NotNull String r13) {
        Intrinsics.checkNotNullParameter(r13, "source");
        this.h = r13;
        if (B() != 21) goto L5;
        boolean r14 = true;
    L6:
        ThrowThunderIntroPanel r4 = mf();
        if (r14 == false) goto L9;
        RoomPluginType r7 = RoomPluginType.RPT_THROWTHUNDER;
        com.yy.hiyo.dyres.inner.d r8 = com.yy.hiyo.plugintools.a.n;
        Intrinsics.checkNotNullExpressionValue(r8, "icon_throw_thunder_seat_exmple");
        List<? extends Object> r0 = r.p(new Object[]{new com.yy.hiyo.plugintools.common.data.e(), new ToolPanelRulesBean(r7, r8, false, 4, null)});
    L10:
        r4.y3(r0);
        mf().w3(ef(), r14);
        lf().d(pf().a().getSeatData());
        if (this.l == false) goto L14;
        if (r14 == true) goto L14;
        pf().yg();
        this.l = false;
    L14:
        d.a.r();
        return;
    L9:
        List<m1> r9 = getChannel().T2().g6().getSeatList();
        Intrinsics.checkNotNullExpressionValue(r9, "channel.seatService.getSeatData().seatList");
        RoomPluginType r10 = RoomPluginType.RPT_THROWTHUNDER;
        com.yy.hiyo.dyres.inner.d r11 = com.yy.hiyo.plugintools.a.n;
        Intrinsics.checkNotNullExpressionValue(r11, "icon_throw_thunder_seat_exmple");
        r0 = r.p(new Object[]{new f(), new com.yy.hiyo.plugintools.common.data.a(r9), new com.yy.hiyo.plugintools.common.data.e(), new ToolPanelRulesBean(r10, r11, false, 4, null)});
        goto L10
    L5:
        r14 = false;
        goto L6
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    @Nullable
    public com.yy.base.event.kvo.e tb() {
        return com.yy.hiyo.plugintools.common.callback.c.a.b(this);
    }

    public final void tf() {
        nf().a0(ef());
        d.a.p(getChannel().t3().S1());
    }
}
