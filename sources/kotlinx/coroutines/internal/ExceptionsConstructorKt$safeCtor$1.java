package kotlinx.coroutines.internal;

import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class ExceptionsConstructorKt$safeCtor$1 extends Lambda implements Function1<Throwable, Throwable> {
    final /* synthetic */ Function1<Throwable, Throwable> $block;

    /* JADX WARN: Multi-variable type inference failed */
    ExceptionsConstructorKt$safeCtor$1(Function1<? super Throwable, ? extends Throwable> r1) {
        this.$block = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Throwable invoke(Throwable r1) {
        return invoke2(r1);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Throwable invoke2(@NotNull Throwable r5) {
        Function1<Throwable, Throwable> r0 = this.$block;
        Object r1 = null;
        Result.a r2 = Result.Companion;     // Catch: Throwable -> L10
        Throwable r3 = r0.invoke(r5);     // Catch: Throwable -> L10
        if (Intrinsics.c(r5.getMessage(), r3.getMessage()) == false) goto L6;
    L8:
        Object r6 = Result.m826constructorimpl(r3);     // Catch: Throwable -> L10
    L13:
        if (Result.m832isFailureimpl(r6) == true) goto L17;
        r1 = r6;
    L17:
        return (Throwable) r1;
    L6:
        if (Intrinsics.c(r3.getMessage(), r5.toString()) == true) goto L8;
        r3 = null;
    L10:
        th = move-exception;
        Result.a r4 = Result.Companion;
        r6 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L13
    }
}
