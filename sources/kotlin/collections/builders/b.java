package kotlin.collections.builders;

import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class b {
    public static final /* synthetic */ boolean a(Object[] r0, int r1, int r2, List r3) {
        return h(r0, r1, r2, r3);
    }

    public static final /* synthetic */ int b(Object[] r0, int r1, int r2) {
        return i(r0, r1, r2);
    }

    public static final /* synthetic */ String c(Object[] r0, int r1, int r2) {
        return j(r0, r1, r2);
    }

    @NotNull
    public static final <E> E[] d(int r1) {
        if (r1 < 0) goto L4;
        boolean r0 = true;
    L5:
        if (r0 == false) goto L9;
        return (E[]) new Object[r1];
    L9:
        throw new IllegalArgumentException("capacity must be non-negative.".toString());
    L4:
        r0 = false;
        goto L5
    }

    @NotNull
    public static final <T> T[] e(@NotNull T[] r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        T[] r3 = (T[]) Arrays.copyOf(r1, r2);
        Intrinsics.checkNotNullExpressionValue(r3, "copyOf(this, newSize)");
        return r3;
    }

    public static final <E> void f(@NotNull E[] r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1[r2] = null;
    }

    public static final <E> void g(@NotNull E[] r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
    L3:
        if (r2 >= r3) goto L5;
        f(r1, r2);
        r2 = r2 + 1;
        goto L3
    }

    private static final <T> boolean h(T[] r4, int r5, int r6, List<?> r7) {
        if (r6 == r7.size()) goto L5;
        return false;
    L5:
        int r0 = 0;
    L6:
        if (r0 >= r6) goto L11;
        if (Intrinsics.c(r4[r5 + r0], r7.get(r0)) == false) goto L9;
        r0 = r0 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    }

    private static final <T> int i(T[] r4, int r5, int r6) {
        int r1 = 1;
        int r2 = 0;
    L3:
        if (r2 >= r6) goto L9;
        T r3 = r4[r5 + r2];
        int r7 = r1 * 31;
        if (r3 == null) goto L7;
        int r8 = r3.hashCode();
    L8:
        r1 = r7 + r8;
        r2 = r2 + 1;
        goto L3
    L7:
        r8 = 0;
        goto L8
    L9:
        return r1;
    }

    private static final <T> String j(T[] r3, int r4, int r5) {
        StringBuilder r0 = new StringBuilder((r5 * 3) + 2);
        r0.append("[");
        int r1 = 0;
    L3:
        if (r1 >= r5) goto L7;
        if (r1 <= 0) goto L6;
        r0.append(", ");
    L6:
        r0.append(r3[r4 + r1]);
        r1 = r1 + 1;
        goto L3
    L7:
        r0.append("]");
        String r6 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r6, "sb.toString()");
        return r6;
    }
}
