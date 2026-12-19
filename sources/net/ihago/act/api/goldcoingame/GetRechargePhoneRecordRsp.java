package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetRechargePhoneRecordRsp extends AndroidMessage<GetRechargePhoneRecordRsp, Builder> {
    public static final ProtoAdapter<GetRechargePhoneRecordRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetRechargePhoneRecordRsp> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.RechargeRecord#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<RechargeRecord> recharge_records;

    public static final class Builder extends Message.Builder<GetRechargePhoneRecordRsp, Builder> {
        public BaseRsp base;
        public List<RechargeRecord> recharge_records;

        public Builder() {
            this.recharge_records = Internal.newMutableList();
        }

        public Builder base(BaseRsp r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRechargePhoneRecordRsp build() {
            return new GetRechargePhoneRecordRsp(this.base, this.recharge_records, super.buildUnknownFields());
        }

        public Builder recharge_records(List<RechargeRecord> r1) {
            Internal.checkElementsNotNull(r1);
            this.recharge_records = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRechargePhoneRecordRsp> r0 = ProtoAdapter.newMessageAdapter(GetRechargePhoneRecordRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetRechargePhoneRecordRsp(BaseRsp r2, List<RechargeRecord> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetRechargePhoneRecordRsp(BaseRsp r2, List<RechargeRecord> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.base = r2;
        this.recharge_records = Internal.immutableCopyOf("recharge_records", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRechargePhoneRecordRsp) == true) goto L8;
        return false;
    L8:
        GetRechargePhoneRecordRsp r6 = (GetRechargePhoneRecordRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L15;
        if (this.recharge_records.equals(r6.recharge_records) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.recharge_records.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.base = this.base;
        r0.recharge_records = Internal.copyOf(this.recharge_records);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
