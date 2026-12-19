package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class EntranceChList extends AndroidMessage<EntranceChList, Builder> {
    public static final ProtoAdapter<EntranceChList> ADAPTER = null;
    public static final Parcelable.Creator<EntranceChList> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<RoomTabItem> rooms;

    public static final class Builder extends Message.Builder<EntranceChList, Builder> {
        public List<RoomTabItem> rooms;

        public Builder() {
            this.rooms = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public EntranceChList build() {
            return new EntranceChList(this.rooms, super.buildUnknownFields());
        }

        public Builder rooms(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.rooms = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<EntranceChList> r0 = ProtoAdapter.newMessageAdapter(EntranceChList.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public EntranceChList(List<RoomTabItem> r2) {
        this(r2, ByteString.EMPTY);
    }

    public EntranceChList(List<RoomTabItem> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.rooms = Internal.immutableCopyOf("rooms", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof EntranceChList) == true) goto L8;
        return false;
    L8:
        EntranceChList r6 = (EntranceChList) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.rooms.equals(r6.rooms) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.rooms.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.rooms = Internal.copyOf(this.rooms);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
