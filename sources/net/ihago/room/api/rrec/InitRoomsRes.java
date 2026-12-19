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
public final class InitRoomsRes extends AndroidMessage<InitRoomsRes, Builder> {
    public static final ProtoAdapter<InitRoomsRes> ADAPTER = null;
    public static final Parcelable.Creator<InitRoomsRes> CREATOR = null;
    public static final Long DEFAULT_PAGE_SIZE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long page_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> rids;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<RoomTabItem> rooms;

    public static final class Builder extends Message.Builder<InitRoomsRes, Builder> {
        public long page_size;
        public List<String> rids;
        public List<RoomTabItem> rooms;

        public Builder() {
            this.rooms = Internal.newMutableList();
            this.rids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InitRoomsRes build() {
            return new InitRoomsRes(this.rooms, this.rids, Long.valueOf(this.page_size), super.buildUnknownFields());
        }

        public Builder page_size(Long r3) {
            this.page_size = r3.longValue();
            return this;
        }

        public Builder rids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.rids = r1;
            return this;
        }

        public Builder rooms(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.rooms = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<InitRoomsRes> r0 = ProtoAdapter.newMessageAdapter(InitRoomsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PAGE_SIZE = 0L;
    }

    public InitRoomsRes(List<RoomTabItem> r2, List<String> r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public InitRoomsRes(List<RoomTabItem> r2, List<String> r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.rooms = Internal.immutableCopyOf("rooms", r2);
        this.rids = Internal.immutableCopyOf("rids", r3);
        this.page_size = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InitRoomsRes) == true) goto L8;
        return false;
    L8:
        InitRoomsRes r6 = (InitRoomsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.rooms.equals(r6.rooms) == false) goto L17;
        if (this.rids.equals(r6.rids) == false) goto L17;
        if (Internal.equals(this.page_size, r6.page_size) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((((unknownFields().hashCode() * 37) + this.rooms.hashCode()) * 37) + this.rids.hashCode()) * 37;
        Long r2 = this.page_size;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.rooms = Internal.copyOf(this.rooms);
        r0.rids = Internal.copyOf(this.rids);
        r0.page_size = this.page_size.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
