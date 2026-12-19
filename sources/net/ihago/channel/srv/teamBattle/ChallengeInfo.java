package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChallengeInfo extends AndroidMessage<ChallengeInfo, Builder> {
    public static final ProtoAdapter<ChallengeInfo> ADAPTER = null;
    public static final Parcelable.Creator<ChallengeInfo> CREATOR = null;
    public static final Long DEFAULT_DEFENDERUID = null;
    public static final Boolean DEFAULT_DOWNLOAD = null;
    public static final Boolean DEFAULT_ISDISABLE = null;
    public static final Integer DEFAULT_STARTED = null;
    public static final Integer DEFAULT_TABLENUM = null;
    public static final String DEFAULT_TEAMID = "";
    public static final Integer DEFAULT_WINSTREAK = null;
    public static final Integer DEFAULT_WINSTREAKALL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long defenderUid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean download;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.UserInfo#ADAPTER", tag = 13)
    public final UserInfo fUserInfo;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.GameInfo#ADAPTER", tag = 3)
    public final GameInfo gameInfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean isDisable;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer started;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer tableNum;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String teamID;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.UserInfo#ADAPTER", tag = 9)
    public final UserInfo userInfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer winstreak;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer winstreakAll;

    public static final class Builder extends Message.Builder<ChallengeInfo, Builder> {
        public long defenderUid;
        public boolean download;
        public UserInfo fUserInfo;
        public GameInfo gameInfo;
        public boolean isDisable;
        public int started;
        public int tableNum;
        public String teamID;
        public UserInfo userInfo;
        public int winstreak;
        public int winstreakAll;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChallengeInfo build() {
            return new ChallengeInfo(this.teamID, Integer.valueOf(this.tableNum), this.gameInfo, Long.valueOf(this.defenderUid), Integer.valueOf(this.winstreak), Integer.valueOf(this.winstreakAll), this.userInfo, Boolean.valueOf(this.isDisable), Boolean.valueOf(this.download), Integer.valueOf(this.started), this.fUserInfo, super.buildUnknownFields());
        }

        public Builder defenderUid(Long r3) {
            this.defenderUid = r3.longValue();
            return this;
        }

        public Builder download(Boolean r1) {
            this.download = r1.booleanValue();
            return this;
        }

        public Builder fUserInfo(UserInfo r1) {
            this.fUserInfo = r1;
            return this;
        }

        public Builder gameInfo(GameInfo r1) {
            this.gameInfo = r1;
            return this;
        }

        public Builder isDisable(Boolean r1) {
            this.isDisable = r1.booleanValue();
            return this;
        }

        public Builder started(Integer r1) {
            this.started = r1.intValue();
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

        public Builder userInfo(UserInfo r1) {
            this.userInfo = r1;
            return this;
        }

        public Builder winstreak(Integer r1) {
            this.winstreak = r1.intValue();
            return this;
        }

        public Builder winstreakAll(Integer r1) {
            this.winstreakAll = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ChallengeInfo> r0 = ProtoAdapter.newMessageAdapter(ChallengeInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TABLENUM = 0;
        DEFAULT_DEFENDERUID = 0L;
        DEFAULT_WINSTREAK = 0;
        DEFAULT_WINSTREAKALL = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ISDISABLE = r1;
        DEFAULT_DOWNLOAD = r1;
        DEFAULT_STARTED = 0;
    }

    public ChallengeInfo(String r14, Integer r15, GameInfo r16, Long r17, Integer r18, Integer r19, UserInfo r20, Boolean r21, Boolean r22, Integer r23, UserInfo r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public ChallengeInfo(String r2, Integer r3, GameInfo r4, Long r5, Integer r6, Integer r7, UserInfo r8, Boolean r9, Boolean r10, Integer r11, UserInfo r12, ByteString r13) {
        super(ADAPTER, r13);
        this.teamID = r2;
        this.tableNum = r3;
        this.gameInfo = r4;
        this.defenderUid = r5;
        this.winstreak = r6;
        this.winstreakAll = r7;
        this.userInfo = r8;
        this.isDisable = r9;
        this.download = r10;
        this.started = r11;
        this.fUserInfo = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChallengeInfo) == true) goto L8;
        return false;
    L8:
        ChallengeInfo r6 = (ChallengeInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.teamID, r6.teamID) == false) goto L33;
        if (Internal.equals(this.tableNum, r6.tableNum) == false) goto L33;
        if (Internal.equals(this.gameInfo, r6.gameInfo) == false) goto L33;
        if (Internal.equals(this.defenderUid, r6.defenderUid) == false) goto L33;
        if (Internal.equals(this.winstreak, r6.winstreak) == false) goto L33;
        if (Internal.equals(this.winstreakAll, r6.winstreakAll) == false) goto L33;
        if (Internal.equals(this.userInfo, r6.userInfo) == false) goto L33;
        if (Internal.equals(this.isDisable, r6.isDisable) == false) goto L33;
        if (Internal.equals(this.download, r6.download) == false) goto L33;
        if (Internal.equals(this.started, r6.started) == false) goto L33;
        if (Internal.equals(this.fUserInfo, r6.fUserInfo) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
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
        int r8 = (r5 + r7) * 37;
        GameInfo r9 = this.gameInfo;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.defenderUid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.winstreak;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.winstreakAll;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        UserInfo r21 = this.userInfo;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.isDisable;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.download;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.started;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        UserInfo r33 = this.fUserInfo;
        if (r33 == null) goto L47;
        r3 = r33.hashCode();
    L47:
        int r34 = r32 + r3;
        this.hashCode = r34;
        return r34;
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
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
    L49:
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
        r0.gameInfo = this.gameInfo;
        r0.defenderUid = this.defenderUid.longValue();
        r0.winstreak = this.winstreak.intValue();
        r0.winstreakAll = this.winstreakAll.intValue();
        r0.userInfo = this.userInfo;
        r0.isDisable = this.isDisable.booleanValue();
        r0.download = this.download.booleanValue();
        r0.started = this.started.intValue();
        r0.fUserInfo = this.fUserInfo;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
