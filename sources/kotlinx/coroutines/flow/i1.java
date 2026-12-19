package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class i1<T> implements q1<T>, d, kotlinx.coroutines.flow.internal.k<T> {

    @Nullable
    private final kotlinx.coroutines.l1 a;
    private final /* synthetic */ q1<T> b;

    /* JADX WARN: Multi-variable type inference failed */
    public i1(@NotNull q1<? extends T> r1, @Nullable kotlinx.coroutines.l1 r2) {
        this.a = r2;
        this.b = r1;
    }

    @Override // kotlinx.coroutines.flow.k1, kotlinx.coroutines.flow.d
    @Nullable
    public Object a(@NotNull e<? super T> r2, @NotNull kotlin.coroutines.c<?> r3) {
        return this.b.a(r2, r3);
    }

    @Override // kotlinx.coroutines.flow.internal.k
    @NotNull
    public d<T> e(@NotNull CoroutineContext r1, int r2, @NotNull BufferOverflow r3) {
        return r1.d(this, r1, r2, r3);
    }
}
