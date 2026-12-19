package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class KafkaMessagePkPhaseChange extends AndroidMessage<KafkaMessagePkPhaseChange, Builder> {
    public static final ProtoAdapter<KafkaMessagePkPhaseChange> ADAPTER = null;
    public static final Parcelable.Creator<KafkaMessagePkPhaseChange> CREATOR = null;
    public static final Long DEFAULT_CHARM = null;
    public static final Long DEFAULT_OTHER_CHARM = null;
    public static final String DEFAULT_OTHER_ROOMID = "";
    public static final Long DEFAULT_OTHER_UID = null;
    public static final Long DEFAULT_PHASE = null;
    public static final Long DEFAULT_PHASHE_TIME = null;
    public static final String DEFAULT_PKID = "";
    public static final Long DEFAULT_PK_TYPE = null;
    public static final String DEFAULT_ROOMID = "";
    public static final Long DEFAULT_TIMESTAMP = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long charm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long other_charm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String other_roomid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long other_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long phase;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long phashe_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long pk_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String pkid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String roomid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<KafkaMessagePkPhaseChange, Builder> {
        public long charm;
        public long other_charm;
        public String other_roomid;
        public long other_uid;
        public long phase;
        public long phashe_time;
        public long pk_type;
        public String pkid;
        public String roomid;
        public long timestamp;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public KafkaMessagePkPhaseChange build() {
            return new KafkaMessagePkPhaseChange(Long.valueOf(this.uid), this.roomid, Long.valueOf(this.charm), Long.valueOf(this.other_uid), this.other_roomid, Long.valueOf(this.other_charm), this.pkid, Long.valueOf(this.timestamp), Long.valueOf(this.phase), Long.valueOf(this.phashe_time), Long.valueOf(this.pk_type), super.buildUnknownFields());
        }

        public Builder charm(Long r3) {
            this.charm = r3.longValue();
            return this;
        }

        public Builder other_charm(Long r3) {
            this.other_charm = r3.longValue();
            return this;
        }

        public Builder other_roomid(String r1) {
            this.other_roomid = r1;
            return this;
        }

        public Builder other_uid(Long r3) {
            this.other_uid = r3.longValue();
            return this;
        }

        public Builder phase(Long r3) {
            this.phase = r3.longValue();
            return this;
        }

        public Builder phashe_time(Long r3) {
            this.phashe_time = r3.longValue();
            return this;
        }

        public Builder pk_type(Long r3) {
            this.pk_type = r3.longValue();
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
        ProtoAdapter<KafkaMessagePkPhaseChange> r0 = ProtoAdapter.newMessageAdapter(KafkaMessagePkPhaseChange.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_CHARM = 0L;
        DEFAULT_OTHER_UID = 0L;
        DEFAULT_OTHER_CHARM = 0L;
        DEFAULT_TIMESTAMP = 0L;
        DEFAULT_PHASE = 0L;
        DEFAULT_PHASHE_TIME = 0L;
        DEFAULT_PK_TYPE = 0L;
    }

    public KafkaMessagePkPhaseChange(Long r14, String r15, Long r16, Long r17, String r18, Long r19, String r20, Long r21, Long r22, Long r23, Long r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public KafkaMessagePkPhaseChange(Long r2, String r3, Long r4, Long r5, String r6, Long r7, String r8, Long r9, Long r10, Long r11, Long r12, ByteString r13) {
        super(ADAPTER, r13);
        this.uid = r2;
        this.roomid = r3;
        this.charm = r4;
        this.other_uid = r5;
        this.other_roomid = r6;
        this.other_charm = r7;
        this.pkid = r8;
        this.timestamp = r9;
        this.phase = r10;
        this.phashe_time = r11;
        this.pk_type = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KafkaMessagePkPhaseChange) == true) goto L8;
        return false;
    L8:
        KafkaMessagePkPhaseChange r6 = (KafkaMessagePkPhaseChange) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L33;
        if (Internal.equals(this.roomid, r6.roomid) == false) goto L33;
        if (Internal.equals(this.charm, r6.charm) == false) goto L33;
        if (Internal.equals(this.other_uid, r6.other_uid) == false) goto L33;
        if (Internal.equals(this.other_roomid, r6.other_roomid) == false) goto L33;
        if (Internal.equals(this.other_charm, r6.other_charm) == false) goto L33;
        if (Internal.equals(this.pkid, r6.pkid) == false) goto L33;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L33;
        if (Internal.equals(this.phase, r6.phase) == false) goto L33;
        if (Internal.equals(this.phashe_time, r6.phashe_time) == false) goto L33;
        if (Internal.equals(this.pk_type, r6.pk_type) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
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
        Long r9 = this.charm;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.other_uid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.other_roomid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.other_charm;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.pkid;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.timestamp;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.phase;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.phashe_time;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.pk_type;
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
        r0.uid = this.uid.longValue();
        r0.roomid = this.roomid;
        r0.charm = this.charm.longValue();
        r0.other_uid = this.other_uid.longValue();
        r0.other_roomid = this.other_roomid;
        r0.other_charm = this.other_charm.longValue();
        r0.pkid = this.pkid;
        r0.timestamp = this.timestamp.longValue();
        r0.phase = this.phase.longValue();
        r0.phashe_time = this.phashe_time.longValue();
        r0.pk_type = this.pk_type.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
