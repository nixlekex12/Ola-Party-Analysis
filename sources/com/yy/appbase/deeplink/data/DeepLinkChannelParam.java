package com.yy.appbase.deeplink.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
@Parcelize
public final class DeepLinkChannelParam implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DeepLinkChannelParam> CREATOR = null;

    @SerializedName("anchorTypeId")
    private int anchorTypeId;

    @SerializedName("guideIdx")
    private int guideIdx;

    @SerializedName("isDeal")
    private boolean isDeal;

    @SerializedName("isNeedRefreshData")
    private boolean isNeedRefreshData;

    @SerializedName("isShowFinger")
    private boolean isShowFinger;

    @SerializedName("jumpUrl")
    @Nullable
    private String jumpUrl;

    @SerializedName("lightGuideRoom")
    private boolean lightGuideRoom;

    @SerializedName("operationType")
    @Nullable
    private String operationType;

    @SerializedName("guideGid")
    @Nullable
    private String quickJoinGid;

    @SerializedName("recommendUid")
    @Nullable
    private Long recommendUid;

    @SerializedName("roomIndex")
    private int roomIndex;

    @SerializedName("roomType")
    private int roomType;

    @SerializedName("sex")
    private int sex;

    @SerializedName("subTabIndex")
    private int subTabIndex;

    @SerializedName("targetTab")
    private int targetChannelTab;

    @SerializedName("targetTabId")
    private long targetChannelTabId;

    @SerializedName("targetTopBar")
    private int targetChannelTopBar;

    @SerializedName("useGoodAnchor")
    private boolean useGoodAnchor;

    public static final class a implements Parcelable.Creator<DeepLinkChannelParam> {
        public a() {
        }

        @NotNull
        public final DeepLinkChannelParam a(@NotNull Parcel r25) {
            Intrinsics.checkNotNullParameter(r25, "parcel");
            if (r25.readInt() == 0) goto L5;
            boolean r5 = true;
        L7:
            if (r25.readInt() != 0) goto L9;
            Long r2 = null;
        L10:
            Long r6 = r2;
            String r7 = r25.readString();
            int r8 = r25.readInt();
            int r9 = r25.readInt();
            if (r25.readInt() == 0) goto L13;
            boolean r10 = true;
        L14:
            long r11 = r25.readLong();
            if (r25.readInt() == 0) goto L17;
            boolean r13 = true;
        L18:
            int r14 = r25.readInt();
            int r15 = r25.readInt();
            if (r25.readInt() == 0) goto L21;
            boolean r16 = true;
        L22:
            int r17 = r25.readInt();
            int r18 = r25.readInt();
            String r19 = r25.readString();
            String r22 = r25.readString();
            if (r25.readInt() == 0) goto L25;
            boolean r23 = true;
        L26:
            boolean r3 = r5;
            boolean r12 = r10;
            boolean r110 = r13;
            boolean r111 = r16;
            boolean r112 = r23;
            return new DeepLinkChannelParam(r3, r6, r7, r8, r9, r12, r11, r110, r14, r15, r111, r17, r18, r19, r22, r112, r25.readInt(), r25.readInt());
        L25:
            r23 = false;
            goto L26
        L21:
            r16 = false;
            goto L22
        L17:
            r13 = false;
            goto L18
        L13:
            r10 = false;
            goto L14
        L9:
            r2 = Long.valueOf(r25.readLong());
            goto L10
        L5:
            r5 = false;
            goto L7
        }

        @NotNull
        public final DeepLinkChannelParam[] b(int r1) {
            return new DeepLinkChannelParam[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ DeepLinkChannelParam createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ DeepLinkChannelParam[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public DeepLinkChannelParam() {
        this(false, null, null, 0, 0, false, 0, false, 0, 0, false, 0, 0, null, null, false, 0, 0, 262143, null);
    }

    public DeepLinkChannelParam(boolean r4, @Nullable Long r5, @Nullable String r6, int r7, int r8, boolean r9, long r10, boolean r12, int r13, int r14, boolean r15, int r16, int r17, @Nullable String r18, @Nullable String r19, boolean r20, int r21, int r22) {
        this.isShowFinger = r4;
        this.recommendUid = r5;
        this.operationType = r6;
        this.targetChannelTopBar = r7;
        this.targetChannelTab = r8;
        this.isNeedRefreshData = r9;
        this.targetChannelTabId = r10;
        this.isDeal = r12;
        this.sex = r13;
        this.roomType = r14;
        this.useGoodAnchor = r15;
        this.roomIndex = r16;
        this.subTabIndex = r17;
        this.jumpUrl = r18;
        this.quickJoinGid = r19;
        this.lightGuideRoom = r20;
        this.guideIdx = r21;
        this.anchorTypeId = r22;
    }

    public /* synthetic */ DeepLinkChannelParam(boolean r21, Long r22, String r23, int r24, int r25, boolean r26, long r27, boolean r29, int r30, int r31, boolean r32, int r33, int r34, String r35, String r36, boolean r37, int r38, int r39, int r40, DefaultConstructorMarker r41) {
        if ((r40 & 1) == 0) goto L5;
        boolean r1 = false;
    L6:
        long r4 = -1;
        if ((r40 & 2) == 0) goto L9;
        Long r3 = -1L;
    L11:
        if ((r40 & 4) == 0) goto L13;
        String r6 = null;
    L15:
        if ((r40 & 8) == 0) goto L17;
        int r8 = 0;
    L19:
        if ((r40 & 16) == 0) goto L21;
        int r9 = -1;
    L23:
        if ((r40 & 32) == 0) goto L25;
        boolean r11 = false;
    L27:
        if ((r40 & 64) != 0) goto L31;
        r4 = r27;
    L31:
        if ((r40 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        boolean r12 = false;
    L35:
        if ((r40 & 256) == 0) goto L37;
        int r13 = -1;
    L39:
        if ((r40 & 512) == 0) goto L41;
        int r14 = -1;
    L43:
        if ((r40 & Segment.SHARE_MINIMUM) == 0) goto L45;
        boolean r15 = false;
    L47:
        if ((r40 & 2048) == 0) goto L49;
        int r2 = -1;
    L51:
        if ((r40 & 4096) == 0) goto L53;
        int r7 = -1;
    L55:
        if ((r40 & Segment.SIZE) == 0) goto L57;
        String r10 = null;
    L58:
        String r16 = r10;
        if ((r40 & 16384) == 0) goto L61;
        String r17 = null;
    L63:
        if ((r40 & 32768) == 0) goto L65;
        boolean r18 = false;
    L67:
        if ((r40 & 65536) == 0) goto L69;
        int r19 = -1;
    L71:
        if ((r40 & 131072) == 0) goto L73;
        int r0 = -1;
    L74:
        this(r1, r3, r6, r8, r9, r11, r4, r12, r13, r14, r15, r2, r7, r16, r17, r18, r19, r0);
        return;
    L73:
        r0 = r39;
        goto L74
    L69:
        r19 = r38;
        goto L71
    L65:
        r18 = r37;
        goto L67
    L61:
        r17 = r36;
        goto L63
    L57:
        r10 = r35;
        goto L58
    L53:
        r7 = r34;
        goto L55
    L49:
        r2 = r33;
        goto L51
    L45:
        r15 = r32;
        goto L47
    L41:
        r14 = r31;
        goto L43
    L37:
        r13 = r30;
        goto L39
    L33:
        r12 = r29;
        goto L35
    L25:
        r11 = r26;
        goto L27
    L21:
        r9 = r25;
        goto L23
    L17:
        r8 = r24;
        goto L19
    L13:
        r6 = r23;
        goto L15
    L9:
        r3 = r22;
        goto L11
    L5:
        r1 = r21;
        goto L6
    }

    public static /* synthetic */ DeepLinkChannelParam copy$default(DeepLinkChannelParam r17, boolean r18, Long r19, String r20, int r21, int r22, boolean r23, long r24, boolean r26, int r27, int r28, boolean r29, int r30, int r31, String r32, String r33, boolean r34, int r35, int r36, int r37, Object r38) {
        if ((r37 & 1) == 0) goto L5;
        boolean r2 = r17.isShowFinger;
    L7:
        if ((r37 & 2) == 0) goto L9;
        Long r3 = r17.recommendUid;
    L11:
        if ((r37 & 4) == 0) goto L13;
        String r4 = r17.operationType;
    L15:
        if ((r37 & 8) == 0) goto L17;
        int r5 = r17.targetChannelTopBar;
    L19:
        if ((r37 & 16) == 0) goto L21;
        int r6 = r17.targetChannelTab;
    L23:
        if ((r37 & 32) == 0) goto L25;
        boolean r7 = r17.isNeedRefreshData;
    L27:
        if ((r37 & 64) == 0) goto L29;
        long r8 = r17.targetChannelTabId;
    L31:
        if ((r37 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        boolean r10 = r17.isDeal;
    L35:
        if ((r37 & 256) == 0) goto L37;
        int r11 = r17.sex;
    L39:
        if ((r37 & 512) == 0) goto L41;
        int r12 = r17.roomType;
    L43:
        if ((r37 & Segment.SHARE_MINIMUM) == 0) goto L45;
        boolean r13 = r17.useGoodAnchor;
    L47:
        if ((r37 & 2048) == 0) goto L49;
        int r14 = r17.roomIndex;
    L51:
        if ((r37 & 4096) == 0) goto L53;
        int r15 = r17.subTabIndex;
    L54:
        int r39 = r15;
        if ((r37 & Segment.SIZE) == 0) goto L57;
        String r16 = r17.jumpUrl;
    L58:
        String r310 = r16;
        if ((r37 & 16384) == 0) goto L61;
        String r110 = r17.quickJoinGid;
    L62:
        String r311 = r110;
        if ((r37 & 32768) == 0) goto L65;
        boolean r111 = r17.lightGuideRoom;
    L66:
        boolean r312 = r111;
        if ((r37 & 65536) == 0) goto L69;
        int r112 = r17.guideIdx;
    L71:
        if ((r37 & 131072) == 0) goto L73;
        int r1 = r17.anchorTypeId;
    L75:
        return r17.copy(r2, r3, r4, r5, r6, r7, r8, r10, r11, r12, r13, r14, r39, r310, r311, r312, r112, r1);
    L73:
        r1 = r36;
        goto L75
    L69:
        r112 = r35;
        goto L71
    L65:
        r111 = r34;
        goto L66
    L61:
        r110 = r33;
        goto L62
    L57:
        r16 = r32;
        goto L58
    L53:
        r15 = r31;
        goto L54
    L49:
        r14 = r30;
        goto L51
    L45:
        r13 = r29;
        goto L47
    L41:
        r12 = r28;
        goto L43
    L37:
        r11 = r27;
        goto L39
    L33:
        r10 = r26;
        goto L35
    L29:
        r8 = r24;
        goto L31
    L25:
        r7 = r23;
        goto L27
    L21:
        r6 = r22;
        goto L23
    L17:
        r5 = r21;
        goto L19
    L13:
        r4 = r20;
        goto L15
    L9:
        r3 = r19;
        goto L11
    L5:
        r2 = r18;
        goto L7
    }

    public final boolean component1() {
        return this.isShowFinger;
    }

    public final int component10() {
        return this.roomType;
    }

    public final boolean component11() {
        return this.useGoodAnchor;
    }

    public final int component12() {
        return this.roomIndex;
    }

    public final int component13() {
        return this.subTabIndex;
    }

    @Nullable
    public final String component14() {
        return this.jumpUrl;
    }

    @Nullable
    public final String component15() {
        return this.quickJoinGid;
    }

    public final boolean component16() {
        return this.lightGuideRoom;
    }

    public final int component17() {
        return this.guideIdx;
    }

    public final int component18() {
        return this.anchorTypeId;
    }

    @Nullable
    public final Long component2() {
        return this.recommendUid;
    }

    @Nullable
    public final String component3() {
        return this.operationType;
    }

    public final int component4() {
        return this.targetChannelTopBar;
    }

    public final int component5() {
        return this.targetChannelTab;
    }

    public final boolean component6() {
        return this.isNeedRefreshData;
    }

    public final long component7() {
        return this.targetChannelTabId;
    }

    public final boolean component8() {
        return this.isDeal;
    }

    public final int component9() {
        return this.sex;
    }

    @NotNull
    public final DeepLinkChannelParam copy(boolean r22, @Nullable Long r23, @Nullable String r24, int r25, int r26, boolean r27, long r28, boolean r30, int r31, int r32, boolean r33, int r34, int r35, @Nullable String r36, @Nullable String r37, boolean r38, int r39, int r40) {
        return new DeepLinkChannelParam(r22, r23, r24, r25, r26, r27, r28, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof DeepLinkChannelParam) == true) goto L8;
        return false;
    L8:
        DeepLinkChannelParam r9 = (DeepLinkChannelParam) r8;
        if (this.isShowFinger == r9.isShowFinger) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.recommendUid, r9.recommendUid) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.operationType, r9.operationType) == true) goto L18;
        return false;
    L18:
        if (this.targetChannelTopBar == r9.targetChannelTopBar) goto L21;
        return false;
    L21:
        if (this.targetChannelTab == r9.targetChannelTab) goto L24;
        return false;
    L24:
        if (this.isNeedRefreshData == r9.isNeedRefreshData) goto L27;
        return false;
    L27:
        if (this.targetChannelTabId == r9.targetChannelTabId) goto L30;
        return false;
    L30:
        if (this.isDeal == r9.isDeal) goto L33;
        return false;
    L33:
        if (this.sex == r9.sex) goto L36;
        return false;
    L36:
        if (this.roomType == r9.roomType) goto L39;
        return false;
    L39:
        if (this.useGoodAnchor == r9.useGoodAnchor) goto L42;
        return false;
    L42:
        if (this.roomIndex == r9.roomIndex) goto L45;
        return false;
    L45:
        if (this.subTabIndex == r9.subTabIndex) goto L48;
        return false;
    L48:
        if (Intrinsics.c(this.jumpUrl, r9.jumpUrl) == true) goto L51;
        return false;
    L51:
        if (Intrinsics.c(this.quickJoinGid, r9.quickJoinGid) == true) goto L54;
        return false;
    L54:
        if (this.lightGuideRoom == r9.lightGuideRoom) goto L57;
        return false;
    L57:
        if (this.guideIdx == r9.guideIdx) goto L60;
        return false;
    L60:
        if (this.anchorTypeId == r9.anchorTypeId) goto L62;
        return false;
    L62:
        return true;
    }

    public final int getAnchorTypeId() {
        return this.anchorTypeId;
    }

    public final int getGuideIdx() {
        return this.guideIdx;
    }

    @Nullable
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final boolean getLightGuideRoom() {
        return this.lightGuideRoom;
    }

    @Nullable
    public final String getOperationType() {
        return this.operationType;
    }

    @Nullable
    public final String getQuickJoinGid() {
        return this.quickJoinGid;
    }

    @Nullable
    public final Long getRecommendUid() {
        return this.recommendUid;
    }

    public final int getRoomIndex() {
        return this.roomIndex;
    }

    public final int getRoomType() {
        return this.roomType;
    }

    public final int getSex() {
        return this.sex;
    }

    public final int getSubTabIndex() {
        return this.subTabIndex;
    }

    public final int getTargetChannelTab() {
        return this.targetChannelTab;
    }

    public final long getTargetChannelTabId() {
        return this.targetChannelTabId;
    }

    public final int getTargetChannelTopBar() {
        return this.targetChannelTopBar;
    }

    public final boolean getUseGoodAnchor() {
        return this.useGoodAnchor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v31, types: [int] */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v12, types: [int] */
    /* JADX WARN: Type inference failed for: r2v16, types: [int] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    public int hashCode() {
        boolean r0 = this.isShowFinger;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = r2 * 31;
        Long r4 = this.recommendUid;
        int r5 = 0;
        if (r4 != null) goto L8;
        int r6 = 0;
    L9:
        int r7 = (r3 + r6) * 31;
        String r8 = this.operationType;
        if (r8 != null) goto L12;
        int r9 = 0;
    L13:
        int r10 = (((((r7 + r9) * 31) + this.targetChannelTopBar) * 31) + this.targetChannelTab) * 31;
        boolean r11 = this.isNeedRefreshData;
        ?? r12 = r11;
        if (r11 == false) goto L16;
        r12 = 1;
    L16:
        int r13 = (((r10 + r12) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.targetChannelTabId)) * 31;
        boolean r14 = this.isDeal;
        ?? r15 = r14;
        if (r14 == false) goto L19;
        r15 = 1;
    L19:
        int r16 = (((((r13 + r15) * 31) + this.sex) * 31) + this.roomType) * 31;
        boolean r17 = this.useGoodAnchor;
        ?? r18 = r17;
        if (r17 == false) goto L22;
        r18 = 1;
    L22:
        int r19 = (((((r16 + r18) * 31) + this.roomIndex) * 31) + this.subTabIndex) * 31;
        String r20 = this.jumpUrl;
        if (r20 != null) goto L25;
        int r21 = 0;
    L26:
        int r22 = (r19 + r21) * 31;
        String r23 = this.quickJoinGid;
        if (r23 == null) goto L30;
        r5 = r23.hashCode();
    L30:
        int r24 = (r22 + r5) * 31;
        boolean r25 = this.lightGuideRoom;
        if (r25 == true) goto L35;
        r1 = r25;
    L35:
        return ((((r24 + r1) * 31) + this.guideIdx) * 31) + this.anchorTypeId;
    L25:
        r21 = r20.hashCode();
        goto L26
    L12:
        r9 = r8.hashCode();
        goto L13
    L8:
        r6 = r4.hashCode();
        goto L9
    }

    public final boolean isDeal() {
        return this.isDeal;
    }

    public final boolean isNeedRefreshData() {
        return this.isNeedRefreshData;
    }

    public final boolean isShowFinger() {
        return this.isShowFinger;
    }

    public final void setAnchorTypeId(int r1) {
        this.anchorTypeId = r1;
    }

    public final void setDeal(boolean r1) {
        this.isDeal = r1;
    }

    public final void setGuideIdx(int r1) {
        this.guideIdx = r1;
    }

    public final void setJumpUrl(@Nullable String r1) {
        this.jumpUrl = r1;
    }

    public final void setLightGuideRoom(boolean r1) {
        this.lightGuideRoom = r1;
    }

    public final void setNeedRefreshData(boolean r1) {
        this.isNeedRefreshData = r1;
    }

    public final void setOperationType(@Nullable String r1) {
        this.operationType = r1;
    }

    public final void setQuickJoinGid(@Nullable String r1) {
        this.quickJoinGid = r1;
    }

    public final void setRecommendUid(@Nullable Long r1) {
        this.recommendUid = r1;
    }

    public final void setRoomIndex(int r1) {
        this.roomIndex = r1;
    }

    public final void setRoomType(int r1) {
        this.roomType = r1;
    }

    public final void setSex(int r1) {
        this.sex = r1;
    }

    public final void setShowFinger(boolean r1) {
        this.isShowFinger = r1;
    }

    public final void setSubTabIndex(int r1) {
        this.subTabIndex = r1;
    }

    public final void setTargetChannelTab(int r1) {
        this.targetChannelTab = r1;
    }

    public final void setTargetChannelTabId(long r1) {
        this.targetChannelTabId = r1;
    }

    public final void setTargetChannelTopBar(int r1) {
        this.targetChannelTopBar = r1;
    }

    public final void setUseGoodAnchor(boolean r1) {
        this.useGoodAnchor = r1;
    }

    @NotNull
    public String toString() {
        return "DeepLinkChannelParam(isShowFinger=" + this.isShowFinger + ", recommendUid=" + this.recommendUid + ", operationType=" + this.operationType + ", targetChannelTopBar=" + this.targetChannelTopBar + ", targetChannelTab=" + this.targetChannelTab + ", isNeedRefreshData=" + this.isNeedRefreshData + ", targetChannelTabId=" + this.targetChannelTabId + ", isDeal=" + this.isDeal + ", sex=" + this.sex + ", roomType=" + this.roomType + ", useGoodAnchor=" + this.useGoodAnchor + ", roomIndex=" + this.roomIndex + ", subTabIndex=" + this.subTabIndex + ", jumpUrl=" + this.jumpUrl + ", quickJoinGid=" + this.quickJoinGid + ", lightGuideRoom=" + this.lightGuideRoom + ", guideIdx=" + this.guideIdx + ", anchorTypeId=" + this.anchorTypeId + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "out");
        r3.writeInt(this.isShowFinger ? 1 : 0);
        Long r5 = this.recommendUid;
        if (r5 != null) goto L5;
        r3.writeInt(0);
    L6:
        r3.writeString(this.operationType);
        r3.writeInt(this.targetChannelTopBar);
        r3.writeInt(this.targetChannelTab);
        r3.writeInt(this.isNeedRefreshData ? 1 : 0);
        r3.writeLong(this.targetChannelTabId);
        r3.writeInt(this.isDeal ? 1 : 0);
        r3.writeInt(this.sex);
        r3.writeInt(this.roomType);
        r3.writeInt(this.useGoodAnchor ? 1 : 0);
        r3.writeInt(this.roomIndex);
        r3.writeInt(this.subTabIndex);
        r3.writeString(this.jumpUrl);
        r3.writeString(this.quickJoinGid);
        r3.writeInt(this.lightGuideRoom ? 1 : 0);
        r3.writeInt(this.guideIdx);
        r3.writeInt(this.anchorTypeId);
        return;
    L5:
        r3.writeInt(1);
        r3.writeLong(r5.longValue());
        goto L6
    }
}
