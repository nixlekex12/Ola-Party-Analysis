package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FamilyInfo extends AndroidMessage<FamilyInfo, Builder> {
    public static final ProtoAdapter<FamilyInfo> ADAPTER = null;
    public static final Parcelable.Creator<FamilyInfo> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_CUTE_ID = "";
    public static final String DEFAULT_FID = "";
    public static final Integer DEFAULT_FIRST_TYPE = null;
    public static final Integer DEFAULT_MEMBER_COUNT = null;
    public static final Integer DEFAULT_MEMBER_LIMIT = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_OWNER = null;
    public static final String DEFAULT_OWNER_COUNTRY = "";
    public static final Integer DEFAULT_SECOND_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String cute_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String fid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer first_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer member_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer member_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String owner_country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer second_type;

    public static final class Builder extends Message.Builder<FamilyInfo, Builder> {
        public String avatar;
        public String cute_id;
        public String fid;
        public int first_type;
        public int member_count;
        public int member_limit;
        public String name;
        public long owner;
        public String owner_country;
        public int second_type;

        public Builder() {
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FamilyInfo build() {
            return new FamilyInfo(this.fid, this.name, this.avatar, Integer.valueOf(this.member_count), Integer.valueOf(this.member_limit), Long.valueOf(this.owner), this.cute_id, this.owner_country, Integer.valueOf(this.first_type), Integer.valueOf(this.second_type), super.buildUnknownFields());
        }

        public Builder cute_id(String r1) {
            this.cute_id = r1;
            return this;
        }

        public Builder fid(String r1) {
            this.fid = r1;
            return this;
        }

        public Builder first_type(Integer r1) {
            this.first_type = r1.intValue();
            return this;
        }

        public Builder member_count(Integer r1) {
            this.member_count = r1.intValue();
            return this;
        }

        public Builder member_limit(Integer r1) {
            this.member_limit = r1.intValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder owner(Long r3) {
            this.owner = r3.longValue();
            return this;
        }

        public Builder owner_country(String r1) {
            this.owner_country = r1;
            return this;
        }

        public Builder second_type(Integer r1) {
            this.second_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FamilyInfo> r0 = ProtoAdapter.newMessageAdapter(FamilyInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MEMBER_COUNT = 0;
        DEFAULT_MEMBER_LIMIT = 0;
        DEFAULT_OWNER = 0L;
        DEFAULT_FIRST_TYPE = 0;
        DEFAULT_SECOND_TYPE = 0;
    }

    public FamilyInfo(String r13, String r14, String r15, Integer r16, Integer r17, Long r18, String r19, String r20, Integer r21, Integer r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public FamilyInfo(String r2, String r3, String r4, Integer r5, Integer r6, Long r7, String r8, String r9, Integer r10, Integer r11, ByteString r12) {
        super(ADAPTER, r12);
        this.fid = r2;
        this.name = r3;
        this.avatar = r4;
        this.member_count = r5;
        this.member_limit = r6;
        this.owner = r7;
        this.cute_id = r8;
        this.owner_country = r9;
        this.first_type = r10;
        this.second_type = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilyInfo) == true) goto L8;
        return false;
    L8:
        FamilyInfo r6 = (FamilyInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.fid, r6.fid) == false) goto L31;
        if (Internal.equals(this.name, r6.name) == false) goto L31;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L31;
        if (Internal.equals(this.member_count, r6.member_count) == false) goto L31;
        if (Internal.equals(this.member_limit, r6.member_limit) == false) goto L31;
        if (Internal.equals(this.owner, r6.owner) == false) goto L31;
        if (Internal.equals(this.cute_id, r6.cute_id) == false) goto L31;
        if (Internal.equals(this.owner_country, r6.owner_country) == false) goto L31;
        if (Internal.equals(this.first_type, r6.first_type) == false) goto L31;
        if (Internal.equals(this.second_type, r6.second_type) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.fid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.avatar;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.member_count;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.member_limit;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.owner;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.cute_id;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.owner_country;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.first_type;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.second_type;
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
        r0.fid = this.fid;
        r0.name = this.name;
        r0.avatar = this.avatar;
        r0.member_count = this.member_count.intValue();
        r0.member_limit = this.member_limit.intValue();
        r0.owner = this.owner.longValue();
        r0.cute_id = this.cute_id;
        r0.owner_country = this.owner_country;
        r0.first_type = this.first_type.intValue();
        r0.second_type = this.second_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
