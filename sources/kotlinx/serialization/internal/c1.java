package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.InternalSerializationApi;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@InternalSerializationApi
public abstract class c1 extends TaggedDecoder<String> {
    public c1() {
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public /* bridge */ /* synthetic */ String F(kotlinx.serialization.descriptors.f r1, int r2) {
        return L(r1, r2);
    }

    @NotNull
    protected abstract String J(@NotNull String r1, @NotNull String r2);

    @NotNull
    protected String K(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "desc");
        return r2.g(r3);
    }

    @NotNull
    protected final String L(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return N(K(r2, r3));
    }

    @NotNull
    protected final String N(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "nestedName");
        String r0 = E();
        if (r0 != null) goto L6;
        r0 = "";
    L6:
        return J(r0, r2);
    }
}
