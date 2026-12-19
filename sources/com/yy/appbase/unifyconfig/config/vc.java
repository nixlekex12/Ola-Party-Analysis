package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class vc {

    @SerializedName("nation_list")
    @NotNull
    private final List<b8> a;

    /* JADX WARN: Multi-variable type inference failed */
    public vc() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public vc(@NotNull List<b8> r2) {
        Intrinsics.checkNotNullParameter(r2, "nationList");
        this.a = r2;
    }

    public /* synthetic */ vc(List r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = new ArrayList();
    L5:
        this(r1);
    }

    @NotNull
    public final List<b8> a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof vc) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((vc) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "UserNationFlagData(nationList=" + this.a + ')';
    }
}
