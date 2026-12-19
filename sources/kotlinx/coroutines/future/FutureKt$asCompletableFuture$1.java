package kotlinx.coroutines.future;

import java.util.concurrent.CompletableFuture;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class FutureKt$asCompletableFuture$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ CompletableFuture<Object> $future;
    final /* synthetic */ l0<Object> $this_asCompletableFuture;

    FutureKt$asCompletableFuture$1(CompletableFuture<Object> r1, l0<Object> r2) {
        this.$future = r1;
        this.$this_asCompletableFuture = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@Nullable Throwable r2) {
        c.a(this.$future, this.$this_asCompletableFuture.d());     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        d.a(this.$future, th);
    }
}
