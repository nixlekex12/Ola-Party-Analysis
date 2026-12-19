package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomListRes extends AndroidMessage<GetRoomListRes, Builder> {
    public static final ProtoAdapter<GetRoomListRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomListRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.RoomItem#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<RoomItem> room_items;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.RoomResource#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RoomResource> room_resources;

    public static final class Builder extends Message.Builder<GetRoomListRes, Builder> {
        public Page page;
        public Result result;
        public List<RoomItem> room_items;
        public List<RoomResource> room_resources;

        public Builder() {
            this.room_resources = Internal.newMutableList();
            this.room_items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomListRes build() {
            return new GetRoomListRes(this.result, this.page, this.room_resources, this.room_items, super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder room_items(List<RoomItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.room_items = r1;
            return this;
        }

        public Builder room_resources(List<RoomResource> r1) {
            Internal.checkElementsNotNull(r1);
            this.room_resources = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomListRes> r0 = ProtoAdapter.newMessageAdapter(GetRoomListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetRoomListRes(Result r7, Page r8, List<RoomResource> r9, List<RoomItem> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetRoomListRes(Result r2, Page r3, List<RoomResource> r4, List<RoomItem> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.page = r3;
        this.room_resources = Internal.immutableCopyOf("room_resources", r4);
        this.room_items = Internal.immutableCopyOf("room_items", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomListRes) == true) goto L8;
        return false;
    L8:
        GetRoomListRes r6 = (GetRoomListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (this.room_resources.equals(r6.room_resources) == false) goto L19;
        if (this.room_items.equals(r6.room_items) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((r5 + r3) * 37) + this.room_resources.hashCode()) * 37) + this.room_items.hashCode();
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
        r0.result = this.result;
        r0.page = this.page;
        r0.room_resources = Internal.copyOf(this.room_resources);
        r0.room_items = Internal.copyOf(this.room_items);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
