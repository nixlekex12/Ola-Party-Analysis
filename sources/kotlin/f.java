package kotlin;

import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.internal.HidesMembers;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class f {
    public f() {
    }

    @SinceKotlin
    @HidesMembers
    public static void a(@NotNull Throwable r1, @NotNull Throwable r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "exception");
        if (r1 == r2) goto L6;
        kotlin.internal.b.a.a(r1, r2);
        return;
    }

    @SinceKotlin
    @NotNull
    public static String b(@NotNull Throwable r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        StringWriter r0 = new StringWriter();
        PrintWriter r1 = new PrintWriter(r0);
        r2.printStackTrace(r1);
        r1.flush();
        String r3 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r3, "sw.toString()");
        return r3;
    }
}
