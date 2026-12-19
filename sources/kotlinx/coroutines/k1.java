package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class k1 extends q1 {

    @NotNull
    private final Function1<Throwable, Unit> f;

    /* JADX WARN: Multi-variable type inference failed */
    public k1(@NotNull Function1<? super Throwable, Unit> r1) {
        this.f = r1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable r1) {
        q(r1);
        return Unit.a;
    }

    @Override // kotlinx.coroutines.z
    public void q(@Nullable Throwable r2) {
        this.f.invoke(r2);
    }
}
