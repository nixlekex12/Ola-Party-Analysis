package kotlin.properties;

import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface c<T, V> {
    V getValue(T r1, @NotNull l<?> r2);

    void setValue(T r1, @NotNull l<?> r2, V r3);
}
