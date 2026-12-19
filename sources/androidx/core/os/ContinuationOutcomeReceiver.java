package androidx.core.os;

import android.os.OutcomeReceiver;
import androidx.annotation.RequiresApi;
import java.lang.Throwable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata
final class ContinuationOutcomeReceiver<R, E extends Throwable> extends AtomicBoolean implements OutcomeReceiver {

    @NotNull
    private final kotlin.coroutines.c<R> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public ContinuationOutcomeReceiver(@NotNull kotlin.coroutines.c<? super R> r2) {
        Intrinsics.checkNotNullParameter(r2, "continuation");
        super(false);
        this.continuation = r2;
    }

    public void onError(@NotNull E r3) {
        Intrinsics.checkNotNullParameter(r3, "error");
        if (compareAndSet(false, true) == false) goto L6;
        kotlin.coroutines.c<R> r0 = this.continuation;
        Result.a r1 = Result.Companion;
        r0.resumeWith(Result.m826constructorimpl(kotlin.n.a(r3)));
        return;
    }

    public void onResult(R r3) {
        if (compareAndSet(false, true) == false) goto L6;
        this.continuation.resumeWith(Result.m826constructorimpl(r3));
        return;
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    @NotNull
    public String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
