package com.duowan.hiyo.dress.innner.service;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes2.dex */
final class DressDataService$getTabs$2$1 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ Function1<List<? extends g>, Unit> $callback;
    final /* synthetic */ DressMallCategoryData $data;
    final /* synthetic */ c $id;
    final /* synthetic */ Ref$IntRef $reqCount;
    final /* synthetic */ List<g> $tabs;
    final /* synthetic */ DressDataService this$0;

    /* JADX WARN: Multi-variable type inference failed */
    DressDataService$getTabs$2$1(Ref$IntRef r1, DressDataService r2, c r3, DressMallCategoryData r4, List<g> r5, Function1<? super List<? extends g>, Unit> r6) {
        this.$reqCount = r1;
        this.this$0 = r2;
        this.$id = r3;
        this.$data = r4;
        this.$tabs = r5;
        this.$callback = r6;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer r1) {
        invoke(r1.intValue());
        return Unit.a;
    }

    public final void invoke(int r3) {
        this.$reqCount.element--;
        g r4 = DressDataService.d(this.this$0, this.$id, this.$data);
        if (r4 == null) goto L6;
        this.$tabs.add(r4);
    L6:
        if (this.$reqCount.element != 0) goto L9;
        this.$callback.invoke(this.$tabs);
        return;
    }
}
