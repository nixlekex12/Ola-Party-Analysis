package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlinx.coroutines.InternalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@InternalCoroutinesApi
public final class p<T> implements kotlinx.coroutines.flow.e<T> {

    @NotNull
    private final kotlinx.coroutines.channels.o<T> a;

    /* JADX WARN: Multi-variable type inference failed */
    public p(@NotNull kotlinx.coroutines.channels.o<? super T> r1) {
        this.a = r1;
    }

    @Override // kotlinx.coroutines.flow.e
    @Nullable
    public Object emit(T r2, @NotNull kotlin.coroutines.c<? super Unit> r3) {
        Object r4 = this.a.G(r2, r3);
        if (r4 != kotlin.coroutines.intrinsics.a.d()) goto L6;
        return r4;
    L6:
        return Unit.a;
    }
}
