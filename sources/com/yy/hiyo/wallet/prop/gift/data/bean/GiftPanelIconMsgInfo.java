package com.yy.hiyo.wallet.prop.gift.data.bean;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public final class GiftPanelIconMsgInfo extends c {
    private final int giftId;

    @Nullable
    private final GiftPanelIconInfo iconInfo;
    private final boolean isShowInAllRoom;

    @NotNull
    private final String roomId;

    public GiftPanelIconMsgInfo(@NotNull String r2, boolean r3, @Nullable GiftPanelIconInfo r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "roomId");
        this.roomId = r2;
        this.isShowInAllRoom = r3;
        this.iconInfo = r4;
        this.giftId = r5;
    }

    public static /* synthetic */ GiftPanelIconMsgInfo copy$default(GiftPanelIconMsgInfo r0, String r1, boolean r2, GiftPanelIconInfo r3, int r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.roomId;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.isShowInAllRoom;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.iconInfo;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.giftId;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    @NotNull
    public final String component1() {
        return this.roomId;
    }

    public final boolean component2() {
        return this.isShowInAllRoom;
    }

    @Nullable
    public final GiftPanelIconInfo component3() {
        return this.iconInfo;
    }

    public final int component4() {
        return this.giftId;
    }

    @NotNull
    public final GiftPanelIconMsgInfo copy(@NotNull String r2, boolean r3, @Nullable GiftPanelIconInfo r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "roomId");
        return new GiftPanelIconMsgInfo(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftPanelIconMsgInfo) == true) goto L8;
        return false;
    L8:
        GiftPanelIconMsgInfo r6 = (GiftPanelIconMsgInfo) r5;
        if (Intrinsics.c(this.roomId, r6.roomId) == true) goto L12;
        return false;
    L12:
        if (this.isShowInAllRoom == r6.isShowInAllRoom) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.iconInfo, r6.iconInfo) == true) goto L18;
        return false;
    L18:
        if (this.giftId == r6.giftId) goto L20;
        return false;
    L20:
        return true;
    }

    public final int getGiftId() {
        return this.giftId;
    }

    @Nullable
    public final GiftPanelIconInfo getIconInfo() {
        return this.iconInfo;
    }

    @NotNull
    public final String getRoomId() {
        return this.roomId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public int hashCode() {
        int r0 = this.roomId.hashCode() * 31;
        boolean r1 = this.isShowInAllRoom;
        ?? r2 = r1;
        if (r1 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = (r0 + r2) * 31;
        GiftPanelIconInfo r4 = this.iconInfo;
        if (r4 != null) goto L8;
        int r5 = 0;
    L10:
        return ((r3 + r5) * 31) + this.giftId;
    L8:
        r5 = r4.hashCode();
        goto L10
    }

    public final boolean isShowInAllRoom() {
        return this.isShowInAllRoom;
    }

    @NotNull
    public String toString() {
        return "GiftPanelIconMsgInfo(roomId=" + this.roomId + ", isShowInAllRoom=" + this.isShowInAllRoom + ", iconInfo=" + this.iconInfo + ", giftId=" + this.giftId + ')';
    }
}
