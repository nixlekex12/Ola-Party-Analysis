package com.yy.hiyo.channel.creator.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public final class ChannelTemplatePartyData {

    @NotNull
    private final String description;

    @NotNull
    private final String icon;

    @NotNull
    private final String roomName;

    public ChannelTemplatePartyData() {
        this(null, null, null, 7, null);
    }

    public ChannelTemplatePartyData(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r3, "roomName");
        Intrinsics.checkNotNullParameter(r4, "description");
        this.icon = r2;
        this.roomName = r3;
        this.description = r4;
    }

    public /* synthetic */ ChannelTemplatePartyData(String r2, String r3, String r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = "";
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = "";
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = "";
    L11:
        this(r2, r3, r4);
    }

    public static /* synthetic */ ChannelTemplatePartyData copy$default(ChannelTemplatePartyData r0, String r1, String r2, String r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.icon;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.roomName;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.description;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @NotNull
    public final String component1() {
        return this.icon;
    }

    @NotNull
    public final String component2() {
        return this.roomName;
    }

    @NotNull
    public final String component3() {
        return this.description;
    }

    @NotNull
    public final ChannelTemplatePartyData copy(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r3, "roomName");
        Intrinsics.checkNotNullParameter(r4, "description");
        return new ChannelTemplatePartyData(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelTemplatePartyData) == true) goto L8;
        return false;
    L8:
        ChannelTemplatePartyData r6 = (ChannelTemplatePartyData) r5;
        if (Intrinsics.c(this.icon, r6.icon) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.roomName, r6.roomName) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.description, r6.description) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getRoomName() {
        return this.roomName;
    }

    public int hashCode() {
        return (((this.icon.hashCode() * 31) + this.roomName.hashCode()) * 31) + this.description.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChannelTemplatePartyData(icon=" + this.icon + ", roomName=" + this.roomName + ", description=" + this.description + ')';
    }
}
