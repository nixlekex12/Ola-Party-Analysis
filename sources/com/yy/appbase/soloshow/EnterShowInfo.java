package com.yy.appbase.soloshow;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class EnterShowInfo {

    @NotNull
    private String token;

    @NotNull
    private String type;
    private long uid;

    public EnterShowInfo(@NotNull String r2, long r3, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r5, "token");
        this.type = r2;
        this.uid = r3;
        this.token = r5;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setToken(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.token = r2;
    }

    public final void setType(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.type = r2;
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }
}
