package com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext;

import android.view.View;
import com.live.party.R;
import com.yy.hiyo.channel.plugins.pickme.seat.wrapper.PickMeSeatItem;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    private final com.yy.hiyo.channel.plugins.pickme.ui.callback.d a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a b;

    @NotNull
    private final com.yy.hiyo.channel.plugins.pickme.seat.wrapper.d c;

    public b(@NotNull YYPlaceHolderView r2, @NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3, @NotNull com.yy.hiyo.channel.plugins.pickme.ui.callback.d r4, @NotNull com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a r5) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r4, "onPickMeHolderCallback");
        Intrinsics.checkNotNullParameter(r5, "seatItemListener");
        this.a = r4;
        this.b = r5;
        View r6 = View.inflate(r3.getContext(), R.layout.voice_room_stage_pickme_item_channel, null);
        Intrinsics.checkNotNullExpressionValue(r6, "view");
        r2.c(r6);
        this.c = new com.yy.hiyo.channel.plugins.pickme.seat.wrapper.d(r6, r3);
    }

    @NotNull
    public final com.yy.hiyo.channel.plugins.pickme.seat.wrapper.d a() {
        return this.c;
    }

    public final boolean b() {
        View r0 = this.c.itemView;
        Intrinsics.checkNotNullExpressionValue(r0, "mItemHolder.itemView");
        if (r0.getVisibility() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        PickMeSeatItem r0 = (PickMeSeatItem) this.c.getData();
        if (r0 != null) goto L5;
        return;
    L5:
        this.c.P0(r0);
    }

    public final void d(@NotNull PickMeSeatItem r7) {
        Intrinsics.checkNotNullParameter(r7, "item");
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.d r0 = this.c;
        if (this.b.i9() > 0) goto L5;
    L7:
        boolean r1 = false;
    L8:
        r0.S0(r1);
        this.c.Q0(this.a);
        this.c.P0(r7);
        this.c.d0(this.b.e());
        this.c.c0(this.b);
        return;
    L5:
        if (r7.uid != this.b.i9()) goto L7;
        r1 = true;
        goto L8
    }

    public final void e() {
        View r0 = this.c.itemView;
        Intrinsics.checkNotNullExpressionValue(r0, "mItemHolder.itemView");
        k.E(r0);
    }

    public final void f() {
        View r0 = this.c.itemView;
        Intrinsics.checkNotNullExpressionValue(r0, "mItemHolder.itemView");
        k.Y(r0);
    }
}
