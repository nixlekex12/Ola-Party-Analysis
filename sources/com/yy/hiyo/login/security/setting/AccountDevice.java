package com.yy.hiyo.login.security.setting;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public final class AccountDevice {

    @SerializedName("dev_id")
    @NotNull
    private String devId;

    @SerializedName("dev_type")
    @NotNull
    private String devType;

    @SerializedName("is_major")
    private boolean isMajor;

    @SerializedName("last_login_timestamp")
    private long lastLoginTimestamp;

    /* JADX WARN: Multi-variable type inference failed */
    public AccountDevice() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public AccountDevice(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "devId");
        this.devId = r2;
        this.devType = "";
    }

    public /* synthetic */ AccountDevice(String r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = "";
    L5:
        this(r1);
    }

    public static /* synthetic */ AccountDevice copy$default(AccountDevice r0, String r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.devId;
    L6:
        return r0.copy(r1);
    }

    @NotNull
    public final String component1() {
        return this.devId;
    }

    @NotNull
    public final AccountDevice copy(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "devId");
        return new AccountDevice(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof AccountDevice) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.devId, ((AccountDevice) r4).devId) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @NotNull
    public final String getDevId() {
        return this.devId;
    }

    @NotNull
    public final String getDevType() {
        return this.devType;
    }

    public final long getLastLoginTimestamp() {
        return this.lastLoginTimestamp;
    }

    public int hashCode() {
        return this.devId.hashCode();
    }

    public final boolean isMajor() {
        return this.isMajor;
    }

    public final void setDevId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.devId = r2;
    }

    public final void setDevType(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.devType = r2;
    }

    public final void setLastLoginTimestamp(long r1) {
        this.lastLoginTimestamp = r1;
    }

    public final void setMajor(boolean r1) {
        this.isMajor = r1;
    }

    @NotNull
    public String toString() {
        return "AccountDevice(devId=" + this.devId + ')';
    }
}
