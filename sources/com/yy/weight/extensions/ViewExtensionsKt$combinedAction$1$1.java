package com.yy.weight.extensions;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class ViewExtensionsKt$combinedAction$1$1 extends Lambda implements Function1<View, Unit> {
    final /* synthetic */ Function0<Unit> $action;

    public ViewExtensionsKt$combinedAction$1$1(Function0<Unit> r1) {
        this.$action = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        this.$action.invoke();
    }
}
