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
public final class GetExchangeRecordRsp extends AndroidMessage<GetExchangeRecordRsp, Builder> {
    public static final ProtoAdapter<GetExchangeRecordRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetExchangeRecordRsp> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.ExchangeRecord#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<ExchangeRecord> exchange_records;

    public static final class Builder extends Message.Builder<GetExchangeRecordRsp, Builder> {
        public BaseRsp base;
        public List<ExchangeRecord> exchange_records;

        public Builder() {
            this.exchange_records = Internal.newMutableList();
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
        public GetExchangeRecordRsp build() {
            return new GetExchangeRecordRsp(this.base, this.exchange_records, super.buildUnknownFields());
        }

        public Builder exchange_records(List<ExchangeRecord> r1) {
            Internal.checkElementsNotNull(r1);
            this.exchange_records = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetExchangeRecordRsp> r0 = ProtoAdapter.newMessageAdapter(GetExchangeRecordRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetExchangeRecordRsp(BaseRsp r2, List<ExchangeRecord> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetExchangeRecordRsp(BaseRsp r2, List<ExchangeRecord> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.base = r2;
        this.exchange_records = Internal.immutableCopyOf("exchange_records", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetExchangeRecordRsp) == true) goto L8;
        return false;
    L8:
        GetExchangeRecordRsp r6 = (GetExchangeRecordRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L15;
        if (this.exchange_records.equals(r6.exchange_records) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.exchange_records.hashCode();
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
        r0.exchange_records = Internal.copyOf(this.exchange_records);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
