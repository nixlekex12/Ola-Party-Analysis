package com.yy.hiyo.channel.plugins.radio.star;

import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.mvp.base.callback.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
final class StarEntryView$startUpgradeAnim$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ StarEntryVM $vm;
    final /* synthetic */ StarEntryView this$0;

    StarEntryView$startUpgradeAnim$1(StarEntryView r1, StarEntryVM r2) {
        this.this$0 = r1;
        this.$vm = r2;
        super(0);
    }

    public static /* synthetic */ void a(StarEntryView r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(StarEntryView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        RecycleImageView r0 = StarEntryView.A(r2).f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.upgradeIcon");
        com.yy.weight.extensions.k.E(r0);
        com.yy.weight.extensions.k.E(r2);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        RecycleImageView r0 = StarEntryView.A(this.this$0).f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.upgradeIcon");
        com.yy.weight.extensions.k.Y(r0);
        final StarEntryView r1 = this.this$0;
        r1.postDelayed(n.f(this.$vm, new k(r1)), 3000);
    }
}
