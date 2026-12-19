package com.yy.hiyo.cactivity.create;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.e3;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class ActivityCreateWindow_AwardKt$showDialogView$dismiss$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ FrameLayout $frameLayout;
    final /* synthetic */ ViewGroup $layer;

    ActivityCreateWindow_AwardKt$showDialogView$dismiss$1(FrameLayout r1, ViewGroup r2) {
        this.$frameLayout = r1;
        this.$layer = r2;
        super(0);
    }

    public static /* synthetic */ void a(ViewGroup r0, FrameLayout r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(ViewGroup r1, FrameLayout r2) {
        Intrinsics.checkNotNullParameter(r2, "$frameLayout");
        r1.removeView(r2);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        e3 r0 = ViewCompat.e(this.$frameLayout).b(0.0f);
        final ViewGroup r1 = this.$layer;
        final FrameLayout r2 = this.$frameLayout;
        r0.r(new s(r1, r2)).o();
    }
}
