package net.ihago.money.api.theme3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ListAllRoomLvCfgRes extends AndroidMessage<ListAllRoomLvCfgRes, Builder> {
    public static final ProtoAdapter<ListAllRoomLvCfgRes> ADAPTER = null;
    public static final Parcelable.Creator<ListAllRoomLvCfgRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.theme3d.RoomLvMeta#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RoomLvMeta> info;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<ListAllRoomLvCfgRes, Builder> {
        public List<RoomLvMeta> info;
        public Result result;

        public Builder() {
            this.info = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListAllRoomLvCfgRes build() {
            return new ListAllRoomLvCfgRes(this.result, this.info, super.buildUnknownFields());
        }

        public Builder info(List<RoomLvMeta> r1) {
            Internal.checkElementsNotNull(r1);
            this.info = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ListAllRoomLvCfgRes> r0 = ProtoAdapter.newMessageAdapter(ListAllRoomLvCfgRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ListAllRoomLvCfgRes(Result r2, List<RoomLvMeta> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ListAllRoomLvCfgRes(Result r2, List<RoomLvMeta> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.info = Internal.immutableCopyOf("info", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListAllRoomLvCfgRes) == true) goto L8;
        return false;
    L8:
        ListAllRoomLvCfgRes r6 = (ListAllRoomLvCfgRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.info.equals(r6.info) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.info.hashCode();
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
        r0.info = Internal.copyOf(this.info);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
