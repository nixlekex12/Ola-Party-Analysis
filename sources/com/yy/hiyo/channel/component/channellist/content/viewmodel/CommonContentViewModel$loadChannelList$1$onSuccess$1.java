package com.yy.hiyo.channel.component.channellist.content.viewmodel;

import com.yy.hiyo.channel.base.bean.p;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class CommonContentViewModel$loadChannelList$1$onSuccess$1 extends Lambda implements Function1<p, Unit> {
    final /* synthetic */ List<Integer> $limitCounts;
    final /* synthetic */ List<Integer> $totalCounts;
    final /* synthetic */ CommonContentViewModel this$0;

    CommonContentViewModel$loadChannelList$1$onSuccess$1(CommonContentViewModel r1, List<Integer> r2, List<Integer> r3) {
        this.this$0 = r1;
        this.$totalCounts = r2;
        this.$limitCounts = r3;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(p r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull p r4) {
        Intrinsics.checkNotNullParameter(r4, "it");
        CommonContentViewModel.Xe(this.this$0, r4, this.$totalCounts, this.$limitCounts);
    }
}
