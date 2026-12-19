package net.ihago.ymicro.api.hmmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGuideRoomRequest extends AndroidMessage<GetGuideRoomRequest, Builder> {
    public static final ProtoAdapter<GetGuideRoomRequest> ADAPTER = null;
    public static final Parcelable.Creator<GetGuideRoomRequest> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<GetGuideRoomRequest, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGuideRoomRequest build() {
            return new GetGuideRoomRequest(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<GetGuideRoomRequest> r0 = ProtoAdapter.newMessageAdapter(GetGuideRoomRequest.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGuideRoomRequest() {
        this(ByteString.EMPTY);
    }

    public GetGuideRoomRequest(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof GetGuideRoomRequest) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((GetGuideRoomRequest) r2).unknownFields());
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
