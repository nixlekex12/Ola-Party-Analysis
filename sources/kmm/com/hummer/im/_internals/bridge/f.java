package kmm.com.hummer.im._internals.bridge;

import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class f {

    @NotNull
    public static final f a = null;

    static {
        a = new f();
    }

    private f() {
    }

    private final a b() {
        kmm.com.hummer.im._internals.shared.a r1 = kmm.com.hummer.im._internals.shared.a.c;
        Intrinsics.checkNotNullExpressionValue(r1, "direct");
        return new e(r1);
    }

    @NotNull
    public final a a() {
        if (Intrinsics.c(Looper.myLooper(), kmm.com.hummer.im._internals.shared.a.b.c().getLooper()) == false) goto L6;
        return c();
    L6:
        if (Intrinsics.c(Looper.myLooper(), kmm.com.hummer.im._internals.shared.a.d.c().getLooper()) == false) goto L9;
        return f();
    L9:
        return b();
    }

    @NotNull
    public final a c() {
        kmm.com.hummer.im._internals.shared.a r1 = kmm.com.hummer.im._internals.shared.a.b;
        Intrinsics.checkNotNullExpressionValue(r1, "main");
        return new e(r1);
    }

    @NotNull
    public final a d() {
        kmm.com.hummer.im._internals.shared.a r1 = kmm.com.hummer.im._internals.shared.a.f;
        Intrinsics.checkNotNullExpressionValue(r1, "reportQueue");
        return new e(r1);
    }

    @NotNull
    public final a e() {
        kmm.com.hummer.im._internals.shared.a r1 = kmm.com.hummer.im._internals.shared.a.e;
        Intrinsics.checkNotNullExpressionValue(r1, "storage");
        return new e(r1);
    }

    @NotNull
    public final a f() {
        kmm.com.hummer.im._internals.shared.a r1 = kmm.com.hummer.im._internals.shared.a.d;
        Intrinsics.checkNotNullExpressionValue(r1, "work");
        return new e(r1);
    }
}
