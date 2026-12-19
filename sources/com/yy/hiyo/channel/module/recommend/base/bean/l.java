package com.yy.hiyo.channel.module.recommend.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements com.yy.appbase.recommend.bean.o {

    @NotNull
    private final String a;

    @NotNull
    private final String b;
    private final int c;

    public l(@NotNull String r2, @NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "contentText");
        Intrinsics.checkNotNullParameter(r3, "gid");
        this.a = r2;
        this.b = r3;
        this.c = r4;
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
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L17;
        return false;
    L17:
        return true;
    }

    @Override // com.yy.appbase.recommend.bean.o
    public int getPosition() {
        return this.c;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c;
    }

    @NotNull
    public String toString() {
        return "GangupHall(contentText=" + this.a + ", gid=" + this.b + ", pos=" + this.c + ')';
    }
}
