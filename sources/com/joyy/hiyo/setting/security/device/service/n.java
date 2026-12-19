package com.joyy.hiyo.setting.security.device.service;

import com.google.gson.annotations.SerializedName;
import com.yy.hiyo.http.BaseRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends BaseRes {

    @SerializedName("limit_by_secs")
    private final long d;

    public final long d() {
        return this.d;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof n) == true) goto L9;
        return false;
    L9:
        if (this.d == ((n) r8).d) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return androidx.privacysandbox.ads.adservices.adselection.b.a(this.d);
    }

    @Override // com.yy.hiyo.http.BaseRes
    @NotNull
    public String toString() {
        return "SetMainSendCodeRes(limitBySeconds=" + this.d + ')';
    }
}
