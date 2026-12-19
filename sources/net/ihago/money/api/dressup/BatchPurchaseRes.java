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
public final class BatchPurchaseRes extends AndroidMessage<BatchPurchaseRes, Builder> {
    public static final ProtoAdapter<BatchPurchaseRes> ADAPTER = null;
    public static final Parcelable.Creator<BatchPurchaseRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.dressup.PurchaseResInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 30)
    public final List<PurchaseResInfo> fail_list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.dressup.PurchaseResInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<PurchaseResInfo> success_list;

    @WireField(adapter = "net.ihago.money.api.dressup.WardrobeTab#ADAPTER", tag = 10)
    @Deprecated
    public final WardrobeTab wardrobe_tab;

    public static final class Builder extends Message.Builder<BatchPurchaseRes, Builder> {
        public List<PurchaseResInfo> fail_list;
        public Result result;
        public List<PurchaseResInfo> success_list;
        public WardrobeTab wardrobe_tab;

        public Builder() {
            this.success_list = Internal.newMutableList();
            this.fail_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchPurchaseRes build() {
            return new BatchPurchaseRes(this.result, this.wardrobe_tab, this.success_list, this.fail_list, super.buildUnknownFields());
        }

        public Builder fail_list(List<PurchaseResInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.fail_list = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder success_list(List<PurchaseResInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.success_list = r1;
            return this;
        }

        @Deprecated
        public Builder wardrobe_tab(WardrobeTab r1) {
            this.wardrobe_tab = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchPurchaseRes> r0 = ProtoAdapter.newMessageAdapter(BatchPurchaseRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchPurchaseRes(Result r7, WardrobeTab r8, List<PurchaseResInfo> r9, List<PurchaseResInfo> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public BatchPurchaseRes(Result r2, WardrobeTab r3, List<PurchaseResInfo> r4, List<PurchaseResInfo> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.wardrobe_tab = r3;
        this.success_list = Internal.immutableCopyOf("success_list", r4);
        this.fail_list = Internal.immutableCopyOf("fail_list", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchPurchaseRes) == true) goto L8;
        return false;
    L8:
        BatchPurchaseRes r6 = (BatchPurchaseRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.wardrobe_tab, r6.wardrobe_tab) == false) goto L19;
        if (this.success_list.equals(r6.success_list) == false) goto L19;
        if (this.fail_list.equals(r6.fail_list) == false) goto L19;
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
        WardrobeTab r6 = this.wardrobe_tab;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((r5 + r3) * 37) + this.success_list.hashCode()) * 37) + this.fail_list.hashCode();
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
        r0.wardrobe_tab = this.wardrobe_tab;
        r0.success_list = Internal.copyOf(this.success_list);
        r0.fail_list = Internal.copyOf(this.fail_list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
