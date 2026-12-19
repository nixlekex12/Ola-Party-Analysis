package net.ihago.money.api.truthordare;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PlayGameReq extends AndroidMessage<PlayGameReq, Builder> {
    public static final ProtoAdapter<PlayGameReq> ADAPTER = null;
    public static final Parcelable.Creator<PlayGameReq> CREATOR = null;
    public static final Integer DEFAULT_GAME_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer game_type;

    public static final class Builder extends Message.Builder<PlayGameReq, Builder> {
        public int game_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PlayGameReq build() {
            return new PlayGameReq(Integer.valueOf(this.game_type), super.buildUnknownFields());
        }

        public Builder game_type(Integer r1) {
            this.game_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PlayGameReq> r0 = ProtoAdapter.newMessageAdapter(PlayGameReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GAME_TYPE = 0;
    }

    public PlayGameReq(Integer r2) {
        this(r2, ByteString.EMPTY);
    }

    public PlayGameReq(Integer r2, ByteString r3) {
        super(ADAPTER, r3);
        this.game_type = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PlayGameReq) == true) goto L8;
        return false;
    L8:
        PlayGameReq r6 = (PlayGameReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.game_type, r6.game_type) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.game_type;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.game_type = this.game_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
