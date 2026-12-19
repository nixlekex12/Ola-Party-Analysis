package tv.athena.live.api.wath.bean;

import com.yy.liveplatform.proto.nano.LpfLiveinfo;
import com.yy.liveplatform.proto.nano.LpfUser;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class RoomInfoV2Wrapper {

    @Nullable
    private final Boolean channelClose;

    @Nullable
    private final LpfLiveinfo.ChannelLiveInfo channelInfo;

    @Nullable
    private final Integer liveBzType;

    @Nullable
    private final Integer liveStatus;

    @Nullable
    private final LpfUser.UserInfo owUser;

    @Nullable
    private final String roomInfoExtend;

    public RoomInfoV2Wrapper(@Nullable Integer r1, @Nullable LpfUser.UserInfo r2, @Nullable LpfLiveinfo.ChannelLiveInfo r3, @Nullable String r4, @Nullable Boolean r5, @Nullable Integer r6) {
        this.liveBzType = r1;
        this.owUser = r2;
        this.channelInfo = r3;
        this.roomInfoExtend = r4;
        this.channelClose = r5;
        this.liveStatus = r6;
    }

    public static /* synthetic */ RoomInfoV2Wrapper copy$default(RoomInfoV2Wrapper r4, Integer r5, LpfUser.UserInfo r6, LpfLiveinfo.ChannelLiveInfo r7, String r8, Boolean r9, Integer r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L6;
        r5 = r4.liveBzType;
    L6:
        if ((r11 & 2) == 0) goto L8;
        r6 = r4.owUser;
    L8:
        LpfUser.UserInfo r13 = r6;
        if ((r11 & 4) == 0) goto L11;
        r7 = r4.channelInfo;
    L11:
        LpfLiveinfo.ChannelLiveInfo r0 = r7;
        if ((r11 & 8) == 0) goto L14;
        r8 = r4.roomInfoExtend;
    L14:
        String r1 = r8;
        if ((r11 & 16) == 0) goto L17;
        r9 = r4.channelClose;
    L17:
        Boolean r2 = r9;
        if ((r11 & 32) == 0) goto L20;
        r10 = r4.liveStatus;
    L20:
        Integer r14 = r5;
        return r4.copy(r14, r13, r0, r1, r2, r10);
    }

    @Nullable
    public final Integer component1() {
        return this.liveBzType;
    }

    @Nullable
    public final LpfUser.UserInfo component2() {
        return this.owUser;
    }

    @Nullable
    public final LpfLiveinfo.ChannelLiveInfo component3() {
        return this.channelInfo;
    }

    @Nullable
    public final String component4() {
        return this.roomInfoExtend;
    }

    @Nullable
    public final Boolean component5() {
        return this.channelClose;
    }

    @Nullable
    public final Integer component6() {
        return this.liveStatus;
    }

    @NotNull
    public final RoomInfoV2Wrapper copy(@Nullable Integer r9, @Nullable LpfUser.UserInfo r10, @Nullable LpfLiveinfo.ChannelLiveInfo r11, @Nullable String r12, @Nullable Boolean r13, @Nullable Integer r14) {
        return new RoomInfoV2Wrapper(r9, r10, r11, r12, r13, r14);
    }

    public boolean equals(@Nullable Object r3) {
        if (this != r3) goto L4;
        return true;
    L4:
        if ((r3 instanceof RoomInfoV2Wrapper) == false) goto L18;
        RoomInfoV2Wrapper r4 = (RoomInfoV2Wrapper) r3;
        if (Intrinsics.c(this.liveBzType, r4.liveBzType) == true) goto L8;
        return false;
    L8:
        if (Intrinsics.c(this.owUser, r4.owUser) == true) goto L10;
        return false;
    L10:
        if (Intrinsics.c(this.channelInfo, r4.channelInfo) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.roomInfoExtend, r4.roomInfoExtend) == true) goto L14;
        return false;
    L14:
        if (Intrinsics.c(this.channelClose, r4.channelClose) == true) goto L16;
        return false;
    L16:
        if (Intrinsics.c(this.liveStatus, r4.liveStatus) == true) goto L28;
        return false;
    L28:
        return true;
    L18:
        return false;
    }

    @Nullable
    public final Boolean getChannelClose() {
        return this.channelClose;
    }

    @Nullable
    public final LpfLiveinfo.ChannelLiveInfo getChannelInfo() {
        return this.channelInfo;
    }

    @Nullable
    public final Integer getLiveBzType() {
        return this.liveBzType;
    }

    @Nullable
    public final Integer getLiveStatus() {
        return this.liveStatus;
    }

    @Nullable
    public final LpfUser.UserInfo getOwUser() {
        return this.owUser;
    }

    @Nullable
    public final String getRoomInfoExtend() {
        return this.roomInfoExtend;
    }

    public int hashCode() {
        Integer r0 = this.liveBzType;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        LpfUser.UserInfo r4 = this.owUser;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        LpfLiveinfo.ChannelLiveInfo r7 = this.channelInfo;
        if (r7 == null) goto L13;
        int r8 = r7.hashCode();
    L14:
        int r9 = (r6 + r8) * 31;
        String r10 = this.roomInfoExtend;
        if (r10 == null) goto L17;
        int r11 = r10.hashCode();
    L18:
        int r12 = (r9 + r11) * 31;
        Boolean r13 = this.channelClose;
        if (r13 == null) goto L21;
        int r14 = r13.hashCode();
    L22:
        int r15 = (r12 + r14) * 31;
        Integer r16 = this.liveStatus;
        if (r16 == null) goto L26;
        r1 = r16.hashCode();
    L26:
        return r15 + r1;
    L21:
        r14 = 0;
        goto L22
    L17:
        r11 = 0;
        goto L18
    L13:
        r8 = 0;
        goto L14
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    @NotNull
    public String toString() {
        return "RoomInfoV2Wrapper(liveBzType=" + this.liveBzType + ", owUser=" + this.owUser + ", channelInfo=" + this.channelInfo + ", roomInfoExtend=" + this.roomInfoExtend + ", channelClose=" + this.channelClose + ", liveStatus=" + this.liveStatus + ")";
    }
}
