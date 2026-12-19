package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetTransmitSnameReq extends AndroidMessage<GetTransmitSnameReq, Builder> {
    public static final ProtoAdapter<GetTransmitSnameReq> ADAPTER = null;
    public static final Parcelable.Creator<GetTransmitSnameReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<GetTransmitSnameReq, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTransmitSnameReq build() {
            return new GetTransmitSnameReq(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<GetTransmitSnameReq> r0 = ProtoAdapter.newMessageAdapter(GetTransmitSnameReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetTransmitSnameReq() {
        this(ByteString.EMPTY);
    }

    public GetTransmitSnameReq(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof GetTransmitSnameReq) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((GetTransmitSnameReq) r2).unknownFields());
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
