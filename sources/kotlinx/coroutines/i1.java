package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class i1 extends j {

    @NotNull
    private final Function1<Throwable, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public i1(@NotNull Function1<? super Throwable, Unit> r1) {
        this.a = r1;
    }

    @Override // kotlinx.coroutines.k
    public void g(@Nullable Throwable r2) {
        this.a.invoke(r2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable r1) {
        g(r1);
        return Unit.a;
    }

    @NotNull
    public String toString() {
        return "InvokeOnCancel[" + i0.a(this.a) + '@' + i0.b(this) + ']';
    }
}
