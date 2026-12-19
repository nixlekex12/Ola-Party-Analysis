package kmm.com.hummer.im._internals.bridge;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class l {

    @NotNull
    public static final l a = null;

    static {
        a = new l();
    }

    private l() {
    }

    @JvmStatic
    public static final void a(@NotNull String r1, long r2, int r4) {
        Intrinsics.checkNotNullParameter(r1, "funcName");
        kmm.com.hummer.im._internals.services.mq.a.a(r1, r2, r4);
    }
}
