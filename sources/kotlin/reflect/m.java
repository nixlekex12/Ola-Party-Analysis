package kotlin.reflect;

import kotlin.SinceKotlin;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface m<V> extends l<V>, Function0<V> {

    public interface a<V> extends l.a<V>, Function0<V> {
    }

    @SinceKotlin
    @Nullable
    Object getDelegate();

    @NotNull
    a<V> getGetter();
}
