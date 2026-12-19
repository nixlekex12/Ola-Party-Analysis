package com.duowan.hiyo.dress.innner.business.preview;

import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
final class DressPreviewWindow$setupView$3 extends Lambda implements Function1<YYTextView, Unit> {
    final /* synthetic */ DressPreviewWindow this$0;

    DressPreviewWindow$setupView$3(DressPreviewWindow r1) {
        this.this$0 = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(YYTextView r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull YYTextView r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        DressPreviewWindow.Cc(this.this$0);
    }
}
