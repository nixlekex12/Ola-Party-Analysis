package com.yy.hiyo.pk.video.data.entity;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.pksys.StageLv;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class PkUserData extends com.yy.base.event.kvo.e implements a {

    @NotNull
    private final String avatar;

    @NotNull
    private String cid;

    @NotNull
    private final String countryCode;
    private boolean isCarousel;

    @NotNull
    private String name;

    @NotNull
    private final String nick;

    @KvoFieldAnnotation(name = "kvo_pkStageLevel")
    @Nullable
    private StageLv pkStageLevel;
    private final int pkStatus;

    @NotNull
    private String roomAvatar;
    private final long uid;

    @NotNull
    private String vcid;

    @NotNull
    private final String vid;

    public PkUserData(long r2, @NotNull String r4, @NotNull String r5, int r6, @NotNull String r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r4, "nick");
        Intrinsics.checkNotNullParameter(r5, "avatar");
        Intrinsics.checkNotNullParameter(r7, "countryCode");
        Intrinsics.checkNotNullParameter(r8, "vid");
        this.uid = r2;
        this.nick = r4;
        this.avatar = r5;
        this.pkStatus = r6;
        this.countryCode = r7;
        this.vid = r8;
        this.roomAvatar = "";
        this.name = "";
        this.vcid = "";
        this.cid = "";
    }

    public /* synthetic */ PkUserData(long r11, String r13, String r14, int r15, String r16, String r17, int r18, DefaultConstructorMarker r19) {
        if ((r18 & 16) == 0) goto L5;
        String r8 = "";
    L7:
        if ((r18 & 32) == 0) goto L9;
        String r9 = "";
    L10:
        this(r11, r13, r14, r15, r8, r9);
        return;
    L9:
        r9 = r17;
        goto L10
    L5:
        r8 = r16;
        goto L7
    }

    public static /* synthetic */ PkUserData copy$default(PkUserData r8, long r9, String r11, String r12, int r13, String r14, String r15, int r16, Object r17) {
        if ((r16 & 1) == 0) goto L5;
        long r1 = r8.uid;
    L7:
        if ((r16 & 2) == 0) goto L9;
        String r3 = r8.nick;
    L11:
        if ((r16 & 4) == 0) goto L13;
        String r4 = r8.avatar;
    L15:
        if ((r16 & 8) == 0) goto L17;
        int r5 = r8.pkStatus;
    L19:
        if ((r16 & 16) == 0) goto L21;
        String r6 = r8.countryCode;
    L23:
        if ((r16 & 32) == 0) goto L25;
        String r7 = r8.vid;
    L27:
        return r8.copy(r1, r3, r4, r5, r6, r7);
    L25:
        r7 = r15;
        goto L27
    L21:
        r6 = r14;
        goto L23
    L17:
        r5 = r13;
        goto L19
    L13:
        r4 = r12;
        goto L15
    L9:
        r3 = r11;
        goto L11
    L5:
        r1 = r9;
        goto L7
    }

    public final long component1() {
        return this.uid;
    }

    @NotNull
    public final String component2() {
        return this.nick;
    }

    @NotNull
    public final String component3() {
        return this.avatar;
    }

    public final int component4() {
        return this.pkStatus;
    }

    @NotNull
    public final String component5() {
        return this.countryCode;
    }

    @NotNull
    public final String component6() {
        return this.vid;
    }

    @NotNull
    public final PkUserData copy(long r10, @NotNull String r12, @NotNull String r13, int r14, @NotNull String r15, @NotNull String r16) {
        Intrinsics.checkNotNullParameter(r12, "nick");
        Intrinsics.checkNotNullParameter(r13, "avatar");
        Intrinsics.checkNotNullParameter(r15, "countryCode");
        Intrinsics.checkNotNullParameter(r16, "vid");
        return new PkUserData(r10, r12, r13, r14, r15, r16);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof PkUserData) == true) goto L8;
        return false;
    L8:
        PkUserData r9 = (PkUserData) r8;
        if (this.uid == r9.uid) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.nick, r9.nick) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.avatar, r9.avatar) == true) goto L18;
        return false;
    L18:
        if (this.pkStatus == r9.pkStatus) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.countryCode, r9.countryCode) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.vid, r9.vid) == true) goto L26;
        return false;
    L26:
        return true;
    }

    @NotNull
    public final String getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final String getCid() {
        return this.cid;
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getNick() {
        return this.nick;
    }

    @Nullable
    public final StageLv getPkStageLevel() {
        return this.pkStageLevel;
    }

    public final int getPkStatus() {
        return this.pkStatus;
    }

    @NotNull
    public final String getRoomAvatar() {
        return this.roomAvatar;
    }

    public final long getUid() {
        return this.uid;
    }

    @NotNull
    public final String getVcid() {
        return this.vcid;
    }

    @NotNull
    public final String getVid() {
        return this.vid;
    }

    public int hashCode() {
        return (((((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.uid) * 31) + this.nick.hashCode()) * 31) + this.avatar.hashCode()) * 31) + this.pkStatus) * 31) + this.countryCode.hashCode()) * 31) + this.vid.hashCode();
    }

    public final boolean isCarousel() {
        return this.isCarousel;
    }

    public final void setCarousel(boolean r1) {
        this.isCarousel = r1;
    }

    public final void setCid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cid = r2;
    }

    public final void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.name = r2;
    }

    public final void setPkStageLevel(@Nullable StageLv r2) {
        setValue("kvo_pkStageLevel", r2);
    }

    public final void setRoomAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.roomAvatar = r2;
    }

    public final void setVcid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.vcid = r2;
    }

    @NotNull
    public String toString() {
        return "PkUserData(uid=" + this.uid + ", nick=" + this.nick + ", avatar=" + this.avatar + ", pkStatus=" + this.pkStatus + ", countryCode=" + this.countryCode + ", vid=" + this.vid + ')';
    }
}
