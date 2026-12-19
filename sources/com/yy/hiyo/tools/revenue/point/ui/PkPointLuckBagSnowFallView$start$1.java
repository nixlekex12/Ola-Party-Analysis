package com.yy.hiyo.tools.revenue.point.ui;

import android.content.Context;
import android.view.View;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.hiyo.tools.revenue.point.GrabResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
final class PkPointLuckBagSnowFallView$start$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function2<View, Function1<? super GrabResult, Unit>, Unit> $onGrab;
    final /* synthetic */ PkPointLuckBagSnowFallView this$0;

    /* JADX WARN: Multi-variable type inference failed */
    PkPointLuckBagSnowFallView$start$1(PkPointLuckBagSnowFallView r1, Function2<? super View, ? super Function1<? super GrabResult, Unit>, Unit> r2) {
        this.this$0 = r1;
        this.$onGrab = r2;
        super(0);
    }

    public static /* synthetic */ void a(Function2 r0, PkPointLuckBagSnowFallView r1, View r2) {
        invoke$lambda$0(r0, r1, r2);
    }

    private static final void invoke$lambda$0(Function2 r3, final PkPointLuckBagSnowFallView r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "$onGrab");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        final int[] r0 = new int[2];
        a1.f().l(r5, true, r0);
        Intrinsics.checkNotNullExpressionValue(r5, "view");
        r3.invoke(r5, new PkPointLuckBagSnowFallView$start$1$1$1(r4, r0));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        if ((!PkPointLuckBagSnowFallView.gc(this.this$0).isEmpty()) == false) goto L5;
        PkSnowFallItemView r0 = (PkSnowFallItemView) PkPointLuckBagSnowFallView.gc(this.this$0).pop();
    L6:
        r0.r(true);
        r0.setAlpha(1.0f);
        float r2 = 64;
        this.this$0.addView(r0, w0.d(r2), w0.d(r2));
        final Function2<View, Function1<? super GrabResult, Unit>, Unit> r1 = this.$onGrab;
        final PkPointLuckBagSnowFallView r3 = this.this$0;
        r0.setOnClickListener(new d(r1, r3));
        final PkPointLuckBagSnowFallView r4 = this.this$0;
        r0.t(new AnonymousClass2(r4));
        return;
    L5:
        Context r5 = this.this$0.getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        r0 = new PkSnowFallItemView(true, r5, null, 0, 12, null);
        goto L6
    }
}
