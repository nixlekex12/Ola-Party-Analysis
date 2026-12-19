package kotlin.jvm.internal;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@JvmName
@SourceDebugExtension
public final class q {

    @NotNull
    private static final Object[] a = null;

    static {
        a = new Object[0];
    }

    @JvmName
    @NotNull
    public static final Object[] a(@NotNull Collection<?> r4) {
        Intrinsics.checkNotNullParameter(r4, "collection");
        int r0 = r4.size();
        if (r0 == 0) goto L31;
        Iterator<?> r5 = r4.iterator();
        if (r5.hasNext() == false) goto L31;
        Object[] r1 = new Object[r0];
        int r2 = 0;
    L9:
        int r3 = r2 + 1;
        r1[r2] = r5.next();
        if (r3 < r1.length) goto L22;
        if (r5.hasNext() == false) goto L32;
        int r6 = ((r3 * 3) + 1) >>> 1;
        if (r6 > r3) goto L20;
        if (r3 >= 2147483645) goto L19;
        r6 = 2147483645;
        goto L20
    L19:
        throw new OutOfMemoryError();
    L20:
        r1 = Arrays.copyOf(r1, r6);
        Intrinsics.checkNotNullExpressionValue(r1, "copyOf(result, newSize)");
    L25:
        r2 = r3;
        goto L9
    L32:
        return r1;
    L22:
        if (r5.hasNext() == true) goto L25;
        Object[] r7 = Arrays.copyOf(r1, r3);
        Intrinsics.checkNotNullExpressionValue(r7, "copyOf(result, size)");
        return r7;
    L31:
        return a;
    }

    @JvmName
    @NotNull
    public static final Object[] b(@NotNull Collection<?> r5, @Nullable Object[] r6) {
        Intrinsics.checkNotNullParameter(r5, "collection");
        r6.getClass();
        int r0 = r5.size();
        int r2 = 0;
        if (r0 == 0) goto L5;
        Iterator<?> r7 = r5.iterator();
        if (r7.hasNext() == true) goto L13;
        if (r6.length <= 0) goto L43;
        r6[0] = null;
        return r6;
    L43:
        return r6;
    L13:
        if (r0 > r6.length) goto L15;
        Object[] r1 = r6;
    L16:
        int r3 = r2 + 1;
        r1[r2] = r7.next();
        if (r3 < r1.length) goto L29;
        if (r7.hasNext() == false) goto L45;
        int r4 = ((r3 * 3) + 1) >>> 1;
        if (r4 > r3) goto L27;
        if (r3 >= 2147483645) goto L26;
        r4 = 2147483645;
        goto L27
    L26:
        throw new OutOfMemoryError();
    L27:
        r1 = Arrays.copyOf(r1, r4);
        Intrinsics.checkNotNullExpressionValue(r1, "copyOf(result, newSize)");
    L34:
        r2 = r3;
        goto L16
    L45:
        return r1;
    L29:
        if (r7.hasNext() == true) goto L34;
        if (r1 != r6) goto L32;
        r6[r3] = null;
        return r6;
    L32:
        Object[] r8 = Arrays.copyOf(r1, r3);
        Intrinsics.checkNotNullExpressionValue(r8, "copyOf(result, size)");
        return r8;
    L15:
        Object r9 = Array.newInstance(r6.getClass().getComponentType(), r0);
        Intrinsics.f(r9, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        r1 = (Object[]) r9;
        goto L16
    L5:
        if (r6.length <= 0) goto L41;
        r6[0] = null;
        return r6;
    L41:
        return r6;
    }
}
