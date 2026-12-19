package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class InfunGiftExtend extends AndroidMessage<InfunGiftExtend, Builder> {
    public static final ProtoAdapter<InfunGiftExtend> ADAPTER = null;
    public static final Parcelable.Creator<InfunGiftExtend> CREATOR = null;
    public static final Double DEFAULT_GIFT_PRICE_RATE = null;
    public static final Gift2DType DEFAULT_GIFT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _gift_type_value;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Gift2DChangeFaceExtend#ADAPTER", tag = 10)
    public final Gift2DChangeFaceExtend change_face_extend;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 2)
    public final Double gift_price_rate;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Gift2DType#ADAPTER", tag = 1)
    public final Gift2DType gift_type;

    public static final class Builder extends Message.Builder<InfunGiftExtend, Builder> {
        private int _gift_type_value;
        public Gift2DChangeFaceExtend change_face_extend;
        public double gift_price_rate;
        public Gift2DType gift_type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._gift_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InfunGiftExtend build() {
            return new InfunGiftExtend(this.gift_type, this._gift_type_value, Double.valueOf(this.gift_price_rate), this.change_face_extend, super.buildUnknownFields());
        }

        public Builder change_face_extend(Gift2DChangeFaceExtend r1) {
            this.change_face_extend = r1;
            return this;
        }

        public Builder gift_price_rate(Double r3) {
            this.gift_price_rate = r3.doubleValue();
            return this;
        }

        public Builder gift_type(Gift2DType r2) {
            this.gift_type = r2;
            if (r2 == Gift2DType.UNRECOGNIZED) goto L5;
            this._gift_type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<InfunGiftExtend> r0 = ProtoAdapter.newMessageAdapter(InfunGiftExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GIFT_TYPE = Gift2DType.Gift2DTypeNone;
        DEFAULT_GIFT_PRICE_RATE = Double.valueOf(0.0d);
    }

    public InfunGiftExtend(Gift2DType r7, int r8, Double r9, Gift2DChangeFaceExtend r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public InfunGiftExtend(Gift2DType r2, int r3, Double r4, Gift2DChangeFaceExtend r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_GIFT_TYPE.getValue();
        this.gift_type = r2;
        this._gift_type_value = r3;
        this.gift_price_rate = r4;
        this.change_face_extend = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InfunGiftExtend) == true) goto L8;
        return false;
    L8:
        InfunGiftExtend r6 = (InfunGiftExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.gift_type, r6.gift_type) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._gift_type_value), Integer.valueOf(r6._gift_type_value)) == false) goto L19;
        if (Internal.equals(this.gift_price_rate, r6.gift_price_rate) == false) goto L19;
        if (Internal.equals(this.change_face_extend, r6.change_face_extend) == false) goto L19;
        return true;
    }

    public final int getGift_typeValue() {
        return this._gift_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Gift2DType r2 = this.gift_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._gift_type_value) * 37;
        Double r6 = this.gift_price_rate;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Gift2DChangeFaceExtend r9 = this.change_face_extend;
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
        r0.gift_type = this.gift_type;
        Builder.access$002(r0, this._gift_type_value);
        r0.gift_price_rate = this.gift_price_rate.doubleValue();
        r0.change_face_extend = this.change_face_extend;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
