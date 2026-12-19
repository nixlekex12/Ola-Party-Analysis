package com.yy.hiyo.cactivity.create;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
final class c0 {

    @SerializedName("awardRuleType")
    private final int a;

    @SerializedName("allowGainAward")
    private final boolean b;

    @SerializedName("selectedAwards")
    @NotNull
    private final List<e0> c;

    public c0() {
        this(0, false, null, 7, null);
    }

    public c0(int r2, boolean r3, @NotNull List<e0> r4) {
        Intrinsics.checkNotNullParameter(r4, "selectedAwards");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ c0(int r2, boolean r3, List r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = 0;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = false;
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = kotlin.collections.r.m();
    L11:
        this(r2, r3, r4);
    }

    public final boolean a() {
        return this.b;
    }

    @NotNull
    public final List<e0> b() {
        return this.c;
    }

    public final int c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof c0) == true) goto L8;
        return false;
    L8:
        c0 r6 = (c0) r5;
        if (this.a == r6.a) goto L12;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int r0 = this.a * 31;
        boolean r1 = this.b;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return ((r0 + r2) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "H5AwardConfig(type=" + this.a + ", allowGainAward=" + this.b + ", selectedAwards=" + this.c + ')';
    }
}
