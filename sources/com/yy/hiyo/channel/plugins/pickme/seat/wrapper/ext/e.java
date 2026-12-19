package com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext;

import android.view.View;
import com.live.party.R;
import com.yy.hiyo.channel.base.bean.g;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.j;
import com.yy.hiyo.channel.plugins.pickme.seat.wrapper.PickMeSeatItem;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class e {

    @NotNull
    private final com.yy.hiyo.channel.plugins.pickme.ui.callback.d a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.pickme.seat.wrapper.d b;

    @NotNull
    private final a c;

    public static final class a implements com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a {
        final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a a;

        a(com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.seat.k.a
        public /* synthetic */ void Sc(SeatItem r1, int r2, View r3) {
            j.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.callback.b
        public void T9(long r2, @Nullable String r4, @Nullable g r5) {
            this.a.T9(r2, r4, r5);
        }

        @Override // com.yy.hiyo.channel.component.seat.k.a
        public void a1(@Nullable SeatItem r2) {
            this.a.a1(r2);
            if ((r2 instanceof PickMeSeatItem) == true) goto L5;
            return;
        L5:
            if (((PickMeSeatItem) r2).isVipSeat() == false) goto L9;
            this.a.oa();
            return;
        }

        @Override // com.yy.hiyo.channel.component.seat.k.a
        public boolean a9(int r2, @Nullable com.yy.base.callback.a<w1> r3) {
            return this.a.a9(r2, r3);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a
        @NotNull
        public String e() {
            return this.a.e();
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a
        public long i9() {
            return this.a.i9();
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a
        public void m8(@Nullable SeatItem r1) {
            com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a.C1621a.a(this, r1);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a
        public void oa() {
            com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a.C1621a.b(this);
        }

        @Override // com.yy.hiyo.channel.component.seat.k.a
        public boolean uc(@Nullable SeatItem r2) {
            this.a.m8(r2);
            return true;
        }
    }

    public e(@NotNull YYPlaceHolderView r2, @NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3, @NotNull com.yy.hiyo.channel.plugins.pickme.ui.callback.d r4, @NotNull com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a r5) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r4, "onPickMeHolderCallback");
        Intrinsics.checkNotNullParameter(r5, "listener");
        this.a = r4;
        this.c = new a(r5);
        View r6 = View.inflate(r3.getContext(), R.layout.voice_room_stage_pickme_item_channel, null);
        Intrinsics.checkNotNullExpressionValue(r6, "view");
        r2.c(r6);
        this.b = new com.yy.hiyo.channel.plugins.pickme.seat.wrapper.d(r6, r3);
    }

    @NotNull
    public final com.yy.hiyo.channel.plugins.pickme.seat.wrapper.d a() {
        return this.b;
    }

    public final boolean b() {
        View r0 = this.b.itemView;
        Intrinsics.checkNotNullExpressionValue(r0, "mItemHolder.itemView");
        if (r0.getVisibility() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        PickMeSeatItem r0 = (PickMeSeatItem) this.b.getData();
        if (r0 != null) goto L5;
        return;
    L5:
        this.b.P0(r0);
    }

    public final void d(@NotNull PickMeSeatItem r7) {
        Intrinsics.checkNotNullParameter(r7, "item");
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.d r0 = this.b;
        if (this.c.i9() > 0) goto L5;
    L7:
        boolean r1 = false;
    L8:
        r0.S0(r1);
        this.b.Q0(this.a);
        this.b.P0(r7);
        this.b.d0(this.c.e());
        this.b.c0(this.c);
        return;
    L5:
        if (r7.uid != this.c.i9()) goto L7;
        r1 = true;
        goto L8
    }

    public final void e() {
        View r0 = this.b.itemView;
        Intrinsics.checkNotNullExpressionValue(r0, "mItemHolder.itemView");
        k.Y(r0);
    }
}
