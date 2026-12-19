package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SpinGame extends AndroidMessage<SpinGame, Builder> {
    public static final ProtoAdapter<SpinGame> ADAPTER = null;
    public static final Parcelable.Creator<SpinGame> CREATOR = null;
    public static final String DEFAULT_GAME_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String game_name;

    @WireField(adapter = "net.ihago.room.api.calculator.SpinGameMeta#ADAPTER", tag = 1)
    public final SpinGameMeta meta;

    public static final class Builder extends Message.Builder<SpinGame, Builder> {
        public String game_name;
        public SpinGameMeta meta;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SpinGame build() {
            return new SpinGame(this.meta, this.game_name, super.buildUnknownFields());
        }

        public Builder game_name(String r1) {
            this.game_name = r1;
            return this;
        }

        public Builder meta(SpinGameMeta r1) {
            this.meta = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SpinGame> r0 = ProtoAdapter.newMessageAdapter(SpinGame.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SpinGame(SpinGameMeta r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SpinGame(SpinGameMeta r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.meta = r2;
        this.game_name = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SpinGame) == true) goto L8;
        return false;
    L8:
        SpinGame r6 = (SpinGame) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.meta, r6.meta) == false) goto L15;
        if (Internal.equals(this.game_name, r6.game_name) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        SpinGameMeta r2 = this.meta;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.game_name;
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
        r0.meta = this.meta;
        r0.game_name = this.game_name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
