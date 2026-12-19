package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FriendStatus extends AndroidMessage<FriendStatus, Builder> {
    public static final ProtoAdapter<FriendStatus> ADAPTER = null;
    public static final Parcelable.Creator<FriendStatus> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_CHANNELID = "";
    public static final Boolean DEFAULT_ISROOM = null;
    public static final String DEFAULT_NICK = "";
    public static final FriendStatusV DEFAULT_STATUS = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String Avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String ChannelID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean IsRoom;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String Nick;

    @WireField(adapter = "net.ihago.rec.srv.home.FriendStatusV#ADAPTER", tag = 3)
    public final FriendStatusV Status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long Uid;
    private int _Status_value;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<FriendStatus, Builder> {
        public String Avatar;
        public String ChannelID;
        public boolean IsRoom;
        public String Nick;
        public FriendStatusV Status;
        public long Uid;
        private int _Status_value;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._Status_value = r1;
            return r1;
        }

        public Builder Avatar(String r1) {
            this.Avatar = r1;
            return this;
        }

        public Builder ChannelID(String r1) {
            this.ChannelID = r1;
            return this;
        }

        public Builder IsRoom(Boolean r1) {
            this.IsRoom = r1.booleanValue();
            return this;
        }

        public Builder Nick(String r1) {
            this.Nick = r1;
            return this;
        }

        public Builder Status(FriendStatusV r2) {
            this.Status = r2;
            if (r2 == FriendStatusV.UNRECOGNIZED) goto L5;
            this._Status_value = r2.getValue();
        L5:
            return this;
        }

        public Builder Uid(Long r3) {
            this.Uid = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FriendStatus build() {
            return new FriendStatus(Long.valueOf(this.Uid), this.Avatar, this.Status, this._Status_value, this.ChannelID, Boolean.valueOf(this.IsRoom), this.Nick, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<FriendStatus> r0 = ProtoAdapter.newMessageAdapter(FriendStatus.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_STATUS = FriendStatusV.None;
        DEFAULT_ISROOM = Boolean.FALSE;
    }

    public FriendStatus(Long r10, String r11, FriendStatusV r12, int r13, String r14, Boolean r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public FriendStatus(Long r2, String r3, FriendStatusV r4, int r5, String r6, Boolean r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_STATUS.getValue();
        this.Uid = r2;
        this.Avatar = r3;
        this.Status = r4;
        this._Status_value = r5;
        this.ChannelID = r6;
        this.IsRoom = r7;
        this.Nick = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FriendStatus) == true) goto L8;
        return false;
    L8:
        FriendStatus r6 = (FriendStatus) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.Uid, r6.Uid) == false) goto L25;
        if (Internal.equals(this.Avatar, r6.Avatar) == false) goto L25;
        if (Internal.equals(this.Status, r6.Status) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._Status_value), Integer.valueOf(r6._Status_value)) == false) goto L25;
        if (Internal.equals(this.ChannelID, r6.ChannelID) == false) goto L25;
        if (Internal.equals(this.IsRoom, r6.IsRoom) == false) goto L25;
        if (Internal.equals(this.Nick, r6.Nick) == false) goto L25;
        return true;
    }

    public final int getStatusValue() {
        return this._Status_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.Uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.Avatar;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        FriendStatusV r9 = this.Status;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this._Status_value) * 37;
        String r12 = this.ChannelID;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.IsRoom;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.Nick;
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
        r0.Uid = this.Uid.longValue();
        r0.Avatar = this.Avatar;
        r0.Status = this.Status;
        Builder.access$002(r0, this._Status_value);
        r0.ChannelID = this.ChannelID;
        r0.IsRoom = this.IsRoom.booleanValue();
        r0.Nick = this.Nick;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
