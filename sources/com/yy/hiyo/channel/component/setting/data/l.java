package com.yy.hiyo.channel.component.setting.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    @NotNull
    private final Object a;

    @NotNull
    private String b;

    public l(@NotNull Object r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "tagId");
        Intrinsics.checkNotNullParameter(r3, "description");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    @NotNull
    public final Object b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof l) == true) goto L8;
        return false;
    L8:
        l r6 = (l) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "SelectorData(tagId=" + this.a + ", description=" + this.b + ')';
    }
}
