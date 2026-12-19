package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetEntranceChannelListRes extends AndroidMessage<GetEntranceChannelListRes, Builder> {
    public static final ProtoAdapter<GetEntranceChannelListRes> ADAPTER = null;
    public static final Parcelable.Creator<GetEntranceChannelListRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.EntranceChList#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Map<Integer, EntranceChList> cat_rooms_mp;

    @WireField(adapter = "net.ihago.room.api.rrec.EntranceTab#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<EntranceTab> entrance_tab_list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<RoomTabItem> rooms;

    public static final class Builder extends Message.Builder<GetEntranceChannelListRes, Builder> {
        public Map<Integer, EntranceChList> cat_rooms_mp;
        public List<EntranceTab> entrance_tab_list;
        public Result result;
        public List<RoomTabItem> rooms;

        public Builder() {
            this.rooms = Internal.newMutableList();
            this.cat_rooms_mp = Internal.newMutableMap();
            this.entrance_tab_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEntranceChannelListRes build() {
            return new GetEntranceChannelListRes(this.result, this.rooms, this.cat_rooms_mp, this.entrance_tab_list, super.buildUnknownFields());
        }

        public Builder cat_rooms_mp(Map<Integer, EntranceChList> r1) {
            Internal.checkElementsNotNull(r1);
            this.cat_rooms_mp = r1;
            return this;
        }

        public Builder entrance_tab_list(List<EntranceTab> r1) {
            Internal.checkElementsNotNull(r1);
            this.entrance_tab_list = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder rooms(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.rooms = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetEntranceChannelListRes> r0 = ProtoAdapter.newMessageAdapter(GetEntranceChannelListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetEntranceChannelListRes(Result r7, List<RoomTabItem> r8, Map<Integer, EntranceChList> r9, List<EntranceTab> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetEntranceChannelListRes(Result r2, List<RoomTabItem> r3, Map<Integer, EntranceChList> r4, List<EntranceTab> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.rooms = Internal.immutableCopyOf("rooms", r3);
        this.cat_rooms_mp = Internal.immutableCopyOf("cat_rooms_mp", r4);
        this.entrance_tab_list = Internal.immutableCopyOf("entrance_tab_list", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEntranceChannelListRes) == true) goto L8;
        return false;
    L8:
        GetEntranceChannelListRes r6 = (GetEntranceChannelListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.rooms.equals(r6.rooms) == false) goto L19;
        if (this.cat_rooms_mp.equals(r6.cat_rooms_mp) == false) goto L19;
        if (this.entrance_tab_list.equals(r6.entrance_tab_list) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((((r1 + r3) * 37) + this.rooms.hashCode()) * 37) + this.cat_rooms_mp.hashCode()) * 37) + this.entrance_tab_list.hashCode();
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
        r0.result = this.result;
        r0.rooms = Internal.copyOf(this.rooms);
        r0.cat_rooms_mp = Internal.copyOf(this.cat_rooms_mp);
        r0.entrance_tab_list = Internal.copyOf(this.entrance_tab_list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
