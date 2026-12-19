package kmm.com.hummer.im._internals.bridge;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class k {

    @NotNull
    public static final k a = null;

    static {
        a = new k();
    }

    private k() {
    }

    public final void a() {
        kmm.com.hummer.im._internals.shared.j.i();
    }

    @Nullable
    public final <Interface> Interface b(@NotNull kotlin.reflect.c<Interface> r2) {
        Intrinsics.checkNotNullParameter(r2, "serviceClass");
        return (Interface) kmm.com.hummer.im._internals.shared.j.j(r2);
    }

    public final void c() {
        Context r0 = kmm.com.hummer.im._internals.a.b;
        Intrinsics.e(r0);
        kmm.com.hummer.im._internals.shared.j.k(r0, "kmm.com.hummer.im");
    }

    public final void d(@NotNull kmm.com.hummer.im.model.completion.f r2) {
        Intrinsics.checkNotNullParameter(r2, "completion");
        kmm.com.hummer.im._internals.shared.j.a.q(r2);
    }
}
