package net.ihago.room.api.rrec;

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
public final class GetGangupRoomListRes extends AndroidMessage<GetGangupRoomListRes, Builder> {
    public static final ProtoAdapter<GetGangupRoomListRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGangupRoomListRes> CREATOR = null;
    public static final Boolean DEFAULT_HAS_MORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean has_more;

    @WireField(adapter = "common.Page#ADAPTER", tag = 12)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RoomTabItem> rooms;

    public static final class Builder extends Message.Builder<GetGangupRoomListRes, Builder> {
        public boolean has_more;
        public Page page;
        public Result result;
        public List<RoomTabItem> rooms;

        public Builder() {
            this.rooms = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGangupRoomListRes build() {
            return new GetGangupRoomListRes(this.result, this.rooms, Boolean.valueOf(this.has_more), this.page, super.buildUnknownFields());
        }

        public Builder has_more(Boolean r1) {
            this.has_more = r1.booleanValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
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
        ProtoAdapter<GetGangupRoomListRes> r0 = ProtoAdapter.newMessageAdapter(GetGangupRoomListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HAS_MORE = Boolean.FALSE;
    }

    public GetGangupRoomListRes(Result r7, List<RoomTabItem> r8, Boolean r9, Page r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetGangupRoomListRes(Result r2, List<RoomTabItem> r3, Boolean r4, Page r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.rooms = Internal.immutableCopyOf("rooms", r3);
        this.has_more = r4;
        this.page = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGangupRoomListRes) == true) goto L8;
        return false;
    L8:
        GetGangupRoomListRes r6 = (GetGangupRoomListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.rooms.equals(r6.rooms) == false) goto L19;
        if (Internal.equals(this.has_more, r6.has_more) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.rooms.hashCode()) * 37;
        Boolean r6 = this.has_more;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Page r9 = this.page;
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
        r0.result = this.result;
        r0.rooms = Internal.copyOf(this.rooms);
        r0.has_more = this.has_more.booleanValue();
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
