package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class KafkaMessagePkCharmChange extends AndroidMessage<KafkaMessagePkCharmChange, Builder> {
    public static final ProtoAdapter<KafkaMessagePkCharmChange> ADAPTER = null;
    public static final Parcelable.Creator<KafkaMessagePkCharmChange> CREATOR = null;
    public static final Long DEFAULT_ADD_CHARM = null;
    public static final Long DEFAULT_ADD_REVENUE = null;
    public static final Long DEFAULT_CHARM = null;
    public static final Long DEFAULT_DIAMOND = null;
    public static final String DEFAULT_PKID = "";
    public static final String DEFAULT_ROOMID = "";
    public static final Long DEFAULT_SEND_UID = null;
    public static final Long DEFAULT_SEQ_ID = null;
    public static final Long DEFAULT_TIMESTAMP = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long add_charm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long add_revenue;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long charm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long diamond;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String pkid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String roomid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long send_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long seq_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<KafkaMessagePkCharmChange, Builder> {
        public long add_charm;
        public long add_revenue;
        public long charm;
        public long diamond;
        public String pkid;
        public String roomid;
        public long send_uid;
        public long seq_id;
        public long timestamp;
        public long uid;

        public Builder() {
        }

        public Builder add_charm(Long r3) {
            this.add_charm = r3.longValue();
            return this;
        }

        public Builder add_revenue(Long r3) {
            this.add_revenue = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public KafkaMessagePkCharmChange build() {
            return new KafkaMessagePkCharmChange(Long.valueOf(this.uid), this.roomid, Long.valueOf(this.send_uid), Long.valueOf(this.add_charm), Long.valueOf(this.charm), this.pkid, Long.valueOf(this.timestamp), Long.valueOf(this.add_revenue), Long.valueOf(this.diamond), Long.valueOf(this.seq_id), super.buildUnknownFields());
        }

        public Builder charm(Long r3) {
            this.charm = r3.longValue();
            return this;
        }

        public Builder diamond(Long r3) {
            this.diamond = r3.longValue();
            return this;
        }

        public Builder pkid(String r1) {
            this.pkid = r1;
            return this;
        }

        public Builder roomid(String r1) {
            this.roomid = r1;
            return this;
        }

        public Builder send_uid(Long r3) {
            this.send_uid = r3.longValue();
            return this;
        }

        public Builder seq_id(Long r3) {
            this.seq_id = r3.longValue();
            return this;
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<KafkaMessagePkCharmChange> r0 = ProtoAdapter.newMessageAdapter(KafkaMessagePkCharmChange.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_SEND_UID = 0L;
        DEFAULT_ADD_CHARM = 0L;
        DEFAULT_CHARM = 0L;
        DEFAULT_TIMESTAMP = 0L;
        DEFAULT_ADD_REVENUE = 0L;
        DEFAULT_DIAMOND = 0L;
        DEFAULT_SEQ_ID = 0L;
    }

    public KafkaMessagePkCharmChange(Long r13, String r14, Long r15, Long r16, Long r17, String r18, Long r19, Long r20, Long r21, Long r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public KafkaMessagePkCharmChange(Long r2, String r3, Long r4, Long r5, Long r6, String r7, Long r8, Long r9, Long r10, Long r11, ByteString r12) {
        super(ADAPTER, r12);
        this.uid = r2;
        this.roomid = r3;
        this.send_uid = r4;
        this.add_charm = r5;
        this.charm = r6;
        this.pkid = r7;
        this.timestamp = r8;
        this.add_revenue = r9;
        this.diamond = r10;
        this.seq_id = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KafkaMessagePkCharmChange) == true) goto L8;
        return false;
    L8:
        KafkaMessagePkCharmChange r6 = (KafkaMessagePkCharmChange) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L31;
        if (Internal.equals(this.roomid, r6.roomid) == false) goto L31;
        if (Internal.equals(this.send_uid, r6.send_uid) == false) goto L31;
        if (Internal.equals(this.add_charm, r6.add_charm) == false) goto L31;
        if (Internal.equals(this.charm, r6.charm) == false) goto L31;
        if (Internal.equals(this.pkid, r6.pkid) == false) goto L31;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L31;
        if (Internal.equals(this.add_revenue, r6.add_revenue) == false) goto L31;
        if (Internal.equals(this.diamond, r6.diamond) == false) goto L31;
        if (Internal.equals(this.seq_id, r6.seq_id) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.roomid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.send_uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.add_charm;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.charm;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.pkid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.timestamp;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.add_revenue;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.diamond;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.seq_id;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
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
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.roomid = this.roomid;
        r0.send_uid = this.send_uid.longValue();
        r0.add_charm = this.add_charm.longValue();
        r0.charm = this.charm.longValue();
        r0.pkid = this.pkid;
        r0.timestamp = this.timestamp.longValue();
        r0.add_revenue = this.add_revenue.longValue();
        r0.diamond = this.diamond.longValue();
        r0.seq_id = this.seq_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
