package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b8 {

    @SerializedName("country")
    @NotNull
    private final String a;

    @SerializedName("flag")
    @NotNull
    private final String b;

    /* JADX WARN: Multi-variable type inference failed */
    public b8() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(null, r0, 3, 0 == true ? 1 : 0);
    }

    public b8(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "country");
        Intrinsics.checkNotNullParameter(r3, "flag");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ b8(String r2, String r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = "";
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = "";
    L8:
        this(r2, r3);
    }

    @NotNull
    public final String a() {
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
        if ((r5 instanceof b8) == true) goto L8;
        return false;
    L8:
        b8 r6 = (b8) r5;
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
        return "NationFlagInfo(country=" + this.a + ", flag=" + this.b + ')';
    }
}
