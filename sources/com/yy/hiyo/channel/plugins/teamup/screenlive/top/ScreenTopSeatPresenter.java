package com.yy.hiyo.channel.plugins.teamup.screenlive.top;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.bean.TeamUpSeatConfig;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.voiceroom.base.AbsRoomSeatPresenter;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ScreenTopSeatPresenter extends AbsRoomSeatPresenter<com.yy.hiyo.channel.component.seat.b> {

    @NotNull
    private final com.yy.base.event.kvo.helper.a L;

    public static final class a extends BaseItemBinder<SeatItem, com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat.d> {
        final /* synthetic */ ScreenTopSeatPresenter b;

        a(ScreenTopSeatPresenter r1) {
            this.b = r1;
        }

        @Override // me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ long b(Object r3) {
            return q((SeatItem) r3);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat.d) r1, (SeatItem) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return s(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, SeatItem r2) {
            r((com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat.d) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return s(r1, r2);
        }

        protected long q(@NotNull SeatItem r3) {
            Intrinsics.checkNotNullParameter(r3, "item");
            return r3.index;
        }

        protected void r(@NotNull com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat.d r2, @NotNull SeatItem r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            r2.C(this.b.getRoomId());
            r2.B(this.b);
        }

        @NotNull
        protected com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat.d s(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            return new com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat.d(k(r3, r4, R.layout.assistgame_seat_style1_item), (com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext());
        }
    }

    public ScreenTopSeatPresenter() {
        this.L = new com.yy.base.event.kvo.helper.a(this);
    }

    private final com.yy.hiyo.channel.component.seat.b Tg() {
        f r0 = new f();
        r0.a().w(SeatItem.class, new a(this));
        return r0;
    }

    private final String Ug() {
        String r0 = getChannel().R2().yf().getPluginId();
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    private final void Vg() {
        m.l("ScreenTopSeatPresenter", "requestGidSeatConfig", new Object[0]);
        this.L.a();
        TeamUpSeatConfig r1 = ((m1) ServiceManagerProxy.getService(m1.class)).nb(Ug());
        if (r1.getCount() == (-1)) goto L5;
        Wg(r1.getGid(), r1.getCount());
        return;
    L5:
        this.L.d(r1);
        ((m1) ServiceManagerProxy.getService(m1.class)).o3(r1);
    }

    private final void Wg(String r4, int r5) {
        m.l("ScreenTopSeatPresenter", "updateSeatCount gid:" + r4 + " count:" + r5, new Object[0]);
        if (Intrinsics.c(r4, Ug()) == true) goto L5;
        return;
    L5:
        T r6 = this.w;
        if ((r6 instanceof f) == false) goto L8;
        f r7 = (f) r6;
    L9:
        if (r7 == null) goto L12;
        r7.c(r5);
        return;
    L12:
        return;
    L8:
        r7 = null;
        goto L9
    }

    @KvoMethodAnnotation(name = "kvo_gid_seat_count", sourceClass = TeamUpSeatConfig.class, thread = 1)
    private final void updateSeatConfig(com.yy.base.event.kvo.b r3) {
        com.yy.base.event.kvo.e r4 = r3.t();
        Intrinsics.checkNotNullExpressionValue(r4, "event.source()");
        TeamUpSeatConfig r5 = (TeamUpSeatConfig) r4;
        if (r5.getCount() == (-1)) goto L6;
        Wg(r5.getGid(), r5.getCount());
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    @NotNull
    protected com.yy.hiyo.channel.component.seat.b If() {
        return Tg();
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@Nullable com.yy.hiyo.channel.cbase.context.c<?> r2) {
        super.mo751if(r2);
        com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat.e.c(((a1.f().m() - w0.d(39.0f)) - (com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat.e.b() * 8)) / 9);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.L.a();
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        super.ta(r2);
        Vg();
    }
}
