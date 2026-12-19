package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class h0 extends a1 {
    public h0(@NotNull kotlinx.serialization.descriptors.f r3, @NotNull kotlinx.serialization.descriptors.f r4) {
        Intrinsics.checkNotNullParameter(r3, "keyDesc");
        Intrinsics.checkNotNullParameter(r4, "valueDesc");
        super("kotlin.collections.HashMap", r3, r4, null);
    }
}
