package net.ihago.money.api.familyparty;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Act extends AndroidMessage<Act, Builder> {
    public static final ProtoAdapter<Act> ADAPTER = null;
    public static final Parcelable.Creator<Act> CREATOR = null;
    public static final String DEFAULT_ACT_ID = "";
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_DESC = "";
    public static final Long DEFAULT_END_AT = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_START_AT = null;
    public static final Long DEFAULT_STATUS = null;
    public static final Long DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String act_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long end_at;

    @WireField(adapter = "net.ihago.money.api.familyparty.FamilyInfo#ADAPTER", tag = 11)
    public final FamilyInfo family;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long start_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<Act, Builder> {
        public String act_id;
        public String cid;
        public String desc;
        public long end_at;
        public FamilyInfo family;
        public String jump_url;
        public String name;
        public long start_at;
        public long status;
        public long type;
        public long uid;

        public Builder() {
        }

        public Builder act_id(String r1) {
            this.act_id = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Act build() {
            return new Act(this.act_id, Long.valueOf(this.uid), Long.valueOf(this.type), this.name, this.desc, this.cid, this.jump_url, Long.valueOf(this.start_at), Long.valueOf(this.end_at), Long.valueOf(this.status), this.family, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder end_at(Long r3) {
            this.end_at = r3.longValue();
            return this;
        }

        public Builder family(FamilyInfo r1) {
            this.family = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder start_at(Long r3) {
            this.start_at = r3.longValue();
            return this;
        }

        public Builder status(Long r3) {
            this.status = r3.longValue();
            return this;
        }

        public Builder type(Long r3) {
            this.type = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Act> r0 = ProtoAdapter.newMessageAdapter(Act.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_TYPE = 0L;
        DEFAULT_START_AT = 0L;
        DEFAULT_END_AT = 0L;
        DEFAULT_STATUS = 0L;
    }

    public Act(String r14, Long r15, Long r16, String r17, String r18, String r19, String r20, Long r21, Long r22, Long r23, FamilyInfo r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public Act(String r2, Long r3, Long r4, String r5, String r6, String r7, String r8, Long r9, Long r10, Long r11, FamilyInfo r12, ByteString r13) {
        super(ADAPTER, r13);
        this.act_id = r2;
        this.uid = r3;
        this.type = r4;
        this.name = r5;
        this.desc = r6;
        this.cid = r7;
        this.jump_url = r8;
        this.start_at = r9;
        this.end_at = r10;
        this.status = r11;
        this.family = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Act) == true) goto L8;
        return false;
    L8:
        Act r6 = (Act) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.act_id, r6.act_id) == false) goto L33;
        if (Internal.equals(this.uid, r6.uid) == false) goto L33;
        if (Internal.equals(this.type, r6.type) == false) goto L33;
        if (Internal.equals(this.name, r6.name) == false) goto L33;
        if (Internal.equals(this.desc, r6.desc) == false) goto L33;
        if (Internal.equals(this.cid, r6.cid) == false) goto L33;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L33;
        if (Internal.equals(this.start_at, r6.start_at) == false) goto L33;
        if (Internal.equals(this.end_at, r6.end_at) == false) goto L33;
        if (Internal.equals(this.status, r6.status) == false) goto L33;
        if (Internal.equals(this.family, r6.family) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.act_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.desc;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.cid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.jump_url;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.start_at;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.end_at;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.status;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        FamilyInfo r33 = this.family;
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
        r0.act_id = this.act_id;
        r0.uid = this.uid.longValue();
        r0.type = this.type.longValue();
        r0.name = this.name;
        r0.desc = this.desc;
        r0.cid = this.cid;
        r0.jump_url = this.jump_url;
        r0.start_at = this.start_at.longValue();
        r0.end_at = this.end_at.longValue();
        r0.status = this.status.longValue();
        r0.family = this.family;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
