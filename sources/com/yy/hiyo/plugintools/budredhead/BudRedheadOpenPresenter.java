package com.yy.hiyo.plugintools.budredhead;

import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.dyres.inner.d;
import com.yy.hiyo.plugintools.base.budredhead.BudRedheadModuleData;
import com.yy.hiyo.plugintools.base.common.ToolSeatData;
import com.yy.hiyo.plugintools.budredhead.ui.BudRedheadOpenPanel;
import com.yy.hiyo.plugintools.common.data.ToolPanelRulesBean;
import com.yy.hiyo.plugintools.common.data.f;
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
import net.ihago.money.api.truthordare.SetSeatsRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BudRedheadOpenPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements com.yy.hiyo.plugintools.common.callback.c {

    @NotNull
    public static final a m = null;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    @NotNull
    private String k;

    @NotNull
    private final ToolPanelRulesBean l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.push.pushhiido.a<SetSeatsRsp> {
        final /* synthetic */ BudRedheadOpenPresenter a;

        b(BudRedheadOpenPresenter r1) {
            this.a = r1;
        }

        public void a(@Nullable SetSeatsRsp r4) {
            if (r4 == null) goto L4;
            this.a.j();
        L4:
            com.yy.hiyo.channel.cbase.channelhiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
            String r1 = BudRedheadOpenPresenter.jf(this.a);
            if (r4 == null) goto L7;
            boolean r5 = true;
        L8:
            r0.U0(r1, r5, BudRedheadOpenPresenter.kf(this.a).Nh().isCpType());
            return;
        L7:
            r5 = false;
            goto L8
        }

        @Override // com.yy.appbase.push.pushhiido.a
        public /* bridge */ /* synthetic */ void onSuccess(SetSeatsRsp r1) {
            a(r1);
        }
    }

    static {
        m = new a(null);
    }

    public BudRedheadOpenPresenter() {
        this.h = k.b(new BudRedheadOpenPresenter$binder$2(this));
        this.i = k.b(new BudRedheadOpenPresenter$mPanel$2(this));
        this.j = k.b(new BudRedheadOpenPresenter$service$2(this));
        this.k = "";
        RoomPluginType r2 = RoomPluginType.RPT_TRUTHORDARE;
        d r3 = com.yy.hiyo.plugintools.a.j;
        Intrinsics.checkNotNullExpressionValue(r3, "icon_seat_exmple");
        this.l = new ToolPanelRulesBean(r2, r3, false, 4, null);
    }

    public static final /* synthetic */ String jf(BudRedheadOpenPresenter r0) {
        return r0.k;
    }

    public static final /* synthetic */ com.yy.hiyo.plugintools.budredhead.service.a kf(BudRedheadOpenPresenter r0) {
        return r0.pf();
    }

    private final com.yy.base.event.kvo.helper.a lf() {
        return (com.yy.base.event.kvo.helper.a) this.h.getValue();
    }

    private final List<Object> mf() {
        if (B() == 21) goto L6;
        List<m1> r2 = getChannel().T2().g6().getSeatList();
        Intrinsics.checkNotNullExpressionValue(r2, "channel.seatService.getSeatData().seatList");
        return r.p(new Object[]{new com.yy.hiyo.plugintools.common.data.c(), new f(), new com.yy.hiyo.plugintools.common.data.a(r2), this.l});
    L6:
        return r.p(new Object[]{new com.yy.hiyo.plugintools.common.data.c(), this.l});
    }

    private final BudRedheadOpenPanel nf() {
        return (BudRedheadOpenPanel) this.i.getValue();
    }

    private final com.yy.hiyo.plugintools.budredhead.service.a pf() {
        return (com.yy.hiyo.plugintools.budredhead.service.a) this.j.getValue();
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public void A() {
        if (B() != 21) goto L9;
        List r0 = new ArrayList();
        List<m1> r1 = getChannel().T2().g6().getSeatList();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.seatService.getSeatData().seatList");
        Iterator<T> r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L8;
        r0.add(Integer.valueOf(((m1) r2.next()).a));
        goto L6
    L8:
        pf().Nh().getSeatData().getSelectSeatList().clear();
        pf().Nh().getSeatData().getSelectSeatList().addAll(r0);
    L13:
        ArrayList r3 = new ArrayList();
        Iterator r4 = r0.iterator();
    L15:
        if (r4.hasNext() == false) goto L17;
        r3.add(Long.valueOf(((Number) r4.next()).intValue()));
        goto L15
    L17:
        pf().ci(r3, new b(this));
        return;
    L9:
        r0 = pf().Nh().getSeatData().getSelectSeatList();
        if (r0.size() >= 2) goto L13;
        ToastUtils.n(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), x0.k(R.string.tips_member_not_allow));
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public void C9(boolean r2) {
        pf().Nh().setCpType(r2);
        if (r2 == false) goto L6;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.D();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public void I1() {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.S0();
        boolean r0 = pf().Nh().getSeatData().getSelectAll();
        pf().Nh().getSeatData().setSelectAll(!r0);
        com.yy.base.event.kvo.list.a<Integer> r1 = pf().Nh().getSeatData().getSelectSeatList();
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
        return;
    L9:
        r1.clear();
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public void Oc(boolean r1) {
        com.yy.hiyo.plugintools.common.callback.c.a.d(this, r1);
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
        com.yy.hiyo.channel.cbase.channelhiido.a.a.T0(String.valueOf(r5));
        com.yy.base.event.kvo.list.a<Integer> r0 = pf().Nh().getSeatData().getSelectSeatList();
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
        return;
    L18:
        r0.add(Integer.valueOf(r5));
        return;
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
        lf().a();
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    @NotNull
    public ToolSeatData gd() {
        return pf().Nh().getSeatData();
    }

    public final void j() {
        nf().v3();
    }

    @KvoMethodAnnotation(name = "key_bud_redhead_cp_type", sourceClass = BudRedheadModuleData.class)
    public final void onBudPlayTypeChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Boolean r3 = (Boolean) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.booleanValue() == false) goto L7;
        ToolPanelRulesBean r4 = this.l;
        d r0 = com.yy.hiyo.plugintools.a.k;
    L8:
        r4.setBgRes(r0);
        return;
    L7:
        r4 = this.l;
        r0 = com.yy.hiyo.plugintools.a.j;
        goto L8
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
        ToolSeatData r0 = pf().Nh().getSeatData();
        boolean r1 = true;
        if (r7 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        r0.setSelectAll(r3);
        BudRedheadOpenPanel r2 = nf();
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

    public final void qf(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "source");
        this.k = r3;
        nf().w3(mf());
        nf().a0(ef());
        BudRedheadModuleData r4 = pf().Nh();
        lf().d(r4);
        lf().d(r4.getSeatData());
        com.yy.hiyo.channel.cbase.channelhiido.a.a.O0(getChannel().t3().S1(), r4.isCpType());
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    @NotNull
    public e tb() {
        return pf().Nh();
    }
}
