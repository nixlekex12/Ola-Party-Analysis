package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class t5 {

    @SerializedName("top_switch")
    private final boolean a;

    public t5() {
        this(false, 1, null);
    }

    public t5(boolean r1) {
        this.a = r1;
    }

    public /* synthetic */ t5(boolean r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        this(r1);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof t5) == true) goto L9;
        return false;
    L9:
        if (this.a == ((t5) r4).a) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        boolean r0 = this.a;
        if (r0 == false) goto L6;
        return 1;
    L6:
        return r0 ? 1 : 0;
    }

    @NotNull
    public String toString() {
        return "HomeScrollTopData(topSwitch=" + this.a + ')';
    }
}
