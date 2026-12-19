package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class LvLimitInfo extends AndroidMessage<LvLimitInfo, Builder> {
    public static final ProtoAdapter<LvLimitInfo> ADAPTER = null;
    public static final Parcelable.Creator<LvLimitInfo> CREATOR = null;
    public static final Integer DEFAULT_AVATAR_LIMIT = null;
    public static final Integer DEFAULT_CALL_LIMIT = null;
    public static final Integer DEFAULT_LUCKY_BAG_LIMIT = null;
    public static final Integer DEFAULT_LV = null;
    public static final Integer DEFAULT_MEMBER_LIMIT = null;
    public static final Integer DEFAULT_NAME_LIMIT = null;
    public static final Long DEFAULT_PARTY_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer avatar_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer call_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer lucky_bag_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer member_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer name_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long party_limit;

    public static final class Builder extends Message.Builder<LvLimitInfo, Builder> {
        public int avatar_limit;
        public int call_limit;
        public int lucky_bag_limit;
        public int lv;
        public int member_limit;
        public int name_limit;
        public long party_limit;

        public Builder() {
        }

        public Builder avatar_limit(Integer r1) {
            this.avatar_limit = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LvLimitInfo build() {
            return new LvLimitInfo(Integer.valueOf(this.lv), Integer.valueOf(this.call_limit), Integer.valueOf(this.lucky_bag_limit), Integer.valueOf(this.name_limit), Integer.valueOf(this.avatar_limit), Integer.valueOf(this.member_limit), Long.valueOf(this.party_limit), super.buildUnknownFields());
        }

        public Builder call_limit(Integer r1) {
            this.call_limit = r1.intValue();
            return this;
        }

        public Builder lucky_bag_limit(Integer r1) {
            this.lucky_bag_limit = r1.intValue();
            return this;
        }

        public Builder lv(Integer r1) {
            this.lv = r1.intValue();
            return this;
        }

        public Builder member_limit(Integer r1) {
            this.member_limit = r1.intValue();
            return this;
        }

        public Builder name_limit(Integer r1) {
            this.name_limit = r1.intValue();
            return this;
        }

        public Builder party_limit(Long r3) {
            this.party_limit = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<LvLimitInfo> r0 = ProtoAdapter.newMessageAdapter(LvLimitInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LV = 0;
        DEFAULT_CALL_LIMIT = 0;
        DEFAULT_LUCKY_BAG_LIMIT = 0;
        DEFAULT_NAME_LIMIT = 0;
        DEFAULT_AVATAR_LIMIT = 0;
        DEFAULT_MEMBER_LIMIT = 0;
        DEFAULT_PARTY_LIMIT = 0L;
    }

    public LvLimitInfo(Integer r10, Integer r11, Integer r12, Integer r13, Integer r14, Integer r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public LvLimitInfo(Integer r2, Integer r3, Integer r4, Integer r5, Integer r6, Integer r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.lv = r2;
        this.call_limit = r3;
        this.lucky_bag_limit = r4;
        this.name_limit = r5;
        this.avatar_limit = r6;
        this.member_limit = r7;
        this.party_limit = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LvLimitInfo) == true) goto L8;
        return false;
    L8:
        LvLimitInfo r6 = (LvLimitInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.lv, r6.lv) == false) goto L25;
        if (Internal.equals(this.call_limit, r6.call_limit) == false) goto L25;
        if (Internal.equals(this.lucky_bag_limit, r6.lucky_bag_limit) == false) goto L25;
        if (Internal.equals(this.name_limit, r6.name_limit) == false) goto L25;
        if (Internal.equals(this.avatar_limit, r6.avatar_limit) == false) goto L25;
        if (Internal.equals(this.member_limit, r6.member_limit) == false) goto L25;
        if (Internal.equals(this.party_limit, r6.party_limit) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.lv;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.call_limit;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.lucky_bag_limit;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.name_limit;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.avatar_limit;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.member_limit;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.party_limit;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.lv = this.lv.intValue();
        r0.call_limit = this.call_limit.intValue();
        r0.lucky_bag_limit = this.lucky_bag_limit.intValue();
        r0.name_limit = this.name_limit.intValue();
        r0.avatar_limit = this.avatar_limit.intValue();
        r0.member_limit = this.member_limit.intValue();
        r0.party_limit = this.party_limit.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
