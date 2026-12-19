package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetRedeemCodeInfoReq extends AndroidMessage<GetRedeemCodeInfoReq, Builder> {
    public static final ProtoAdapter<GetRedeemCodeInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetRedeemCodeInfoReq> CREATOR = null;
    public static final String DEFAULT_REDEEM_CODE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String redeem_code;

    public static final class Builder extends Message.Builder<GetRedeemCodeInfoReq, Builder> {
        public BaseReq base;
        public String redeem_code;

        public Builder() {
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRedeemCodeInfoReq build() {
            return new GetRedeemCodeInfoReq(this.base, this.redeem_code, super.buildUnknownFields());
        }

        public Builder redeem_code(String r1) {
            this.redeem_code = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRedeemCodeInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetRedeemCodeInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetRedeemCodeInfoReq(BaseReq r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetRedeemCodeInfoReq(BaseReq r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.base = r2;
        this.redeem_code = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRedeemCodeInfoReq) == true) goto L8;
        return false;
    L8:
        GetRedeemCodeInfoReq r6 = (GetRedeemCodeInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L15;
        if (Internal.equals(this.redeem_code, r6.redeem_code) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        BaseReq r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.redeem_code;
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
        r0.base = this.base;
        r0.redeem_code = this.redeem_code;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
