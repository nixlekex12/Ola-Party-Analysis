package net.ihago.money.api.familymall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetEntryInfoReq extends AndroidMessage<GetEntryInfoReq, Builder> {
    public static final ProtoAdapter<GetEntryInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetEntryInfoReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<GetEntryInfoReq, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEntryInfoReq build() {
            return new GetEntryInfoReq(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<GetEntryInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetEntryInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetEntryInfoReq() {
        this(ByteString.EMPTY);
    }

    public GetEntryInfoReq(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof GetEntryInfoReq) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((GetEntryInfoReq) r2).unknownFields());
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
