package kshark;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class p extends y {

    @NotNull
    private final ReferencePattern a;

    public p(@NotNull ReferencePattern r2) {
        Intrinsics.checkNotNullParameter(r2, "pattern");
        super(null);
        this.a = r2;
    }

    @Override // kshark.y
    @NotNull
    public ReferencePattern a() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "ignored ref: " + a();
    }
}
