package kotlin.text;

import kotlin.Deprecated;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class l extends k {
    public l() {
    }

    @Deprecated
    @NotNull
    public static StringBuilder i(@NotNull StringBuilder r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.append(s.b);
        Intrinsics.checkNotNullExpressionValue(r1, "append(SystemProperties.LINE_SEPARATOR)");
        return r1;
    }

    @SinceKotlin
    @NotNull
    public static StringBuilder j(@NotNull StringBuilder r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.setLength(0);
        return r1;
    }
}
