package androidx.privacysandbox.ads.adservices.adselection;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    private final long a;

    @NotNull
    private final Uri b;

    public c(long r2, @NotNull Uri r4) {
        Intrinsics.checkNotNullParameter(r4, "renderUri");
        this.a = r2;
        this.b = r4;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof c) == true) goto L8;
        return false;
    L8:
        c r9 = (c) r8;
        if (this.a == r9.a) goto L11;
    L13:
        return false;
    L11:
        if (Intrinsics.c(this.b, r9.b) == false) goto L13;
        return true;
    }

    public int hashCode() {
        return (b.a(this.a) * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdSelectionOutcome: adSelectionId=" + this.a + ", renderUri=" + this.b;
    }
}
