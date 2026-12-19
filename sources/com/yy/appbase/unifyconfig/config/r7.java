package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class r7 {

    @SerializedName("interval_days")
    private final int a;

    public r7() {
        this(0, 1, null);
    }

    public r7(int r1) {
        this.a = r1;
    }

    public /* synthetic */ r7(int r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 0;
    L5:
        this(r1);
    }

    public final int a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof r7) == true) goto L9;
        return false;
    L9:
        if (this.a == ((r7) r4).a) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "ModifyIntervalConfigData(genderModifyInterval=" + this.a + ')';
    }
}
