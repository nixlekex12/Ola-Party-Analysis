package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetPlayGameListReq extends AndroidMessage<GetPlayGameListReq, Builder> {
    public static final ProtoAdapter<GetPlayGameListReq> ADAPTER = null;
    public static final Parcelable.Creator<GetPlayGameListReq> CREATOR = null;
    public static final Long DEFAULT_GAME_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long game_type;

    public static final class Builder extends Message.Builder<GetPlayGameListReq, Builder> {
        public BaseReq base;
        public long game_type;

        public Builder() {
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPlayGameListReq build() {
            return new GetPlayGameListReq(this.base, Long.valueOf(this.game_type), super.buildUnknownFields());
        }

        public Builder game_type(Long r3) {
            this.game_type = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetPlayGameListReq> r0 = ProtoAdapter.newMessageAdapter(GetPlayGameListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GAME_TYPE = 0L;
    }

    public GetPlayGameListReq(BaseReq r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetPlayGameListReq(BaseReq r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.base = r2;
        this.game_type = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPlayGameListReq) == true) goto L8;
        return false;
    L8:
        GetPlayGameListReq r6 = (GetPlayGameListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L15;
        if (Internal.equals(this.game_type, r6.game_type) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        BaseReq r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.game_type;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.base = this.base;
        r0.game_type = this.game_type.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
