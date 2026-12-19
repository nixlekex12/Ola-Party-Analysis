package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class q extends m1 {

    @JvmField
    @NotNull
    public final m<?> f;

    public q(@NotNull m<?> r1) {
        this.f = r1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable r1) {
        q(r1);
        return Unit.a;
    }

    @Override // kotlinx.coroutines.z
    public void q(@Nullable Throwable r2) {
        m<?> r3 = this.f;
        r3.K(r3.t(r()));
    }
}
