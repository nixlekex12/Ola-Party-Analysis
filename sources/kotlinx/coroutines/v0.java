package kotlinx.coroutines;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class v0 extends q1 {

    @NotNull
    private final t0 f;

    public v0(@NotNull t0 r1) {
        this.f = r1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable r1) {
        q(r1);
        return Unit.a;
    }

    @Override // kotlinx.coroutines.z
    public void q(@Nullable Throwable r1) {
        this.f.dispose();
    }
}
