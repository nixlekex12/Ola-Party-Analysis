package com.yy.hiyo.channel.plugins.family.base;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class h {

    @NotNull
    private final c a;

    @NotNull
    private final String b;

    public h(@NotNull c r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "familyInfo");
        Intrinsics.checkNotNullParameter(r3, "jumpUrl");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final c a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof h) == true) goto L8;
        return false;
    L8:
        h r6 = (h) r5;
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
        return "FamilyUpgradeInfo(familyInfo=" + this.a + ", jumpUrl=" + this.b + ')';
    }
}
