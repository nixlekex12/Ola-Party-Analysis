package kotlin.text;

import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class n extends m {
    public n() {
    }

    @SinceKotlin
    @Nullable
    public static Double l(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if (g.b.matches(r3) == false) goto L11;
        return Double.valueOf(Double.parseDouble(r3));
    L11:
        return null;
    L12:
        return null;
    }
}
