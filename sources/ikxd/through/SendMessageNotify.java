package ikxd.through;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SendMessageNotify extends AndroidMessage<SendMessageNotify, Builder> {
    public static final ProtoAdapter<SendMessageNotify> ADAPTER = null;
    public static final Parcelable.Creator<SendMessageNotify> CREATOR = null;
    public static final String DEFAULT_BROADCAST_ID = "";
    public static final ByteString DEFAULT_DATA = null;
    public static final Long DEFAULT_DATA_TYPE = null;
    public static final Long DEFAULT_SENDER_ID = null;
    public static final ThroughType DEFAULT_TYPE = null;
    public static final Long DEFAULT_UNICAST_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String broadcast_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 5)
    public final ByteString data;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long data_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long sender_id;

    @WireField(adapter = "ikxd.through.ThroughType#ADAPTER", tag = 1)
    public final ThroughType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long unicast_id;

    public static final class Builder extends Message.Builder<SendMessageNotify, Builder> {
        private int _type_value;
        public String broadcast_id;
        public ByteString data;
        public long data_type;
        public long sender_id;
        public ThroughType type;
        public long unicast_id;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        public Builder broadcast_id(String r1) {
            this.broadcast_id = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendMessageNotify build() {
            return new SendMessageNotify(this.type, this._type_value, Long.valueOf(this.unicast_id), this.broadcast_id, Long.valueOf(this.data_type), this.data, Long.valueOf(this.sender_id), super.buildUnknownFields());
        }

        public Builder data(ByteString r1) {
            this.data = r1;
            return this;
        }

        public Builder data_type(Long r3) {
            this.data_type = r3.longValue();
            return this;
        }

        public Builder sender_id(Long r3) {
            this.sender_id = r3.longValue();
            return this;
        }

        public Builder type(ThroughType r2) {
            this.type = r2;
            if (r2 == ThroughType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder unicast_id(Long r3) {
            this.unicast_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SendMessageNotify> r0 = ProtoAdapter.newMessageAdapter(SendMessageNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = ThroughType.ThroughTypeUnicast;
        DEFAULT_UNICAST_ID = 0L;
        DEFAULT_DATA_TYPE = 0L;
        DEFAULT_DATA = ByteString.EMPTY;
        DEFAULT_SENDER_ID = 0L;
    }

    public SendMessageNotify(ThroughType r10, int r11, Long r12, String r13, Long r14, ByteString r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public SendMessageNotify(ThroughType r2, int r3, Long r4, String r5, Long r6, ByteString r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_TYPE.getValue();
        this.type = r2;
        this._type_value = r3;
        this.unicast_id = r4;
        this.broadcast_id = r5;
        this.data_type = r6;
        this.data = r7;
        this.sender_id = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendMessageNotify) == true) goto L8;
        return false;
    L8:
        SendMessageNotify r6 = (SendMessageNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L25;
        if (Internal.equals(this.unicast_id, r6.unicast_id) == false) goto L25;
        if (Internal.equals(this.broadcast_id, r6.broadcast_id) == false) goto L25;
        if (Internal.equals(this.data_type, r6.data_type) == false) goto L25;
        if (Internal.equals(this.data, r6.data) == false) goto L25;
        if (Internal.equals(this.sender_id, r6.sender_id) == false) goto L25;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        ThroughType r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._type_value) * 37;
        Long r6 = this.unicast_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.broadcast_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.data_type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        ByteString r15 = this.data;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.sender_id;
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
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.unicast_id = this.unicast_id.longValue();
        r0.broadcast_id = this.broadcast_id;
        r0.data_type = this.data_type.longValue();
        r0.data = this.data;
        r0.sender_id = this.sender_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
