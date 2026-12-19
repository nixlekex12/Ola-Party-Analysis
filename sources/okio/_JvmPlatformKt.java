package okio;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class _JvmPlatformKt {
    @NotNull
    public static final byte[] asUtf8ToByteArray(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        byte[] r2 = r1.getBytes(kotlin.text.b.b);
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).getBytes(charset)");
        return r2;
    }

    /* JADX INFO: renamed from: synchronized, reason: not valid java name */
    public static final <R> R m1000synchronized(@NotNull Object r1, @NotNull Function0<? extends R> r2) {
        Intrinsics.checkNotNullParameter(r1, "lock");
        Intrinsics.checkNotNullParameter(r2, "block");
        monitor-enter(r1);
        R r3 = r2.invoke();     // Catch: Throwable -> L10
        u.b(1);
        monitor-exit(r1);
        u.a(1);
        return r3;
    L10:
        th = move-exception;
        u.b(1);
        u.a(1);
        throw th;
    }

    @NotNull
    public static final String toUtf8String(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new String(r2, kotlin.text.b.b);
    }
}
