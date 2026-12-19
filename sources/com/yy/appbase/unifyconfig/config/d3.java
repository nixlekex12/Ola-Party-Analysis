package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d3 {

    @SerializedName("male")
    @NotNull
    private final o3 a;

    @SerializedName("female")
    @NotNull
    private final o3 b;

    @SerializedName("nogender")
    @NotNull
    private final o3 c;

    public d3() {
        this(null, null, null, 7, null);
    }

    public d3(@NotNull o3 r2, @NotNull o3 r3, @NotNull o3 r4) {
        Intrinsics.checkNotNullParameter(r2, "male");
        Intrinsics.checkNotNullParameter(r3, "female");
        Intrinsics.checkNotNullParameter(r4, "noGender");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ d3(o3 r7, o3 r8, o3 r9, int r10, DefaultConstructorMarker r11) {
        if ((r10 & 1) == 0) goto L6;
        r7 = new o3(null, null, null, 7, null);
    L6:
        if ((r10 & 2) == 0) goto L9;
        r8 = new o3(null, null, null, 7, null);
    L9:
        if ((r10 & 4) == 0) goto L11;
        r9 = new o3(null, null, null, 7, null);
    L11:
        this(r7, r8, r9);
    }

    @NotNull
    public final o3 a() {
        return this.b;
    }

    @NotNull
    public final o3 b() {
        return this.a;
    }

    @NotNull
    public final o3 c() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof d3) == true) goto L8;
        return false;
    L8:
        d3 r6 = (d3) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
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
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "DefaultGenderDressData(male=" + this.a + ", female=" + this.b + ", noGender=" + this.c + ')';
    }
}
