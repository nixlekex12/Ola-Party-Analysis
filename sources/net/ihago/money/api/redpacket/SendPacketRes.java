package net.ihago.money.api.redpacket;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SendPacketRes extends AndroidMessage<SendPacketRes, Builder> {
    public static final ProtoAdapter<SendPacketRes> ADAPTER = null;
    public static final Parcelable.Creator<SendPacketRes> CREATOR = null;
    public static final Integer DEFAULT_DAILY_LIMIT_DIAMONDS = null;
    public static final String DEFAULT_PACKET_ID = "";
    public static final PacketType DEFAULT_PACKET_TYPE = null;
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _packet_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer daily_limit_diamonds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String packet_id;

    @WireField(adapter = "net.ihago.money.api.redpacket.PacketType#ADAPTER", tag = 4)
    public final PacketType packet_type;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence;

    public static final class Builder extends Message.Builder<SendPacketRes, Builder> {
        private int _packet_type_value;
        public int daily_limit_diamonds;
        public String packet_id;
        public PacketType packet_type;
        public Result result;
        public long sequence;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._packet_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendPacketRes build() {
            return new SendPacketRes(this.result, Long.valueOf(this.sequence), this.packet_id, this.packet_type, this._packet_type_value, Integer.valueOf(this.daily_limit_diamonds), super.buildUnknownFields());
        }

        public Builder daily_limit_diamonds(Integer r1) {
            this.daily_limit_diamonds = r1.intValue();
            return this;
        }

        public Builder packet_id(String r1) {
            this.packet_id = r1;
            return this;
        }

        public Builder packet_type(PacketType r2) {
            this.packet_type = r2;
            if (r2 == PacketType.UNRECOGNIZED) goto L5;
            this._packet_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SendPacketRes> r0 = ProtoAdapter.newMessageAdapter(SendPacketRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_PACKET_TYPE = PacketType.Normal;
        DEFAULT_DAILY_LIMIT_DIAMONDS = 0;
    }

    public SendPacketRes(Result r9, Long r10, String r11, PacketType r12, int r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public SendPacketRes(Result r2, Long r3, String r4, PacketType r5, int r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_PACKET_TYPE.getValue();
        this.result = r2;
        this.sequence = r3;
        this.packet_id = r4;
        this.packet_type = r5;
        this._packet_type_value = r6;
        this.daily_limit_diamonds = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendPacketRes) == true) goto L8;
        return false;
    L8:
        SendPacketRes r6 = (SendPacketRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L23;
        if (Internal.equals(this.packet_id, r6.packet_id) == false) goto L23;
        if (Internal.equals(this.packet_type, r6.packet_type) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._packet_type_value), Integer.valueOf(r6._packet_type_value)) == false) goto L23;
        if (Internal.equals(this.daily_limit_diamonds, r6.daily_limit_diamonds) == false) goto L23;
        return true;
    }

    public final int getPacket_typeValue() {
        return this._packet_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.sequence;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.packet_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        PacketType r12 = this.packet_type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._packet_type_value) * 37;
        Integer r15 = this.daily_limit_diamonds;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.sequence = this.sequence.longValue();
        r0.packet_id = this.packet_id;
        r0.packet_type = this.packet_type;
        Builder.access$002(r0, this._packet_type_value);
        r0.daily_limit_diamonds = this.daily_limit_diamonds.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
