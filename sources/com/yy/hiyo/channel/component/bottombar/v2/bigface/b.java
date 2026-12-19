package com.yy.hiyo.channel.component.bottombar.v2.bigface;

import com.yy.hiyo.bigface.base.data.bean.BigFaceTabInfoBean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    private final int a;

    @NotNull
    private final BigFaceTabInfoBean b;

    @NotNull
    private final com.yy.hiyo.emotion.base.container.page.c c;

    public b(int r2, @NotNull BigFaceTabInfoBean r3, @NotNull com.yy.hiyo.emotion.base.container.page.c r4) {
        Intrinsics.checkNotNullParameter(r3, "dbBean");
        Intrinsics.checkNotNullParameter(r4, "pageEntity");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final BigFaceTabInfoBean a() {
        return this.b;
    }

    @NotNull
    public final com.yy.hiyo.emotion.base.container.page.c b() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof b) == true) goto L8;
        return false;
    L8:
        b r6 = (b) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "BigFacePageEntity(index=" + this.a + ", dbBean=" + this.b + ", pageEntity=" + this.c + ')';
    }
}
