package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class KafkaMessagePkStart extends AndroidMessage<KafkaMessagePkStart, Builder> {
    public static final ProtoAdapter<KafkaMessagePkStart> ADAPTER = null;
    public static final Parcelable.Creator<KafkaMessagePkStart> CREATOR = null;
    public static final String DEFAULT_OTHER_ROOMID = "";
    public static final Long DEFAULT_OTHER_UID = null;
    public static final String DEFAULT_PKID = "";
    public static final Long DEFAULT_PK_SECONDS = null;
    public static final Long DEFAULT_PK_TYPE = null;
    public static final String DEFAULT_PUNISH = "";
    public static final String DEFAULT_ROOMID = "";
    public static final Long DEFAULT_TIMESTAMP = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String other_roomid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long other_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long pk_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long pk_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String pkid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String punish;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String roomid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<KafkaMessagePkStart, Builder> {
        public String other_roomid;
        public long other_uid;
        public long pk_seconds;
        public long pk_type;
        public String pkid;
        public String punish;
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
        public KafkaMessagePkStart build() {
            return new KafkaMessagePkStart(Long.valueOf(this.uid), this.roomid, Long.valueOf(this.other_uid), this.other_roomid, this.pkid, this.punish, Long.valueOf(this.timestamp), Long.valueOf(this.pk_seconds), Long.valueOf(this.pk_type), super.buildUnknownFields());
        }

        public Builder other_roomid(String r1) {
            this.other_roomid = r1;
            return this;
        }

        public Builder other_uid(Long r3) {
            this.other_uid = r3.longValue();
            return this;
        }

        public Builder pk_seconds(Long r3) {
            this.pk_seconds = r3.longValue();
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

        public Builder punish(String r1) {
            this.punish = r1;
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
        ProtoAdapter<KafkaMessagePkStart> r0 = ProtoAdapter.newMessageAdapter(KafkaMessagePkStart.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_OTHER_UID = 0L;
        DEFAULT_TIMESTAMP = 0L;
        DEFAULT_PK_SECONDS = 0L;
        DEFAULT_PK_TYPE = 0L;
    }

    public KafkaMessagePkStart(Long r12, String r13, Long r14, String r15, String r16, String r17, Long r18, Long r19, Long r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public KafkaMessagePkStart(Long r2, String r3, Long r4, String r5, String r6, String r7, Long r8, Long r9, Long r10, ByteString r11) {
        super(ADAPTER, r11);
        this.uid = r2;
        this.roomid = r3;
        this.other_uid = r4;
        this.other_roomid = r5;
        this.pkid = r6;
        this.punish = r7;
        this.timestamp = r8;
        this.pk_seconds = r9;
        this.pk_type = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KafkaMessagePkStart) == true) goto L8;
        return false;
    L8:
        KafkaMessagePkStart r6 = (KafkaMessagePkStart) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L29;
        if (Internal.equals(this.roomid, r6.roomid) == false) goto L29;
        if (Internal.equals(this.other_uid, r6.other_uid) == false) goto L29;
        if (Internal.equals(this.other_roomid, r6.other_roomid) == false) goto L29;
        if (Internal.equals(this.pkid, r6.pkid) == false) goto L29;
        if (Internal.equals(this.punish, r6.punish) == false) goto L29;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L29;
        if (Internal.equals(this.pk_seconds, r6.pk_seconds) == false) goto L29;
        if (Internal.equals(this.pk_type, r6.pk_type) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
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
        Long r9 = this.other_uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.other_roomid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.pkid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.punish;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.timestamp;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.pk_seconds;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.pk_type;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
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
    L41:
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
        r0.other_uid = this.other_uid.longValue();
        r0.other_roomid = this.other_roomid;
        r0.pkid = this.pkid;
        r0.punish = this.punish;
        r0.timestamp = this.timestamp.longValue();
        r0.pk_seconds = this.pk_seconds.longValue();
        r0.pk_type = this.pk_type.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
