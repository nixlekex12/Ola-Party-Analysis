package com.yy.hiyo.channel.plugins.radio.lunmic.seat;

import android.content.Context;
import android.view.View;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter;
import com.yy.hiyo.channel.plugins.radio.seat.view.RadioVideoSeatView;
import com.yy.hiyo.channel.plugins.radio.seat.warpper.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends g {

    @NotNull
    private final LoopMicSeatPresenter k;

    @NotNull
    private final RadioPage l;
    private boolean m;

    public b(@NotNull RadioSeatPresenter.f r8, @NotNull e0 r9, @NotNull LoopMicSeatPresenter r10, @NotNull RadioSeatPresenter.e r11, @NotNull RadioPage r12) {
        Intrinsics.checkNotNullParameter(r8, "listener");
        Intrinsics.checkNotNullParameter(r9, "channel");
        Intrinsics.checkNotNullParameter(r10, "presenter");
        Intrinsics.checkNotNullParameter(r11, "showEndPageListener");
        Intrinsics.checkNotNullParameter(r12, "page");
        super(r8, r9, r10, r11, r12.u());
        this.k = r10;
        this.l = r12;
    }

    public final void B(boolean r2) {
        this.m = r2;
        if (r2 == false) goto L7;
        RadioVideoSeatView r3 = this.c;
        if (r3 == null) goto L12;
        boolean r0 = true;
    L10:
        r3.setRootLayoutVisible(r0);
        return;
    L12:
        return;
    L7:
        r3 = this.c;
        if (r3 == null) goto L13;
        r0 = false;
        goto L10
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a, com.yy.hiyo.channel.plugins.radio.seat.warpper.b
    public long c() {
        e0 r0 = this.b;
        if (r0 == null) goto L11;
        h1 r1 = r0.T2();
        if (r1 == null) goto L11;
        SeatData r2 = r1.g6();
        if (r2 == null) goto L11;
        m1 r3 = r2.getSeatByIndex(1);
        if (r3 == null) goto L11;
        return r3.b;
    L11:
        return 0;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.g
    @NotNull
    protected RadioVideoSeatView u(@Nullable Context r5) {
        Intrinsics.e(r5);
        RadioSeatPresenter.f r1 = this.d;
        Intrinsics.checkNotNullExpressionValue(r1, "mListener");
        e0 r2 = this.b;
        Intrinsics.checkNotNullExpressionValue(r2, "mChannel");
        a r0 = new a(r5, this, r1, r2);
        r0.setRootLayoutVisible(this.m);
        return r0;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.g
    @Nullable
    public View v() {
        return this.l.i0();
    }
}
