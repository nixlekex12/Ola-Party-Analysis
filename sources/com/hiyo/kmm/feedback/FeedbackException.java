package com.hiyo.kmm.feedback;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class FeedbackException extends RuntimeException {

    @NotNull
    private final ExceptionType exceptionType;

    public FeedbackException(@NotNull ExceptionType r2) {
        Intrinsics.checkNotNullParameter(r2, "exceptionType");
        this.exceptionType = r2;
    }

    @NotNull
    public final ExceptionType getExceptionType() {
        return this.exceptionType;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "FeedbackException(exceptionType=" + this.exceptionType + ')';
    }
}
