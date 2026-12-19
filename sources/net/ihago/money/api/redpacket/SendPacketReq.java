package net.ihago.money.api.redpacket;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SendPacketReq extends AndroidMessage<SendPacketReq, Builder> {
    public static final ProtoAdapter<SendPacketReq> ADAPTER = null;
    public static final Parcelable.Creator<SendPacketReq> CREATOR = null;
    public static final Integer DEFAULT_DIAMONDS = null;
    public static final Long DEFAULT_OWNER_UID = null;
    public static final Boolean DEFAULT_ROOM_LOCKED = null;
    public static final String DEFAULT_ROOM_NICK = "";
    public static final String DEFAULT_SENDER_AVATAR = "";
    public static final String DEFAULT_SENDER_NICK = "";
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer diamonds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long owner_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean room_locked;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String room_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String sender_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String sender_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    public static final class Builder extends Message.Builder<SendPacketReq, Builder> {
        public int diamonds;
        public long owner_uid;
        public boolean room_locked;
        public String room_nick;
        public String sender_avatar;
        public String sender_nick;
        public long sequence;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendPacketReq build() {
            return new SendPacketReq(Long.valueOf(this.sequence), Integer.valueOf(this.diamonds), this.sender_nick, this.sender_avatar, Long.valueOf(this.owner_uid), this.room_nick, Boolean.valueOf(this.room_locked), super.buildUnknownFields());
        }

        public Builder diamonds(Integer r1) {
            this.diamonds = r1.intValue();
            return this;
        }

        public Builder owner_uid(Long r3) {
            this.owner_uid = r3.longValue();
            return this;
        }

        public Builder room_locked(Boolean r1) {
            this.room_locked = r1.booleanValue();
            return this;
        }

        public Builder room_nick(String r1) {
            this.room_nick = r1;
            return this;
        }

        public Builder sender_avatar(String r1) {
            this.sender_avatar = r1;
            return this;
        }

        public Builder sender_nick(String r1) {
            this.sender_nick = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SendPacketReq> r0 = ProtoAdapter.newMessageAdapter(SendPacketReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_DIAMONDS = 0;
        DEFAULT_OWNER_UID = 0L;
        DEFAULT_ROOM_LOCKED = Boolean.FALSE;
    }

    public SendPacketReq(Long r10, Integer r11, String r12, String r13, Long r14, String r15, Boolean r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public SendPacketReq(Long r2, Integer r3, String r4, String r5, Long r6, String r7, Boolean r8, ByteString r9) {
        super(ADAPTER, r9);
        this.sequence = r2;
        this.diamonds = r3;
        this.sender_nick = r4;
        this.sender_avatar = r5;
        this.owner_uid = r6;
        this.room_nick = r7;
        this.room_locked = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendPacketReq) == true) goto L8;
        return false;
    L8:
        SendPacketReq r6 = (SendPacketReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L25;
        if (Internal.equals(this.diamonds, r6.diamonds) == false) goto L25;
        if (Internal.equals(this.sender_nick, r6.sender_nick) == false) goto L25;
        if (Internal.equals(this.sender_avatar, r6.sender_avatar) == false) goto L25;
        if (Internal.equals(this.owner_uid, r6.owner_uid) == false) goto L25;
        if (Internal.equals(this.room_nick, r6.room_nick) == false) goto L25;
        if (Internal.equals(this.room_locked, r6.room_locked) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.diamonds;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.sender_nick;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.sender_avatar;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.owner_uid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.room_nick;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.room_locked;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sequence = this.sequence.longValue();
        r0.diamonds = this.diamonds.intValue();
        r0.sender_nick = this.sender_nick;
        r0.sender_avatar = this.sender_avatar;
        r0.owner_uid = this.owner_uid.longValue();
        r0.room_nick = this.room_nick;
        r0.room_locked = this.room_locked.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
