package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ExchangeItemReq extends AndroidMessage<ExchangeItemReq, Builder> {
    public static final ProtoAdapter<ExchangeItemReq> ADAPTER = null;
    public static final Parcelable.Creator<ExchangeItemReq> CREATOR = null;
    public static final Integer DEFAULT_ITEM_ID = null;
    public static final Integer DEFAULT_NUM = null;
    public static final ItemType DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer item_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer num;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.ItemType#ADAPTER", tag = 3)
    public final ItemType type;

    public static final class Builder extends Message.Builder<ExchangeItemReq, Builder> {
        private int _type_value;
        public BaseReq base;
        public int item_id;
        public int num;
        public ItemType type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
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
        public ExchangeItemReq build() {
            return new ExchangeItemReq(this.base, Integer.valueOf(this.item_id), this.type, this._type_value, Integer.valueOf(this.num), super.buildUnknownFields());
        }

        public Builder item_id(Integer r1) {
            this.item_id = r1.intValue();
            return this;
        }

        public Builder num(Integer r1) {
            this.num = r1.intValue();
            return this;
        }

        public Builder type(ItemType r2) {
            this.type = r2;
            if (r2 == ItemType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<ExchangeItemReq> r0 = ProtoAdapter.newMessageAdapter(ExchangeItemReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ITEM_ID = 0;
        DEFAULT_TYPE = ItemType.kPhoneCharge;
        DEFAULT_NUM = 0;
    }

    public ExchangeItemReq(BaseReq r8, Integer r9, ItemType r10, int r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ExchangeItemReq(BaseReq r2, Integer r3, ItemType r4, int r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_TYPE.getValue();
        this.base = r2;
        this.item_id = r3;
        this.type = r4;
        this._type_value = r5;
        this.num = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ExchangeItemReq) == true) goto L8;
        return false;
    L8:
        ExchangeItemReq r6 = (ExchangeItemReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L21;
        if (Internal.equals(this.item_id, r6.item_id) == false) goto L21;
        if (Internal.equals(this.type, r6.type) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L21;
        if (Internal.equals(this.num, r6.num) == false) goto L21;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        BaseReq r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.item_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        ItemType r9 = this.type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this._type_value) * 37;
        Integer r12 = this.num;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.item_id = this.item_id.intValue();
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.num = this.num.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
