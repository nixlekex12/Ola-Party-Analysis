package com.yy.hiyo.channel.plugins.general.seat.gamevoiceseat;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.mvp.base.h;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelGameVoiceSeatPresenter extends SeatPresenter<d> {

    @NotNull
    public static final a M = null;

    @NotNull
    private final u<List<SeatItem>> L;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends BaseItemBinder<SeatItem, f<SeatItem>> {
        final /* synthetic */ ChannelGameVoiceSeatPresenter b;

        b(ChannelGameVoiceSeatPresenter r1) {
            this.b = r1;
        }

        @Override // me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ long b(Object r3) {
            return q((SeatItem) r3);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((f) r1, (SeatItem) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return s(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, SeatItem r2) {
            r((f) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return s(r1, r2);
        }

        protected long q(@NotNull SeatItem r3) {
            Intrinsics.checkNotNullParameter(r3, "item");
            return r3.index;
        }

        protected void r(@NotNull f<SeatItem> r2, @NotNull SeatItem r3) {
            Intrinsics.checkNotNullParameter(r2, "holderGame");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            r2.w(this.b);
        }

        @NotNull
        protected f<SeatItem> s(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_channel_group_room_game_seat_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…roup_room_game_seat_item)");
            T r6 = this.b.getMvpContext();
            Intrinsics.checkNotNullExpressionValue(r6, "mvpContext");
            return new f(r5, (com.yy.hiyo.channel.cbase.context.c) r6);
        }
    }

    static {
        M = new a(null);
    }

    public ChannelGameVoiceSeatPresenter() {
        this.L = new com.yy.hiyo.channel.plugins.general.seat.gamevoiceseat.a();
    }

    public static /* synthetic */ void Tg(List r0) {
        Vg(r0);
    }

    private static final void Vg(List r0) {
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.component.seat.b If() {
        return Ug();
    }

    @NotNull
    protected d Ug() {
        T r1 = getMvpContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext");
        d r0 = new d((com.yy.hiyo.channel.cbase.context.c) r1, this);
        r0.o(this);
        me.drakeet.multitype.f r2 = r0.n();
        if (r2 == null) goto L5;
        r2.w(SeatItem.class, new b(this));
    L5:
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.mvp.base.j.a
    public /* bridge */ /* synthetic */ void h0(q r1) {
        mg(r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@Nullable com.yy.hiyo.channel.cbase.context.c<?> r2) {
        super.mo751if(r2);
        U8().k(this.L);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    public void mg(@Nullable q r1) {
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
