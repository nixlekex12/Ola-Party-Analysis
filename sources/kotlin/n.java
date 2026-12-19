package kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class n {
    @SinceKotlin
    @PublishedApi
    @NotNull
    public static final Object a(@NotNull Throwable r1) {
        Intrinsics.checkNotNullParameter(r1, "exception");
        return new Result.Failure(r1);
    }

    @SinceKotlin
    @PublishedApi
    public static final void b(@NotNull Object r1) {
        if ((r1 instanceof Result.Failure) == true) goto L6;
        return;
    L6:
        throw ((Result.Failure) r1).exception;
    }
}
