package net.ihago.chatroom.srv.gameplugin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyStartGame extends AndroidMessage<NotifyStartGame, Builder> {
    public static final ProtoAdapter<NotifyStartGame> ADAPTER = null;
    public static final Parcelable.Creator<NotifyStartGame> CREATOR = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.chatroom.srv.gameplugin.GameContext#ADAPTER", tag = 3)
    public final GameContext join_game_ctx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String url;

    public static final class Builder extends Message.Builder<NotifyStartGame, Builder> {
        public GameContext join_game_ctx;
        public String url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyStartGame build() {
            return new NotifyStartGame(this.url, this.join_game_ctx, super.buildUnknownFields());
        }

        public Builder join_game_ctx(GameContext r1) {
            this.join_game_ctx = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyStartGame> r0 = ProtoAdapter.newMessageAdapter(NotifyStartGame.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public NotifyStartGame(String r2, GameContext r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public NotifyStartGame(String r2, GameContext r3, ByteString r4) {
        super(ADAPTER, r4);
        this.url = r2;
        this.join_game_ctx = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyStartGame) == true) goto L8;
        return false;
    L8:
        NotifyStartGame r6 = (NotifyStartGame) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.url, r6.url) == false) goto L15;
        if (Internal.equals(this.join_game_ctx, r6.join_game_ctx) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        GameContext r6 = this.join_game_ctx;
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
        r0.url = this.url;
        r0.join_game_ctx = this.join_game_ctx;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
