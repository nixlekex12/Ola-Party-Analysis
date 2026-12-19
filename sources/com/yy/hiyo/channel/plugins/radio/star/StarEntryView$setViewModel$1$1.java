package com.yy.hiyo.channel.plugins.radio.star;

import com.yy.hiyo.mvp.base.callback.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
final class StarEntryView$setViewModel$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ StarEntryVM $vm;
    final /* synthetic */ StarEntryView this$0;

    StarEntryView$setViewModel$1$1(StarEntryVM r1, StarEntryView r2) {
        this.$vm = r1;
        this.this$0 = r2;
        super(0);
    }

    public static /* synthetic */ void a(StarEntryView r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(final StarEntryView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        StarEntryView.C(r1, new StarEntryView$setViewModel$1$1$2$1(r1));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        com.yy.appbase.safelivedata.a<com.yy.appbase.eventobserver.a<Boolean>> r0 = this.$vm.mf();
        com.yy.hiyo.mvp.base.i r1 = this.$vm.mo770getLifeCycleOwner();
        final StarEntryView r4 = this.this$0;
        final StarEntryVM r5 = this.$vm;
        r0.j(r1, new com.yy.appbase.eventobserver.b(new AnonymousClass1(r4, r5)));
        final StarEntryView r2 = this.this$0;
        r2.postDelayed(n.f(this.$vm, new j(r2)), 3000);
    }
}
