package net.ihago.money.api.touchbubble;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SendBubbleNotify extends AndroidMessage<SendBubbleNotify, Builder> {
    public static final ProtoAdapter<SendBubbleNotify> ADAPTER = null;
    public static final Parcelable.Creator<SendBubbleNotify> CREATOR = null;
    public static final Integer DEFAULT_BUBBLE_ID = null;
    public static final String DEFAULT_ROOM_ID = "";
    public static final Long DEFAULT_SENDER = null;
    public static final String DEFAULT_SENDER_AVATAR = "";
    public static final String DEFAULT_SENDER_NICK = "";
    public static final Integer DEFAULT_TIMES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer bubble_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long sender;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String sender_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String sender_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer times;

    public static final class Builder extends Message.Builder<SendBubbleNotify, Builder> {
        public int bubble_id;
        public String room_id;
        public long sender;
        public String sender_avatar;
        public String sender_nick;
        public int times;

        public Builder() {
        }

        public Builder bubble_id(Integer r1) {
            this.bubble_id = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendBubbleNotify build() {
            return new SendBubbleNotify(this.room_id, Integer.valueOf(this.bubble_id), Integer.valueOf(this.times), Long.valueOf(this.sender), this.sender_nick, this.sender_avatar, super.buildUnknownFields());
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }

        public Builder sender(Long r3) {
            this.sender = r3.longValue();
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

        public Builder times(Integer r1) {
            this.times = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SendBubbleNotify> r0 = ProtoAdapter.newMessageAdapter(SendBubbleNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BUBBLE_ID = 0;
        DEFAULT_TIMES = 0;
        DEFAULT_SENDER = 0L;
    }

    public SendBubbleNotify(String r9, Integer r10, Integer r11, Long r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public SendBubbleNotify(String r2, Integer r3, Integer r4, Long r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.room_id = r2;
        this.bubble_id = r3;
        this.times = r4;
        this.sender = r5;
        this.sender_nick = r6;
        this.sender_avatar = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendBubbleNotify) == true) goto L8;
        return false;
    L8:
        SendBubbleNotify r6 = (SendBubbleNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L23;
        if (Internal.equals(this.bubble_id, r6.bubble_id) == false) goto L23;
        if (Internal.equals(this.times, r6.times) == false) goto L23;
        if (Internal.equals(this.sender, r6.sender) == false) goto L23;
        if (Internal.equals(this.sender_nick, r6.sender_nick) == false) goto L23;
        if (Internal.equals(this.sender_avatar, r6.sender_avatar) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.room_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.bubble_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.times;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.sender;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.sender_nick;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.sender_avatar;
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
        r0.room_id = this.room_id;
        r0.bubble_id = this.bubble_id.intValue();
        r0.times = this.times.intValue();
        r0.sender = this.sender.longValue();
        r0.sender_nick = this.sender_nick;
        r0.sender_avatar = this.sender_avatar;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
