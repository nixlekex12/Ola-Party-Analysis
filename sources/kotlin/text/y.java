package kotlin.text;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class y {
    @NotNull
    public static final String a(char r5) {
        String r0 = String.valueOf(r5);
        Intrinsics.f(r0, "null cannot be cast to non-null type java.lang.String");
        Locale r2 = Locale.ROOT;
        String r1 = r0.toUpperCase(r2);
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        if (r1.length() <= 1) goto L10;
        if (r5 == 329) goto L11;
        char r6 = r1.charAt(0);
        Intrinsics.f(r1, "null cannot be cast to non-null type java.lang.String");
        String r3 = r1.substring(1);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).substring(startIndex)");
        Intrinsics.f(r3, "null cannot be cast to non-null type java.lang.String");
        String r4 = r3.toLowerCase(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return r6 + r4;
    L11:
        return r1;
    L10:
        return String.valueOf(Character.toTitleCase(r5));
    }
}
