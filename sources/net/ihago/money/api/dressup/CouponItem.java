package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CouponItem extends AndroidMessage<CouponItem, Builder> {
    public static final ProtoAdapter<CouponItem> ADAPTER = null;
    public static final Parcelable.Creator<CouponItem> CREATOR = null;
    public static final Long DEFAULT_COMMODITY_ID = null;
    public static final Integer DEFAULT_COMMODITY_TYPE = null;
    public static final Long DEFAULT_COUNT = null;
    public static final String DEFAULT_COUPON_DETAIL_ID = "";
    public static final Long DEFAULT_EXPIRE_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long commodity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer commodity_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String coupon_detail_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long expire_ts;

    public static final class Builder extends Message.Builder<CouponItem, Builder> {
        public long commodity_id;
        public int commodity_type;
        public long count;
        public String coupon_detail_id;
        public long expire_ts;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CouponItem build() {
            return new CouponItem(Long.valueOf(this.commodity_id), Integer.valueOf(this.commodity_type), this.coupon_detail_id, Long.valueOf(this.expire_ts), Long.valueOf(this.count), super.buildUnknownFields());
        }

        public Builder commodity_id(Long r3) {
            this.commodity_id = r3.longValue();
            return this;
        }

        public Builder commodity_type(Integer r1) {
            this.commodity_type = r1.intValue();
            return this;
        }

        public Builder count(Long r3) {
            this.count = r3.longValue();
            return this;
        }

        public Builder coupon_detail_id(String r1) {
            this.coupon_detail_id = r1;
            return this;
        }

        public Builder expire_ts(Long r3) {
            this.expire_ts = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CouponItem> r0 = ProtoAdapter.newMessageAdapter(CouponItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COMMODITY_ID = 0L;
        DEFAULT_COMMODITY_TYPE = 0;
        DEFAULT_EXPIRE_TS = 0L;
        DEFAULT_COUNT = 0L;
    }

    public CouponItem(Long r8, Integer r9, String r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public CouponItem(Long r2, Integer r3, String r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.commodity_id = r2;
        this.commodity_type = r3;
        this.coupon_detail_id = r4;
        this.expire_ts = r5;
        this.count = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CouponItem) == true) goto L8;
        return false;
    L8:
        CouponItem r6 = (CouponItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.commodity_id, r6.commodity_id) == false) goto L21;
        if (Internal.equals(this.commodity_type, r6.commodity_type) == false) goto L21;
        if (Internal.equals(this.coupon_detail_id, r6.coupon_detail_id) == false) goto L21;
        if (Internal.equals(this.expire_ts, r6.expire_ts) == false) goto L21;
        if (Internal.equals(this.count, r6.count) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.commodity_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.commodity_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.coupon_detail_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.expire_ts;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.count;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.commodity_id = this.commodity_id.longValue();
        r0.commodity_type = this.commodity_type.intValue();
        r0.coupon_detail_id = this.coupon_detail_id;
        r0.expire_ts = this.expire_ts.longValue();
        r0.count = this.count.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
