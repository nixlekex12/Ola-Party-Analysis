package kotlin.reflect;

import kotlin.SinceKotlin;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface n<T, V> extends l<V>, Function1<T, V> {

    public interface a<T, V> extends l.a<V>, Function1<T, V> {
    }

    @SinceKotlin
    @Nullable
    Object getDelegate(T r1);

    @NotNull
    a<T, V> getGetter();
}
