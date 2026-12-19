package net.ihago.ymicro.srv.gamemall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGamePropsConfReq extends AndroidMessage<GetGamePropsConfReq, Builder> {
    public static final ProtoAdapter<GetGamePropsConfReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGamePropsConfReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<GetGamePropsConfReq, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGamePropsConfReq build() {
            return new GetGamePropsConfReq(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<GetGamePropsConfReq> r0 = ProtoAdapter.newMessageAdapter(GetGamePropsConfReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGamePropsConfReq() {
        this(ByteString.EMPTY);
    }

    public GetGamePropsConfReq(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof GetGamePropsConfReq) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((GetGamePropsConfReq) r2).unknownFields());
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
