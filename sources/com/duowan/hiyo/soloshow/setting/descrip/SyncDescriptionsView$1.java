package com.duowan.hiyo.soloshow.setting.descrip;

import com.yy.base.memoryrecycle.views.YYImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
final class SyncDescriptionsView$1 extends Lambda implements Function1<YYImageView, Unit> {
    final /* synthetic */ d this$0;

    SyncDescriptionsView$1(d r1) {
        this.this$0 = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(YYImageView r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull YYImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        d.S(this.this$0).close();
    }
}
