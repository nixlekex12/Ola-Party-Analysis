package net.ihago.act.api.lowactive;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetRecommendChannelAfterGameReq extends AndroidMessage<GetRecommendChannelAfterGameReq, Builder> {
    public static final ProtoAdapter<GetRecommendChannelAfterGameReq> ADAPTER = null;
    public static final Parcelable.Creator<GetRecommendChannelAfterGameReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<GetRecommendChannelAfterGameReq, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRecommendChannelAfterGameReq build() {
            return new GetRecommendChannelAfterGameReq(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<GetRecommendChannelAfterGameReq> r0 = ProtoAdapter.newMessageAdapter(GetRecommendChannelAfterGameReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetRecommendChannelAfterGameReq() {
        this(ByteString.EMPTY);
    }

    public GetRecommendChannelAfterGameReq(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof GetRecommendChannelAfterGameReq) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((GetRecommendChannelAfterGameReq) r2).unknownFields());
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
