package com.joyy.hagorpc.impl;

import com.joyy.hagorpc.birdge.ExecutorBridge;
import com.joyy.hagorpc.k;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
final class DefaultExecutorService$mMainExecutor$2 extends Lambda implements Function0<k> {
    public static final DefaultExecutorService$mMainExecutor$2 INSTANCE = null;

    static {
        INSTANCE = new DefaultExecutorService$mMainExecutor$2();
    }

    DefaultExecutorService$mMainExecutor$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final k invoke() {
        return ExecutorBridge.a.d();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ k invoke() {
        return invoke();
    }
}
