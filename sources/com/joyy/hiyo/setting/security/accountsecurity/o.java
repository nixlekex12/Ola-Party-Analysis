package com.joyy.hiyo.setting.security.accountsecurity;

import com.google.gson.annotations.SerializedName;
import com.yy.hiyo.http.BaseRes;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends BaseRes {

    @SerializedName("binds")
    @NotNull
    private List<p> d;

    /* JADX WARN: Multi-variable type inference failed */
    public o() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public o(@NotNull List<p> r2) {
        Intrinsics.checkNotNullParameter(r2, "binds");
        this.d = r2;
    }

    public /* synthetic */ o(List r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = kotlin.collections.r.m();
    L5:
        this(r1);
    }

    @NotNull
    public final List<p> d() {
        return this.d;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof o) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.d, ((o) r4).d) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.d.hashCode();
    }

    @Override // com.yy.hiyo.http.BaseRes
    @NotNull
    public String toString() {
        return "BindsRes(binds=" + this.d + ')';
    }
}
