package com.yy.hiyo.festival.seat;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.holder.h;
import com.yy.hiyo.channel.plugins.voiceroom.base.AbsRoomSeatPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class FestivalSeatPresenter extends AbsRoomSeatPresenter<d> {

    @NotNull
    public static final a M = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a L;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.channel.component.seat.holder.b<SeatItem, h<SeatItem>> {
        final /* synthetic */ int b;
        final /* synthetic */ FestivalSeatPresenter c;

        b(int r1, FestivalSeatPresenter r2) {
            this.b = r1;
            this.c = r2;
        }

        @Override // com.yy.hiyo.channel.component.seat.holder.b, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ long b(Object r3) {
            return q((SeatItem) r3);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((h) r1, (SeatItem) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return s(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, Object r2) {
            r((h) r1, (SeatItem) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return s(r1, r2);
        }

        @Override // com.yy.hiyo.channel.component.seat.holder.b
        protected long q(@NotNull SeatItem r3) {
            Intrinsics.checkNotNullParameter(r3, "item");
            return r3.index;
        }

        protected void r(@NotNull h<SeatItem> r2, @NotNull SeatItem r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            r2.d0(this.c.getRoomId());
            r2.c0(this.c);
        }

        @NotNull
        protected com.yy.hiyo.festival.seat.a s(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, this.b);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater, parent, layout)");
            T r6 = this.c.getMvpContext();
            Intrinsics.checkNotNullExpressionValue(r6, "mvpContext");
            return new com.yy.hiyo.festival.seat.a(r5, (com.yy.hiyo.channel.cbase.context.c) r6);
        }
    }

    static {
        M = new a(null);
    }

    public FestivalSeatPresenter() {
        this.L = new com.yy.base.event.kvo.helper.a(this);
    }

    private final BaseItemBinder<SeatItem, h<SeatItem>> Ug() {
        return new b(R.layout.festival_seat_item_channel, this);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        this.L.d(getChannel().T2().g6());
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    @NotNull
    protected List<SeatItem> Hf(@Nullable List<m1> r4) {
        Intrinsics.e(r4);
        ArrayList r0 = new ArrayList(r4.size());
        Iterator<m1> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        m1 r1 = r5.next();
        SeatItem r2 = new SeatItem();
        dg(r2, r1);
        r0.add(r2);
        goto L4
    L6:
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.component.seat.b If() {
        return Tg();
    }

    @Nullable
    protected d Tg() {
        T r1 = getMvpContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext");
        d r0 = new d((com.yy.hiyo.channel.cbase.context.c) r1, this);
        f r2 = r0.i();
        if (r2 == null) goto L5;
        r2.w(SeatItem.class, Ug());
    L5:
        return r0;
    }

    public final int Vg() {
        return ((w0.i() / 360) * CrashConfig.DEFAULT_MAX_NO_OF_LINES) - w0.d(50.0f);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.L.a();
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        super.ta(r4);
        ViewGroup.LayoutParams r0 = r4.getLayoutParams();
        if ((r0 instanceof ConstraintLayout.LayoutParams) == false) goto L6;
        int r2 = Vg();
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r0)).topMargin = r2;
        r4.setLayoutParams(r0);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_seat_pattern", sourceClass = SeatData.class)
    public final void updateSeatChange(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        m.l("FestivalSeatPresenter", "onReceive UriSeatPattern", new Object[0]);
        if (this.w == 0) goto L6;
        m.l("FestivalSeatPresenter", "UriSeatPattern and updateSeatPattern", new Object[0]);
        T r5 = this.w;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.festival.seat.FestivalSeatViewWrapper");
        ((d) r5).s();
        return;
    }
}
