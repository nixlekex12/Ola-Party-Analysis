package com.yy.hiyo.channel.plugins.general.seat.voiceseat;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.g1;
import com.yy.hiyo.channel.base.bean.GroupPlayData;
import com.yy.hiyo.channel.base.bean.g2;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.base.service.o0;
import com.yy.hiyo.channel.cbase.module.general.IGeneralModulePresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.textgroup.gameplay.GamePlayTabPresenter;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelGroupVoiceSeatPresenter extends SeatPresenter<ChannelGroupVoiceSeatViewWrapper> {

    @NotNull
    public static final a R = null;

    @NotNull
    private final kotlin.j L;
    private boolean M;
    private boolean N;

    @NotNull
    private final kotlin.j O;

    @NotNull
    private final m1 P;

    @NotNull
    private final u<List<SeatItem>> Q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends BaseItemBinder<SeatItem, m<SeatItem>> {
        final /* synthetic */ ChannelGroupVoiceSeatPresenter b;

        b(ChannelGroupVoiceSeatPresenter r1) {
            this.b = r1;
        }

        @Override // me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ long b(Object r3) {
            return q((SeatItem) r3);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((m) r1, (SeatItem) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return s(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, SeatItem r2) {
            r((m) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return s(r1, r2);
        }

        protected long q(@NotNull SeatItem r3) {
            Intrinsics.checkNotNullParameter(r3, "item");
            return r3.index;
        }

        protected void r(@NotNull m<SeatItem> r2, @NotNull SeatItem r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            r2.z(this.b);
        }

        @NotNull
        protected m<SeatItem> s(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_channel_group_room_seat_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…nel_group_room_seat_item)");
            T r6 = this.b.getMvpContext();
            Intrinsics.checkNotNullExpressionValue(r6, "mvpContext");
            return new m(r5, (com.yy.hiyo.channel.cbase.context.c) r6);
        }
    }

    public static final class c extends BaseItemBinder<g2, p<g2>> {
        final /* synthetic */ ChannelGroupVoiceSeatPresenter b;

        public static final class a implements n {
            final /* synthetic */ ChannelGroupVoiceSeatPresenter a;

            a(ChannelGroupVoiceSeatPresenter r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.plugins.general.seat.voiceseat.n
            public void I2(long r3) {
                ((ProfileCardPresenter) this.a.getPresenter(ProfileCardPresenter.class)).Af(r3, OpenProfileFrom.FROM_PUBLICSCREEN);
            }
        }

        c(ChannelGroupVoiceSeatPresenter r1) {
            this.b = r1;
        }

        @Override // me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ long b(Object r3) {
            return q((g2) r3);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((p) r1, (g2) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return s(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, g2 r2) {
            r((p) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return s(r1, r2);
        }

        protected long q(@NotNull g2 r3) {
            Intrinsics.checkNotNullParameter(r3, "item");
            return r3.a();
        }

        protected void r(@NotNull p<g2> r2, @NotNull g2 r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            r2.z(new a(this.b));
        }

        @NotNull
        protected p<g2> s(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_channel_wait_seat_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…t_channel_wait_seat_item)");
            T r6 = this.b.getMvpContext();
            Intrinsics.checkNotNullExpressionValue(r6, "mvpContext");
            return new p(r5, (com.yy.hiyo.channel.cbase.context.c) r6);
        }
    }

    static {
        R = new a(null);
    }

    public ChannelGroupVoiceSeatPresenter() {
        this.L = kotlin.k.b(new ChannelGroupVoiceSeatPresenter$mBinder$2(this));
        this.O = kotlin.k.b(new ChannelGroupVoiceSeatPresenter$groupPlayService$2(this));
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(m1.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(ITeamUpGameService::class.java)");
        this.P = (m1) r0;
        this.Q = new com.yy.hiyo.channel.plugins.general.seat.voiceseat.b(this);
    }

    public static /* synthetic */ void Tg(ChannelGroupVoiceSeatPresenter r0) {
        ah(r0);
    }

    public static /* synthetic */ void Ug(ChannelGroupVoiceSeatPresenter r0) {
        Zg(r0);
    }

    public static /* synthetic */ void Vg(ChannelGroupVoiceSeatPresenter r0, List r1) {
        hh(r0, r1);
    }

    private final void Wg() {
        com.yy.base.logger.m.l("ChannelGroupVoiceSeatPresenter", "bindObserver", new Object[0]);
        dh().d(getChannel().v3().a());
    }

    private final void Yg() {
        if (getChannel().v().entry == 23) goto L5;
        return;
    L5:
        if (getChannel().t().baseInfo.isFamily() == false) goto L7;
        return;
    L7:
        if (this.M == true) goto L12;
        com.yy.base.logger.m.l("ChannelGroupVoiceSeatPresenter", "firstUpMic", new Object[0]);
        this.M = true;
        ((IGeneralModulePresenter) getPresenter(IGeneralModulePresenter.class)).kf(new com.yy.hiyo.channel.plugins.general.seat.voiceseat.a(this));
        return;
    }

    private static final void Zg(final ChannelGroupVoiceSeatPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.channel.plugins.general.seat.voiceseat.c(r3), 1000);
    }

    private static final void ah(ChannelGroupVoiceSeatPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.getChannel().v3().G2();
    }

    private final SharedPreferences bh() {
        long r0 = com.yy.appbase.account.b.n();
        g1 r2 = g1.a;
        Context r3 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r3, "sApplicationContext");
        return r2.e(r3, "CHANNEL_GAME_GUIDE" + r0, 0);
    }

    private final o0 ch() {
        return (o0) this.O.getValue();
    }

    private final com.yy.base.event.kvo.helper.a dh() {
        return (com.yy.base.event.kvo.helper.a) this.L.getValue();
    }

    private final void eh(ChannelGroupVoiceSeatViewWrapper r3) {
        if (getChannel().s3().c4() == true) goto L5;
        return;
    L5:
        me.drakeet.multitype.f r4 = r3.F();
        if (r4 == null) goto L9;
        r4.w(g2.class, new c(this));
        return;
    }

    private final boolean gh() {
        return getChannel().t().baseInfo.isPrivate;
    }

    private static final void hh(ChannelGroupVoiceSeatPresenter r2, List r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.N == false) goto L14;
        Intrinsics.checkNotNullExpressionValue(r3, "t");
        if ((!r3.isEmpty()) == true) goto L7;
        return;
    L7:
        if (r2.getChannel().T2().W8() == true) goto L9;
        return;
    L9:
        if (r2.getChannel().t3().S1() == true) goto L11;
        return;
    L11:
        if (r2.gh() == true) goto L18;
        r2.N = false;
        r2.bh().edit().putBoolean("first_up_mic_game", false).apply();
        r2.ih();
        return;
    L18:
        return;
    }

    private final void ih() {
        com.yy.base.logger.m.l("ChannelGroupVoiceSeatPresenter", "openGameBoard", new Object[0]);
        BasePresenter r0 = getPresenter(GamePlayTabPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getPresenter(GamePlayTabPresenter::class.java)");
        GamePlayTabPresenter.Nf((GamePlayTabPresenter) r0, false, false, this.P.jA(e()), 3, null);
    }

    private final void jh() {
        com.yy.base.logger.m.l("ChannelGroupVoiceSeatPresenter", "unBindObserver", new Object[0]);
        dh().a();
    }

    private final void lh(ChannelGroupVoiceSeatViewWrapper r2) {
        if (getChannel().s3().c4() == true) goto L5;
        return;
    L5:
        r2.T(r.X0(ch().e9()));
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.component.seat.b If() {
        return Xg();
    }

    @NotNull
    protected ChannelGroupVoiceSeatViewWrapper Xg() {
        T r1 = getMvpContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext");
        ChannelGroupVoiceSeatViewWrapper r0 = new ChannelGroupVoiceSeatViewWrapper((com.yy.hiyo.channel.cbase.context.c) r1, this);
        r0.L(this);
        me.drakeet.multitype.f r2 = r0.B();
        if (r2 == null) goto L5;
        r2.w(SeatItem.class, new b(this));
    L5:
        eh(r0);
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.mvp.base.j.a
    public /* bridge */ /* synthetic */ void h0(q r1) {
        mg(r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<?> r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.mo751if(r4);
        com.yy.base.logger.m.l("ChannelGroupVoiceSeatPresenter", "onInit", new Object[0]);
        this.N = bh().getBoolean("first_up_mic_game", true);
        Wg();
        U8().j(r4.G2(), this.Q);
        if (getChannel().s3().c4() == false) goto L6;
        ch().tg();
        return;
    }

    public final void kh(@Nullable List<? extends com.yy.hiyo.channel.base.bean.m1> r9) {
        if (r9 != null) goto L5;
    L7:
        boolean r2 = false;
    L9:
        if (r2 == false) goto L20;
        com.yy.hiyo.channel.base.bean.m1 r3 = r9.get(0);
        if (r3 != null) goto L13;
    L15:
        boolean r4 = false;
    L16:
        if (r4 == false) goto L20;
        T r1 = this.w;
        if (r1 == 0) goto L28;
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.general.seat.voiceseat.ChannelGroupVoiceSeatViewWrapper");
        ((ChannelGroupVoiceSeatViewWrapper) r1).P(true ^ getChannel().s3().c4(), r9.size());
        return;
    L28:
        return;
    L13:
        if (r3.b != com.yy.appbase.account.b.n()) goto L15;
        r4 = true;
    L20:
        T r0 = this.w;
        if (r0 == 0) goto L30;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.general.seat.voiceseat.ChannelGroupVoiceSeatViewWrapper");
        ChannelGroupVoiceSeatViewWrapper r5 = (ChannelGroupVoiceSeatViewWrapper) r0;
        if (r9 == null) goto L25;
        int r10 = r9.size();
    L26:
        r5.P(false, r10);
        return;
    L25:
        r10 = 0;
        goto L26
    L30:
        return;
    L5:
        if (r9.size() != 1) goto L7;
        r2 = true;
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    public void mg(@Nullable q r1) {
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.logger.m.l("ChannelGroupVoiceSeatPresenter", "onDestroy", new Object[0]);
        jh();
        ((SeatPresenter) getPresenter(SeatPresenter.class)).U8().o(this.Q);
        ch().U9();
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @KvoMethodAnnotation(name = "kvo_channel_group_check_role", sourceClass = GroupPlayData.class)
    public final void updatePlayPannel(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == false) goto L5;
        return;
    L5:
        Boolean r3 = (Boolean) r2.o();
        if (r3 != null) goto L8;
        return;
    L8:
        if (r3.booleanValue() == false) goto L12;
        Yg();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_channel_group_wait_seat_list", sourceClass = GroupPlayData.class)
    public final void updateWaitSeat(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == false) goto L5;
        return;
    L5:
        T r3 = this.w;
        if (r3 == 0) goto L9;
        Intrinsics.checkNotNullExpressionValue(r3, "mSeatViewWrapper");
        lh((ChannelGroupVoiceSeatViewWrapper) r3);
        return;
    }
}
