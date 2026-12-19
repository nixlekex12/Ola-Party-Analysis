package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BatchPurchaseReq extends AndroidMessage<BatchPurchaseReq, Builder> {
    public static final ProtoAdapter<BatchPurchaseReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchPurchaseReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.dressup.CouponUseInfo#ADAPTER", tag = 3)
    public final CouponUseInfo coupon;

    @WireField(adapter = "net.ihago.money.api.dressup.PurchaseReqInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<PurchaseReqInfo> purchase_list;

    @WireField(adapter = "net.ihago.money.api.dressup.DataReport#ADAPTER", tag = 2)
    public final DataReport report;

    public static final class Builder extends Message.Builder<BatchPurchaseReq, Builder> {
        public CouponUseInfo coupon;
        public List<PurchaseReqInfo> purchase_list;
        public DataReport report;

        public Builder() {
            this.purchase_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchPurchaseReq build() {
            return new BatchPurchaseReq(this.purchase_list, this.report, this.coupon, super.buildUnknownFields());
        }

        public Builder coupon(CouponUseInfo r1) {
            this.coupon = r1;
            return this;
        }

        public Builder purchase_list(List<PurchaseReqInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.purchase_list = r1;
            return this;
        }

        public Builder report(DataReport r1) {
            this.report = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchPurchaseReq> r0 = ProtoAdapter.newMessageAdapter(BatchPurchaseReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchPurchaseReq(List<PurchaseReqInfo> r2, DataReport r3, CouponUseInfo r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public BatchPurchaseReq(List<PurchaseReqInfo> r2, DataReport r3, CouponUseInfo r4, ByteString r5) {
        super(ADAPTER, r5);
        this.purchase_list = Internal.immutableCopyOf("purchase_list", r2);
        this.report = r3;
        this.coupon = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchPurchaseReq) == true) goto L8;
        return false;
    L8:
        BatchPurchaseReq r6 = (BatchPurchaseReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.purchase_list.equals(r6.purchase_list) == false) goto L17;
        if (Internal.equals(this.report, r6.report) == false) goto L17;
        if (Internal.equals(this.coupon, r6.coupon) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.purchase_list.hashCode()) * 37;
        DataReport r2 = this.report;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        CouponUseInfo r6 = this.coupon;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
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
        r0.purchase_list = Internal.copyOf(this.purchase_list);
        r0.report = this.report;
        r0.coupon = this.coupon;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
