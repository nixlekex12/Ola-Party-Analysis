package com.yy.hiyo.channel.plugins.base;

import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
final class RoomProxyPresenter$initBottomProxy$1$clickMore$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ RoomProxyPresenter this$0;

    RoomProxyPresenter$initBottomProxy$1$clickMore$1(RoomProxyPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((BottomPresenter) this.this$0.getPresenter(BottomPresenter.class)).Mi(true, false);
    }
}
