package kotlin.text;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
class i {
    public i() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    public static <T> void a(@NotNull Appendable r1, T r2, @Nullable Function1<? super T, ? extends CharSequence> r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r3 == null) goto L7;
        r2 = (T) r3.invoke(r2);
    L5:
        CharSequence r4 = (CharSequence) r2;
    L6:
        r1.append(r4);
        return;
    L7:
        if (r2 != 0) goto L9;
        boolean r5 = true;
    L10:
        if (r5 == true) goto L5;
        if ((r2 instanceof Character) == false) goto L15;
        r1.append(((Character) r2).charValue());
        return;
    L15:
        r4 = String.valueOf(r2);
        goto L6
    L9:
        r5 = r2 instanceof CharSequence;
        goto L10
    }
}
