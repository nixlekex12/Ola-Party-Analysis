package net.ihago.chatroom.srv.gameplugin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameContext extends AndroidMessage<GameContext, Builder> {
    public static final ProtoAdapter<GameContext> ADAPTER = null;
    public static final Parcelable.Creator<GameContext> CREATOR = null;
    public static final String DEFAULT_CTX = "";
    public static final String DEFAULT_GAMEID = "";
    public static final Boolean DEFAULT_START = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String ctx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String gameid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String url;

    public static final class Builder extends Message.Builder<GameContext, Builder> {
        public String ctx;
        public String gameid;
        public boolean start;
        public String url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameContext build() {
            return new GameContext(Boolean.valueOf(this.start), this.url, this.ctx, this.gameid, super.buildUnknownFields());
        }

        public Builder ctx(String r1) {
            this.ctx = r1;
            return this;
        }

        public Builder gameid(String r1) {
            this.gameid = r1;
            return this;
        }

        public Builder start(Boolean r1) {
            this.start = r1.booleanValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameContext> r0 = ProtoAdapter.newMessageAdapter(GameContext.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_START = Boolean.FALSE;
    }

    public GameContext(Boolean r7, String r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GameContext(Boolean r2, String r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.start = r2;
        this.url = r3;
        this.ctx = r4;
        this.gameid = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameContext) == true) goto L8;
        return false;
    L8:
        GameContext r6 = (GameContext) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.start, r6.start) == false) goto L19;
        if (Internal.equals(this.url, r6.url) == false) goto L19;
        if (Internal.equals(this.ctx, r6.ctx) == false) goto L19;
        if (Internal.equals(this.gameid, r6.gameid) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.start;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.ctx;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.gameid;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.start = this.start.booleanValue();
        r0.url = this.url;
        r0.ctx = this.ctx;
        r0.gameid = this.gameid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
