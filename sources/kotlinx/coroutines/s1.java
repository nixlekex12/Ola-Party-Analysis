package kotlinx.coroutines;

import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class s1 {

    @NotNull
    private static final kotlinx.coroutines.internal.d0 a = null;

    @JvmField
    @NotNull
    public static final kotlinx.coroutines.internal.d0 b = null;

    @NotNull
    private static final kotlinx.coroutines.internal.d0 c = null;

    @NotNull
    private static final kotlinx.coroutines.internal.d0 d = null;

    @NotNull
    private static final kotlinx.coroutines.internal.d0 e = null;

    @NotNull
    private static final w0 f = null;

    @NotNull
    private static final w0 g = null;

    static {
        a = new kotlinx.coroutines.internal.d0("COMPLETING_ALREADY");
        b = new kotlinx.coroutines.internal.d0("COMPLETING_WAITING_CHILDREN");
        c = new kotlinx.coroutines.internal.d0("COMPLETING_RETRY");
        d = new kotlinx.coroutines.internal.d0("TOO_LATE_TO_CANCEL");
        e = new kotlinx.coroutines.internal.d0("SEALED");
        f = new w0(false);
        g = new w0(true);
    }

    public static final /* synthetic */ kotlinx.coroutines.internal.d0 a() {
        return a;
    }

    public static final /* synthetic */ kotlinx.coroutines.internal.d0 b() {
        return c;
    }

    public static final /* synthetic */ w0 c() {
        return g;
    }

    public static final /* synthetic */ w0 d() {
        return f;
    }

    public static final /* synthetic */ kotlinx.coroutines.internal.d0 e() {
        return e;
    }

    public static final /* synthetic */ kotlinx.coroutines.internal.d0 f() {
        return d;
    }

    @Nullable
    public static final Object g(@Nullable Object r1) {
        if ((r1 instanceof f1) == true) goto L5;
        return r1;
    L5:
        return new g1((f1) r1);
    }

    @Nullable
    public static final Object h(@Nullable Object r1) {
        if ((r1 instanceof g1) == false) goto L5;
        g1 r0 = (g1) r1;
    L6:
        if (r0 == null) goto L12;
        f1 r2 = r0.a;
        if (r2 != null) goto L11;
        return r1;
    L11:
        return r2;
    L12:
        return r1;
    L5:
        r0 = null;
        goto L6
    }
}
