package com.yy.hiyo.wallet.prop.gift.data.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public final class GiftPanelIconInfo {

    @NotNull
    private final String icon;
    private final int interval;
    private final int showTime;

    public GiftPanelIconInfo(@NotNull String r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.ICON);
        this.icon = r2;
        this.showTime = r3;
        this.interval = r4;
    }

    public static /* synthetic */ GiftPanelIconInfo copy$default(GiftPanelIconInfo r0, String r1, int r2, int r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.icon;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.showTime;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.interval;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @NotNull
    public final String component1() {
        return this.icon;
    }

    public final int component2() {
        return this.showTime;
    }

    public final int component3() {
        return this.interval;
    }

    @NotNull
    public final GiftPanelIconInfo copy(@NotNull String r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.ICON);
        return new GiftPanelIconInfo(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftPanelIconInfo) == true) goto L8;
        return false;
    L8:
        GiftPanelIconInfo r6 = (GiftPanelIconInfo) r5;
        if (Intrinsics.c(this.icon, r6.icon) == true) goto L12;
        return false;
    L12:
        if (this.showTime == r6.showTime) goto L15;
        return false;
    L15:
        if (this.interval == r6.interval) goto L17;
        return false;
    L17:
        return true;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    public final int getInterval() {
        return this.interval;
    }

    public final int getShowTime() {
        return this.showTime;
    }

    public int hashCode() {
        return (((this.icon.hashCode() * 31) + this.showTime) * 31) + this.interval;
    }

    @NotNull
    public String toString() {
        return "GiftPanelIconInfo(icon=" + this.icon + ", showTime=" + this.showTime + ", interval=" + this.interval + ')';
    }
}
