package com.inmobi.media;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ja {

    @NotNull
    public final Map<String, String> a;

    public ja(@NotNull Map<String, String> r2) {
        Intrinsics.checkNotNullParameter(r2, "requestParams");
        this.a = r2;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof ja) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((ja) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "NovatiqAdData(requestParams=" + this.a + ')';
    }
}
