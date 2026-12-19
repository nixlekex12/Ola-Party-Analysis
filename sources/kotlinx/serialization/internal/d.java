package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d extends w0 {
    public d(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "elementDesc");
        super(r2, null);
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public String i() {
        return "kotlin.Array";
    }
}
