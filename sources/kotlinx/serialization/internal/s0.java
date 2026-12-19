package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class s0 extends a1 {
    public s0(@NotNull kotlinx.serialization.descriptors.f r3, @NotNull kotlinx.serialization.descriptors.f r4) {
        Intrinsics.checkNotNullParameter(r3, "keyDesc");
        Intrinsics.checkNotNullParameter(r4, "valueDesc");
        super("kotlin.collections.LinkedHashMap", r3, r4, null);
    }
}
