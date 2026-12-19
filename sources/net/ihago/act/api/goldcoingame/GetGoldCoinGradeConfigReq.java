package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetGoldCoinGradeConfigReq extends AndroidMessage<GetGoldCoinGradeConfigReq, Builder> {
    public static final ProtoAdapter<GetGoldCoinGradeConfigReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGoldCoinGradeConfigReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<GetGoldCoinGradeConfigReq, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGoldCoinGradeConfigReq build() {
            return new GetGoldCoinGradeConfigReq(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<GetGoldCoinGradeConfigReq> r0 = ProtoAdapter.newMessageAdapter(GetGoldCoinGradeConfigReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGoldCoinGradeConfigReq() {
        this(ByteString.EMPTY);
    }

    public GetGoldCoinGradeConfigReq(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof GetGoldCoinGradeConfigReq) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((GetGoldCoinGradeConfigReq) r2).unknownFields());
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
