package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PPkGameImPkAcceptNotify extends AndroidMessage<PPkGameImPkAcceptNotify, Builder> {
    public static final ProtoAdapter<PPkGameImPkAcceptNotify> ADAPTER = null;
    public static final Parcelable.Creator<PPkGameImPkAcceptNotify> CREATOR = null;
    public static final Boolean DEFAULT_ACCEPT = null;
    public static final Long DEFAULT_ACCEPT_UID = null;
    public static final Long DEFAULT_FROM_TYPE = null;
    public static final String DEFAULT_GAMEID = "";
    public static final Integer DEFAULT_GOLD_GRADE = null;
    public static final Boolean DEFAULT_IS_GOLD = null;
    public static final String DEFAULT_PK_ID = "";
    public static final Integer DEFAULT_REFUSE_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean accept;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long accept_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long from_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String gameid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer gold_grade;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean is_gold;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String pk_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer refuse_type;

    @WireField(adapter = "ikxd.pkgame.PPkGameGameResource#ADAPTER", tag = 2)
    public final PPkGameGameResource resource;

    public static final class Builder extends Message.Builder<PPkGameImPkAcceptNotify, Builder> {
        public boolean accept;
        public long accept_uid;
        public long from_type;
        public String gameid;
        public int gold_grade;
        public boolean is_gold;
        public String pk_id;
        public int refuse_type;
        public PPkGameGameResource resource;

        public Builder() {
        }

        public Builder accept(Boolean r1) {
            this.accept = r1.booleanValue();
            return this;
        }

        public Builder accept_uid(Long r3) {
            this.accept_uid = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PPkGameImPkAcceptNotify build() {
            return new PPkGameImPkAcceptNotify(this.pk_id, this.resource, Boolean.valueOf(this.accept), Long.valueOf(this.accept_uid), this.gameid, Long.valueOf(this.from_type), Integer.valueOf(this.refuse_type), Boolean.valueOf(this.is_gold), Integer.valueOf(this.gold_grade), super.buildUnknownFields());
        }

        public Builder from_type(Long r3) {
            this.from_type = r3.longValue();
            return this;
        }

        public Builder gameid(String r1) {
            this.gameid = r1;
            return this;
        }

        public Builder gold_grade(Integer r1) {
            this.gold_grade = r1.intValue();
            return this;
        }

        public Builder is_gold(Boolean r1) {
            this.is_gold = r1.booleanValue();
            return this;
        }

        public Builder pk_id(String r1) {
            this.pk_id = r1;
            return this;
        }

        public Builder refuse_type(Integer r1) {
            this.refuse_type = r1.intValue();
            return this;
        }

        public Builder resource(PPkGameGameResource r1) {
            this.resource = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PPkGameImPkAcceptNotify> r0 = ProtoAdapter.newMessageAdapter(PPkGameImPkAcceptNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ACCEPT = r1;
        DEFAULT_ACCEPT_UID = 0L;
        DEFAULT_FROM_TYPE = 0L;
        DEFAULT_REFUSE_TYPE = 0;
        DEFAULT_IS_GOLD = r1;
        DEFAULT_GOLD_GRADE = 0;
    }

    public PPkGameImPkAcceptNotify(String r12, PPkGameGameResource r13, Boolean r14, Long r15, String r16, Long r17, Integer r18, Boolean r19, Integer r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public PPkGameImPkAcceptNotify(String r2, PPkGameGameResource r3, Boolean r4, Long r5, String r6, Long r7, Integer r8, Boolean r9, Integer r10, ByteString r11) {
        super(ADAPTER, r11);
        this.pk_id = r2;
        this.resource = r3;
        this.accept = r4;
        this.accept_uid = r5;
        this.gameid = r6;
        this.from_type = r7;
        this.refuse_type = r8;
        this.is_gold = r9;
        this.gold_grade = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PPkGameImPkAcceptNotify) == true) goto L8;
        return false;
    L8:
        PPkGameImPkAcceptNotify r6 = (PPkGameImPkAcceptNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.pk_id, r6.pk_id) == false) goto L29;
        if (Internal.equals(this.resource, r6.resource) == false) goto L29;
        if (Internal.equals(this.accept, r6.accept) == false) goto L29;
        if (Internal.equals(this.accept_uid, r6.accept_uid) == false) goto L29;
        if (Internal.equals(this.gameid, r6.gameid) == false) goto L29;
        if (Internal.equals(this.from_type, r6.from_type) == false) goto L29;
        if (Internal.equals(this.refuse_type, r6.refuse_type) == false) goto L29;
        if (Internal.equals(this.is_gold, r6.is_gold) == false) goto L29;
        if (Internal.equals(this.gold_grade, r6.gold_grade) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.pk_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        PPkGameGameResource r6 = this.resource;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.accept;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.accept_uid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.gameid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.from_type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.refuse_type;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.is_gold;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.gold_grade;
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
        r0.pk_id = this.pk_id;
        r0.resource = this.resource;
        r0.accept = this.accept.booleanValue();
        r0.accept_uid = this.accept_uid.longValue();
        r0.gameid = this.gameid;
        r0.from_type = this.from_type.longValue();
        r0.refuse_type = this.refuse_type.intValue();
        r0.is_gold = this.is_gold.booleanValue();
        r0.gold_grade = this.gold_grade.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
