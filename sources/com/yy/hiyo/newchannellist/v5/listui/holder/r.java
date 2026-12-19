package com.yy.hiyo.newchannellist.v5.listui.holder;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class r extends com.yy.hiyo.newchannellist.l {

    @NotNull
    private final String A;

    @NotNull
    private List<String> B;

    @NotNull
    private final String C;

    @NotNull
    private final String D;

    @NotNull
    private final String x;

    @NotNull
    private final String y;

    @NotNull
    private final String z;

    public r(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull List<String> r6, @NotNull String r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "title");
        Intrinsics.checkNotNullParameter(r4, "cover");
        Intrinsics.checkNotNullParameter(r5, "typeIcon");
        Intrinsics.checkNotNullParameter(r6, "avatars");
        Intrinsics.checkNotNullParameter(r7, "btnText");
        Intrinsics.checkNotNullParameter(r8, "btnTextColor");
        this.x = r2;
        this.y = r3;
        this.z = r4;
        this.A = r5;
        this.B = r6;
        this.C = r7;
        this.D = r8;
    }

    @NotNull
    public final List<String> G() {
        return this.B;
    }

    @NotNull
    public final String H() {
        return this.C;
    }

    @NotNull
    public final String I() {
        return this.D;
    }

    @NotNull
    public final String J() {
        return this.x;
    }

    @NotNull
    public final String K() {
        return this.z;
    }

    @NotNull
    public final String L() {
        return this.y;
    }

    @NotNull
    public final String M() {
        return this.A;
    }

    public final void N(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.B = r2;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof r) == true) goto L8;
        return false;
    L8:
        r r6 = (r) r5;
        if (Intrinsics.c(this.x, r6.x) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.y, r6.y) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.z, r6.z) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.A, r6.A) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.B, r6.B) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.C, r6.C) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.D, r6.D) == true) goto L29;
        return false;
    L29:
        return true;
    }

    public int hashCode() {
        return (((((((((((this.x.hashCode() * 31) + this.y.hashCode()) * 31) + this.z.hashCode()) * 31) + this.A.hashCode()) * 31) + this.B.hashCode()) * 31) + this.C.hashCode()) * 31) + this.D.hashCode();
    }

    @NotNull
    public String toString() {
        return "QuickJoinItem(cid=" + this.x + ", title=" + this.y + ", cover=" + this.z + ", typeIcon=" + this.A + ", avatars=" + this.B + ", btnText=" + this.C + ", btnTextColor=" + this.D + ')';
    }
}
