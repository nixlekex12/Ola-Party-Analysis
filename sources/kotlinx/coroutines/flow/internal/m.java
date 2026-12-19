package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class m implements kotlinx.coroutines.flow.e<Object> {

    @NotNull
    public static final m a = null;

    static {
        a = new m();
    }

    private m() {
    }

    @Override // kotlinx.coroutines.flow.e
    @Nullable
    public Object emit(@Nullable Object r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
        return Unit.a;
    }
}
