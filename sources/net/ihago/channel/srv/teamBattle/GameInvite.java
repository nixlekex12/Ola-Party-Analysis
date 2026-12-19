package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameInvite extends AndroidMessage<GameInvite, Builder> {
    public static final ProtoAdapter<GameInvite> ADAPTER = null;
    public static final Parcelable.Creator<GameInvite> CREATOR = null;
    public static final GameMode DEFAULT_GAMEMODE = null;
    public static final String DEFAULT_GID = "";
    public static final Integer DEFAULT_MODEL = null;
    public static final String DEFAULT_PLAYLOAD = "";
    public static final String DEFAULT_ROOMID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _gameMode_value;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.GameMode#ADAPTER", tag = 1)
    public final GameMode gameMode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer model;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String playload;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String roomid;

    public static final class Builder extends Message.Builder<GameInvite, Builder> {
        private int _gameMode_value;
        public GameMode gameMode;
        public String gid;
        public int model;
        public String playload;
        public String roomid;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._gameMode_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameInvite build() {
            return new GameInvite(this.gameMode, this._gameMode_value, this.gid, this.roomid, Integer.valueOf(this.model), this.playload, super.buildUnknownFields());
        }

        public Builder gameMode(GameMode r2) {
            this.gameMode = r2;
            if (r2 == GameMode.UNRECOGNIZED) goto L5;
            this._gameMode_value = r2.getValue();
        L5:
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder model(Integer r1) {
            this.model = r1.intValue();
            return this;
        }

        public Builder playload(String r1) {
            this.playload = r1;
            return this;
        }

        public Builder roomid(String r1) {
            this.roomid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameInvite> r0 = ProtoAdapter.newMessageAdapter(GameInvite.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GAMEMODE = GameMode.GameModeNone;
        DEFAULT_MODEL = 0;
    }

    public GameInvite(GameMode r9, int r10, String r11, String r12, Integer r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GameInvite(GameMode r2, int r3, String r4, String r5, Integer r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_GAMEMODE.getValue();
        this.gameMode = r2;
        this._gameMode_value = r3;
        this.gid = r4;
        this.roomid = r5;
        this.model = r6;
        this.playload = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameInvite) == true) goto L8;
        return false;
    L8:
        GameInvite r6 = (GameInvite) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.gameMode, r6.gameMode) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._gameMode_value), Integer.valueOf(r6._gameMode_value)) == false) goto L23;
        if (Internal.equals(this.gid, r6.gid) == false) goto L23;
        if (Internal.equals(this.roomid, r6.roomid) == false) goto L23;
        if (Internal.equals(this.model, r6.model) == false) goto L23;
        if (Internal.equals(this.playload, r6.playload) == false) goto L23;
        return true;
    }

    public final int getGameModeValue() {
        return this._gameMode_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        GameMode r2 = this.gameMode;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._gameMode_value) * 37;
        String r6 = this.gid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.roomid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.model;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.playload;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.gameMode = this.gameMode;
        Builder.access$002(r0, this._gameMode_value);
        r0.gid = this.gid;
        r0.roomid = this.roomid;
        r0.model = this.model.intValue();
        r0.playload = this.playload;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
