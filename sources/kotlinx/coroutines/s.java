package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class s extends m1 implements r {

    @JvmField
    @NotNull
    public final t f;

    public s(@NotNull t r1) {
        this.f = r1;
    }

    @Override // kotlinx.coroutines.r
    public boolean b(@NotNull Throwable r2) {
        return r().c0(r2);
    }

    @Override // kotlinx.coroutines.r
    @NotNull
    public l1 getParent() {
        return r();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable r1) {
        q(r1);
        return Unit.a;
    }

    @Override // kotlinx.coroutines.z
    public void q(@Nullable Throwable r2) {
        this.f.h(r());
    }
}
