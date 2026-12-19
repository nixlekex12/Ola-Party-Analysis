package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGameIdsByActiveReq extends AndroidMessage<GetGameIdsByActiveReq, Builder> {
    public static final ProtoAdapter<GetGameIdsByActiveReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGameIdsByActiveReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<GetGameIdsByActiveReq, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameIdsByActiveReq build() {
            return new GetGameIdsByActiveReq(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<GetGameIdsByActiveReq> r0 = ProtoAdapter.newMessageAdapter(GetGameIdsByActiveReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGameIdsByActiveReq() {
        this(ByteString.EMPTY);
    }

    public GetGameIdsByActiveReq(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof GetGameIdsByActiveReq) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((GetGameIdsByActiveReq) r2).unknownFields());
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
