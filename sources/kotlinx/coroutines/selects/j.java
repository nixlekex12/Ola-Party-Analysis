package kotlinx.coroutines.selects;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.InternalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@InternalCoroutinesApi
public interface j {
    @Nullable
    kotlin.jvm.functions.n<k<?>, Object, Object, Function1<Throwable, Unit>> a();

    @NotNull
    kotlin.jvm.functions.n<Object, Object, Object, Object> b();

    @NotNull
    kotlin.jvm.functions.n<Object, k<?>, Object, Unit> c();

    @NotNull
    Object d();
}
