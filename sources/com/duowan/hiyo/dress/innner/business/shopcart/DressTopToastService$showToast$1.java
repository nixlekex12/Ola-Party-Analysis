package com.duowan.hiyo.dress.innner.business.shopcart;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
final class DressTopToastService$showToast$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ DressTopToastLayout $layout;
    final /* synthetic */ DressTopToastService this$0;

    DressTopToastService$showToast$1(DressTopToastService r1, DressTopToastLayout r2) {
        this.this$0 = r1;
        this.$layout = r2;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        DressTopToastService.b(this.this$0).k2().t(this.$layout);
    }
}
