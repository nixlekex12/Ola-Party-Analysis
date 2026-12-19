package com.yy.hiyo.plugintools.voter.ui.creator.vh;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class s {

    @NotNull
    private final com.yy.hiyo.plugintools.voter.data.a a;
    private final boolean b;
    private int c;

    public s(@NotNull com.yy.hiyo.plugintools.voter.data.a r2, boolean r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "user");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ s(com.yy.hiyo.plugintools.voter.data.a r1, boolean r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = 0;
    L5:
        this(r1, r2, r3);
    }

    public final int a() {
        return this.c;
    }

    @NotNull
    public final com.yy.hiyo.plugintools.voter.data.a b() {
        return this.a;
    }

    public final boolean c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof s) == true) goto L8;
        return false;
    L8:
        s r6 = (s) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L17;
        return false;
    L17:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        boolean r1 = this.b;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return ((r0 + r2) * 31) + this.c;
    }

    @NotNull
    public String toString() {
        return "VotePanelSearchUser(user=" + this.a + ", isRadio=" + this.b + ", seatIndex=" + this.c + ')';
    }
}
