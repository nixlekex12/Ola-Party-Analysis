package com.yy.hiyo.mixmodule.degraded;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class SceneDegradedService$limiterStopDelayTask$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ SceneDegradedService this$0;

    SceneDegradedService$limiterStopDelayTask$2(SceneDegradedService r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(SceneDegradedService r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(SceneDegradedService r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        SceneDegradedService.c(r1);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final SceneDegradedService r0 = this.this$0;
        return new b(r0);
    }
}
