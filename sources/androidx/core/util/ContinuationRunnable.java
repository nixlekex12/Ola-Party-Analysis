package androidx.core.util;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
final class ContinuationRunnable extends AtomicBoolean implements Runnable {

    @NotNull
    private final kotlin.coroutines.c<Unit> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public ContinuationRunnable(@NotNull kotlin.coroutines.c<? super Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "continuation");
        super(false);
        this.continuation = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (compareAndSet(false, true) == false) goto L6;
        kotlin.coroutines.c<Unit> r0 = this.continuation;
        Result.a r1 = Result.Companion;
        r0.resumeWith(Result.m826constructorimpl(Unit.a));
        return;
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    @NotNull
    public String toString() {
        return "ContinuationRunnable(ran = " + get() + ')';
    }
}
