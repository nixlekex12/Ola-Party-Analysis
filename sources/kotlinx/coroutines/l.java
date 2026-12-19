package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface l<T> extends kotlin.coroutines.c<T> {
    @InternalCoroutinesApi
    @Nullable
    Object A(T r1, @Nullable Object r2, @Nullable Function1<? super Throwable, Unit> r3);

    @ExperimentalCoroutinesApi
    void D(@NotNull CoroutineDispatcher r1, T r2);

    boolean a();

    @ExperimentalCoroutinesApi
    void f(@NotNull CoroutineDispatcher r1, @NotNull Throwable r2);

    @ExperimentalCoroutinesApi
    void o(T r1, @Nullable Function1<? super Throwable, Unit> r2);

    @InternalCoroutinesApi
    void x(@NotNull Object r1);

    void y(@NotNull Function1<? super Throwable, Unit> r1);
}
