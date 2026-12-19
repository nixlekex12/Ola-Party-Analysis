package kotlinx.serialization.descriptors;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.internal.t1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b {
    @Nullable
    public static final kotlin.reflect.c<?> a(@NotNull f r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof c) == false) goto L6;
        return ((c) r1).b;
    L6:
        if ((r1 instanceof t1) == true) goto L11;
        return null;
    L11:
        return a(((t1) r1).k());
    }

    @ExperimentalSerializationApi
    @Nullable
    public static final f b(@NotNull kotlinx.serialization.modules.d r2, @NotNull f r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "descriptor");
        kotlin.reflect.c<?> r4 = a(r3);
        if (r4 == null) goto L8;
        kotlinx.serialization.c r5 = kotlinx.serialization.modules.d.c(r2, r4, null, 2, null);
        if (r5 != null) goto L7;
        return null;
    L7:
        return r5.getDescriptor();
    L8:
        return null;
    }

    @NotNull
    public static final f c(@NotNull f r1, @NotNull kotlin.reflect.c<?> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "context");
        return new c(r1, r2);
    }
}
