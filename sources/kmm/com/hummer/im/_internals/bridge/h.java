package kmm.com.hummer.im._internals.bridge;

import kmm.com.hummer.im._internals.log.HummerLog;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class h {

    @NotNull
    public static final h a = null;

    static {
        a = new h();
    }

    private h() {
    }

    @JvmStatic
    public static final void a(@Nullable String r0, @Nullable Object r1) {
        if (r1 != null) goto L4;
        r1 = "null";
    L4:
        HummerLog.a(r0, r1);
    }

    @JvmStatic
    public static final void b(@Nullable String r0, @Nullable Object r1) {
        if (r1 != null) goto L4;
        r1 = "null";
    L4:
        HummerLog.b(r0, r1);
    }

    @JvmStatic
    public static final void c(@Nullable String r1, @NotNull kmm.com.hummer.im.f r2, @Nullable Object r3) {
        Intrinsics.checkNotNullParameter(r2, "error");
        if (r3 != null) goto L5;
        r3 = "null";
    L5:
        HummerLog.c(r1, r2, r3);
    }

    @JvmStatic
    public static final void d(@Nullable String r0, @Nullable Object r1) {
        if (r1 != null) goto L4;
        r1 = "null";
    L4:
        HummerLog.e(r0, r1);
    }

    @JvmStatic
    public static final void e(@Nullable String r0, @Nullable Object r1) {
        if (r1 != null) goto L4;
        r1 = "null";
    L4:
        HummerLog.h(r0, r1);
    }
}
