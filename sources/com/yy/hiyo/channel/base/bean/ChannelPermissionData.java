package com.yy.hiyo.channel.base.bean;

import com.yy.base.utils.DontProguardClass;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class ChannelPermissionData {
    private boolean chatPermission;

    @NotNull
    private String cid;

    @NotNull
    private String cover;

    @NotNull
    private String cover3dParty;

    @NotNull
    private List<Integer> createChannelTabList;
    private long curSeatNum;
    private int groupChatMaxCount;
    private int groupPartyMaxCount;
    private boolean isCoverAuditing;
    private boolean isOnlyLive;
    private int modifyChannelNameLimitTime;
    private boolean multiVideoPermission;

    @Nullable
    private b1 paidLiveConfig;
    private boolean radioAudioPermission;
    private boolean radioVideoPermission;
    private boolean shareScreenPermission;

    @NotNull
    private List<Long> supportSeatList;

    public ChannelPermissionData() {
        this(false, false, false, false, 0, null, 0, null, null, false, 0, false, false, null, null, 0, null, 131071, null);
    }

    public ChannelPermissionData(boolean r8, boolean r9, boolean r10, boolean r11, int r12, @NotNull String r13, int r14, @NotNull String r15, @NotNull String r16, boolean r17, int r18, boolean r19, boolean r20, @NotNull List<Integer> r21, @NotNull List<Long> r22, long r23, @Nullable b1 r25) {
        Intrinsics.checkNotNullParameter(r13, "cid");
        Intrinsics.checkNotNullParameter(r15, "cover");
        Intrinsics.checkNotNullParameter(r16, "cover3dParty");
        Intrinsics.checkNotNullParameter(r21, "createChannelTabList");
        Intrinsics.checkNotNullParameter(r22, "supportSeatList");
        this.multiVideoPermission = r8;
        this.radioAudioPermission = r9;
        this.radioVideoPermission = r10;
        this.chatPermission = r11;
        this.groupChatMaxCount = r12;
        this.cid = r13;
        this.groupPartyMaxCount = r14;
        this.cover = r15;
        this.cover3dParty = r16;
        this.isCoverAuditing = r17;
        this.modifyChannelNameLimitTime = r18;
        this.isOnlyLive = r19;
        this.shareScreenPermission = r20;
        this.createChannelTabList = r21;
        this.supportSeatList = r22;
        this.curSeatNum = r23;
        this.paidLiveConfig = r25;
    }

    public /* synthetic */ ChannelPermissionData(boolean r20, boolean r21, boolean r22, boolean r23, int r24, String r25, int r26, String r27, String r28, boolean r29, int r30, boolean r31, boolean r32, List r33, List r34, long r35, b1 r37, int r38, DefaultConstructorMarker r39) {
        boolean r2 = false;
        if ((r38 & 1) == 0) goto L5;
        boolean r1 = false;
    L7:
        if ((r38 & 2) == 0) goto L9;
        boolean r3 = false;
    L11:
        if ((r38 & 4) == 0) goto L13;
        boolean r4 = false;
    L15:
        if ((r38 & 8) == 0) goto L17;
        boolean r5 = false;
    L19:
        if ((r38 & 16) == 0) goto L21;
        int r6 = 0;
    L22:
        String r8 = "";
        if ((r38 & 32) == 0) goto L25;
        String r7 = "";
    L27:
        if ((r38 & 64) == 0) goto L29;
        int r9 = 0;
    L31:
        if ((r38 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r10 = "";
    L35:
        if ((r38 & 256) != 0) goto L39;
        r8 = r28;
    L39:
        if ((r38 & 512) == 0) goto L41;
        boolean r11 = false;
    L43:
        if ((r38 & Segment.SHARE_MINIMUM) == 0) goto L45;
        int r12 = 0;
    L47:
        if ((r38 & 2048) == 0) goto L49;
        boolean r13 = false;
    L51:
        if ((r38 & 4096) != 0) goto L55;
        r2 = r32;
    L55:
        if ((r38 & Segment.SIZE) == 0) goto L57;
        List r14 = kotlin.collections.r.m();
    L59:
        if ((r38 & 16384) == 0) goto L61;
        List r15 = kotlin.collections.r.m();
    L63:
        if ((r38 & 32768) == 0) goto L65;
        long r16 = 8;
    L67:
        if ((r38 & 65536) == 0) goto L69;
        b1 r0 = null;
    L70:
        this(r1, r3, r4, r5, r6, r7, r9, r10, r8, r11, r12, r13, r2, r14, r15, r16, r0);
        return;
    L69:
        r0 = r37;
        goto L70
    L65:
        r16 = r35;
        goto L67
    L61:
        r15 = r34;
        goto L63
    L57:
        r14 = r33;
        goto L59
    L49:
        r13 = r31;
        goto L51
    L45:
        r12 = r30;
        goto L47
    L41:
        r11 = r29;
        goto L43
    L33:
        r10 = r27;
        goto L35
    L29:
        r9 = r26;
        goto L31
    L25:
        r7 = r25;
        goto L27
    L21:
        r6 = r24;
        goto L22
    L17:
        r5 = r23;
        goto L19
    L13:
        r4 = r22;
        goto L15
    L9:
        r3 = r21;
        goto L11
    L5:
        r1 = r20;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChannelPermissionData copy$default(ChannelPermissionData r17, boolean r18, boolean r19, boolean r20, boolean r21, int r22, String r23, int r24, String r25, String r26, boolean r27, int r28, boolean r29, boolean r30, List r31, List r32, long r33, b1 r35, int r36, Object r37) {
        if ((r36 & 1) == 0) goto L5;
        boolean r2 = r17.multiVideoPermission;
    L7:
        if ((r36 & 2) == 0) goto L9;
        boolean r3 = r17.radioAudioPermission;
    L11:
        if ((r36 & 4) == 0) goto L13;
        boolean r4 = r17.radioVideoPermission;
    L15:
        if ((r36 & 8) == 0) goto L17;
        boolean r5 = r17.chatPermission;
    L19:
        if ((r36 & 16) == 0) goto L21;
        int r6 = r17.groupChatMaxCount;
    L23:
        if ((r36 & 32) == 0) goto L25;
        String r7 = r17.cid;
    L27:
        if ((r36 & 64) == 0) goto L29;
        int r8 = r17.groupPartyMaxCount;
    L31:
        if ((r36 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r9 = r17.cover;
    L35:
        if ((r36 & 256) == 0) goto L37;
        String r10 = r17.cover3dParty;
    L39:
        if ((r36 & 512) == 0) goto L41;
        boolean r11 = r17.isCoverAuditing;
    L43:
        if ((r36 & Segment.SHARE_MINIMUM) == 0) goto L45;
        int r12 = r17.modifyChannelNameLimitTime;
    L47:
        if ((r36 & 2048) == 0) goto L49;
        boolean r13 = r17.isOnlyLive;
    L51:
        if ((r36 & 4096) == 0) goto L53;
        boolean r14 = r17.shareScreenPermission;
    L55:
        if ((r36 & Segment.SIZE) == 0) goto L57;
        List r15 = r17.createChannelTabList;
    L58:
        List r34 = r15;
        if ((r36 & 16384) == 0) goto L61;
        List r16 = r17.supportSeatList;
    L62:
        boolean r38 = r14;
        List r39 = r16;
        if ((r36 & 32768) == 0) goto L65;
        long r110 = r17.curSeatNum;
    L67:
        if ((r36 & 65536) == 0) goto L69;
        b1 r1 = r17.paidLiveConfig;
    L71:
        return r17.copy(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r38, r34, r39, r110, r1);
    L69:
        r1 = r35;
        goto L71
    L65:
        r110 = r33;
        goto L67
    L61:
        r16 = r32;
        goto L62
    L57:
        r15 = r31;
        goto L58
    L53:
        r14 = r30;
        goto L55
    L49:
        r13 = r29;
        goto L51
    L45:
        r12 = r28;
        goto L47
    L41:
        r11 = r27;
        goto L43
    L37:
        r10 = r26;
        goto L39
    L33:
        r9 = r25;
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
        return this.multiVideoPermission;
    }

    public final boolean component10() {
        return this.isCoverAuditing;
    }

    public final int component11() {
        return this.modifyChannelNameLimitTime;
    }

    public final boolean component12() {
        return this.isOnlyLive;
    }

    public final boolean component13() {
        return this.shareScreenPermission;
    }

    @NotNull
    public final List<Integer> component14() {
        return this.createChannelTabList;
    }

    @NotNull
    public final List<Long> component15() {
        return this.supportSeatList;
    }

    public final long component16() {
        return this.curSeatNum;
    }

    @Nullable
    public final b1 component17() {
        return this.paidLiveConfig;
    }

    public final boolean component2() {
        return this.radioAudioPermission;
    }

    public final boolean component3() {
        return this.radioVideoPermission;
    }

    public final boolean component4() {
        return this.chatPermission;
    }

    public final int component5() {
        return this.groupChatMaxCount;
    }

    @NotNull
    public final String component6() {
        return this.cid;
    }

    public final int component7() {
        return this.groupPartyMaxCount;
    }

    @NotNull
    public final String component8() {
        return this.cover;
    }

    @NotNull
    public final String component9() {
        return this.cover3dParty;
    }

    @NotNull
    public final ChannelPermissionData copy(boolean r21, boolean r22, boolean r23, boolean r24, int r25, @NotNull String r26, int r27, @NotNull String r28, @NotNull String r29, boolean r30, int r31, boolean r32, boolean r33, @NotNull List<Integer> r34, @NotNull List<Long> r35, long r36, @Nullable b1 r38) {
        Intrinsics.checkNotNullParameter(r26, "cid");
        Intrinsics.checkNotNullParameter(r28, "cover");
        Intrinsics.checkNotNullParameter(r29, "cover3dParty");
        Intrinsics.checkNotNullParameter(r34, "createChannelTabList");
        Intrinsics.checkNotNullParameter(r35, "supportSeatList");
        return new ChannelPermissionData(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r38);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof ChannelPermissionData) == true) goto L8;
        return false;
    L8:
        ChannelPermissionData r9 = (ChannelPermissionData) r8;
        if (this.multiVideoPermission == r9.multiVideoPermission) goto L12;
        return false;
    L12:
        if (this.radioAudioPermission == r9.radioAudioPermission) goto L15;
        return false;
    L15:
        if (this.radioVideoPermission == r9.radioVideoPermission) goto L18;
        return false;
    L18:
        if (this.chatPermission == r9.chatPermission) goto L21;
        return false;
    L21:
        if (this.groupChatMaxCount == r9.groupChatMaxCount) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.cid, r9.cid) == true) goto L27;
        return false;
    L27:
        if (this.groupPartyMaxCount == r9.groupPartyMaxCount) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.cover, r9.cover) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.cover3dParty, r9.cover3dParty) == true) goto L36;
        return false;
    L36:
        if (this.isCoverAuditing == r9.isCoverAuditing) goto L39;
        return false;
    L39:
        if (this.modifyChannelNameLimitTime == r9.modifyChannelNameLimitTime) goto L42;
        return false;
    L42:
        if (this.isOnlyLive == r9.isOnlyLive) goto L45;
        return false;
    L45:
        if (this.shareScreenPermission == r9.shareScreenPermission) goto L48;
        return false;
    L48:
        if (Intrinsics.c(this.createChannelTabList, r9.createChannelTabList) == true) goto L51;
        return false;
    L51:
        if (Intrinsics.c(this.supportSeatList, r9.supportSeatList) == true) goto L54;
        return false;
    L54:
        if (this.curSeatNum == r9.curSeatNum) goto L57;
        return false;
    L57:
        if (Intrinsics.c(this.paidLiveConfig, r9.paidLiveConfig) == true) goto L59;
        return false;
    L59:
        return true;
    }

    public final boolean getChatPermission() {
        return this.chatPermission;
    }

    @NotNull
    public final String getCid() {
        return this.cid;
    }

    @NotNull
    public final String getCover() {
        return this.cover;
    }

    @NotNull
    public final String getCover3dParty() {
        return this.cover3dParty;
    }

    @NotNull
    public final List<Integer> getCreateChannelTabList() {
        return this.createChannelTabList;
    }

    public final long getCurSeatNum() {
        return this.curSeatNum;
    }

    public final int getGroupChatMaxCount() {
        return this.groupChatMaxCount;
    }

    public final int getGroupPartyMaxCount() {
        return this.groupPartyMaxCount;
    }

    public final int getModifyChannelNameLimitTime() {
        return this.modifyChannelNameLimitTime;
    }

    public final boolean getMultiVideoPermission() {
        return this.multiVideoPermission;
    }

    @Nullable
    public final b1 getPaidLiveConfig() {
        return this.paidLiveConfig;
    }

    public final boolean getRadioAudioPermission() {
        return this.radioAudioPermission;
    }

    public final boolean getRadioVideoPermission() {
        return this.radioVideoPermission;
    }

    public final boolean getShareScreenPermission() {
        return this.shareScreenPermission;
    }

    @NotNull
    public final List<Long> getSupportSeatList() {
        return this.supportSeatList;
    }

    public final boolean hasLive() {
        if (this.radioAudioPermission == false) goto L5;
    L8:
        return true;
    L5:
        if (this.radioVideoPermission == true) goto L8;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    /* JADX WARN: Type inference failed for: r0v25, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15, types: [int] */
    /* JADX WARN: Type inference failed for: r2v18, types: [int] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    public int hashCode() {
        boolean r0 = this.multiVideoPermission;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = r2 * 31;
        boolean r4 = this.radioAudioPermission;
        ?? r5 = r4;
        if (r4 == false) goto L8;
        r5 = 1;
    L8:
        int r6 = (r3 + r5) * 31;
        boolean r7 = this.radioVideoPermission;
        ?? r8 = r7;
        if (r7 == false) goto L11;
        r8 = 1;
    L11:
        int r9 = (r6 + r8) * 31;
        boolean r10 = this.chatPermission;
        ?? r11 = r10;
        if (r10 == false) goto L14;
        r11 = 1;
    L14:
        int r12 = (((((((((((r9 + r11) * 31) + this.groupChatMaxCount) * 31) + this.cid.hashCode()) * 31) + this.groupPartyMaxCount) * 31) + this.cover.hashCode()) * 31) + this.cover3dParty.hashCode()) * 31;
        boolean r13 = this.isCoverAuditing;
        ?? r14 = r13;
        if (r13 == false) goto L17;
        r14 = 1;
    L17:
        int r15 = (((r12 + r14) * 31) + this.modifyChannelNameLimitTime) * 31;
        boolean r16 = this.isOnlyLive;
        ?? r17 = r16;
        if (r16 == false) goto L20;
        r17 = 1;
    L20:
        int r18 = (r15 + r17) * 31;
        boolean r19 = this.shareScreenPermission;
        if (r19 == true) goto L24;
        r1 = r19;
    L24:
        int r20 = (((((((r18 + r1) * 31) + this.createChannelTabList.hashCode()) * 31) + this.supportSeatList.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.curSeatNum)) * 31;
        b1 r21 = this.paidLiveConfig;
        if (r21 != null) goto L27;
        int r22 = 0;
    L29:
        return r20 + r22;
    L27:
        r22 = r21.hashCode();
        goto L29
    }

    public final boolean isCoverAuditing() {
        return this.isCoverAuditing;
    }

    public final boolean isOnlyLive() {
        return this.isOnlyLive;
    }

    public final void setChatPermission(boolean r1) {
        this.chatPermission = r1;
    }

    public final void setCid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cid = r2;
    }

    public final void setCover(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cover = r2;
    }

    public final void setCover3dParty(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cover3dParty = r2;
    }

    public final void setCoverAuditing(boolean r1) {
        this.isCoverAuditing = r1;
    }

    public final void setCreateChannelTabList(@NotNull List<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.createChannelTabList = r2;
    }

    public final void setCurSeatNum(long r1) {
        this.curSeatNum = r1;
    }

    public final void setGroupChatMaxCount(int r1) {
        this.groupChatMaxCount = r1;
    }

    public final void setGroupPartyMaxCount(int r1) {
        this.groupPartyMaxCount = r1;
    }

    public final void setModifyChannelNameLimitTime(int r1) {
        this.modifyChannelNameLimitTime = r1;
    }

    public final void setMultiVideoPermission(boolean r1) {
        this.multiVideoPermission = r1;
    }

    public final void setOnlyLive(boolean r1) {
        this.isOnlyLive = r1;
    }

    public final void setPaidLiveConfig(@Nullable b1 r1) {
        this.paidLiveConfig = r1;
    }

    public final void setRadioAudioPermission(boolean r1) {
        this.radioAudioPermission = r1;
    }

    public final void setRadioVideoPermission(boolean r1) {
        this.radioVideoPermission = r1;
    }

    public final void setShareScreenPermission(boolean r1) {
        this.shareScreenPermission = r1;
    }

    public final void setSupportSeatList(@NotNull List<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.supportSeatList = r2;
    }

    @NotNull
    public String toString() {
        return "ChannelPermissionData(multiVideoPermission=" + this.multiVideoPermission + ", radioAudioPermission=" + this.radioAudioPermission + ", radioVideoPermission=" + this.radioVideoPermission + ", chatPermission=" + this.chatPermission + ", groupChatMaxCount=" + this.groupChatMaxCount + ", cid=" + this.cid + ", groupPartyMaxCount=" + this.groupPartyMaxCount + ", cover=" + this.cover + ", cover3dParty=" + this.cover3dParty + ", isCoverAuditing=" + this.isCoverAuditing + ", modifyChannelNameLimitTime=" + this.modifyChannelNameLimitTime + ", isOnlyLive=" + this.isOnlyLive + ", shareScreenPermission=" + this.shareScreenPermission + ", createChannelTabList=" + this.createChannelTabList + ", supportSeatList=" + this.supportSeatList + ", curSeatNum=" + this.curSeatNum + ", paidLiveConfig=" + this.paidLiveConfig + ')';
    }
}
