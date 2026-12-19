package net.ihago.money.api.fans_club;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FansClubPushMsg extends AndroidMessage<FansClubPushMsg, Builder> {
    public static final ProtoAdapter<FansClubPushMsg> ADAPTER = null;
    public static final Parcelable.Creator<FansClubPushMsg> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.fans_club.ChannelInvitation#ADAPTER", tag = 12)
    public final ChannelInvitation channelInvitation;

    @WireField(adapter = "net.ihago.money.api.fans_club.CommonFloatingMsg#ADAPTER", tag = 15)
    public final CommonFloatingMsg commonFloatingMsg;

    @WireField(adapter = "net.ihago.money.api.fans_club.CommonFullFloatingMsg#ADAPTER", tag = 16)
    public final CommonFullFloatingMsg commonFullFloatingMsg;

    @WireField(adapter = "net.ihago.money.api.fans_club.FansClubCreate#ADAPTER", tag = 14)
    public final FansClubCreate fansClubCreate;

    @WireField(adapter = "net.ihago.money.api.fans_club.FansClubInvitationFloatingMsg#ADAPTER", tag = 17)
    public final FansClubInvitationFloatingMsg fansClubInvitationFloatingMsg;

    @WireField(adapter = "net.ihago.money.api.fans_club.FansClubJoin#ADAPTER", tag = 10)
    public final FansClubJoin fansClubJoin;

    @WireField(adapter = "net.ihago.money.api.fans_club.FansClubQuit#ADAPTER", tag = 11)
    public final FansClubQuit fansClubQuit;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.fans_club.LevelUp#ADAPTER", tag = 13)
    public final LevelUp levelUp;

    @WireField(adapter = "net.ihago.money.api.fans_club.StarLevelUp#ADAPTER", tag = 18)
    public final StarLevelUp starLevelUp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    public static final class Builder extends Message.Builder<FansClubPushMsg, Builder> {
        public ChannelInvitation channelInvitation;
        public CommonFloatingMsg commonFloatingMsg;
        public CommonFullFloatingMsg commonFullFloatingMsg;
        public FansClubCreate fansClubCreate;
        public FansClubInvitationFloatingMsg fansClubInvitationFloatingMsg;
        public FansClubJoin fansClubJoin;
        public FansClubQuit fansClubQuit;
        public Header header;
        public LevelUp levelUp;
        public StarLevelUp starLevelUp;
        public int uri;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FansClubPushMsg build() {
            return new FansClubPushMsg(this.header, Integer.valueOf(this.uri), this.fansClubJoin, this.fansClubQuit, this.channelInvitation, this.levelUp, this.fansClubCreate, this.commonFloatingMsg, this.commonFullFloatingMsg, this.fansClubInvitationFloatingMsg, this.starLevelUp, super.buildUnknownFields());
        }

        public Builder channelInvitation(ChannelInvitation r1) {
            this.channelInvitation = r1;
            return this;
        }

        public Builder commonFloatingMsg(CommonFloatingMsg r1) {
            this.commonFloatingMsg = r1;
            return this;
        }

        public Builder commonFullFloatingMsg(CommonFullFloatingMsg r1) {
            this.commonFullFloatingMsg = r1;
            return this;
        }

        public Builder fansClubCreate(FansClubCreate r1) {
            this.fansClubCreate = r1;
            return this;
        }

        public Builder fansClubInvitationFloatingMsg(FansClubInvitationFloatingMsg r1) {
            this.fansClubInvitationFloatingMsg = r1;
            return this;
        }

        public Builder fansClubJoin(FansClubJoin r1) {
            this.fansClubJoin = r1;
            return this;
        }

        public Builder fansClubQuit(FansClubQuit r1) {
            this.fansClubQuit = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder levelUp(LevelUp r1) {
            this.levelUp = r1;
            return this;
        }

        public Builder starLevelUp(StarLevelUp r1) {
            this.starLevelUp = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FansClubPushMsg> r0 = ProtoAdapter.newMessageAdapter(FansClubPushMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public FansClubPushMsg(Header r14, Integer r15, FansClubJoin r16, FansClubQuit r17, ChannelInvitation r18, LevelUp r19, FansClubCreate r20, CommonFloatingMsg r21, CommonFullFloatingMsg r22, FansClubInvitationFloatingMsg r23, StarLevelUp r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public FansClubPushMsg(Header r2, Integer r3, FansClubJoin r4, FansClubQuit r5, ChannelInvitation r6, LevelUp r7, FansClubCreate r8, CommonFloatingMsg r9, CommonFullFloatingMsg r10, FansClubInvitationFloatingMsg r11, StarLevelUp r12, ByteString r13) {
        super(ADAPTER, r13);
        this.header = r2;
        this.uri = r3;
        this.fansClubJoin = r4;
        this.fansClubQuit = r5;
        this.channelInvitation = r6;
        this.levelUp = r7;
        this.fansClubCreate = r8;
        this.commonFloatingMsg = r9;
        this.commonFullFloatingMsg = r10;
        this.fansClubInvitationFloatingMsg = r11;
        this.starLevelUp = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FansClubPushMsg) == true) goto L8;
        return false;
    L8:
        FansClubPushMsg r6 = (FansClubPushMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L33;
        if (Internal.equals(this.uri, r6.uri) == false) goto L33;
        if (Internal.equals(this.fansClubJoin, r6.fansClubJoin) == false) goto L33;
        if (Internal.equals(this.fansClubQuit, r6.fansClubQuit) == false) goto L33;
        if (Internal.equals(this.channelInvitation, r6.channelInvitation) == false) goto L33;
        if (Internal.equals(this.levelUp, r6.levelUp) == false) goto L33;
        if (Internal.equals(this.fansClubCreate, r6.fansClubCreate) == false) goto L33;
        if (Internal.equals(this.commonFloatingMsg, r6.commonFloatingMsg) == false) goto L33;
        if (Internal.equals(this.commonFullFloatingMsg, r6.commonFullFloatingMsg) == false) goto L33;
        if (Internal.equals(this.fansClubInvitationFloatingMsg, r6.fansClubInvitationFloatingMsg) == false) goto L33;
        if (Internal.equals(this.starLevelUp, r6.starLevelUp) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        FansClubJoin r9 = this.fansClubJoin;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        FansClubQuit r12 = this.fansClubQuit;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        ChannelInvitation r15 = this.channelInvitation;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        LevelUp r18 = this.levelUp;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        FansClubCreate r21 = this.fansClubCreate;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        CommonFloatingMsg r24 = this.commonFloatingMsg;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        CommonFullFloatingMsg r27 = this.commonFullFloatingMsg;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        FansClubInvitationFloatingMsg r30 = this.fansClubInvitationFloatingMsg;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        StarLevelUp r33 = this.starLevelUp;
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
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.fansClubJoin = this.fansClubJoin;
        r0.fansClubQuit = this.fansClubQuit;
        r0.channelInvitation = this.channelInvitation;
        r0.levelUp = this.levelUp;
        r0.fansClubCreate = this.fansClubCreate;
        r0.commonFloatingMsg = this.commonFloatingMsg;
        r0.commonFullFloatingMsg = this.commonFullFloatingMsg;
        r0.fansClubInvitationFloatingMsg = this.fansClubInvitationFloatingMsg;
        r0.starLevelUp = this.starLevelUp;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
