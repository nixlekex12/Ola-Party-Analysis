package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class o1 extends w0 {

    @NotNull
    private final String c;

    public o1(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "primitive");
        super(r2, null);
        this.c = r2.i() + "Array";
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public String i() {
        return this.c;
    }
}
