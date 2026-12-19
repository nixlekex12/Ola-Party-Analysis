package com.yy.hiyo.channel.plugins.voiceroom.plugin.normal;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.holder.b;
import com.yy.hiyo.channel.component.seat.seatview.h;
import com.yy.hiyo.channel.plugins.voiceroom.base.AbsRoomSeatPresenter;

/* JADX INFO: loaded from: classes7.dex */
public class VoiceRoomSeatPresenter extends AbsRoomSeatPresenter<h> {

    class a extends b<SeatItem, com.yy.hiyo.channel.component.seat.holder.h<SeatItem>> {
        final /* synthetic */ VoiceRoomSeatPresenter b;

        a(VoiceRoomSeatPresenter r1) {
            this.b = r1;
        }

        @Override // com.yy.hiyo.channel.component.seat.holder.b, me.drakeet.multitype.d
        protected /* bridge */ /* synthetic */ long b(@NonNull Object r3) {
            return q((SeatItem) r3);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        protected /* bridge */ /* synthetic */ void d(@NonNull RecyclerView.a0 r1, @NonNull Object r2) {
            r((com.yy.hiyo.channel.component.seat.holder.h) r1, (SeatItem) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return s(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        protected /* bridge */ /* synthetic */ void l(@NonNull BaseItemBinder.ViewHolder r1, @NonNull Object r2) {
            r((com.yy.hiyo.channel.component.seat.holder.h) r1, (SeatItem) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return s(r1, r2);
        }

        @Override // com.yy.hiyo.channel.component.seat.holder.b
        protected long q(@NonNull SeatItem r3) {
            return r3.index;
        }

        protected void r(@NonNull com.yy.hiyo.channel.component.seat.holder.h r1, @NonNull SeatItem r2) {
            super.l(r1, r2);
            r1.d0(this.b.getRoomId());
            r1.c0(this.b);
        }

        @NonNull
        protected com.yy.hiyo.channel.component.seat.holder.h s(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new com.yy.hiyo.channel.component.seat.holder.h(k(r3, r4, R.layout.voice_room_stage_item_channel), (c) this.b.getMvpContext());
        }
    }

    public VoiceRoomSeatPresenter() {
    }

    public static /* synthetic */ void Tg(com.yy.base.callback.a r0, w1 r1) {
        Vg(r0, r1);
    }

    private static /* synthetic */ void Vg(com.yy.base.callback.a r0, w1 r1) {
        if (r0 == null) goto L5;
        r0.onResponse(r1);
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    protected /* bridge */ /* synthetic */ com.yy.hiyo.channel.component.seat.b If() {
        return Ug();
    }

    protected h Ug() {
        h r0 = new h();
        r0.i().w(SeatItem.class, new a(this));
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.component.seat.k.a
    public boolean a9(int r2, final com.yy.base.callback.a<w1> r3) {
        return super.a9(r2, new com.yy.hiyo.channel.plugins.voiceroom.plugin.normal.a(r3));
    }
}
