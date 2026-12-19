package net.ihago.channel.srv.carousel;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class DetailScheduleItem extends AndroidMessage<DetailScheduleItem, Builder> {
    public static final ProtoAdapter<DetailScheduleItem> ADAPTER = null;
    public static final Parcelable.Creator<DetailScheduleItem> CREATOR = null;
    public static final Long DEFAULT_BEGIN = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_COUNTRY = "";
    public static final Long DEFAULT_CREATE = null;
    public static final Long DEFAULT_END = null;
    public static final String DEFAULT_ID = "";
    public static final Boolean DEFAULT_IS_SUPERIOR = null;
    public static final String DEFAULT_OPER_NAME = "";
    public static final Long DEFAULT_OPER_UID = null;
    public static final String DEFAULT_REGION = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long begin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long create;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean is_superior;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String oper_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long oper_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String region;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long uid;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 12)
    public final UserInfo uinfo;

    public static final class Builder extends Message.Builder<DetailScheduleItem, Builder> {
        public long begin;
        public String cid;
        public String country;
        public long create;
        public long end;
        public String id;
        public boolean is_superior;
        public String oper_name;
        public long oper_uid;
        public String region;
        public long uid;
        public UserInfo uinfo;

        public Builder() {
        }

        public Builder begin(Long r3) {
            this.begin = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DetailScheduleItem build() {
            return new DetailScheduleItem(this.id, this.cid, this.region, this.country, Long.valueOf(this.uid), Long.valueOf(this.begin), Long.valueOf(this.end), Long.valueOf(this.oper_uid), this.oper_name, Long.valueOf(this.create), Boolean.valueOf(this.is_superior), this.uinfo, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder create(Long r3) {
            this.create = r3.longValue();
            return this;
        }

        public Builder end(Long r3) {
            this.end = r3.longValue();
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder is_superior(Boolean r1) {
            this.is_superior = r1.booleanValue();
            return this;
        }

        public Builder oper_name(String r1) {
            this.oper_name = r1;
            return this;
        }

        public Builder oper_uid(Long r3) {
            this.oper_uid = r3.longValue();
            return this;
        }

        public Builder region(String r1) {
            this.region = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder uinfo(UserInfo r1) {
            this.uinfo = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<DetailScheduleItem> r0 = ProtoAdapter.newMessageAdapter(DetailScheduleItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_BEGIN = 0L;
        DEFAULT_END = 0L;
        DEFAULT_OPER_UID = 0L;
        DEFAULT_CREATE = 0L;
        DEFAULT_IS_SUPERIOR = Boolean.FALSE;
    }

    public DetailScheduleItem(String r15, String r16, String r17, String r18, Long r19, Long r20, Long r21, Long r22, String r23, Long r24, Boolean r25, UserInfo r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public DetailScheduleItem(String r2, String r3, String r4, String r5, Long r6, Long r7, Long r8, Long r9, String r10, Long r11, Boolean r12, UserInfo r13, ByteString r14) {
        super(ADAPTER, r14);
        this.id = r2;
        this.cid = r3;
        this.region = r4;
        this.country = r5;
        this.uid = r6;
        this.begin = r7;
        this.end = r8;
        this.oper_uid = r9;
        this.oper_name = r10;
        this.create = r11;
        this.is_superior = r12;
        this.uinfo = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DetailScheduleItem) == true) goto L8;
        return false;
    L8:
        DetailScheduleItem r6 = (DetailScheduleItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L35;
        if (Internal.equals(this.cid, r6.cid) == false) goto L35;
        if (Internal.equals(this.region, r6.region) == false) goto L35;
        if (Internal.equals(this.country, r6.country) == false) goto L35;
        if (Internal.equals(this.uid, r6.uid) == false) goto L35;
        if (Internal.equals(this.begin, r6.begin) == false) goto L35;
        if (Internal.equals(this.end, r6.end) == false) goto L35;
        if (Internal.equals(this.oper_uid, r6.oper_uid) == false) goto L35;
        if (Internal.equals(this.oper_name, r6.oper_name) == false) goto L35;
        if (Internal.equals(this.create, r6.create) == false) goto L35;
        if (Internal.equals(this.is_superior, r6.is_superior) == false) goto L35;
        if (Internal.equals(this.uinfo, r6.uinfo) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.region;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.country;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.uid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.begin;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.end;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.oper_uid;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.oper_name;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.create;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Boolean r33 = this.is_superior;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        UserInfo r36 = this.uinfo;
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
        r0.id = this.id;
        r0.cid = this.cid;
        r0.region = this.region;
        r0.country = this.country;
        r0.uid = this.uid.longValue();
        r0.begin = this.begin.longValue();
        r0.end = this.end.longValue();
        r0.oper_uid = this.oper_uid.longValue();
        r0.oper_name = this.oper_name;
        r0.create = this.create.longValue();
        r0.is_superior = this.is_superior.booleanValue();
        r0.uinfo = this.uinfo;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
