package tv.athena.live.api.roominfo;

import com.yy.liveplatform.proto.nano.LpfUser;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class RoomInfoWrapper {

    @Nullable
    private LpfUser.UserInfo anchorInfo;
    private int anchorLiveStatus;
    private int businessType;
    private boolean channelClose;

    @Nullable
    private String coverUrl;
    private long sid;

    @NotNull
    private String title;

    public RoomInfoWrapper() {
        this(0, 0, false, null, 0, null, null, 127, null);
    }

    public RoomInfoWrapper(int r2, int r3, boolean r4, @NotNull String r5, long r6, @Nullable LpfUser.UserInfo r8, @Nullable String r9) {
        Intrinsics.g(r5, "title");
        this.anchorLiveStatus = r2;
        this.businessType = r3;
        this.channelClose = r4;
        this.title = r5;
        this.sid = r6;
        this.anchorInfo = r8;
        this.coverUrl = r9;
    }

    public /* synthetic */ RoomInfoWrapper(int r10, int r11, boolean r12, String r13, long r14, LpfUser.UserInfo r16, String r17, int r18, DefaultConstructorMarker r19) {
        int r1 = -1;
        if ((r18 & 1) == 0) goto L5;
        int r0 = -1;
    L7:
        if ((r18 & 2) != 0) goto L11;
        r1 = r11;
    L11:
        if ((r18 & 4) == 0) goto L13;
        boolean r2 = false;
    L15:
        if ((r18 & 8) == 0) goto L17;
        String r3 = "";
    L19:
        if ((r18 & 16) == 0) goto L21;
        long r4 = -1;
    L22:
        String r7 = null;
        if ((r18 & 32) == 0) goto L25;
        LpfUser.UserInfo r6 = null;
    L27:
        if ((r18 & 64) != 0) goto L30;
        r7 = r17;
    L30:
        this(r0, r1, r2, r3, r4, r6, r7);
        return;
    L25:
        r6 = r16;
        goto L27
    L21:
        r4 = r14;
        goto L22
    L17:
        r3 = r13;
        goto L19
    L13:
        r2 = r12;
        goto L15
    L5:
        r0 = r10;
        goto L7
    }

    public static /* synthetic */ RoomInfoWrapper copy$default(RoomInfoWrapper r9, int r10, int r11, boolean r12, String r13, long r14, LpfUser.UserInfo r16, String r17, int r18, Object r19) {
        if ((r18 & 1) == 0) goto L5;
        int r1 = r9.anchorLiveStatus;
    L7:
        if ((r18 & 2) == 0) goto L9;
        int r2 = r9.businessType;
    L11:
        if ((r18 & 4) == 0) goto L13;
        boolean r3 = r9.channelClose;
    L15:
        if ((r18 & 8) == 0) goto L17;
        String r4 = r9.title;
    L19:
        if ((r18 & 16) == 0) goto L21;
        long r5 = r9.sid;
    L23:
        if ((r18 & 32) == 0) goto L25;
        LpfUser.UserInfo r7 = r9.anchorInfo;
    L27:
        if ((r18 & 64) == 0) goto L29;
        String r8 = r9.coverUrl;
    L31:
        return r9.copy(r1, r2, r3, r4, r5, r7, r8);
    L29:
        r8 = r17;
        goto L31
    L25:
        r7 = r16;
        goto L27
    L21:
        r5 = r14;
        goto L23
    L17:
        r4 = r13;
        goto L19
    L13:
        r3 = r12;
        goto L15
    L9:
        r2 = r11;
        goto L11
    L5:
        r1 = r10;
        goto L7
    }

    public final int component1() {
        return this.anchorLiveStatus;
    }

    public final int component2() {
        return this.businessType;
    }

    public final boolean component3() {
        return this.channelClose;
    }

    @NotNull
    public final String component4() {
        return this.title;
    }

    public final long component5() {
        return this.sid;
    }

    @Nullable
    public final LpfUser.UserInfo component6() {
        return this.anchorInfo;
    }

    @Nullable
    public final String component7() {
        return this.coverUrl;
    }

    @NotNull
    public final RoomInfoWrapper copy(int r11, int r12, boolean r13, @NotNull String r14, long r15, @Nullable LpfUser.UserInfo r17, @Nullable String r18) {
        Intrinsics.g(r14, "title");
        return new RoomInfoWrapper(r11, r12, r13, r14, r15, r17, r18);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L5;
    L34:
        return true;
    L5:
        if ((r8 instanceof RoomInfoWrapper) == false) goto L33;
        RoomInfoWrapper r9 = (RoomInfoWrapper) r8;
        if (this.anchorLiveStatus != r9.anchorLiveStatus) goto L9;
        boolean r1 = true;
    L10:
        if (r1 == false) goto L33;
        if (this.businessType != r9.businessType) goto L14;
        boolean r2 = true;
    L15:
        if (r2 == false) goto L33;
        if (this.channelClose != r9.channelClose) goto L19;
        boolean r3 = true;
    L20:
        if (r3 == false) goto L33;
        if (Intrinsics.c(this.title, r9.title) == false) goto L33;
        if (this.sid != r9.sid) goto L26;
        boolean r4 = true;
    L27:
        if (r4 == false) goto L33;
        if (Intrinsics.c(this.anchorInfo, r9.anchorInfo) == false) goto L33;
        if (Intrinsics.c(this.coverUrl, r9.coverUrl) == false) goto L33;
    L26:
        r4 = false;
        goto L27
    L19:
        r3 = false;
        goto L20
    L14:
        r2 = false;
        goto L15
    L9:
        r1 = false;
    L33:
        return false;
    }

    @Nullable
    public final LpfUser.UserInfo getAnchorInfo() {
        return this.anchorInfo;
    }

    public final int getAnchorLiveStatus() {
        return this.anchorLiveStatus;
    }

    public final int getBusinessType() {
        return this.businessType;
    }

    public final boolean getChannelClose() {
        return this.channelClose;
    }

    @Nullable
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final long getSid() {
        return this.sid;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    public int hashCode() {
        int r0 = ((this.anchorLiveStatus * 31) + this.businessType) * 31;
        boolean r1 = this.channelClose;
        ?? r2 = r1;
        if (r1 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = (r0 + r2) * 31;
        String r4 = this.title;
        int r5 = 0;
        if (r4 == null) goto L8;
        int r6 = r4.hashCode();
    L9:
        long r7 = this.sid;
        int r8 = (((r3 + r6) * 31) + ((int) (r7 ^ (r7 >>> 32)))) * 31;
        LpfUser.UserInfo r9 = this.anchorInfo;
        if (r9 == null) goto L12;
        int r10 = r9.hashCode();
    L13:
        int r11 = (r8 + r10) * 31;
        String r12 = this.coverUrl;
        if (r12 == null) goto L17;
        r5 = r12.hashCode();
    L17:
        return r11 + r5;
    L12:
        r10 = 0;
        goto L13
    L8:
        r6 = 0;
        goto L9
    }

    public final void setAnchorInfo(@Nullable LpfUser.UserInfo r1) {
        this.anchorInfo = r1;
    }

    public final void setAnchorLiveStatus(int r1) {
        this.anchorLiveStatus = r1;
    }

    public final void setBusinessType(int r1) {
        this.businessType = r1;
    }

    public final void setChannelClose(boolean r1) {
        this.channelClose = r1;
    }

    public final void setCoverUrl(@Nullable String r1) {
        this.coverUrl = r1;
    }

    public final void setSid(long r1) {
        this.sid = r1;
    }

    public final void setTitle(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.title = r2;
    }

    @NotNull
    public String toString() {
        return "RoomInfoWrapper(anchorLiveStatus=" + this.anchorLiveStatus + ", businessType=" + this.businessType + ", channelClose=" + this.channelClose + ", title=" + this.title + ", sid=" + this.sid + ", anchorInfo=" + this.anchorInfo + ", coverUrl=" + this.coverUrl + ")";
    }
}
