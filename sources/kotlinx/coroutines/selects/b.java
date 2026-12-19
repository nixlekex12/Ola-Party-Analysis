package kotlinx.coroutines.selects;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface b<R> {
    void a(@NotNull d r1, @NotNull Function1<? super kotlin.coroutines.c<? super R>, ? extends Object> r2);

    <Q> void f(@NotNull f<? extends Q> r1, @NotNull Function2<? super Q, ? super kotlin.coroutines.c<? super R>, ? extends Object> r2);
}
