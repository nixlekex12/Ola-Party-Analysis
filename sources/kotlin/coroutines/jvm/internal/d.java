package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Field;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class d {
    private static final void a(int r3, int r4) {
        if (r4 > r3) goto L5;
        return;
    L5:
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + r3 + ", got " + r4 + ". Please update the Kotlin standard library.").toString());
    }

    private static final DebugMetadata b(BaseContinuationImpl r1) {
        return (DebugMetadata) r1.getClass().getAnnotation(DebugMetadata.class);
    }

    private static final int c(BaseContinuationImpl r2) {
        Field r0 = r2.getClass().getDeclaredField("label");     // Catch: Exception -> L11
        r0.setAccessible(true);     // Catch: Exception -> L11
        Object r3 = r0.get(r2);     // Catch: Exception -> L11
        if ((r3 instanceof Integer) == false) goto L5;
        Integer r4 = (Integer) r3;     // Catch: Exception -> L11
    L6:
        if (r4 == null) goto L9;
        int r5 = r4.intValue();     // Catch: Exception -> L11
    L15:
        return r5 - 1;
    L9:
        r5 = 0;
        goto L15
    L5:
        r4 = null;
    L11:
        return -1;
    }

    @SinceKotlin
    @JvmName
    @Nullable
    public static final StackTraceElement d(@NotNull BaseContinuationImpl r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        DebugMetadata r0 = b(r4);
        if (r0 != null) goto L6;
        return null;
    L6:
        a(1, r0.v());
        int r1 = c(r4);
        if (r1 >= 0) goto L9;
        int r2 = -1;
    L10:
        String r5 = f.a.b(r4);
        if (r5 != null) goto L13;
        String r6 = r0.c();
    L15:
        return new StackTraceElement(r6, r0.m(), r0.f(), r2);
    L13:
        r6 = r5 + '/' + r0.c();
        goto L15
    L9:
        r2 = r0.l()[r1];
        goto L10
    }
}
