package androidx.privacysandbox.ads.adservices.topics;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    @NotNull
    private final List<c> a;

    public b(@NotNull List<c> r2) {
        Intrinsics.checkNotNullParameter(r2, "topics");
        this.a = r2;
    }

    @NotNull
    public final List<c> a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof b) == true) goto L8;
        return false;
    L8:
        b r5 = (b) r4;
        if (this.a.size() == r5.a.size()) goto L12;
        return false;
    L12:
        return Intrinsics.c(new HashSet(this.a), new HashSet(r5.a));
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.a});
    }

    @NotNull
    public String toString() {
        return "Topics=" + this.a;
    }
}
