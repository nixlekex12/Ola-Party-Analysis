package net.ihago.ymicro.api.hmmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMatchPriceReq extends AndroidMessage<GetMatchPriceReq, Builder> {
    public static final ProtoAdapter<GetMatchPriceReq> ADAPTER = null;
    public static final Parcelable.Creator<GetMatchPriceReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<GetMatchPriceReq, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMatchPriceReq build() {
            return new GetMatchPriceReq(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<GetMatchPriceReq> r0 = ProtoAdapter.newMessageAdapter(GetMatchPriceReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetMatchPriceReq() {
        this(ByteString.EMPTY);
    }

    public GetMatchPriceReq(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof GetMatchPriceReq) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((GetMatchPriceReq) r2).unknownFields());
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
