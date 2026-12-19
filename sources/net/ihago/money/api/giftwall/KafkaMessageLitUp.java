package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class KafkaMessageLitUp extends AndroidMessage<KafkaMessageLitUp, Builder> {
    public static final ProtoAdapter<KafkaMessageLitUp> ADAPTER = null;
    public static final Parcelable.Creator<KafkaMessageLitUp> CREATOR = null;
    public static final Long DEFAULT_PROP_ID = null;
    public static final Long DEFAULT_RECEIVER = null;
    public static final Long DEFAULT_SENDER = null;
    public static final Long DEFAULT_TIMESTAMP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long prop_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long receiver;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sender;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long timestamp;

    public static final class Builder extends Message.Builder<KafkaMessageLitUp, Builder> {
        public long prop_id;
        public long receiver;
        public long sender;
        public long timestamp;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public KafkaMessageLitUp build() {
            return new KafkaMessageLitUp(Long.valueOf(this.sender), Long.valueOf(this.receiver), Long.valueOf(this.prop_id), Long.valueOf(this.timestamp), super.buildUnknownFields());
        }

        public Builder prop_id(Long r3) {
            this.prop_id = r3.longValue();
            return this;
        }

        public Builder receiver(Long r3) {
            this.receiver = r3.longValue();
            return this;
        }

        public Builder sender(Long r3) {
            this.sender = r3.longValue();
            return this;
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<KafkaMessageLitUp> r0 = ProtoAdapter.newMessageAdapter(KafkaMessageLitUp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SENDER = 0L;
        DEFAULT_RECEIVER = 0L;
        DEFAULT_PROP_ID = 0L;
        DEFAULT_TIMESTAMP = 0L;
    }

    public KafkaMessageLitUp(Long r7, Long r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public KafkaMessageLitUp(Long r2, Long r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.sender = r2;
        this.receiver = r3;
        this.prop_id = r4;
        this.timestamp = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KafkaMessageLitUp) == true) goto L8;
        return false;
    L8:
        KafkaMessageLitUp r6 = (KafkaMessageLitUp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.sender, r6.sender) == false) goto L19;
        if (Internal.equals(this.receiver, r6.receiver) == false) goto L19;
        if (Internal.equals(this.prop_id, r6.prop_id) == false) goto L19;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sender;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.receiver;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.prop_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.timestamp;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sender = this.sender.longValue();
        r0.receiver = this.receiver.longValue();
        r0.prop_id = this.prop_id.longValue();
        r0.timestamp = this.timestamp.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
