package kotlin.reflect;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface j<T, V> extends n<T, V>, l {

    public interface a<T, V> extends h<V>, Function2<T, V, Unit> {
    }

    @NotNull
    a<T, V> getSetter();
}
