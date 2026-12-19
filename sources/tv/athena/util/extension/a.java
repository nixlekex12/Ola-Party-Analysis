package tv.athena.util.extension;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a {
    @NotNull
    public static final String a(@NotNull String r1, @NotNull Object... r2) {
        Intrinsics.g(r1, "$this$formatCompat");
        Intrinsics.g(r2, "args");
        if (r2.length != 0) goto L6;
        boolean r0 = true;
    L7:
        if (r0 == true) goto L15;
        d0 r3 = d0.a;     // Catch: Exception -> L12
        Object[] r4 = Arrays.copyOf(r2, r2.length);     // Catch: Exception -> L12
        String r5 = String.format(r1, Arrays.copyOf(r4, r4.length));     // Catch: Exception -> L12
        Intrinsics.d(r5, "java.lang.String.format(format, *args)");     // Catch: Exception -> L12
        return r5;
    L15:
        return r1;
    L6:
        r0 = false;
    L16:
        return r1;
    }
}
