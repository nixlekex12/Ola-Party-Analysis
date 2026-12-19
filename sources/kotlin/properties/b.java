package kotlin.properties;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class b<V> implements c<Object, V> {
    private V value;

    public b(V r1) {
        this.value = r1;
    }

    protected void afterChange(@NotNull l<?> r1, V r2, V r3) {
        Intrinsics.checkNotNullParameter(r1, "property");
    }

    protected boolean beforeChange(@NotNull l<?> r1, V r2, V r3) {
        Intrinsics.checkNotNullParameter(r1, "property");
        return true;
    }

    @Override // kotlin.properties.c
    public V getValue(@Nullable Object r1, @NotNull l<?> r2) {
        Intrinsics.checkNotNullParameter(r2, "property");
        return this.value;
    }

    @Override // kotlin.properties.c
    public void setValue(@Nullable Object r2, @NotNull l<?> r3, V r4) {
        Intrinsics.checkNotNullParameter(r3, "property");
        V r5 = this.value;
        if (beforeChange(r3, r5, r4) == true) goto L5;
        return;
    L5:
        this.value = r4;
        afterChange(r3, r5, r4);
    }
}
