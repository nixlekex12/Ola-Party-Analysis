package com.yy.hiyo.camera.album.models;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends com.yy.hiyo.camera.base.ablum.models.b {

    @NotNull
    private final String a;

    public d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
        this.a = r2;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof d) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((d) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "ThumbnailSection(title=" + this.a + ')';
    }
}
