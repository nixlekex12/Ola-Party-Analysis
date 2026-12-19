package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMyCouponsRes extends AndroidMessage<GetMyCouponsRes, Builder> {
    public static final ProtoAdapter<GetMyCouponsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMyCouponsRes> CREATOR = null;
    public static final Boolean DEFAULT_NEW_COUPON = null;
    public static final Long DEFAULT_NEW_COUPONS_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.dressup.CouponItem#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<CouponItem> expired_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean new_coupon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long new_coupons_count;

    @WireField(adapter = "common.Page#ADAPTER", tag = 13)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.dressup.CouponItem#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<CouponItem> used_list;

    @WireField(adapter = "net.ihago.money.api.dressup.CouponItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<CouponItem> valid_list;

    public static final class Builder extends Message.Builder<GetMyCouponsRes, Builder> {
        public List<CouponItem> expired_list;
        public boolean new_coupon;
        public long new_coupons_count;
        public Page page;
        public Result result;
        public List<CouponItem> used_list;
        public List<CouponItem> valid_list;

        public Builder() {
            this.valid_list = Internal.newMutableList();
            this.used_list = Internal.newMutableList();
            this.expired_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMyCouponsRes build() {
            return new GetMyCouponsRes(this.result, this.valid_list, this.used_list, this.expired_list, this.page, Boolean.valueOf(this.new_coupon), Long.valueOf(this.new_coupons_count), super.buildUnknownFields());
        }

        public Builder expired_list(List<CouponItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.expired_list = r1;
            return this;
        }

        public Builder new_coupon(Boolean r1) {
            this.new_coupon = r1.booleanValue();
            return this;
        }

        public Builder new_coupons_count(Long r3) {
            this.new_coupons_count = r3.longValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder used_list(List<CouponItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.used_list = r1;
            return this;
        }

        public Builder valid_list(List<CouponItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.valid_list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMyCouponsRes> r0 = ProtoAdapter.newMessageAdapter(GetMyCouponsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NEW_COUPON = Boolean.FALSE;
        DEFAULT_NEW_COUPONS_COUNT = 0L;
    }

    public GetMyCouponsRes(Result r10, List<CouponItem> r11, List<CouponItem> r12, List<CouponItem> r13, Page r14, Boolean r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetMyCouponsRes(Result r2, List<CouponItem> r3, List<CouponItem> r4, List<CouponItem> r5, Page r6, Boolean r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.valid_list = Internal.immutableCopyOf("valid_list", r3);
        this.used_list = Internal.immutableCopyOf("used_list", r4);
        this.expired_list = Internal.immutableCopyOf("expired_list", r5);
        this.page = r6;
        this.new_coupon = r7;
        this.new_coupons_count = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMyCouponsRes) == true) goto L8;
        return false;
    L8:
        GetMyCouponsRes r6 = (GetMyCouponsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (this.valid_list.equals(r6.valid_list) == false) goto L25;
        if (this.used_list.equals(r6.used_list) == false) goto L25;
        if (this.expired_list.equals(r6.expired_list) == false) goto L25;
        if (Internal.equals(this.page, r6.page) == false) goto L25;
        if (Internal.equals(this.new_coupon, r6.new_coupon) == false) goto L25;
        if (Internal.equals(this.new_coupons_count, r6.new_coupons_count) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((((r1 + r4) * 37) + this.valid_list.hashCode()) * 37) + this.used_list.hashCode()) * 37) + this.expired_list.hashCode()) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.new_coupon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.new_coupons_count;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.valid_list = Internal.copyOf(this.valid_list);
        r0.used_list = Internal.copyOf(this.used_list);
        r0.expired_list = Internal.copyOf(this.expired_list);
        r0.page = this.page;
        r0.new_coupon = this.new_coupon.booleanValue();
        r0.new_coupons_count = this.new_coupons_count.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
