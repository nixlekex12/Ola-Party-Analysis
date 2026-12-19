package com.yy.hiyo.channel.plugins.teamup.seat;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.unifyconfig.config.yb;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.bean.TeamUpSeatConfig;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.screenlive.base.ScreenLiveDataPresenter;
import com.yy.hiyo.screenlive.base.ScreenLivePluginData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class TeamUpSeatPresenter extends SeatPresenter<com.yy.hiyo.channel.plugins.teamup.seat.d> {

    @NotNull
    public static final a N = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a L;
    private int M;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends BaseItemBinder<SeatItem, com.yy.hiyo.channel.plugins.teamup.seat.a> {
        final /* synthetic */ TeamUpSeatPresenter b;

        b(TeamUpSeatPresenter r1) {
            this.b = r1;
        }

        @Override // me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ long b(Object r3) {
            return q((SeatItem) r3);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.channel.plugins.teamup.seat.a) r1, (SeatItem) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return s(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, SeatItem r2) {
            r((com.yy.hiyo.channel.plugins.teamup.seat.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return s(r1, r2);
        }

        protected long q(@NotNull SeatItem r3) {
            Intrinsics.checkNotNullParameter(r3, "item");
            return r3.index;
        }

        protected void r(@NotNull com.yy.hiyo.channel.plugins.teamup.seat.a r2, @NotNull SeatItem r3) {
            Intrinsics.checkNotNullParameter(r2, "holderGame");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            r2.c0(this.b);
        }

        @NotNull
        protected com.yy.hiyo.channel.plugins.teamup.seat.a s(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.team_up_seat_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…layout.team_up_seat_item)");
            T r6 = this.b.getMvpContext();
            Intrinsics.checkNotNullExpressionValue(r6, "mvpContext");
            return new com.yy.hiyo.channel.plugins.teamup.seat.a(r5, (com.yy.hiyo.channel.cbase.context.c) r6);
        }
    }

    public static final class c extends BaseItemBinder<SeatItem, com.yy.hiyo.channel.plugins.teamup.seat.a> {
        final /* synthetic */ TeamUpSeatPresenter b;

        c(TeamUpSeatPresenter r1) {
            this.b = r1;
        }

        @Override // me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ long b(Object r3) {
            return q((SeatItem) r3);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.channel.plugins.teamup.seat.a) r1, (SeatItem) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return s(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, SeatItem r2) {
            r((com.yy.hiyo.channel.plugins.teamup.seat.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return s(r1, r2);
        }

        protected long q(@NotNull SeatItem r3) {
            Intrinsics.checkNotNullParameter(r3, "item");
            return r3.index;
        }

        protected void r(@NotNull com.yy.hiyo.channel.plugins.teamup.seat.a r2, @NotNull SeatItem r3) {
            Intrinsics.checkNotNullParameter(r2, "holderGame");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            r2.c0(this.b);
        }

        @NotNull
        protected com.yy.hiyo.channel.plugins.teamup.seat.a s(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.team_up_seat_normal_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…team_up_seat_normal_item)");
            T r6 = this.b.getMvpContext();
            Intrinsics.checkNotNullExpressionValue(r6, "mvpContext");
            return new com.yy.hiyo.channel.plugins.teamup.seat.a(r5, (com.yy.hiyo.channel.cbase.context.c) r6);
        }
    }

    public static final class d extends com.yy.appbase.callback.a<ScreenLivePluginData> {
        d() {
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((ScreenLivePluginData) r1, r2);
        }

        public void a(@NotNull ScreenLivePluginData r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            m.l("TeamUpSeatPresenter", "下座后关播成功", new Object[0]);
        }
    }

    public static final class e implements h0 {
        final /* synthetic */ TeamUpSeatPresenter a;
        final /* synthetic */ int b;
        final /* synthetic */ com.yy.base.callback.a<w1> c;

        e(TeamUpSeatPresenter r1, int r2, com.yy.base.callback.a<w1> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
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
            TeamUpSeatPresenter.Tg(this.a, this.b, this.c);
        }
    }

    public static final class f implements h0 {
        final /* synthetic */ TeamUpSeatPresenter a;
        final /* synthetic */ com.yy.base.callback.a<Boolean> b;

        f(TeamUpSeatPresenter r1, com.yy.base.callback.a<Boolean> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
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
            TeamUpSeatPresenter.Ug(this.a, this.b);
        }
    }

    static {
        N = new a(null);
    }

    public TeamUpSeatPresenter() {
        this.L = new com.yy.base.event.kvo.helper.a(this);
        this.M = 8;
    }

    public static final /* synthetic */ boolean Tg(TeamUpSeatPresenter r0, int r1, com.yy.base.callback.a r2) {
        return super.a9(r1, r2);
    }

    public static final /* synthetic */ void Ug(TeamUpSeatPresenter r0, com.yy.base.callback.a r1) {
        super.pg(r1);
    }

    private final String Wg() {
        String r0 = getChannel().R2().yf().getPluginId();
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    private final void Xg() {
        m.l("TeamUpSeatPresenter", "requestGidSeatConfig", new Object[0]);
        this.L.a();
        TeamUpSeatConfig r1 = ((m1) ServiceManagerProxy.getService(m1.class)).nb(Wg());
        if (r1.getCount() == (-1)) goto L5;
        Yg(r1.getGid(), r1.getCount());
        return;
    L5:
        this.L.d(r1);
        ((m1) ServiceManagerProxy.getService(m1.class)).o3(r1);
    }

    private final void Yg(String r4, int r5) {
        m.l("TeamUpSeatPresenter", "updateSeatCount gid:" + r4 + " count:" + r5, new Object[0]);
        if (Intrinsics.c(r4, Wg()) == true) goto L5;
        return;
    L5:
        T r6 = this.w;
        if (r6 == 0) goto L9;
        ((com.yy.hiyo.channel.plugins.teamup.seat.d) r6).f(r5);
        return;
    }

    private final h getDialogLinkManager() {
        if (this.k != null) goto L5;
        this.k = new h(getContext());
    L5:
        h r0 = this.k;
        Intrinsics.checkNotNullExpressionValue(r0, "mDialogLinkManager");
        return r0;
    }

    @KvoMethodAnnotation(name = "kvo_gid_seat_count", sourceClass = TeamUpSeatConfig.class, thread = 1)
    private final void updateSeatConfig(com.yy.base.event.kvo.b r3) {
        com.yy.base.event.kvo.e r4 = r3.t();
        Intrinsics.checkNotNullExpressionValue(r4, "event.source()");
        TeamUpSeatConfig r5 = (TeamUpSeatConfig) r4;
        if (r5.getCount() == (-1)) goto L6;
        this.M = r5.getCount();
        Yg(r5.getGid(), this.M);
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    @NotNull
    protected List<SeatItem> Hf(@Nullable List<com.yy.hiyo.channel.base.bean.m1> r4) {
        Intrinsics.e(r4);
        ArrayList r0 = new ArrayList(r4.size());
        int r1 = this.M;
        Iterator<com.yy.hiyo.channel.base.bean.m1> r5 = r4.iterator();
        if (r1 != 5) goto L8;
    L5:
        if (r5.hasNext() == false) goto L10;
        com.yy.hiyo.channel.base.bean.m1 r2 = r5.next();
        TeamUpLessSeatItem r3 = new TeamUpLessSeatItem();
        dg(r3, r2);
        r0.add(r3);
    L10:
        return r0;
    L8:
        if (r5.hasNext() == false) goto L10;
        com.yy.hiyo.channel.base.bean.m1 r6 = r5.next();
        TeamUpNormalSeatItem r7 = new TeamUpNormalSeatItem();
        dg(r7, r6);
        r0.add(r7);
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.component.seat.b If() {
        return Vg();
    }

    @NotNull
    protected com.yy.hiyo.channel.plugins.teamup.seat.d Vg() {
        TeamUpSeatConfig r0 = ((m1) ServiceManagerProxy.getService(m1.class)).nb(Wg());
        if (r0.getCount() == (-1)) goto L5;
        int r1 = r0.getCount();
    L6:
        this.M = r1;
        T r2 = getMvpContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext");
        com.yy.hiyo.channel.plugins.teamup.seat.d r3 = new com.yy.hiyo.channel.plugins.teamup.seat.d((com.yy.hiyo.channel.cbase.context.c) r2, this, this.M);
        r3.e(this);
        me.drakeet.multitype.f r4 = r3.d();
        if (r4 == null) goto L9;
        r4.w(TeamUpLessSeatItem.class, new b(this));
    L9:
        me.drakeet.multitype.f r5 = r3.d();
        if (r5 == null) goto L12;
        r5.w(TeamUpNormalSeatItem.class, new c(this));
    L12:
        return r3;
    L5:
        r1 = yb.b.a(Wg());
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.component.seat.k.a
    public boolean a9(int r8, @Nullable com.yy.base.callback.a<w1> r9) {
        if (((ScreenLiveDataPresenter) getPresenter(ScreenLiveDataPresenter.class)).yf() == false) goto L9;
        if (r8 == 1) goto L9;
        getDialogLinkManager().x(new f0(x0.k(R.string.screen_live_anchor_stand_up_warn), x0.k(R.string.contact_dialog_ok), x0.k(R.string.contact_dialog_cancel), new e(this, r8, r9)));
        return true;
    L9:
        return super.a9(r8, r9);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.mvp.base.j.a
    public /* bridge */ /* synthetic */ void h0(q r1) {
        mg(r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@Nullable com.yy.hiyo.channel.cbase.context.c<?> r1) {
        super.mo751if(r1);
        Xg();
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    public void mg(@Nullable q r1) {
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.L.a();
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(@Nullable List<com.yy.hiyo.channel.base.bean.m1> r2) {
        super.onSeatUpdate(r2);
        if (getChannel().t3().N() == false) goto L5;
        return;
    L5:
        if (((ScreenLiveDataPresenter) getPresenter(ScreenLiveDataPresenter.class)).yf() == false) goto L9;
        ((ScreenLiveDataPresenter) getPresenter(ScreenLiveDataPresenter.class)).Nf(new d());
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    public void pg(@Nullable com.yy.base.callback.a<Boolean> r7) {
        if (((ScreenLiveDataPresenter) getPresenter(ScreenLiveDataPresenter.class)).yf() == false) goto L5;
        getDialogLinkManager().x(new f0(x0.k(R.string.screen_live_anchor_stand_up_warn), x0.k(R.string.contact_dialog_ok), x0.k(R.string.contact_dialog_cancel), new f(this, r7)));
        return;
    L5:
        super.pg(r7);
    }
}
