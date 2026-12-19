package com.yy.hiyo.channel.plugins.radio.lunmic.seat;

import android.content.Context;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter;
import com.yy.hiyo.channel.plugins.radio.seat.view.RadioVideoSeatView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends RadioVideoSeatView {
    private int L;

    public a(@NotNull Context r2, @NotNull com.yy.hiyo.channel.plugins.radio.seat.warpper.b r3, @NotNull RadioSeatPresenter.f r4, @NotNull j r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "wrapperHandler");
        Intrinsics.checkNotNullParameter(r4, "listener");
        Intrinsics.checkNotNullParameter(r5, "channel");
        super(r2, r3, r4, r5);
        this.L = CommonExtensionsKt.d(130).intValue();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.view.RadioVideoSeatView
    protected boolean Q0() {
        return true;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.view.RadioVideoSeatView
    protected int getRootViewMaxWidth() {
        return this.L;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.view.RadioVideoSeatView, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.view.RadioVideoSeatView
    public boolean n1() {
        return false;
    }
}
