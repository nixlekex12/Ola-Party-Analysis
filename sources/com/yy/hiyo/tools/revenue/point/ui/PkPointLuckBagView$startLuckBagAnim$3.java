package com.yy.hiyo.tools.revenue.point.ui;

import android.view.View;
import com.yy.hiyo.mvp.base.x;
import com.yy.hiyo.tools.revenue.point.GrabResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class PkPointLuckBagView$startLuckBagAnim$3 extends Lambda implements Function2<View, Function1<? super GrabResult, ? extends Unit>, Unit> {
    final /* synthetic */ com.yy.hiyo.tools.revenue.point.c $collector;
    final /* synthetic */ x $owner;

    PkPointLuckBagView$startLuckBagAnim$3(com.yy.hiyo.tools.revenue.point.c r1, x r2) {
        this.$collector = r1;
        this.$owner = r2;
        super(2);
    }

    public static /* synthetic */ void a(Function1 r0, GrabResult r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(Function1 r1, GrabResult r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.invoke(r2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(View r1, Function1<? super GrabResult, ? extends Unit> r2) {
        invoke2(r1, r2);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull View r3, @NotNull final Function1<? super GrabResult, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(r4, "callback");
        this.$collector.Y0().j(this.$owner, new i(r4));
    }
}
