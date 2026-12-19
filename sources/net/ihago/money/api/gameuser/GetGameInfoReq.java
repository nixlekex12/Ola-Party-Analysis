package net.ihago.money.api.gameuser;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGameInfoReq extends AndroidMessage<GetGameInfoReq, Builder> {
    public static final ProtoAdapter<GetGameInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGameInfoReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> game_id;

    public static final class Builder extends Message.Builder<GetGameInfoReq, Builder> {
        public List<String> game_id;

        public Builder() {
            this.game_id = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameInfoReq build() {
            return new GetGameInfoReq(this.game_id, super.buildUnknownFields());
        }

        public Builder game_id(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGameInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetGameInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGameInfoReq(List<String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetGameInfoReq(List<String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.game_id = Internal.immutableCopyOf("game_id", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGameInfoReq) == true) goto L8;
        return false;
    L8:
        GetGameInfoReq r6 = (GetGameInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.game_id.equals(r6.game_id) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.game_id.hashCode();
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
        r0.game_id = Internal.copyOf(this.game_id);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
