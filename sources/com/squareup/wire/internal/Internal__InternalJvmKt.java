package com.squareup.wire.internal;

import com.squareup.wire.ProtoAdapter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
final /* synthetic */ class Internal__InternalJvmKt {
    public static final <T> void redactElements(@NotNull List<T> r3, @NotNull ProtoAdapter<T> r4) {
        Intrinsics.g(r3, "list");
        Intrinsics.g(r4, "adapter");
        int r0 = r3.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r3.set(r1, r4.redact(r3.get(r1)));
        r1 = r1 + 1;
        goto L3
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> void redactElements(@NotNull Map<?, T> r2, @NotNull ProtoAdapter<T> r3) {
        Intrinsics.g(r2, "map");
        Intrinsics.g(r3, "adapter");
        Iterator<Map.Entry<?, T>> r4 = r2.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry r0 = r4.next();
        r0.setValue(r3.redact(r0.getValue()));
        goto L4
    }
}
