package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetPopupMallRsp extends AndroidMessage<GetPopupMallRsp, Builder> {
    public static final ProtoAdapter<GetPopupMallRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetPopupMallRsp> CREATOR = null;
    public static final Boolean DEFAULT_IS_POPUP = null;
    public static final Integer DEFAULT_ITEM_ID = null;
    public static final String DEFAULT_ITEM_NAME = "";
    public static final String DEFAULT_PIC_URL = "";
    public static final Integer DEFAULT_POPUP_NUMBER = null;
    public static final ItemType DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_popup;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer item_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String item_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer popup_number;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.ItemType#ADAPTER", tag = 4)
    public final ItemType type;

    public static final class Builder extends Message.Builder<GetPopupMallRsp, Builder> {
        private int _type_value;
        public BaseRsp base;
        public boolean is_popup;
        public int item_id;
        public String item_name;
        public String pic_url;
        public int popup_number;
        public ItemType type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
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
        public GetPopupMallRsp build() {
            return new GetPopupMallRsp(this.base, Boolean.valueOf(this.is_popup), Integer.valueOf(this.item_id), this.type, this._type_value, this.item_name, this.pic_url, Integer.valueOf(this.popup_number), super.buildUnknownFields());
        }

        public Builder is_popup(Boolean r1) {
            this.is_popup = r1.booleanValue();
            return this;
        }

        public Builder item_id(Integer r1) {
            this.item_id = r1.intValue();
            return this;
        }

        public Builder item_name(String r1) {
            this.item_name = r1;
            return this;
        }

        public Builder pic_url(String r1) {
            this.pic_url = r1;
            return this;
        }

        public Builder popup_number(Integer r1) {
            this.popup_number = r1.intValue();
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
        ProtoAdapter<GetPopupMallRsp> r0 = ProtoAdapter.newMessageAdapter(GetPopupMallRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_POPUP = Boolean.FALSE;
        DEFAULT_ITEM_ID = 0;
        DEFAULT_TYPE = ItemType.kPhoneCharge;
        DEFAULT_POPUP_NUMBER = 0;
    }

    public GetPopupMallRsp(BaseRsp r11, Boolean r12, Integer r13, ItemType r14, int r15, String r16, String r17, Integer r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetPopupMallRsp(BaseRsp r2, Boolean r3, Integer r4, ItemType r5, int r6, String r7, String r8, Integer r9, ByteString r10) {
        super(ADAPTER, r10);
        DEFAULT_TYPE.getValue();
        this.base = r2;
        this.is_popup = r3;
        this.item_id = r4;
        this.type = r5;
        this._type_value = r6;
        this.item_name = r7;
        this.pic_url = r8;
        this.popup_number = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPopupMallRsp) == true) goto L8;
        return false;
    L8:
        GetPopupMallRsp r6 = (GetPopupMallRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L27;
        if (Internal.equals(this.is_popup, r6.is_popup) == false) goto L27;
        if (Internal.equals(this.item_id, r6.item_id) == false) goto L27;
        if (Internal.equals(this.type, r6.type) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L27;
        if (Internal.equals(this.item_name, r6.item_name) == false) goto L27;
        if (Internal.equals(this.pic_url, r6.pic_url) == false) goto L27;
        if (Internal.equals(this.popup_number, r6.popup_number) == false) goto L27;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_popup;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.item_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ItemType r12 = this.type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._type_value) * 37;
        String r15 = this.item_name;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.pic_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.popup_number;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L33:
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
        r0.is_popup = this.is_popup.booleanValue();
        r0.item_id = this.item_id.intValue();
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.item_name = this.item_name;
        r0.pic_url = this.pic_url;
        r0.popup_number = this.popup_number.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
