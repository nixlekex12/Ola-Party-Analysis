package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Gift2DExtend extends AndroidMessage<Gift2DExtend, Builder> {
    public static final ProtoAdapter<Gift2DExtend> ADAPTER = null;
    public static final Parcelable.Creator<Gift2DExtend> CREATOR = null;
    public static final Gift2DType DEFAULT_GIFT_TYPE = null;
    public static final Double DEFAULT_REVENUE_GOLD_FACTOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _gift_type_value;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Gift2DChangeFaceExtend#ADAPTER", tag = 130)
    public final Gift2DChangeFaceExtend change_face_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Gift2DType#ADAPTER", tag = 1)
    public final Gift2DType gift_type;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Resource#ADAPTER", tag = 4)
    public final Resource mp4;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 2)
    public final Double revenue_gold_factor;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Resource#ADAPTER", tag = 3)
    public final Resource svga;

    public static final class Builder extends Message.Builder<Gift2DExtend, Builder> {
        private int _gift_type_value;
        public Gift2DChangeFaceExtend change_face_extend;
        public Gift2DType gift_type;
        public Resource mp4;
        public double revenue_gold_factor;
        public Resource svga;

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
        public Gift2DExtend build() {
            return new Gift2DExtend(this.gift_type, this._gift_type_value, Double.valueOf(this.revenue_gold_factor), this.svga, this.mp4, this.change_face_extend, super.buildUnknownFields());
        }

        public Builder change_face_extend(Gift2DChangeFaceExtend r1) {
            this.change_face_extend = r1;
            return this;
        }

        public Builder gift_type(Gift2DType r2) {
            this.gift_type = r2;
            if (r2 == Gift2DType.UNRECOGNIZED) goto L5;
            this._gift_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder mp4(Resource r1) {
            this.mp4 = r1;
            return this;
        }

        public Builder revenue_gold_factor(Double r3) {
            this.revenue_gold_factor = r3.doubleValue();
            return this;
        }

        public Builder svga(Resource r1) {
            this.svga = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Gift2DExtend> r0 = ProtoAdapter.newMessageAdapter(Gift2DExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GIFT_TYPE = Gift2DType.Gift2DTypeNone;
        DEFAULT_REVENUE_GOLD_FACTOR = Double.valueOf(0.0d);
    }

    public Gift2DExtend(Gift2DType r9, int r10, Double r11, Resource r12, Resource r13, Gift2DChangeFaceExtend r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public Gift2DExtend(Gift2DType r2, int r3, Double r4, Resource r5, Resource r6, Gift2DChangeFaceExtend r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_GIFT_TYPE.getValue();
        this.gift_type = r2;
        this._gift_type_value = r3;
        this.revenue_gold_factor = r4;
        this.svga = r5;
        this.mp4 = r6;
        this.change_face_extend = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Gift2DExtend) == true) goto L8;
        return false;
    L8:
        Gift2DExtend r6 = (Gift2DExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.gift_type, r6.gift_type) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._gift_type_value), Integer.valueOf(r6._gift_type_value)) == false) goto L23;
        if (Internal.equals(this.revenue_gold_factor, r6.revenue_gold_factor) == false) goto L23;
        if (Internal.equals(this.svga, r6.svga) == false) goto L23;
        if (Internal.equals(this.mp4, r6.mp4) == false) goto L23;
        if (Internal.equals(this.change_face_extend, r6.change_face_extend) == false) goto L23;
        return true;
    }

    public final int getGift_typeValue() {
        return this._gift_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Gift2DType r2 = this.gift_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._gift_type_value) * 37;
        Double r6 = this.revenue_gold_factor;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Resource r9 = this.svga;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Resource r12 = this.mp4;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Gift2DChangeFaceExtend r15 = this.change_face_extend;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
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
        r0.revenue_gold_factor = this.revenue_gold_factor.doubleValue();
        r0.svga = this.svga;
        r0.mp4 = this.mp4;
        r0.change_face_extend = this.change_face_extend;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
