package androidx.core.util;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
final class AndroidXContinuationConsumer<T> extends AtomicBoolean implements a<T> {

    @NotNull
    private final kotlin.coroutines.c<T> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidXContinuationConsumer(@NotNull kotlin.coroutines.c<? super T> r2) {
        Intrinsics.checkNotNullParameter(r2, "continuation");
        super(false);
        this.continuation = r2;
    }

    @Override // androidx.core.util.a
    public void accept(T r3) {
        if (compareAndSet(false, true) == false) goto L6;
        this.continuation.resumeWith(Result.m826constructorimpl(r3));
        return;
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    @NotNull
    public String toString() {
        return "ContinuationConsumer(resultAccepted = " + get() + ')';
    }
}
