package kotlin.reflect;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface k<D, E, V> extends o<D, E, V>, l {

    public interface a<D, E, V> extends h<V>, kotlin.jvm.functions.n<D, E, V, Unit> {
    }

    @NotNull
    a<D, E, V> getSetter();
}
