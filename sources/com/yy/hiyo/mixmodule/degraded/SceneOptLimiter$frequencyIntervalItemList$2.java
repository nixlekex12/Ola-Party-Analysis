package com.yy.hiyo.mixmodule.degraded;

import java.util.concurrent.PriorityBlockingQueue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes8.dex */
final class SceneOptLimiter$frequencyIntervalItemList$2<T> extends Lambda implements Function0<PriorityBlockingQueue<SceneOptLimiter.a<T>>> {
    public static final SceneOptLimiter$frequencyIntervalItemList$2 INSTANCE = null;

    static {
        INSTANCE = new SceneOptLimiter$frequencyIntervalItemList$2();
    }

    SceneOptLimiter$frequencyIntervalItemList$2() {
        super(0);
    }

    public static /* synthetic */ int a(SceneOptLimiter.a r0, SceneOptLimiter.a r1) {
        return invoke$lambda$0(r0, r1);
    }

    private static final int invoke$lambda$0(SceneOptLimiter.a r2, SceneOptLimiter.a r3) {
        return Intrinsics.i(r2.c(), r3.c());
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final PriorityBlockingQueue<SceneOptLimiter.a<T>> invoke() {
        return new PriorityBlockingQueue(10, new g());
    }
}
