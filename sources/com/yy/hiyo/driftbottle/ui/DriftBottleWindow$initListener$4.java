package com.yy.hiyo.driftbottle.ui;

import android.content.Context;
import android.content.DialogInterface;
import com.yy.base.imageloader.view.RecycleImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class DriftBottleWindow$initListener$4 extends Lambda implements Function1<RecycleImageView, Unit> {
    final /* synthetic */ DriftBottleWindow this$0;

    DriftBottleWindow$initListener$4(DriftBottleWindow r1) {
        this.this$0 = r1;
        super(1);
    }

    public static /* synthetic */ void a(DriftBottleWindow r0, DialogInterface r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(DriftBottleWindow r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        DriftBottleWindow.Nc(r0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(RecycleImageView r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull RecycleImageView r3) {
        Intrinsics.checkNotNullParameter(r3, "it");
        Context r0 = this.this$0.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        DriftBottleFilterDialog r4 = new DriftBottleFilterDialog(r0);
        r4.v(DriftBottleWindow.Cc(this.this$0));
        final DriftBottleWindow r1 = this.this$0;
        r4.z(new AnonymousClass1(r1));
        final DriftBottleWindow r2 = this.this$0;
        r4.setOnDismissListener(new b(r2));
        r4.show();
        com.yy.hiyo.driftbottle.c.a.a();
    }
}
