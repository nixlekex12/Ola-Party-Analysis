package net.ihago.game.srv.gameinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserLastGameExtraInfoReq extends AndroidMessage<GetUserLastGameExtraInfoReq, Builder> {
    public static final ProtoAdapter<GetUserLastGameExtraInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUserLastGameExtraInfoReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> gids;

    public static final class Builder extends Message.Builder<GetUserLastGameExtraInfoReq, Builder> {
        public List<String> gids;

        public Builder() {
            this.gids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserLastGameExtraInfoReq build() {
            return new GetUserLastGameExtraInfoReq(this.gids, super.buildUnknownFields());
        }

        public Builder gids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserLastGameExtraInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetUserLastGameExtraInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetUserLastGameExtraInfoReq(List<String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetUserLastGameExtraInfoReq(List<String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.gids = Internal.immutableCopyOf("gids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserLastGameExtraInfoReq) == true) goto L8;
        return false;
    L8:
        GetUserLastGameExtraInfoReq r6 = (GetUserLastGameExtraInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.gids.equals(r6.gids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.gids.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.gids = Internal.copyOf(this.gids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
