package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PkInviteNotify extends AndroidMessage<PkInviteNotify, Builder> {
    public static final ProtoAdapter<PkInviteNotify> ADAPTER = null;
    public static final Parcelable.Creator<PkInviteNotify> CREATOR = null;
    public static final Long DEFAULT_DURATION = null;
    public static final Integer DEFAULT_FROM_CAROUSEL_TYPE = null;
    public static final String DEFAULT_FROM_CID = "";
    public static final Long DEFAULT_FROM_UID = null;
    public static final Integer DEFAULT_OPERATION = null;
    public static final String DEFAULT_PK_ID = "";
    public static final String DEFAULT_PUNISH_TEXT = "";
    public static final Long DEFAULT_TIMESTAMP = null;
    public static final Integer DEFAULT_TO_CAROUSEL_TYPE = null;
    public static final String DEFAULT_TO_CID = "";
    public static final Long DEFAULT_TO_UID = null;
    public static final Long DEFAULT_TTL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer from_carousel_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String from_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long from_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer operation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String pk_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String punish_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer to_carousel_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String to_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long to_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long ttl;

    public static final class Builder extends Message.Builder<PkInviteNotify, Builder> {
        public long duration;
        public int from_carousel_type;
        public String from_cid;
        public long from_uid;
        public int operation;
        public String pk_id;
        public String punish_text;
        public long timestamp;
        public int to_carousel_type;
        public String to_cid;
        public long to_uid;
        public long ttl;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PkInviteNotify build() {
            return new PkInviteNotify(Long.valueOf(this.from_uid), this.from_cid, Long.valueOf(this.to_uid), this.to_cid, Integer.valueOf(this.operation), this.pk_id, this.punish_text, Long.valueOf(this.timestamp), Long.valueOf(this.ttl), Long.valueOf(this.duration), Integer.valueOf(this.from_carousel_type), Integer.valueOf(this.to_carousel_type), super.buildUnknownFields());
        }

        public Builder duration(Long r3) {
            this.duration = r3.longValue();
            return this;
        }

        public Builder from_carousel_type(Integer r1) {
            this.from_carousel_type = r1.intValue();
            return this;
        }

        public Builder from_cid(String r1) {
            this.from_cid = r1;
            return this;
        }

        public Builder from_uid(Long r3) {
            this.from_uid = r3.longValue();
            return this;
        }

        public Builder operation(Integer r1) {
            this.operation = r1.intValue();
            return this;
        }

        public Builder pk_id(String r1) {
            this.pk_id = r1;
            return this;
        }

        public Builder punish_text(String r1) {
            this.punish_text = r1;
            return this;
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }

        public Builder to_carousel_type(Integer r1) {
            this.to_carousel_type = r1.intValue();
            return this;
        }

        public Builder to_cid(String r1) {
            this.to_cid = r1;
            return this;
        }

        public Builder to_uid(Long r3) {
            this.to_uid = r3.longValue();
            return this;
        }

        public Builder ttl(Long r3) {
            this.ttl = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PkInviteNotify> r0 = ProtoAdapter.newMessageAdapter(PkInviteNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FROM_UID = 0L;
        DEFAULT_TO_UID = 0L;
        DEFAULT_OPERATION = 0;
        DEFAULT_TIMESTAMP = 0L;
        DEFAULT_TTL = 0L;
        DEFAULT_DURATION = 0L;
        DEFAULT_FROM_CAROUSEL_TYPE = 0;
        DEFAULT_TO_CAROUSEL_TYPE = 0;
    }

    public PkInviteNotify(Long r15, String r16, Long r17, String r18, Integer r19, String r20, String r21, Long r22, Long r23, Long r24, Integer r25, Integer r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public PkInviteNotify(Long r2, String r3, Long r4, String r5, Integer r6, String r7, String r8, Long r9, Long r10, Long r11, Integer r12, Integer r13, ByteString r14) {
        super(ADAPTER, r14);
        this.from_uid = r2;
        this.from_cid = r3;
        this.to_uid = r4;
        this.to_cid = r5;
        this.operation = r6;
        this.pk_id = r7;
        this.punish_text = r8;
        this.timestamp = r9;
        this.ttl = r10;
        this.duration = r11;
        this.from_carousel_type = r12;
        this.to_carousel_type = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PkInviteNotify) == true) goto L8;
        return false;
    L8:
        PkInviteNotify r6 = (PkInviteNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.from_uid, r6.from_uid) == false) goto L35;
        if (Internal.equals(this.from_cid, r6.from_cid) == false) goto L35;
        if (Internal.equals(this.to_uid, r6.to_uid) == false) goto L35;
        if (Internal.equals(this.to_cid, r6.to_cid) == false) goto L35;
        if (Internal.equals(this.operation, r6.operation) == false) goto L35;
        if (Internal.equals(this.pk_id, r6.pk_id) == false) goto L35;
        if (Internal.equals(this.punish_text, r6.punish_text) == false) goto L35;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L35;
        if (Internal.equals(this.ttl, r6.ttl) == false) goto L35;
        if (Internal.equals(this.duration, r6.duration) == false) goto L35;
        if (Internal.equals(this.from_carousel_type, r6.from_carousel_type) == false) goto L35;
        if (Internal.equals(this.to_carousel_type, r6.to_carousel_type) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.from_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.from_cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.to_uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.to_cid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.operation;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.pk_id;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.punish_text;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.timestamp;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.ttl;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.duration;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.from_carousel_type;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.to_carousel_type;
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
        r0.from_uid = this.from_uid.longValue();
        r0.from_cid = this.from_cid;
        r0.to_uid = this.to_uid.longValue();
        r0.to_cid = this.to_cid;
        r0.operation = this.operation.intValue();
        r0.pk_id = this.pk_id;
        r0.punish_text = this.punish_text;
        r0.timestamp = this.timestamp.longValue();
        r0.ttl = this.ttl.longValue();
        r0.duration = this.duration.longValue();
        r0.from_carousel_type = this.from_carousel_type.intValue();
        r0.to_carousel_type = this.to_carousel_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
