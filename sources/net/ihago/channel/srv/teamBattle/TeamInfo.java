package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TeamInfo extends AndroidMessage<TeamInfo, Builder> {
    public static final ProtoAdapter<TeamInfo> ADAPTER = null;
    public static final Parcelable.Creator<TeamInfo> CREATOR = null;
    public static final Boolean DEFAULT_HASJOINED = null;
    public static final Long DEFAULT_INITIATOR = null;
    public static final Boolean DEFAULT_ISDISABLE = null;
    public static final Integer DEFAULT_TABLENUM = null;
    public static final String DEFAULT_TEAMID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.GameInfo#ADAPTER", tag = 5)
    public final GameInfo gameInfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean hasJoined;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long initiator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean isDisable;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer tableNum;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String teamID;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<UserInfo> userInfos;

    public static final class Builder extends Message.Builder<TeamInfo, Builder> {
        public GameInfo gameInfo;
        public boolean hasJoined;
        public long initiator;
        public boolean isDisable;
        public int tableNum;
        public String teamID;
        public List<UserInfo> userInfos;

        public Builder() {
            this.userInfos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TeamInfo build() {
            return new TeamInfo(this.teamID, Integer.valueOf(this.tableNum), this.userInfos, Boolean.valueOf(this.hasJoined), this.gameInfo, Boolean.valueOf(this.isDisable), Long.valueOf(this.initiator), super.buildUnknownFields());
        }

        public Builder gameInfo(GameInfo r1) {
            this.gameInfo = r1;
            return this;
        }

        public Builder hasJoined(Boolean r1) {
            this.hasJoined = r1.booleanValue();
            return this;
        }

        public Builder initiator(Long r3) {
            this.initiator = r3.longValue();
            return this;
        }

        public Builder isDisable(Boolean r1) {
            this.isDisable = r1.booleanValue();
            return this;
        }

        public Builder tableNum(Integer r1) {
            this.tableNum = r1.intValue();
            return this;
        }

        public Builder teamID(String r1) {
            this.teamID = r1;
            return this;
        }

        public Builder userInfos(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.userInfos = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TeamInfo> r0 = ProtoAdapter.newMessageAdapter(TeamInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TABLENUM = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_HASJOINED = r1;
        DEFAULT_ISDISABLE = r1;
        DEFAULT_INITIATOR = 0L;
    }

    public TeamInfo(String r10, Integer r11, List<UserInfo> r12, Boolean r13, GameInfo r14, Boolean r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public TeamInfo(String r2, Integer r3, List<UserInfo> r4, Boolean r5, GameInfo r6, Boolean r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.teamID = r2;
        this.tableNum = r3;
        this.userInfos = Internal.immutableCopyOf("userInfos", r4);
        this.hasJoined = r5;
        this.gameInfo = r6;
        this.isDisable = r7;
        this.initiator = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TeamInfo) == true) goto L8;
        return false;
    L8:
        TeamInfo r6 = (TeamInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.teamID, r6.teamID) == false) goto L25;
        if (Internal.equals(this.tableNum, r6.tableNum) == false) goto L25;
        if (this.userInfos.equals(r6.userInfos) == false) goto L25;
        if (Internal.equals(this.hasJoined, r6.hasJoined) == false) goto L25;
        if (Internal.equals(this.gameInfo, r6.gameInfo) == false) goto L25;
        if (Internal.equals(this.isDisable, r6.isDisable) == false) goto L25;
        if (Internal.equals(this.initiator, r6.initiator) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.teamID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.tableNum;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.userInfos.hashCode()) * 37;
        Boolean r9 = this.hasJoined;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        GameInfo r12 = this.gameInfo;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.isDisable;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.initiator;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.teamID = this.teamID;
        r0.tableNum = this.tableNum.intValue();
        r0.userInfos = Internal.copyOf(this.userInfos);
        r0.hasJoined = this.hasJoined.booleanValue();
        r0.gameInfo = this.gameInfo;
        r0.isDisable = this.isDisable.booleanValue();
        r0.initiator = this.initiator.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
