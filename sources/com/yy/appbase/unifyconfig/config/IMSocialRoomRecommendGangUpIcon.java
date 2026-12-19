package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
final class IMSocialRoomRecommendGangUpIcon {

    @SerializedName("gid")
    @NotNull
    private String gid;

    @SerializedName(RemoteMessageConst.Notification.ICON)
    @NotNull
    private String icon;

    /* JADX WARN: Multi-variable type inference failed */
    public IMSocialRoomRecommendGangUpIcon() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(null, r0, 3, 0 == true ? 1 : 0);
    }

    public IMSocialRoomRecommendGangUpIcon(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.ICON);
        this.gid = r2;
        this.icon = r3;
    }

    public /* synthetic */ IMSocialRoomRecommendGangUpIcon(String r2, String r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = "";
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = "";
    L8:
        this(r2, r3);
    }

    public static /* synthetic */ IMSocialRoomRecommendGangUpIcon copy$default(IMSocialRoomRecommendGangUpIcon r0, String r1, String r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.gid;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.icon;
    L9:
        return r0.copy(r1, r2);
    }

    @NotNull
    public final String component1() {
        return this.gid;
    }

    @NotNull
    public final String component2() {
        return this.icon;
    }

    @NotNull
    public final IMSocialRoomRecommendGangUpIcon copy(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.ICON);
        return new IMSocialRoomRecommendGangUpIcon(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof IMSocialRoomRecommendGangUpIcon) == true) goto L8;
        return false;
    L8:
        IMSocialRoomRecommendGangUpIcon r6 = (IMSocialRoomRecommendGangUpIcon) r5;
        if (Intrinsics.c(this.gid, r6.gid) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.icon, r6.icon) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    public int hashCode() {
        return (this.gid.hashCode() * 31) + this.icon.hashCode();
    }

    public final void setGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gid = r2;
    }

    public final void setIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.icon = r2;
    }

    @NotNull
    public String toString() {
        return "IMSocialRoomRecommendGangUpIcon(gid=" + this.gid + ", icon=" + this.icon + ')';
    }
}
