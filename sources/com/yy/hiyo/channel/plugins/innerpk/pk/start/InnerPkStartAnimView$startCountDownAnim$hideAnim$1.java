package com.yy.hiyo.channel.plugins.innerpk.pk.start;

import android.view.View;
import androidx.core.view.ViewCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class InnerPkStartAnimView$startCountDownAnim$hideAnim$1 extends Lambda implements Function2<View, Function0<? extends Unit>, Unit> {
    public static final InnerPkStartAnimView$startCountDownAnim$hideAnim$1 INSTANCE = null;

    static {
        INSTANCE = new InnerPkStartAnimView$startCountDownAnim$hideAnim$1();
    }

    InnerPkStartAnimView$startCountDownAnim$hideAnim$1() {
        super(2);
    }

    public static /* synthetic */ void a(Function0 r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(View r1, Function0<? extends Unit> r2) {
        invoke2(r1, r2);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull View r3, @NotNull final Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "target");
        Intrinsics.checkNotNullParameter(r4, "onEnd");
        ViewCompat.e(r3).g(1.4f).h(1.4f).b(0.0f).m(200).i(300).r(new c(r4)).o();
    }
}
