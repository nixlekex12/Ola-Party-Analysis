package kotlin.collections;

import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class k0 {
    public k0() {
    }

    @PublishedApi
    @JvmName
    public static final <K, V> V a(@NotNull Map<K, ? extends V> r2, K r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if ((r2 instanceof i0) == true) goto L5;
        V r0 = r2.get(r3);
        if (r0 == null) goto L9;
    L13:
        return r0;
    L9:
        if (r2.containsKey(r3) == true) goto L13;
        throw new NoSuchElementException("Key " + r3 + " is missing in the map.");
    L5:
        return (V) ((i0) r2).c(r3);
    }
}
