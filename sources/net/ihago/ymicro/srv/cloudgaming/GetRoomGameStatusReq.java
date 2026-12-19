package net.ihago.ymicro.srv.cloudgaming;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomGameStatusReq extends AndroidMessage<GetRoomGameStatusReq, Builder> {
    public static final ProtoAdapter<GetRoomGameStatusReq> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomGameStatusReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<GetRoomGameStatusReq, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomGameStatusReq build() {
            return new GetRoomGameStatusReq(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<GetRoomGameStatusReq> r0 = ProtoAdapter.newMessageAdapter(GetRoomGameStatusReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetRoomGameStatusReq() {
        this(ByteString.EMPTY);
    }

    public GetRoomGameStatusReq(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof GetRoomGameStatusReq) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((GetRoomGameStatusReq) r2).unknownFields());
    }

    public int hashCode() {
        return unknownFields().hashCode();
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
