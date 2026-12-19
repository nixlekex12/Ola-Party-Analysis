package com.yy.hiyo.channel.component.channellist.content.layout;

import com.yy.hiyo.channel.base.bean.GangUpRecommendInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class AcrossRecommendContentLayout$1$1 extends Lambda implements Function1<GangUpRecommendInfo, Unit> {
    final /* synthetic */ a this$0;

    AcrossRecommendContentLayout$1$1(a r1) {
        this.this$0 = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(GangUpRecommendInfo r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull GangUpRecommendInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        a.u3(this.this$0, r2.getId());
    }
}
