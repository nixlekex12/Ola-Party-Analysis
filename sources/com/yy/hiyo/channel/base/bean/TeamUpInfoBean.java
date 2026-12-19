package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class TeamUpInfoBean {

    @SerializedName("avatarUrl")
    @NotNull
    private String avatarUrl;

    @SerializedName("deepLink")
    @NotNull
    private String deepLink;

    @SerializedName("roomId")
    @NotNull
    private String roomId;

    @SerializedName("userId")
    @NotNull
    private String userId;

    public TeamUpInfoBean() {
        this(null, null, null, null, 15, null);
    }

    public TeamUpInfoBean(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "roomId");
        Intrinsics.checkNotNullParameter(r3, "userId");
        Intrinsics.checkNotNullParameter(r4, "avatarUrl");
        Intrinsics.checkNotNullParameter(r5, "deepLink");
        this.roomId = r2;
        this.userId = r3;
        this.avatarUrl = r4;
        this.deepLink = r5;
    }

    public /* synthetic */ TeamUpInfoBean(String r2, String r3, String r4, String r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = "";
    L6:
        if ((r6 & 2) == 0) goto L9;
        r3 = "";
    L9:
        if ((r6 & 4) == 0) goto L12;
        r4 = "";
    L12:
        if ((r6 & 8) == 0) goto L14;
        r5 = "";
    L14:
        this(r2, r3, r4, r5);
    }

    @NotNull
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    @NotNull
    public final String getDeepLink() {
        return this.deepLink;
    }

    @NotNull
    public final String getRoomId() {
        return this.roomId;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    public final void setAvatarUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.avatarUrl = r2;
    }

    public final void setDeepLink(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.deepLink = r2;
    }

    public final void setRoomId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.roomId = r2;
    }

    public final void setUserId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.userId = r2;
    }
}
