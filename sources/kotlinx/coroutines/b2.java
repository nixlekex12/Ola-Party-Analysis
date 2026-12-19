package kotlinx.coroutines;

import kotlin.Result;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class b2 extends q1 {

    @NotNull
    private final kotlin.coroutines.c<Unit> f;

    /* JADX WARN: Multi-variable type inference failed */
    public b2(@NotNull kotlin.coroutines.c<? super Unit> r1) {
        this.f = r1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable r1) {
        q(r1);
        return Unit.a;
    }

    @Override // kotlinx.coroutines.z
    public void q(@Nullable Throwable r2) {
        kotlin.coroutines.c<Unit> r3 = this.f;
        Result.a r0 = Result.Companion;
        r3.resumeWith(Result.m826constructorimpl(Unit.a));
    }
}
