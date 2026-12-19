package net.ihago.money.api.appconfigcenter;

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
public final class GetTransmitSnameRsp extends AndroidMessage<GetTransmitSnameRsp, Builder> {
    public static final ProtoAdapter<GetTransmitSnameRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetTransmitSnameRsp> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.RegionTransmitSname#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<RegionTransmitSname> region_transmit_snames;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetTransmitSnameRsp, Builder> {
        public List<RegionTransmitSname> region_transmit_snames;
        public Result result;

        public Builder() {
            this.region_transmit_snames = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTransmitSnameRsp build() {
            return new GetTransmitSnameRsp(this.result, this.region_transmit_snames, super.buildUnknownFields());
        }

        public Builder region_transmit_snames(List<RegionTransmitSname> r1) {
            Internal.checkElementsNotNull(r1);
            this.region_transmit_snames = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTransmitSnameRsp> r0 = ProtoAdapter.newMessageAdapter(GetTransmitSnameRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetTransmitSnameRsp(Result r2, List<RegionTransmitSname> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetTransmitSnameRsp(Result r2, List<RegionTransmitSname> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.region_transmit_snames = Internal.immutableCopyOf("region_transmit_snames", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTransmitSnameRsp) == true) goto L8;
        return false;
    L8:
        GetTransmitSnameRsp r6 = (GetTransmitSnameRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.region_transmit_snames.equals(r6.region_transmit_snames) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.region_transmit_snames.hashCode();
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
        r0.result = this.result;
        r0.region_transmit_snames = Internal.copyOf(this.region_transmit_snames);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
