package com.yy.hiyo.bbs.bussiness.tag.bean;

import android.graphics.drawable.Drawable;
import com.yy.hiyo.bbs.base.bean.TagBean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class z {

    @NotNull
    private final TagBean a;

    @NotNull
    private final Drawable b;

    @NotNull
    private String c;

    public z(@NotNull TagBean r2, @NotNull Drawable r3) {
        Intrinsics.checkNotNullParameter(r2, "tagBean");
        Intrinsics.checkNotNullParameter(r3, "bgColor");
        this.a = r2;
        this.b = r3;
        this.c = "";
    }

    @NotNull
    public final TagBean a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final void c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof z) == true) goto L8;
        return false;
    L8:
        z r6 = (z) r5;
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
        return "TagViewData(tagBean=" + this.a + ", bgColor=" + this.b + ')';
    }
}
