package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import commodity.CommodityType;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MallCategory extends AndroidMessage<MallCategory, Builder> {
    public static final ProtoAdapter<MallCategory> ADAPTER = null;
    public static final Parcelable.Creator<MallCategory> CREATOR = null;
    public static final Long DEFAULT_TAB_ID = null;
    public static final CommodityType DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long tab_id;

    @WireField(adapter = "commodity.CommodityType#ADAPTER", tag = 1)
    public final CommodityType type;

    public static final class Builder extends Message.Builder<MallCategory, Builder> {
        private int _type_value;
        public long tab_id;
        public CommodityType type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MallCategory build() {
            return new MallCategory(this.type, this._type_value, Long.valueOf(this.tab_id), super.buildUnknownFields());
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }

        public Builder type(CommodityType r2) {
            this.type = r2;
            if (r2 == CommodityType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<MallCategory> r0 = ProtoAdapter.newMessageAdapter(MallCategory.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = CommodityType.CommodityTypeNone;
        DEFAULT_TAB_ID = 0L;
    }

    public MallCategory(CommodityType r2, int r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public MallCategory(CommodityType r2, int r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        DEFAULT_TYPE.getValue();
        this.type = r2;
        this._type_value = r3;
        this.tab_id = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MallCategory) == true) goto L8;
        return false;
    L8:
        MallCategory r6 = (MallCategory) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L17;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L17;
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L17;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        CommodityType r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._type_value) * 37;
        Long r6 = this.tab_id;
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
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.tab_id = this.tab_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
