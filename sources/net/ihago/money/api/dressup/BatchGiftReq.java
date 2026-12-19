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
public final class BatchGiftReq extends AndroidMessage<BatchGiftReq, Builder> {
    public static final ProtoAdapter<BatchGiftReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchGiftReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.dressup.CouponUseInfo#ADAPTER", tag = 5)
    public final CouponUseInfo coupon;

    @WireField(adapter = "net.ihago.money.api.dressup.GiftDataReport#ADAPTER", tag = 3)
    public final GiftDataReport data_report;

    @WireField(adapter = "net.ihago.money.api.dressup.PurchaseReqInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<PurchaseReqInfo> gift_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> recv_uids;

    @WireField(adapter = "net.ihago.money.api.dressup.DataReport#ADAPTER", tag = 4)
    public final DataReport report;

    public static final class Builder extends Message.Builder<BatchGiftReq, Builder> {
        public CouponUseInfo coupon;
        public GiftDataReport data_report;
        public List<PurchaseReqInfo> gift_list;
        public List<Long> recv_uids;
        public DataReport report;

        public Builder() {
            this.recv_uids = Internal.newMutableList();
            this.gift_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchGiftReq build() {
            return new BatchGiftReq(this.recv_uids, this.gift_list, this.data_report, this.report, this.coupon, super.buildUnknownFields());
        }

        public Builder coupon(CouponUseInfo r1) {
            this.coupon = r1;
            return this;
        }

        public Builder data_report(GiftDataReport r1) {
            this.data_report = r1;
            return this;
        }

        public Builder gift_list(List<PurchaseReqInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.gift_list = r1;
            return this;
        }

        public Builder recv_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.recv_uids = r1;
            return this;
        }

        public Builder report(DataReport r1) {
            this.report = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchGiftReq> r0 = ProtoAdapter.newMessageAdapter(BatchGiftReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchGiftReq(List<Long> r8, List<PurchaseReqInfo> r9, GiftDataReport r10, DataReport r11, CouponUseInfo r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public BatchGiftReq(List<Long> r2, List<PurchaseReqInfo> r3, GiftDataReport r4, DataReport r5, CouponUseInfo r6, ByteString r7) {
        super(ADAPTER, r7);
        this.recv_uids = Internal.immutableCopyOf("recv_uids", r2);
        this.gift_list = Internal.immutableCopyOf("gift_list", r3);
        this.data_report = r4;
        this.report = r5;
        this.coupon = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGiftReq) == true) goto L8;
        return false;
    L8:
        BatchGiftReq r6 = (BatchGiftReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (this.recv_uids.equals(r6.recv_uids) == false) goto L21;
        if (this.gift_list.equals(r6.gift_list) == false) goto L21;
        if (Internal.equals(this.data_report, r6.data_report) == false) goto L21;
        if (Internal.equals(this.report, r6.report) == false) goto L21;
        if (Internal.equals(this.coupon, r6.coupon) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = ((((unknownFields().hashCode() * 37) + this.recv_uids.hashCode()) * 37) + this.gift_list.hashCode()) * 37;
        GiftDataReport r2 = this.data_report;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        DataReport r6 = this.report;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        CouponUseInfo r9 = this.coupon;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.recv_uids = Internal.copyOf(this.recv_uids);
        r0.gift_list = Internal.copyOf(this.gift_list);
        r0.data_report = this.data_report;
        r0.report = this.report;
        r0.coupon = this.coupon;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
