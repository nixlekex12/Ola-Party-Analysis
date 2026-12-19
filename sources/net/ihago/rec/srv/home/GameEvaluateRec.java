package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameEvaluateRec extends AndroidMessage<GameEvaluateRec, Builder> {
    public static final ProtoAdapter<GameEvaluateRec> ADAPTER = null;
    public static final Parcelable.Creator<GameEvaluateRec> CREATOR = null;
    public static final String DEFAULT_TOPIMG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.rec.srv.home.GameEvaluate#ADAPTER", tag = 2)
    public final GameEvaluate gameEvaluate;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String topImg;

    public static final class Builder extends Message.Builder<GameEvaluateRec, Builder> {
        public GameEvaluate gameEvaluate;
        public String topImg;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameEvaluateRec build() {
            return new GameEvaluateRec(this.topImg, this.gameEvaluate, super.buildUnknownFields());
        }

        public Builder gameEvaluate(GameEvaluate r1) {
            this.gameEvaluate = r1;
            return this;
        }

        public Builder topImg(String r1) {
            this.topImg = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameEvaluateRec> r0 = ProtoAdapter.newMessageAdapter(GameEvaluateRec.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GameEvaluateRec(String r2, GameEvaluate r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GameEvaluateRec(String r2, GameEvaluate r3, ByteString r4) {
        super(ADAPTER, r4);
        this.topImg = r2;
        this.gameEvaluate = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameEvaluateRec) == true) goto L8;
        return false;
    L8:
        GameEvaluateRec r6 = (GameEvaluateRec) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.topImg, r6.topImg) == false) goto L15;
        if (Internal.equals(this.gameEvaluate, r6.gameEvaluate) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.topImg;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        GameEvaluate r6 = this.gameEvaluate;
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
        r0.topImg = this.topImg;
        r0.gameEvaluate = this.gameEvaluate;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
