package kmm.com.hummer.im.model.completion;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    @JvmStatic
    public static final void a(@Nullable f r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        if (r1 == null) goto L6;
        r1.j(r2);
        return;
    }

    @JvmStatic
    public static final <T> void b(@Nullable g<T> r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        if (r1 == null) goto L5;
        r1.c(r2);
        return;
    L5:
        kmm.com.hummer.im._internals.bridge.h.d("CompletionUtils", kmm.com.hummer.im._internals.log.trace.a.f.a("dispatchFailure").e("dispatchQueue async, failure completion = null"));
    }

    @JvmStatic
    public static final <T1, T2> void c(@Nullable h<T1, T2> r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        if (r1 == null) goto L5;
        r1.c(r2);
        return;
    L5:
        kmm.com.hummer.im._internals.bridge.h.d("CompletionUtils", kmm.com.hummer.im._internals.log.trace.a.f.a("dispatchFailure").e("dispatchQueue async, failure completion = null"));
    }

    @JvmStatic
    public static final void d(@Nullable f r0) {
        if (r0 == null) goto L5;
        r0.k();
        return;
    }

    @JvmStatic
    public static final <T> void e(@Nullable g<T> r0, T r1) {
        if (r0 == null) goto L4;
        r0.d(r1);
        return;
    L4:
        kmm.com.hummer.im._internals.bridge.h.d("CompletionUtils", kmm.com.hummer.im._internals.log.trace.a.f.a("dispatchSuccess").e("dispatchQueue async, success completion = null"));
    }

    @JvmStatic
    public static final <T1, T2> void f(@Nullable h<T1, T2> r0, T1 r1, T2 r2) {
        if (r0 == null) goto L4;
        r0.d(r1, r2);
        return;
    L4:
        kmm.com.hummer.im._internals.bridge.h.d("CompletionUtils", kmm.com.hummer.im._internals.log.trace.a.f.a("dispatchSuccess").e("dispatchQueue async, success completion = null"));
    }
}
