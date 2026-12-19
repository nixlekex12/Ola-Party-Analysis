package okio;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: okio.-DeprecatedUtf8, reason: invalid class name */
/* JADX INFO: loaded from: classes10.dex */
@Deprecated
@Metadata
public final class DeprecatedUtf8 {

    @NotNull
    public static final DeprecatedUtf8 INSTANCE = null;

    static {
        INSTANCE = new DeprecatedUtf8();
    }

    private DeprecatedUtf8() {
    }

    @Deprecated
    public final long size(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "string");
        return Utf8.size$default(r4, 0, 0, 3, null);
    }

    @Deprecated
    public final long size(@NotNull String r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "string");
        return Utf8.size(r2, r3, r4);
    }
}
