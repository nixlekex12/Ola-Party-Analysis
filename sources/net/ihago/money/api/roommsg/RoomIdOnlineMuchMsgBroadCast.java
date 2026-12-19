package net.ihago.money.api.roommsg;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomIdOnlineMuchMsgBroadCast extends AndroidMessage<RoomIdOnlineMuchMsgBroadCast, Builder> {
    public static final ProtoAdapter<RoomIdOnlineMuchMsgBroadCast> ADAPTER = null;
    public static final Parcelable.Creator<RoomIdOnlineMuchMsgBroadCast> CREATOR = null;
    public static final String DEFAULT_ROOM_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.roommsg.MuchMsgItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<MuchMsgItem> items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String room_id;

    public static final class Builder extends Message.Builder<RoomIdOnlineMuchMsgBroadCast, Builder> {
        public List<MuchMsgItem> items;
        public String room_id;

        public Builder() {
            this.items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomIdOnlineMuchMsgBroadCast build() {
            return new RoomIdOnlineMuchMsgBroadCast(this.room_id, this.items, super.buildUnknownFields());
        }

        public Builder items(List<MuchMsgItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomIdOnlineMuchMsgBroadCast> r0 = ProtoAdapter.newMessageAdapter(RoomIdOnlineMuchMsgBroadCast.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RoomIdOnlineMuchMsgBroadCast(String r2, List<MuchMsgItem> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public RoomIdOnlineMuchMsgBroadCast(String r2, List<MuchMsgItem> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.room_id = r2;
        this.items = Internal.immutableCopyOf("items", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomIdOnlineMuchMsgBroadCast) == true) goto L8;
        return false;
    L8:
        RoomIdOnlineMuchMsgBroadCast r6 = (RoomIdOnlineMuchMsgBroadCast) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L15;
        if (this.items.equals(r6.items) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.room_id;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.items.hashCode();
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
        r0.room_id = this.room_id;
        r0.items = Internal.copyOf(this.items);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
