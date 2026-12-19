package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PPkGameImPkRes extends AndroidMessage<PPkGameImPkRes, Builder> {
    public static final ProtoAdapter<PPkGameImPkRes> ADAPTER = null;
    public static final Parcelable.Creator<PPkGameImPkRes> CREATOR = null;
    public static final Long DEFAULT_FROM_TYPE = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Integer DEFAULT_GOLD_GRADE = null;
    public static final Boolean DEFAULT_IS_GOLD = null;
    public static final String DEFAULT_PK_ID = "";
    public static final Long DEFAULT_REQ_TIME = null;
    public static final Long DEFAULT_TARGET_UID = null;
    public static final Long DEFAULT_TIMEOUT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long from_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer gold_grade;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean is_gold;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String pk_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long req_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long target_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long timeout;

    public static final class Builder extends Message.Builder<PPkGameImPkRes, Builder> {
        public long from_type;
        public String game_id;
        public int gold_grade;
        public boolean is_gold;
        public String pk_id;
        public long req_time;
        public long target_uid;
        public long timeout;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PPkGameImPkRes build() {
            return new PPkGameImPkRes(Long.valueOf(this.target_uid), this.game_id, this.pk_id, Long.valueOf(this.req_time), Long.valueOf(this.timeout), Long.valueOf(this.from_type), Boolean.valueOf(this.is_gold), Integer.valueOf(this.gold_grade), super.buildUnknownFields());
        }

        public Builder from_type(Long r3) {
            this.from_type = r3.longValue();
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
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

        public Builder req_time(Long r3) {
            this.req_time = r3.longValue();
            return this;
        }

        public Builder target_uid(Long r3) {
            this.target_uid = r3.longValue();
            return this;
        }

        public Builder timeout(Long r3) {
            this.timeout = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PPkGameImPkRes> r0 = ProtoAdapter.newMessageAdapter(PPkGameImPkRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TARGET_UID = 0L;
        DEFAULT_REQ_TIME = 0L;
        DEFAULT_TIMEOUT = 0L;
        DEFAULT_FROM_TYPE = 0L;
        DEFAULT_IS_GOLD = Boolean.FALSE;
        DEFAULT_GOLD_GRADE = 0;
    }

    public PPkGameImPkRes(Long r11, String r12, String r13, Long r14, Long r15, Long r16, Boolean r17, Integer r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public PPkGameImPkRes(Long r2, String r3, String r4, Long r5, Long r6, Long r7, Boolean r8, Integer r9, ByteString r10) {
        super(ADAPTER, r10);
        this.target_uid = r2;
        this.game_id = r3;
        this.pk_id = r4;
        this.req_time = r5;
        this.timeout = r6;
        this.from_type = r7;
        this.is_gold = r8;
        this.gold_grade = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PPkGameImPkRes) == true) goto L8;
        return false;
    L8:
        PPkGameImPkRes r6 = (PPkGameImPkRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.target_uid, r6.target_uid) == false) goto L27;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L27;
        if (Internal.equals(this.pk_id, r6.pk_id) == false) goto L27;
        if (Internal.equals(this.req_time, r6.req_time) == false) goto L27;
        if (Internal.equals(this.timeout, r6.timeout) == false) goto L27;
        if (Internal.equals(this.from_type, r6.from_type) == false) goto L27;
        if (Internal.equals(this.is_gold, r6.is_gold) == false) goto L27;
        if (Internal.equals(this.gold_grade, r6.gold_grade) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.target_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.game_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.pk_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.req_time;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.timeout;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.from_type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.is_gold;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.gold_grade;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.target_uid = this.target_uid.longValue();
        r0.game_id = this.game_id;
        r0.pk_id = this.pk_id;
        r0.req_time = this.req_time.longValue();
        r0.timeout = this.timeout.longValue();
        r0.from_type = this.from_type.longValue();
        r0.is_gold = this.is_gold.booleanValue();
        r0.gold_grade = this.gold_grade.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
