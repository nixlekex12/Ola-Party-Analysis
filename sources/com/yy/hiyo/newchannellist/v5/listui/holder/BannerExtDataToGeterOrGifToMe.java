package com.yy.hiyo.newchannellist.v5.listui.holder;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public final class BannerExtDataToGeterOrGifToMe {

    @SerializedName("avatar")
    @Nullable
    private final String avatar;

    @SerializedName("ch")
    @Nullable
    private final RoomTabItem.Builder ch;

    @SerializedName("nickname")
    @Nullable
    private final String nickName;

    @SerializedName("uid")
    @Nullable
    private final Long uid;

    public BannerExtDataToGeterOrGifToMe(@Nullable RoomTabItem.Builder r1, @Nullable String r2, @Nullable String r3, @Nullable Long r4) {
        this.ch = r1;
        this.avatar = r2;
        this.nickName = r3;
        this.uid = r4;
    }

    public /* synthetic */ BannerExtDataToGeterOrGifToMe(RoomTabItem.Builder r2, String r3, String r4, Long r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 2) == 0) goto L6;
        r3 = "";
    L6:
        if ((r6 & 4) == 0) goto L9;
        r4 = "";
    L9:
        if ((r6 & 8) == 0) goto L11;
        r5 = 0L;
    L11:
        this(r2, r3, r4, r5);
    }

    public static /* synthetic */ BannerExtDataToGeterOrGifToMe copy$default(BannerExtDataToGeterOrGifToMe r0, RoomTabItem.Builder r1, String r2, String r3, Long r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.ch;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.avatar;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.nickName;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.uid;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    @Nullable
    public final RoomTabItem.Builder component1() {
        return this.ch;
    }

    @Nullable
    public final String component2() {
        return this.avatar;
    }

    @Nullable
    public final String component3() {
        return this.nickName;
    }

    @Nullable
    public final Long component4() {
        return this.uid;
    }

    @NotNull
    public final BannerExtDataToGeterOrGifToMe copy(@Nullable RoomTabItem.Builder r2, @Nullable String r3, @Nullable String r4, @Nullable Long r5) {
        return new BannerExtDataToGeterOrGifToMe(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof BannerExtDataToGeterOrGifToMe) == true) goto L8;
        return false;
    L8:
        BannerExtDataToGeterOrGifToMe r6 = (BannerExtDataToGeterOrGifToMe) r5;
        if (Intrinsics.c(this.ch, r6.ch) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.avatar, r6.avatar) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.nickName, r6.nickName) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.uid, r6.uid) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @Nullable
    public final String getAvatar() {
        return this.avatar;
    }

    @Nullable
    public final RoomTabItem.Builder getCh() {
        return this.ch;
    }

    @Nullable
    public final String getNickName() {
        return this.nickName;
    }

    @Nullable
    public final Long getUid() {
        return this.uid;
    }

    public int hashCode() {
        RoomTabItem.Builder r0 = this.ch;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        String r4 = this.avatar;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (r3 + r5) * 31;
        String r7 = this.nickName;
        if (r7 != null) goto L13;
        int r8 = 0;
    L14:
        int r9 = (r6 + r8) * 31;
        Long r10 = this.uid;
        if (r10 == null) goto L19;
        r1 = r10.hashCode();
    L19:
        return r9 + r1;
    L13:
        r8 = r7.hashCode();
        goto L14
    L9:
        r5 = r4.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "BannerExtDataToGeterOrGifToMe(ch=" + this.ch + ", avatar=" + this.avatar + ", nickName=" + this.nickName + ", uid=" + this.uid + ')';
    }
}
