package kotlin.reflect;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface i<V> extends m<V>, l {

    public interface a<V> extends h<V>, Function1<V, Unit> {
    }

    @NotNull
    a<V> getSetter();
}
