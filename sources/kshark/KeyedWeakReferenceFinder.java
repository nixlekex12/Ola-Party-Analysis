package kshark;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class KeyedWeakReferenceFinder {

    @NotNull
    public static final KeyedWeakReferenceFinder a = null;

    static {
        a = new KeyedWeakReferenceFinder();
    }

    private KeyedWeakReferenceFinder() {
    }

    @NotNull
    public final List<kshark.internal.i> a(@NotNull final i r4) {
        Intrinsics.checkNotNullParameter(r4, "graph");
        return (List) r4.getContext().a(ObjectInspectors.KEYED_WEAK_REFERENCE.name(), new KeyedWeakReferenceFinder$findKeyedWeakReferences$1(r4));
    }

    @Nullable
    public final Long b(@NotNull final i r3) {
        Intrinsics.checkNotNullParameter(r3, "graph");
        return (Long) r3.getContext().a("heapDumpUptimeMillis", new KeyedWeakReferenceFinder$heapDumpUptimeMillis$1(r3));
    }
}
