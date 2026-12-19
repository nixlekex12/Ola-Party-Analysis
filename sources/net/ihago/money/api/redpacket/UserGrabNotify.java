package net.ihago.money.api.redpacket;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserGrabNotify extends AndroidMessage<UserGrabNotify, Builder> {
    public static final ProtoAdapter<UserGrabNotify> ADAPTER = null;
    public static final Parcelable.Creator<UserGrabNotify> CREATOR = null;
    public static final String DEFAULT_PACKET_ID = "";
    public static final String DEFAULT_ROOMID = "";
    public static final String DEFAULT_SENDER_NICK = "";
    public static final String DEFAULT_WINNER_AVATAR = "";
    public static final String DEFAULT_WINNER_NICK = "";
    public static final Long DEFAULT_WINNER_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String packet_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String roomid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String sender_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String winner_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String winner_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long winner_uid;

    public static final class Builder extends Message.Builder<UserGrabNotify, Builder> {
        public String packet_id;
        public String roomid;
        public String sender_nick;
        public String winner_avatar;
        public String winner_nick;
        public long winner_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserGrabNotify build() {
            return new UserGrabNotify(this.roomid, this.sender_nick, Long.valueOf(this.winner_uid), this.winner_nick, this.packet_id, this.winner_avatar, super.buildUnknownFields());
        }

        public Builder packet_id(String r1) {
            this.packet_id = r1;
            return this;
        }

        public Builder roomid(String r1) {
            this.roomid = r1;
            return this;
        }

        public Builder sender_nick(String r1) {
            this.sender_nick = r1;
            return this;
        }

        public Builder winner_avatar(String r1) {
            this.winner_avatar = r1;
            return this;
        }

        public Builder winner_nick(String r1) {
            this.winner_nick = r1;
            return this;
        }

        public Builder winner_uid(Long r3) {
            this.winner_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserGrabNotify> r0 = ProtoAdapter.newMessageAdapter(UserGrabNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_WINNER_UID = 0L;
    }

    public UserGrabNotify(String r9, String r10, Long r11, String r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public UserGrabNotify(String r2, String r3, Long r4, String r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.roomid = r2;
        this.sender_nick = r3;
        this.winner_uid = r4;
        this.winner_nick = r5;
        this.packet_id = r6;
        this.winner_avatar = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserGrabNotify) == true) goto L8;
        return false;
    L8:
        UserGrabNotify r6 = (UserGrabNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.roomid, r6.roomid) == false) goto L23;
        if (Internal.equals(this.sender_nick, r6.sender_nick) == false) goto L23;
        if (Internal.equals(this.winner_uid, r6.winner_uid) == false) goto L23;
        if (Internal.equals(this.winner_nick, r6.winner_nick) == false) goto L23;
        if (Internal.equals(this.packet_id, r6.packet_id) == false) goto L23;
        if (Internal.equals(this.winner_avatar, r6.winner_avatar) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.roomid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.sender_nick;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.winner_uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.winner_nick;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.packet_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.winner_avatar;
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
        r0.roomid = this.roomid;
        r0.sender_nick = this.sender_nick;
        r0.winner_uid = this.winner_uid.longValue();
        r0.winner_nick = this.winner_nick;
        r0.packet_id = this.packet_id;
        r0.winner_avatar = this.winner_avatar;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
