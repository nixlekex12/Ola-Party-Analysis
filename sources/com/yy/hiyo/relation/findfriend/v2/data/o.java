package com.yy.hiyo.relation.findfriend.v2.data;

import com.yy.hiyo.bbs.base.bean.e0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class o implements e0 {

    @NotNull
    private final String a;

    public o(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
        this.a = r2;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof o) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((o) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "TitleItemData(title=" + this.a + ')';
    }
}
