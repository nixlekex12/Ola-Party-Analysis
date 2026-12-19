package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RecvCouponsRes extends AndroidMessage<RecvCouponsRes, Builder> {
    public static final ProtoAdapter<RecvCouponsRes> ADAPTER = null;
    public static final Parcelable.Creator<RecvCouponsRes> CREATOR = null;
    public static final Boolean DEFAULT_SUCCESS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.dressup.CouponItem#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<CouponItem> coupons;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean success;

    public static final class Builder extends Message.Builder<RecvCouponsRes, Builder> {
        public List<CouponItem> coupons;
        public Result result;
        public boolean success;

        public Builder() {
            this.coupons = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RecvCouponsRes build() {
            return new RecvCouponsRes(this.result, Boolean.valueOf(this.success), this.coupons, super.buildUnknownFields());
        }

        public Builder coupons(List<CouponItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.coupons = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder success(Boolean r1) {
            this.success = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RecvCouponsRes> r0 = ProtoAdapter.newMessageAdapter(RecvCouponsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SUCCESS = Boolean.FALSE;
    }

    public RecvCouponsRes(Result r2, Boolean r3, List<CouponItem> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public RecvCouponsRes(Result r2, Boolean r3, List<CouponItem> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.success = r3;
        this.coupons = Internal.immutableCopyOf("coupons", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RecvCouponsRes) == true) goto L8;
        return false;
    L8:
        RecvCouponsRes r6 = (RecvCouponsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.success, r6.success) == false) goto L17;
        if (this.coupons.equals(r6.coupons) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.success;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.coupons.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.success = this.success.booleanValue();
        r0.coupons = Internal.copyOf(this.coupons);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
