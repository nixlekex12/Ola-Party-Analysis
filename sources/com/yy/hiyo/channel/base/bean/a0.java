package com.yy.hiyo.channel.base.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import moneycom.yy.hiyo.proto.User;
import net.ihago.money.api.family.FamilyLvInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 {

    @NotNull
    private final FamilyLvInfo a;

    @NotNull
    private final List<User> b;
    private boolean c;

    public a0(@NotNull FamilyLvInfo r2, @NotNull List<User> r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "familyInfo");
        Intrinsics.checkNotNullParameter(r3, "topMember");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final FamilyLvInfo a() {
        return this.a;
    }

    @NotNull
    public final List<User> b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a0) == true) goto L8;
        return false;
    L8:
        a0 r6 = (a0) r5;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int r0 = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        boolean r1 = this.c;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    @NotNull
    public String toString() {
        return "FamilyProfileData(familyInfo=" + this.a + ", topMember=" + this.b + ", willBand=" + this.c + ')';
    }
}
