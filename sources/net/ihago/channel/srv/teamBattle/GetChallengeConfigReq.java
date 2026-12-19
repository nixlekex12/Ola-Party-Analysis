package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetChallengeConfigReq extends AndroidMessage<GetChallengeConfigReq, Builder> {
    public static final ProtoAdapter<GetChallengeConfigReq> ADAPTER = null;
    public static final Parcelable.Creator<GetChallengeConfigReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<GetChallengeConfigReq, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetChallengeConfigReq build() {
            return new GetChallengeConfigReq(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<GetChallengeConfigReq> r0 = ProtoAdapter.newMessageAdapter(GetChallengeConfigReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetChallengeConfigReq() {
        this(ByteString.EMPTY);
    }

    public GetChallengeConfigReq(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof GetChallengeConfigReq) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((GetChallengeConfigReq) r2).unknownFields());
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
