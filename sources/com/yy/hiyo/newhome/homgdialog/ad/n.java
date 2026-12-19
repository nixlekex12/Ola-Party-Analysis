package com.yy.hiyo.newhome.homgdialog.ad;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    @NotNull
    private final String a;
    private final int b;

    @NotNull
    private final String c;

    public n(@NotNull String r2, int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "icon_url");
        Intrinsics.checkNotNullParameter(r4, "jump_url");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public final int a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof n) == true) goto L8;
        return false;
    L8:
        n r6 = (n) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "PopupDialogInfo(icon_url=" + this.a + ", iconType=" + this.b + ", jump_url=" + this.c + ')';
    }
}
