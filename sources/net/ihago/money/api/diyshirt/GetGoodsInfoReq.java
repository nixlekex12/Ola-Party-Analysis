package net.ihago.money.api.diyshirt;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGoodsInfoReq extends AndroidMessage<GetGoodsInfoReq, Builder> {
    public static final ProtoAdapter<GetGoodsInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGoodsInfoReq> CREATOR = null;
    public static final String DEFAULT_NO = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String no;

    public static final class Builder extends Message.Builder<GetGoodsInfoReq, Builder> {
        public String no;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGoodsInfoReq build() {
            return new GetGoodsInfoReq(this.no, super.buildUnknownFields());
        }

        public Builder no(String r1) {
            this.no = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGoodsInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetGoodsInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGoodsInfoReq(String r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetGoodsInfoReq(String r2, ByteString r3) {
        super(ADAPTER, r3);
        this.no = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGoodsInfoReq) == true) goto L8;
        return false;
    L8:
        GetGoodsInfoReq r6 = (GetGoodsInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.no, r6.no) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.no;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.no = this.no;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
