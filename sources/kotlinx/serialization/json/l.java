package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.j0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class l extends a {
    public l(@NotNull e r2, @NotNull kotlinx.serialization.modules.d r3) {
        Intrinsics.checkNotNullParameter(r2, "configuration");
        Intrinsics.checkNotNullParameter(r3, "module");
        super(r2, r3, null);
        i();
    }

    private final void i() {
        if (Intrinsics.c(a(), kotlinx.serialization.modules.e.a()) == false) goto L5;
        return;
    L5:
        j0 r0 = new j0(g().k(), g().c());
        a().a(r0);
    }
}
