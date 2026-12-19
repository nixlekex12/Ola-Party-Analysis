package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a0 {
    @PublishedApi
    public static final <T> void a(@NotNull kotlinx.serialization.json.a r3, @NotNull h0 r4, @NotNull kotlinx.serialization.g<? super T> r5, T r6) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "writer");
        Intrinsics.checkNotNullParameter(r5, "serializer");
        new l0(r4, r3, WriteMode.OBJ, new kotlinx.serialization.json.k[WriteMode.values().length]).e(r5, r6);
    }
}
