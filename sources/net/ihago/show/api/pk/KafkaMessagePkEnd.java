package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class KafkaMessagePkEnd extends AndroidMessage<KafkaMessagePkEnd, Builder> {
    public static final ProtoAdapter<KafkaMessagePkEnd> ADAPTER = null;
    public static final Parcelable.Creator<KafkaMessagePkEnd> CREATOR = null;
    public static final Long DEFAULT_CHARM = null;
    public static final Boolean DEFAULT_COMPLETE = null;
    public static final Long DEFAULT_EXIT_USER = null;
    public static final Long DEFAULT_OTHER_CHARM = null;
    public static final String DEFAULT_OTHER_ROOMID = "";
    public static final Long DEFAULT_OTHER_UID = null;
    public static final String DEFAULT_PKID = "";
    public static final Long DEFAULT_PK_RESULT = null;
    public static final Long DEFAULT_PK_TYPE = null;
    public static final String DEFAULT_ROOMID = "";
    public static final Long DEFAULT_TIMESTAMP = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long charm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean complete;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long exit_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long other_charm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String other_roomid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long other_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long pk_result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long pk_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String pkid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String roomid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<KafkaMessagePkEnd, Builder> {
        public long charm;
        public boolean complete;
        public long exit_user;
        public long other_charm;
        public String other_roomid;
        public long other_uid;
        public long pk_result;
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
        public KafkaMessagePkEnd build() {
            return new KafkaMessagePkEnd(Long.valueOf(this.uid), this.roomid, Long.valueOf(this.charm), Long.valueOf(this.pk_result), Long.valueOf(this.other_uid), this.other_roomid, Long.valueOf(this.other_charm), this.pkid, Long.valueOf(this.timestamp), Long.valueOf(this.pk_type), Boolean.valueOf(this.complete), Long.valueOf(this.exit_user), super.buildUnknownFields());
        }

        public Builder charm(Long r3) {
            this.charm = r3.longValue();
            return this;
        }

        public Builder complete(Boolean r1) {
            this.complete = r1.booleanValue();
            return this;
        }

        public Builder exit_user(Long r3) {
            this.exit_user = r3.longValue();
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

        public Builder pk_result(Long r3) {
            this.pk_result = r3.longValue();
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
        ProtoAdapter<KafkaMessagePkEnd> r0 = ProtoAdapter.newMessageAdapter(KafkaMessagePkEnd.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_CHARM = 0L;
        DEFAULT_PK_RESULT = 0L;
        DEFAULT_OTHER_UID = 0L;
        DEFAULT_OTHER_CHARM = 0L;
        DEFAULT_TIMESTAMP = 0L;
        DEFAULT_PK_TYPE = 0L;
        DEFAULT_COMPLETE = Boolean.FALSE;
        DEFAULT_EXIT_USER = 0L;
    }

    public KafkaMessagePkEnd(Long r15, String r16, Long r17, Long r18, Long r19, String r20, Long r21, String r22, Long r23, Long r24, Boolean r25, Long r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public KafkaMessagePkEnd(Long r2, String r3, Long r4, Long r5, Long r6, String r7, Long r8, String r9, Long r10, Long r11, Boolean r12, Long r13, ByteString r14) {
        super(ADAPTER, r14);
        this.uid = r2;
        this.roomid = r3;
        this.charm = r4;
        this.pk_result = r5;
        this.other_uid = r6;
        this.other_roomid = r7;
        this.other_charm = r8;
        this.pkid = r9;
        this.timestamp = r10;
        this.pk_type = r11;
        this.complete = r12;
        this.exit_user = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KafkaMessagePkEnd) == true) goto L8;
        return false;
    L8:
        KafkaMessagePkEnd r6 = (KafkaMessagePkEnd) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L35;
        if (Internal.equals(this.roomid, r6.roomid) == false) goto L35;
        if (Internal.equals(this.charm, r6.charm) == false) goto L35;
        if (Internal.equals(this.pk_result, r6.pk_result) == false) goto L35;
        if (Internal.equals(this.other_uid, r6.other_uid) == false) goto L35;
        if (Internal.equals(this.other_roomid, r6.other_roomid) == false) goto L35;
        if (Internal.equals(this.other_charm, r6.other_charm) == false) goto L35;
        if (Internal.equals(this.pkid, r6.pkid) == false) goto L35;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L35;
        if (Internal.equals(this.pk_type, r6.pk_type) == false) goto L35;
        if (Internal.equals(this.complete, r6.complete) == false) goto L35;
        if (Internal.equals(this.exit_user, r6.exit_user) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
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
        Long r12 = this.pk_result;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.other_uid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.other_roomid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.other_charm;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.pkid;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.timestamp;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.pk_type;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Boolean r33 = this.complete;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.exit_user;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
        this.hashCode = r37;
        return r37;
    L47:
        r34 = 0;
        goto L48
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
    L53:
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
        r0.pk_result = this.pk_result.longValue();
        r0.other_uid = this.other_uid.longValue();
        r0.other_roomid = this.other_roomid;
        r0.other_charm = this.other_charm.longValue();
        r0.pkid = this.pkid;
        r0.timestamp = this.timestamp.longValue();
        r0.pk_type = this.pk_type.longValue();
        r0.complete = this.complete.booleanValue();
        r0.exit_user = this.exit_user.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
