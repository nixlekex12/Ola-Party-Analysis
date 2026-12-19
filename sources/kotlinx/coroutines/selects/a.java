package kotlinx.coroutines.selects;

import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a {
    /* JADX WARN: Multi-variable type inference failed */
    @ExperimentalCoroutinesApi
    public static final <R> void a(@NotNull b<? super R> r1, long r2, @NotNull Function1<? super kotlin.coroutines.c<? super R>, ? extends Object> r4) {
        r1.a(new OnTimeout(r2).b(), r4);
    }

    @ExperimentalCoroutinesApi
    public static final <R> void b(@NotNull b<? super R> r0, long r1, @NotNull Function1<? super kotlin.coroutines.c<? super R>, ? extends Object> r3) {
        a(r0, DelayKt.d(r1), r3);
    }
}
