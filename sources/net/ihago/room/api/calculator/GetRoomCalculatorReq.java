package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomCalculatorReq extends AndroidMessage<GetRoomCalculatorReq, Builder> {
    public static final ProtoAdapter<GetRoomCalculatorReq> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomCalculatorReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<GetRoomCalculatorReq, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomCalculatorReq build() {
            return new GetRoomCalculatorReq(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<GetRoomCalculatorReq> r0 = ProtoAdapter.newMessageAdapter(GetRoomCalculatorReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetRoomCalculatorReq() {
        this(ByteString.EMPTY);
    }

    public GetRoomCalculatorReq(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof GetRoomCalculatorReq) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((GetRoomCalculatorReq) r2).unknownFields());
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
