package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class h {
    @Nullable
    public static final g a(@NotNull q r1, @NotNull String r2, @Nullable Boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "key");
        return r1.b(r2, i.a(r3));
    }

    @Nullable
    public static final g b(@NotNull q r1, @NotNull String r2, @Nullable Number r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "key");
        return r1.b(r2, i.b(r3));
    }

    @Nullable
    public static final g c(@NotNull q r1, @NotNull String r2, @Nullable String r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "key");
        return r1.b(r2, i.c(r3));
    }
}
