package kotlin.collections.builders;

import java.util.Map;
import java.util.Map.Entry;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a<E extends Map.Entry<? extends K, ? extends V>, K, V> extends f<E> {
    public a() {
    }

    public final boolean a(@NotNull E r2) {
        Intrinsics.checkNotNullParameter(r2, "element");
        return b(r2);
    }

    public abstract boolean b(@NotNull Map.Entry<? extends K, ? extends V> r1);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object r2) {
        if ((r2 instanceof Map.Entry) == true) goto L7;
        return false;
    L7:
        return a((Map.Entry) r2);
    }

    public /* bridge */ boolean d(Map.Entry<?, ?> r1) {
        return super.remove(r1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object r2) {
        if ((r2 instanceof Map.Entry) == true) goto L7;
        return false;
    L7:
        return d((Map.Entry) r2);
    }
}
