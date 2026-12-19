package com.facebook.bolts;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class ExecutorException extends RuntimeException {
    public ExecutorException(@NotNull Exception r2) {
        Intrinsics.checkNotNullParameter(r2, "e");
        super("An exception was thrown by an Executor", r2);
    }
}
