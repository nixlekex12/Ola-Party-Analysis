package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.InternalSerializationApi;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@InternalSerializationApi
public abstract class d1 extends a2<String> {
    public d1() {
    }

    @Override // kotlinx.serialization.internal.a2
    public /* bridge */ /* synthetic */ String P(kotlinx.serialization.descriptors.f r1, int r2) {
        return W(r1, r2);
    }

    @NotNull
    protected abstract String T(@NotNull String r1, @NotNull String r2);

    @NotNull
    protected String V(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return r2.g(r3);
    }

    @NotNull
    protected final String W(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return Y(V(r2, r3));
    }

    @NotNull
    protected final String Y(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "nestedName");
        String r0 = O();
        if (r0 != null) goto L6;
        r0 = "";
    L6:
        return T(r0, r2);
    }
}
