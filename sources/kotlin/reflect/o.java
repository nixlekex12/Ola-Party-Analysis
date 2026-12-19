package kotlin.reflect;

import kotlin.SinceKotlin;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface o<D, E, V> extends l<V>, Function2<D, E, V> {

    public interface a<D, E, V> extends l.a<V>, Function2<D, E, V> {
    }

    @SinceKotlin
    @Nullable
    Object getDelegate(D r1, E r2);

    @NotNull
    a<D, E, V> getGetter();
}
