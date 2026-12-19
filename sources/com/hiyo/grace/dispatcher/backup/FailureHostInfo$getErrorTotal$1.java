package com.hiyo.grace.dispatcher.backup;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
final class FailureHostInfo$getErrorTotal$1 extends Lambda implements Function0<Integer> {
    final /* synthetic */ FailureHostInfo this$0;

    FailureHostInfo$getErrorTotal$1(FailureHostInfo r1) {
        this.this$0 = r1;
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final Integer invoke() {
        return Integer.valueOf(FailureHostInfo.b(this.this$0).size());
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Integer invoke() {
        return invoke();
    }
}
