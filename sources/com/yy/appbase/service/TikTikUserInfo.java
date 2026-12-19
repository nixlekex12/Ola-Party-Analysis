package com.yy.appbase.service;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class TikTikUserInfo {

    @NotNull
    private final String accessToken;

    @NotNull
    private final String openId;
    private final long refreshExpiresIn;

    @NotNull
    private final String refreshToken;

    public TikTikUserInfo(@NotNull String r2, @NotNull String r3, @NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r2, "openId");
        Intrinsics.checkNotNullParameter(r3, "accessToken");
        Intrinsics.checkNotNullParameter(r4, "refreshToken");
        this.openId = r2;
        this.accessToken = r3;
        this.refreshToken = r4;
        this.refreshExpiresIn = r5;
    }

    public static /* synthetic */ TikTikUserInfo copy$default(TikTikUserInfo r3, String r4, String r5, String r6, long r7, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = r3.openId;
    L6:
        if ((r9 & 2) == 0) goto L8;
        r5 = r3.accessToken;
    L8:
        String r11 = r5;
        if ((r9 & 4) == 0) goto L11;
        r6 = r3.refreshToken;
    L11:
        String r0 = r6;
        if ((r9 & 8) == 0) goto L14;
        r7 = r3.refreshExpiresIn;
    L14:
        String r8 = r4;
        return r3.copy(r8, r11, r0, r7);
    }

    @NotNull
    public final String component1() {
        return this.openId;
    }

    @NotNull
    public final String component2() {
        return this.accessToken;
    }

    @NotNull
    public final String component3() {
        return this.refreshToken;
    }

    public final long component4() {
        return this.refreshExpiresIn;
    }

    @NotNull
    public final TikTikUserInfo copy(@NotNull String r8, @NotNull String r9, @NotNull String r10, long r11) {
        Intrinsics.checkNotNullParameter(r8, "openId");
        Intrinsics.checkNotNullParameter(r9, "accessToken");
        Intrinsics.checkNotNullParameter(r10, "refreshToken");
        return new TikTikUserInfo(r8, r9, r10, r11);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof TikTikUserInfo) == true) goto L8;
        return false;
    L8:
        TikTikUserInfo r9 = (TikTikUserInfo) r8;
        if (Intrinsics.c(this.openId, r9.openId) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.accessToken, r9.accessToken) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.refreshToken, r9.refreshToken) == true) goto L18;
        return false;
    L18:
        if (this.refreshExpiresIn == r9.refreshExpiresIn) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public final String getOpenId() {
        return this.openId;
    }

    public final long getRefreshExpiresIn() {
        return this.refreshExpiresIn;
    }

    @NotNull
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public int hashCode() {
        return (((((this.openId.hashCode() * 31) + this.accessToken.hashCode()) * 31) + this.refreshToken.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.refreshExpiresIn);
    }

    @NotNull
    public String toString() {
        return "TikTikUserInfo(openId=" + this.openId + ", accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", refreshExpiresIn=" + this.refreshExpiresIn + ')';
    }
}
