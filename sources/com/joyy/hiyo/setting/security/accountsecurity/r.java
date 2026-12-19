package com.joyy.hiyo.setting.security.accountsecurity;

import com.google.gson.annotations.SerializedName;
import com.yy.hiyo.http.BaseRes;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends BaseRes {

    @SerializedName("bind_session_key")
    @NotNull
    private final String d;

    /* JADX WARN: Multi-variable type inference failed */
    public r() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public r(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "bindSessionKey");
        this.d = r2;
    }

    public /* synthetic */ r(String r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = "";
    L5:
        this(r1);
    }

    @NotNull
    public final String d() {
        return this.d;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof r) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.d, ((r) r4).d) == true) goto L11;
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
        return "MobileChangeRes(bindSessionKey=" + this.d + ')';
    }
}
