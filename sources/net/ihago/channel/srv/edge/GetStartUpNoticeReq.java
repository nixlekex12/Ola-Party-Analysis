package net.ihago.channel.srv.edge;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetStartUpNoticeReq extends AndroidMessage<GetStartUpNoticeReq, Builder> {
    public static final ProtoAdapter<GetStartUpNoticeReq> ADAPTER = null;
    public static final Parcelable.Creator<GetStartUpNoticeReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<GetStartUpNoticeReq, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetStartUpNoticeReq build() {
            return new GetStartUpNoticeReq(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<GetStartUpNoticeReq> r0 = ProtoAdapter.newMessageAdapter(GetStartUpNoticeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetStartUpNoticeReq() {
        this(ByteString.EMPTY);
    }

    public GetStartUpNoticeReq(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof GetStartUpNoticeReq) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((GetStartUpNoticeReq) r2).unknownFields());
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
