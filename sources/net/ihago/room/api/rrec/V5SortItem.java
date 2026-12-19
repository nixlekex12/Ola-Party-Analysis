package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.appconfigcenter.RoomBanner;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class V5SortItem extends AndroidMessage<V5SortItem, Builder> {
    public static final ProtoAdapter<V5SortItem> ADAPTER = null;
    public static final Parcelable.Creator<V5SortItem> CREATOR = null;
    public static final V5SortItemType DEFAULT_ITEM_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _item_type_value;

    @WireField(adapter = "net.ihago.room.api.rrec.V5SortItemType#ADAPTER", tag = 1)
    public final V5SortItemType item_type;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", tag = 2)
    public final RoomTabItem room;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.RoomBanner#ADAPTER", tag = 3)
    public final RoomBanner room_banner;

    public static final class Builder extends Message.Builder<V5SortItem, Builder> {
        private int _item_type_value;
        public V5SortItemType item_type;
        public RoomTabItem room;
        public RoomBanner room_banner;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._item_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public V5SortItem build() {
            return new V5SortItem(this.item_type, this._item_type_value, this.room, this.room_banner, super.buildUnknownFields());
        }

        public Builder item_type(V5SortItemType r2) {
            this.item_type = r2;
            if (r2 == V5SortItemType.UNRECOGNIZED) goto L5;
            this._item_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder room(RoomTabItem r1) {
            this.room = r1;
            return this;
        }

        public Builder room_banner(RoomBanner r1) {
            this.room_banner = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<V5SortItem> r0 = ProtoAdapter.newMessageAdapter(V5SortItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ITEM_TYPE = V5SortItemType.V5_SORT_ITEM_UNSPECIFIED;
    }

    public V5SortItem(V5SortItemType r7, int r8, RoomTabItem r9, RoomBanner r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public V5SortItem(V5SortItemType r2, int r3, RoomTabItem r4, RoomBanner r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_ITEM_TYPE.getValue();
        this.item_type = r2;
        this._item_type_value = r3;
        this.room = r4;
        this.room_banner = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof V5SortItem) == true) goto L8;
        return false;
    L8:
        V5SortItem r6 = (V5SortItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.item_type, r6.item_type) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._item_type_value), Integer.valueOf(r6._item_type_value)) == false) goto L19;
        if (Internal.equals(this.room, r6.room) == false) goto L19;
        if (Internal.equals(this.room_banner, r6.room_banner) == false) goto L19;
        return true;
    }

    public final int getItem_typeValue() {
        return this._item_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        V5SortItemType r2 = this.item_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._item_type_value) * 37;
        RoomTabItem r6 = this.room;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        RoomBanner r9 = this.room_banner;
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
        r0.item_type = this.item_type;
        Builder.access$002(r0, this._item_type_value);
        r0.room = this.room;
        r0.room_banner = this.room_banner;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
