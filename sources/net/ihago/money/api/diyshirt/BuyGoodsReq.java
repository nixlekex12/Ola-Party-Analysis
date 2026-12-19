package net.ihago.money.api.diyshirt;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BuyGoodsReq extends AndroidMessage<BuyGoodsReq, Builder> {
    public static final ProtoAdapter<BuyGoodsReq> ADAPTER = null;
    public static final Parcelable.Creator<BuyGoodsReq> CREATOR = null;
    public static final String DEFAULT_NO = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String no;

    @WireField(adapter = "net.ihago.money.api.diyshirt.Price#ADAPTER", tag = 2)
    public final Price price;

    public static final class Builder extends Message.Builder<BuyGoodsReq, Builder> {
        public String no;
        public Price price;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BuyGoodsReq build() {
            return new BuyGoodsReq(this.no, this.price, super.buildUnknownFields());
        }

        public Builder no(String r1) {
            this.no = r1;
            return this;
        }

        public Builder price(Price r1) {
            this.price = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BuyGoodsReq> r0 = ProtoAdapter.newMessageAdapter(BuyGoodsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BuyGoodsReq(String r2, Price r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BuyGoodsReq(String r2, Price r3, ByteString r4) {
        super(ADAPTER, r4);
        this.no = r2;
        this.price = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BuyGoodsReq) == true) goto L8;
        return false;
    L8:
        BuyGoodsReq r6 = (BuyGoodsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.no, r6.no) == false) goto L15;
        if (Internal.equals(this.price, r6.price) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.no;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Price r6 = this.price;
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
        r0.no = this.no;
        r0.price = this.price;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
