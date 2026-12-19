package kotlin.ranges;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class m {
    public m() {
    }

    public static final void a(boolean r2, @NotNull Number r3) {
        Intrinsics.checkNotNullParameter(r3, "step");
        if (r2 == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Step must be positive, was: " + r3 + '.');
    }
}
