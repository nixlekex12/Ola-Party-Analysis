package net.ihago.money.api.paylevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ItemInfo extends AndroidMessage<ItemInfo, Builder> {
    public static final ProtoAdapter<ItemInfo> ADAPTER = null;
    public static final Parcelable.Creator<ItemInfo> CREATOR = null;
    public static final String DEFAULT_ITEM_ICON = "";
    public static final String DEFAULT_ITEM_NAME = "";
    public static final Integer DEFAULT_ITEM_SEQ = null;
    public static final String DEFAULT_ITEM_TAG = "";
    public static final String DEFAULT_ITEM_URL = "";
    public static final SubItemType DEFAULT_SUB_ITEM_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _sub_item_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String item_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String item_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer item_seq;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String item_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String item_url;

    @WireField(adapter = "net.ihago.money.api.paylevel.SubItemType#ADAPTER", tag = 6)
    public final SubItemType sub_item_type;

    public static final class Builder extends Message.Builder<ItemInfo, Builder> {
        private int _sub_item_type_value;
        public String item_icon;
        public String item_name;
        public int item_seq;
        public String item_tag;
        public String item_url;
        public SubItemType sub_item_type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._sub_item_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ItemInfo build() {
            return new ItemInfo(Integer.valueOf(this.item_seq), this.item_name, this.item_tag, this.item_icon, this.item_url, this.sub_item_type, this._sub_item_type_value, super.buildUnknownFields());
        }

        public Builder item_icon(String r1) {
            this.item_icon = r1;
            return this;
        }

        public Builder item_name(String r1) {
            this.item_name = r1;
            return this;
        }

        public Builder item_seq(Integer r1) {
            this.item_seq = r1.intValue();
            return this;
        }

        public Builder item_tag(String r1) {
            this.item_tag = r1;
            return this;
        }

        public Builder item_url(String r1) {
            this.item_url = r1;
            return this;
        }

        public Builder sub_item_type(SubItemType r2) {
            this.sub_item_type = r2;
            if (r2 == SubItemType.UNRECOGNIZED) goto L5;
            this._sub_item_type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<ItemInfo> r0 = ProtoAdapter.newMessageAdapter(ItemInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ITEM_SEQ = 0;
        DEFAULT_SUB_ITEM_TYPE = SubItemType.SubItemType_Default;
    }

    public ItemInfo(Integer r10, String r11, String r12, String r13, String r14, SubItemType r15, int r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public ItemInfo(Integer r2, String r3, String r4, String r5, String r6, SubItemType r7, int r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_SUB_ITEM_TYPE.getValue();
        this.item_seq = r2;
        this.item_name = r3;
        this.item_tag = r4;
        this.item_icon = r5;
        this.item_url = r6;
        this.sub_item_type = r7;
        this._sub_item_type_value = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ItemInfo) == true) goto L8;
        return false;
    L8:
        ItemInfo r6 = (ItemInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.item_seq, r6.item_seq) == false) goto L25;
        if (Internal.equals(this.item_name, r6.item_name) == false) goto L25;
        if (Internal.equals(this.item_tag, r6.item_tag) == false) goto L25;
        if (Internal.equals(this.item_icon, r6.item_icon) == false) goto L25;
        if (Internal.equals(this.item_url, r6.item_url) == false) goto L25;
        if (Internal.equals(this.sub_item_type, r6.sub_item_type) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._sub_item_type_value), Integer.valueOf(r6._sub_item_type_value)) == false) goto L25;
        return true;
    }

    public final int getSub_item_typeValue() {
        return this._sub_item_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.item_seq;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.item_name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.item_tag;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.item_icon;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.item_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        SubItemType r18 = this.sub_item_type;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = ((r17 + r3) * 37) + this._sub_item_type_value;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.item_seq = this.item_seq.intValue();
        r0.item_name = this.item_name;
        r0.item_tag = this.item_tag;
        r0.item_icon = this.item_icon;
        r0.item_url = this.item_url;
        r0.sub_item_type = this.sub_item_type;
        Builder.access$002(r0, this._sub_item_type_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
