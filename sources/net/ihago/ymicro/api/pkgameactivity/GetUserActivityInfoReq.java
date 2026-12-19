package net.ihago.ymicro.api.pkgameactivity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserActivityInfoReq extends AndroidMessage<GetUserActivityInfoReq, Builder> {
    public static final ProtoAdapter<GetUserActivityInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUserActivityInfoReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<GetUserActivityInfoReq, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserActivityInfoReq build() {
            return new GetUserActivityInfoReq(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<GetUserActivityInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetUserActivityInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetUserActivityInfoReq() {
        this(ByteString.EMPTY);
    }

    public GetUserActivityInfoReq(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof GetUserActivityInfoReq) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((GetUserActivityInfoReq) r2).unknownFields());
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
