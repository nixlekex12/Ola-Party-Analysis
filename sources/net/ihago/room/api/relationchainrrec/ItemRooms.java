package net.ihago.room.api.relationchainrrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ItemRooms extends AndroidMessage<ItemRooms, Builder> {
    public static final ProtoAdapter<ItemRooms> ADAPTER = null;
    public static final Parcelable.Creator<ItemRooms> CREATOR = null;
    public static final String DEFAULT_ITEM_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String item_id;

    @WireField(adapter = "net.ihago.room.api.relationchainrrec.RoomInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<RoomInfo> rooms;

    public static final class Builder extends Message.Builder<ItemRooms, Builder> {
        public String item_id;
        public List<RoomInfo> rooms;

        public Builder() {
            this.rooms = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ItemRooms build() {
            return new ItemRooms(this.item_id, this.rooms, super.buildUnknownFields());
        }

        public Builder item_id(String r1) {
            this.item_id = r1;
            return this;
        }

        public Builder rooms(List<RoomInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.rooms = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ItemRooms> r0 = ProtoAdapter.newMessageAdapter(ItemRooms.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ItemRooms(String r2, List<RoomInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ItemRooms(String r2, List<RoomInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.item_id = r2;
        this.rooms = Internal.immutableCopyOf("rooms", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ItemRooms) == true) goto L8;
        return false;
    L8:
        ItemRooms r6 = (ItemRooms) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.item_id, r6.item_id) == false) goto L15;
        if (this.rooms.equals(r6.rooms) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.item_id;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.rooms.hashCode();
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
        r0.item_id = this.item_id;
        r0.rooms = Internal.copyOf(this.rooms);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
