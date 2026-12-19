package kotlin.sequences;

import java.util.Iterator;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.coroutines.RestrictsSuspension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@RestrictsSuspension
public abstract class j<T> {
    public j() {
    }

    @Nullable
    public abstract Object b(T r1, @NotNull kotlin.coroutines.c<? super Unit> r2);

    @Nullable
    public abstract Object d(@NotNull Iterator<? extends T> r1, @NotNull kotlin.coroutines.c<? super Unit> r2);

    @Nullable
    public final Object e(@NotNull Sequence<? extends T> r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
        Object r3 = d(r1.iterator(), r2);
        if (r3 != kotlin.coroutines.intrinsics.a.d()) goto L6;
        return r3;
    L6:
        return Unit.a;
    }
}
