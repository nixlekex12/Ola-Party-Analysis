package net.ihago.act.api.lowactive;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import net.ihago.room.api.rrec.RoomTabItem;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetGoodRoomsRsp extends AndroidMessage<GetGoodRoomsRsp, Builder> {
    public static final ProtoAdapter<GetGoodRoomsRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetGoodRoomsRsp> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<RoomTabItem> rooms_info;

    public static final class Builder extends Message.Builder<GetGoodRoomsRsp, Builder> {
        public Result result;
        public List<RoomTabItem> rooms_info;

        public Builder() {
            this.rooms_info = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGoodRoomsRsp build() {
            return new GetGoodRoomsRsp(this.result, this.rooms_info, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder rooms_info(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.rooms_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGoodRoomsRsp> r0 = ProtoAdapter.newMessageAdapter(GetGoodRoomsRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGoodRoomsRsp(Result r2, List<RoomTabItem> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetGoodRoomsRsp(Result r2, List<RoomTabItem> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.rooms_info = Internal.immutableCopyOf("rooms_info", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGoodRoomsRsp) == true) goto L8;
        return false;
    L8:
        GetGoodRoomsRsp r6 = (GetGoodRoomsRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.rooms_info.equals(r6.rooms_info) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.rooms_info.hashCode();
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
        r0.rooms_info = Internal.copyOf(this.rooms_info);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
