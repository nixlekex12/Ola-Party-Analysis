package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class s {
    @NotNull
    public static final j a(@NotNull h0 r1, @NotNull kotlinx.serialization.json.a r2) {
        Intrinsics.checkNotNullParameter(r1, "sb");
        Intrinsics.checkNotNullParameter(r2, "json");
        if (r2.g().h() == false) goto L6;
        return new r(r1, r2);
    L6:
        return new j(r1);
    }
}
